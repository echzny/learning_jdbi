package com.echzny.learning_jdbi;

import lombok.NonNull;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.UUID;

public record User(
  @NonNull String id,
  UUID uuid,
  @NonNull String name,
  @NonNull Type type,
  URI mailTo,
  @NonNull Boolean enabled,
  @NonNull LocalDateTime createdAt
) {
  public enum Type {
    ADMIN,
    USER,
    GUEST
  }
}
