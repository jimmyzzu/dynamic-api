CREATE TABLE api_config (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    api_code VARCHAR(100) UNIQUE,         -- 接口标识
    table_name VARCHAR(100),              -- 表名
    field_mapping TEXT,                   -- JSON: {"s_name": "name", "s_age": "age"}
    where_config TEXT,                    -- JSON: {"name": ":name"}，表示 name = params.name
    is_paged BOOLEAN                      -- 是否分页
);
-----
INSERT INTO api_config (api_code, table_name, field_mapping, where_config, is_paged)
VALUES (
  'get_student_info',
  'student',
  '{"s_name": "name", "s_age": "age"}',
  '{"name": ":name"}',
  false
);
-----
CREATE TABLE student (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    class_id BIGINT,
    FOREIGN KEY (class_id) REFERENCES class(id)
);
-----
insert into student (name, age, class_id) values ('张三', 18, 1);

-----
CREATE TABLE api_modify_config (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  api_code VARCHAR(100) UNIQUE,           -- 插入/更新接口标识
  table_name VARCHAR(100),
  field_mapping TEXT,                     -- JSON: {"form_name":"db_column"}
  key_field VARCHAR(100) DEFAULT NULL     -- 为 UPDATE 提供主键映射，如 id
);
-- INSERT: key_field 为 NULL，执行 INSERT INTO table (cols) VALUES (...)
-- UPDATE: key_field 不为空，执行 UPDATE table SET ... WHERE key_field = :keyValue
INSERT INTO api_modify_config (api_code, table_name, field_mapping, key_field)
values (
  'modify_student_info',
  'student',
  '{"name": "name", "age": "age"}',
  'id'
);