-- Optional seed data
INSERT INTO users (username, password, email) VALUES ('admin', 'admin', 'admin@example.com');
INSERT INTO issues (title, description, status, priority, user_id) VALUES ('Sample issue', 'This is a sample issue', 'Open', 'Low', 1);
