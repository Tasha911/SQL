package data.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class DbUser {
    public String id;
    public String login;
    public String status;
}
