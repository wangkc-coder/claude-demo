CREATE TABLE IF NOT EXISTS t_user (
    id   BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50)  NOT NULL,
    email VARCHAR(100) NOT NULL
);

INSERT INTO t_user (name, email) VALUES ('张三', 'zhangsan@example.com');
INSERT INTO t_user (name, email) VALUES ('李四', 'lisi@example.com');

CREATE TABLE IF NOT EXISTS t_document (
    id      BIGINT AUTO_INCREMENT PRIMARY KEY,
    title   VARCHAR(200)  NOT NULL,
    content TEXT          NOT NULL,
    author  VARCHAR(50)   NOT NULL
);

INSERT INTO t_document (title, content, author) VALUES ('需求文档', '这是需求文档的内容。', '张三');
INSERT INTO t_document (title, content, author) VALUES ('设计文档', '这是设计文档的内容。', '李四');
