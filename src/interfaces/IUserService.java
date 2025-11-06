package interfaces;

public interface IUserService {
    User register(String username, String password, String email);

    AuthToken login (String username, String password);

    void deleteAccount(int UserID);

    User getUser(int UserID);
}
