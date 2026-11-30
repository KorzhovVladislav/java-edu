package pro.korgo.education.java.day_11_14;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.Optional;

class DataAccessException extends RuntimeException {
    DataAccessException(String message, Throwable cause) {
        super(message, cause);
    }
}

class DatabaseConnection implements AutoCloseable {

    void executeQuery(String sql) throws SQLException {
        System.out.printf("DatabaseConnection#execute query with SQL ---- %s \n", sql);
        throw new SQLException("DatabaseConnection#execute query with SQL %s FAILED".formatted(sql));
    }

    @Override
    public void close() throws SQLException {
        throw new SQLException("DatabaseConnection#close FAILED");
    }
}

public class Exceptions {

    static void runQuery(String sql) {
        try (DatabaseConnection dc = new DatabaseConnection()) {
            dc.executeQuery(sql);
        } catch (SQLException e) {
            var exception = new DataAccessException("%s caught but rethrowed".formatted(e.getMessage()), e);
            Arrays.stream(e.getSuppressed()).forEach(exception::addSuppressed);
            throw exception;
        }

    }

    static void main() {
        try {
            runQuery("SQL+SQL");
        } catch (RuntimeException e) {
            System.out.printf("caught exception has message ---- %s | cause msg %s\n", e.getMessage(), Optional.ofNullable(e.getCause()).map(Throwable::getMessage).orElse(""));
            System.out.println("==================");
            e.printStackTrace(System.out);
            System.out.println("==================");
            Arrays.stream(e.getSuppressed())
                    .map(Throwable::getMessage)
                    .map("suppressed ---- %s"::formatted)
                    .forEach(System.out::println);
        }
    }
}
