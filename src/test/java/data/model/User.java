package data.model;

import lombok.Value;

@Value
public class User {
    String id;
    String login;
    String password;
}
