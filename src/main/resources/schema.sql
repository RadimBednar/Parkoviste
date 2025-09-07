

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    license_plate VARCHAR(20) NOT NULL,
    UNIQUE KEY uniq_license (license_plate)
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS reservations (
  id         BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id    BIGINT NOT NULL,
  spot_code  VARCHAR(50) NOT NULL,
  start_time DATETIME NOT NULL,
  end_time   DATETIME NOT NULL,
  CONSTRAINT fk_res_user
    FOREIGN KEY (user_id) REFERENCES users(id)
      ON DELETE CASCADE
) ENGINE=InnoDB;
