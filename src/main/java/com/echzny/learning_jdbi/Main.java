package com.echzny.learning_jdbi;

import com.github.javafaker.Faker;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.flywaydb.core.Flyway;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.sqlite3.SQLitePlugin;
import org.jdbi.v3.sqlobject.SqlObjectPlugin;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
public class Main {
  static void main() {
    val config = new HikariConfig();
    config.setJdbcUrl("jdbc:sqlite::memory:");

    try (val ds = new HikariDataSource(config)) {
      val jdbi = Jdbi.create(ds)
        .installPlugin(new SQLitePlugin())
        .installPlugin(new SqlObjectPlugin());

      val fly = Flyway.configure().locations("db").dataSource(ds).load();
      fly.migrate();

      val faker = new Faker();
      val user = new User(
        faker.internet().uuid(),
        UUID.randomUUID(),
        faker.name().fullName(),
        User.Type.USER,
        new URI("mailto:" + faker.internet().emailAddress()),
        true,
        LocalDateTime.now()
      );

      log.info("user: " + user);

      val dao = jdbi.onDemand(UserDao.class);
      dao.insert(user);

      val users = dao.findAll();
      log.info("users:" + users.toString());

      val found = dao.findById(user.id());
      found.ifPresentOrElse(
        foundUser -> log.info("Found user: " + foundUser),
        () -> log.info("Not found user")
      );
    } catch (URISyntaxException e) {
      log.error(e.getMessage(), e);
    }
  }
}
