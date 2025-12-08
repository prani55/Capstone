-- add_issue_columns_safe.sql
-- Safely adds `created_by` and `project_id` to the `issues` table only when missing.
-- Works on older MySQL versions (no `ADD COLUMN IF NOT EXISTS` required).

DROP PROCEDURE IF EXISTS add_issue_columns;

SET @schema := DATABASE();

-- Add created_by if missing
SELECT COUNT(*) INTO @col_exists
  FROM information_schema.COLUMNS
 WHERE TABLE_SCHEMA = @schema
   AND TABLE_NAME = 'issues'
   AND COLUMN_NAME = 'created_by';

SET @sql := IF(@col_exists = 0,
  'ALTER TABLE `issues` ADD COLUMN `created_by` BIGINT NULL;',
  'SELECT ''created_by already exists'';');

PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- Add project_id if missing
SELECT COUNT(*) INTO @col_exists
  FROM information_schema.COLUMNS
 WHERE TABLE_SCHEMA = @schema
   AND TABLE_NAME = 'issues'
   AND COLUMN_NAME = 'project_id';

SET @sql := IF(@col_exists = 0,
  'ALTER TABLE `issues` ADD COLUMN `project_id` BIGINT NULL;',
  'SELECT ''project_id already exists'';');

PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;
