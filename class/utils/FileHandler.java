package utils;

import model.*;
import parser.ParserException;
import parser.XmlJsonParser;

import java.io.File;
import java.util.List;

public class FileHandler
{
  private static final String FILE_NAME = "GameCollection.json";

  private String fileName;
  private XmlJsonParser parser;

  public FileHandler()
  {
    this(FILE_NAME);
  }

  public FileHandler(String fileName)
  {
    this.fileName = fileName;
    this.parser = new XmlJsonParser();

    parser.registerPolymorphicAdapter(GameStatus.class, List.of(GameStatus.class,
        NotStartedStatus.class, InProgressStatus.class, CompletedStatus.class));
  }

  public Gamer load() throws PersistenceException
  {
    File file = new File(fileName);

    if (!file.isFile()) return new Gamer();

    try
    {
      Gamer loaded = parser.fromJsonFile(fileName, Gamer.class);
      if (loaded == null || loaded.getProfile() == null
          || loaded.getGameCollection() == null
          || loaded.getGameCollection().getAllGames() == null)
      {
        throw new PersistenceException("The saved collection cannot be loaded");
      }
      relinkReferences(loaded);
      return loaded;
    }
    catch (ParserException | RuntimeException e)
    {
      throw new PersistenceException("The saved collection cannot be loaded", e);
    }
  }

  public void save(Gamer gamer) throws PersistenceException
  {
    try
    {
      parser.toJsonFile(gamer, fileName);
    }
    catch (ParserException e)
    {
      throw new PersistenceException("The saved collection cannot be saved", e);
    }
  }

  private void relinkReferences(Gamer loaded)
  {
    GameCollection collection = loaded.getGameCollection();
    GameList library = collection.getAllGames();
    ListManager lists = collection.getListManager();

    relink(lists.getFavorites(), library);
    relink(lists.getPlanned(), library);
    relink(lists.getHidden(), library);
    relink(loaded.getProfile().getProfileGames(), library);

    for (Friend friend : collection.getAllFriends().getAllFriends())
    {
      SharedGameList shared = friend.getSharedGames();
      for (SharedGame old : shared.getAllSharedGames())
      {
        Game real = findInLibrary(library, old.getGame());
        shared.removeSharedGame(old);
        if (real != null)
        {
          shared.addSharedGame(new SharedGame(real));
        }
      }
    }
  }

  private void relink(GameList list, GameList library)
  {
    for (Game old : list.getAllGames())
    {
      list.removeGame(old);
      Game real = findInLibrary(library, old);
      if (real != null)
      {
        list.addGame(real);
      }
    }
  }

  private Game findInLibrary(GameList library, Game wanted)
  {
    for (Game game : library.getAllGames())
    {
      if (game.equals(wanted))
      {
        return game;
      }
    }
    return null;
  }
}
