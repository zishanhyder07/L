package interfaces;

public interface IUserService {
    User register(String username, String password);

    AuthToken login (String username, String password);

    void deleteAccount(int UserID);

    User getUser(int UserID);
}
