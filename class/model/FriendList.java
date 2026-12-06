package model;

import java.util.ArrayList;

public class FriendList
{
  private ArrayList<Friend> friends;

  public FriendList()
  {
    friends = new ArrayList<>();
  }

  public void addFriend(Friend friend)
  {
    if (friend == null)
    {
      throw new NullPointerException("Invalid input");
    }
    if (friends.contains(friend))
    {
      throw new IllegalStateException("This friend already exists");
    }
    friends.add(friend);
  }

  public void removeFriend(Friend friend)
  {
    if (friend == null)
    {
      throw new NullPointerException("Invalid input");
    }
    friends.remove(friend);
  }

  public Friend getFriend(int index)
  {
    if (index < 0 || index >= friends.size())
    {
      throw new IndexOutOfBoundsException("Invalid index");
    }
    return friends.get(index);
  }

  public Friend getFriendByName(String name)
  {
    if (name == null || name.isEmpty())
    {
      throw new NullPointerException("Invalid input");
    }
    for (Friend friend : friends)
    {
      if (friend.getName().equalsIgnoreCase(name))
      {
        return friend;
      }
    }
    return null;
  }

  public ArrayList<Friend> getAllFriends()
  {
    return new ArrayList<>(friends);
  }

  public int size()
  {
    return friends.size();
  }

  @Override public String toString()
  {
    StringBuilder result = new StringBuilder();
    for (Friend friend : friends)
    {
      result.append(friend).append("\n");
    }
    return result.toString();
  }
}
