CREATE TABLE IF NOT EXISTS t_user (
    id   BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50)  NOT NULL,
    email VARCHAR(100) NOT NULL
);

INSERT INTO t_user (name, email) VALUES ('张三', 'zhangsan@example.com');
INSERT INTO t_user (name, email) VALUES ('李四', 'lisi@example.com');
