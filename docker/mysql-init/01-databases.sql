CREATE DATABASE IF NOT EXISTS catalog_db;
CREATE DATABASE IF NOT EXISTS user_db;
CREATE DATABASE IF NOT EXISTS booking_db;
CREATE DATABASE IF NOT EXISTS payment_db;
CREATE DATABASE IF NOT EXISTS notification_db;

GRANT ALL PRIVILEGES ON catalog_db.*      TO 'cinebook'@'%';
GRANT ALL PRIVILEGES ON user_db.*         TO 'cinebook'@'%';
GRANT ALL PRIVILEGES ON booking_db.*      TO 'cinebook'@'%';
GRANT ALL PRIVILEGES ON payment_db.*      TO 'cinebook'@'%';
GRANT ALL PRIVILEGES ON notification_db.* TO 'cinebook'@'%';
