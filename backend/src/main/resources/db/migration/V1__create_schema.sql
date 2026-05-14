CREATE TABLE habitats (
                          id SERIAL PRIMARY KEY,
                          name VARCHAR(255) NOT NULL UNIQUE,
                          zone VARCHAR(255),
                          capacity INTEGER NOT NULL CHECK (capacity >= 0),
                          created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE creatures (
                           id SERIAL PRIMARY KEY,
                           name VARCHAR(255) NOT NULL,

                           habitat_id INTEGER REFERENCES habitats(id),

                           status VARCHAR(50) NOT NULL,

                           removed_at TIMESTAMP NULL,

                           created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

                           updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

                           CONSTRAINT unique_creature_per_habitat
                               UNIQUE (habitat_id, name)
);
CREATE TABLE app_users (
                           id SERIAL PRIMARY KEY,
                           full_name VARCHAR(255) NOT NULL,
                           email VARCHAR(255) NOT NULL UNIQUE,
                           active BOOLEAN NOT NULL DEFAULT TRUE,
                           created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE roles (
                       id SERIAL PRIMARY KEY,
                       name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE user_roles (
                            user_id INTEGER NOT NULL REFERENCES app_users(id),
                            role_id INTEGER NOT NULL REFERENCES roles(id),
                            PRIMARY KEY (user_id, role_id)
);

CREATE TABLE observations (
                              id SERIAL PRIMARY KEY,
                              creature_id INTEGER NOT NULL REFERENCES creatures(id),
                              author_id INTEGER NOT NULL REFERENCES app_users(id),
                              note TEXT NOT NULL,
                              observed_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE feeding_schedules (
                                   id SERIAL PRIMARY KEY,
                                   creature_id INTEGER NOT NULL REFERENCES creatures(id),
                                   feeding_time TIME NOT NULL,
                                   food VARCHAR(255) NOT NULL,
                                   instructions TEXT,
                                   active BOOLEAN NOT NULL DEFAULT TRUE
);