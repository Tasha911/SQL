package data;

import com.mysql.cj.jdbc.MysqlDataSource;
import data.model.DbUser;
import lombok.SneakyThrows;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import javax.sql.DataSource;

public class DatabaseHelper {

    private static final String DATABASE_URL = "jdbc:mysql://localhost:3306/app";
    private static final String DATABASE_USER = "app";
    private static final String DATABASE_PASSWORD = "pass";

    private static final QueryRunner queryRunner = new QueryRunner(initDataSource());

    public static final String TABLE_AUTH_CODES = "auth_codes";
    public static final String TABLE_CARD_TRANSACTIONS = "card_transactions";
    public static final String TABLE_CARDS = "cards";
    public static final String TABLE_USERS = "users";

    @SneakyThrows
    public static QueryRunner getQueryRunner() {
        return queryRunner;
    }

    @SneakyThrows
    public static DbUser getUserByLogin(String login) {
        var query = "SELECT * FROM " + TABLE_USERS + " WHERE login = ?";
        return queryRunner.query(query, new BeanHandler<>(DbUser.class), login);
    }

    @SneakyThrows
    public static String getAuthCodeByUserId(String userId) {
        var query = "SELECT code FROM " + TABLE_AUTH_CODES + " WHERE user_id = ? ORDER BY created DESC LIMIT 1";
        return queryRunner.query(query, new ScalarHandler<>(), userId);
    }

    @SneakyThrows
    public static String getAuthCodeByUserLogin(String login) {
        var query = "SELECT ac.code FROM " + TABLE_AUTH_CODES + " AS ac " +
                "JOIN " + TABLE_USERS + " AS u " +
                "ON ac.user_id = u.id " +
                "WHERE u.login = ? " +
                "ORDER BY ac.created DESC LIMIT 1";
        return queryRunner.query(query, new ScalarHandler<>(), login);
    }

    @SneakyThrows
    public static void clear() {
        var query = """
                TRUNCATE TABLE %s;
                TRUNCATE TABLE %s;
                TRUNCATE TABLE %s;
                SET FOREIGN_KEY_CHECKS = 0;
                TRUNCATE TABLE %s;
                SET FOREIGN_KEY_CHECKS = 1;
                """.formatted(TABLE_AUTH_CODES, TABLE_CARD_TRANSACTIONS, TABLE_CARDS, TABLE_USERS);
        queryRunner.update(query);
    }

    @SneakyThrows
    private static DataSource initDataSource() {
        MysqlDataSource dataSource = new MysqlDataSource();
        dataSource.setURL(DATABASE_URL);
        dataSource.setUser(DATABASE_USER);
        dataSource.setPassword(DATABASE_PASSWORD);
        dataSource.setAllowMultiQueries(true);

        return dataSource;
    }

}
