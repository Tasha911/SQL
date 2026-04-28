package data;

import data.model.User;

public class DataHelper {

    public static User getUser() {
        var userLogin = "vasya";
        var userPassword = "qwerty123";
        var dbUser = DatabaseHelper.getUserByLogin(userLogin);

        return new User(dbUser.id, userLogin, userPassword);
    }

    public static String getAuthCodeByUserId(String userId) {
        return DatabaseHelper.getAuthCodeByUserId(userId);
    }

}
