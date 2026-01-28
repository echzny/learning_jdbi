package com.echzny.learning_jdbi;

import org.jdbi.v3.sqlobject.config.RegisterConstructorMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindMethods;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import java.util.List;
import java.util.Optional;

public interface UserDao {
  @SqlUpdate("""
     INSERT OR REPLACE
       INTO users (id, uuid, name, type, mail_to, enabled, created_at)
       VALUES (:id, :uuid, :name, :type, :mailTo, :enabled, :createdAt)
  """)
  void insert(@BindMethods User user);

  @SqlQuery("SELECT * FROM users")
  @RegisterConstructorMapper(User.class) // WHY: record のコンストラクタを使用してマッピングするため
  List<User> findAll();

  @SqlQuery("SELECT * FROM users WHERE id = :id LIMIT 1")
  @RegisterConstructorMapper(User.class) // WHY: record のコンストラクタを使用してマッピングするため
  Optional<User> findById(@Bind("id") String id);
}
