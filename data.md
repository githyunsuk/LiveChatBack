DROP TABLE chat_room;
CREATE TABLE chat_room (
chat_room_id INT NOT NULL AUTO_INCREMENT,
PRIMARY KEY (chat_room_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

DROP TABLE users;
CREATE TABLE users (
users_id VARCHAR(100) NOT NULL,
usrs_name VARCHAR(30) NOT NULL,
created_at DATETIME NOT NULL,
PRIMARY KEY (users_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

DROP TABLE users_chat_room_map;
CREATE TABLE users_chat_room_map (
users_chat_room_id INT NOT NULL AUTO_INCREMENT,
chat_room_id INT NOT NULL,
users_id VARCHAR(100) NOT NULL,
entered_at DATETIME NULL,
left_at DATETIME NULL,
active_flag CHAR(1) NULL,
PRIMARY KEY (users_chat_room_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

DROP TABLE chat_message;
CREATE TABLE chat_message (
message_id INT NOT NULL AUTO_INCREMENT,
user_id VARCHAR(100) NULL,
user_name VARCHAR(50) NULL,
content VARCHAR(500) NOT NULL,
message_type VARCHAR(30) NOT NULL DEFAULT 'TEXT',
sent_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
PRIMARY KEY (message_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;