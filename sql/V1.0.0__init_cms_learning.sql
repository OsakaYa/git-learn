-- V1.0.0: Initialize the local CMS learning database.
-- Execute this script with the cms_dev account from IntelliJ IDEA.

CREATE DATABASE IF NOT EXISTS cms_learning
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_0900_ai_ci;

USE cms_learning;

CREATE TABLE IF NOT EXISTS app_review_record (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    app_name VARCHAR(128) NOT NULL COMMENT 'Application name',
    package_name VARCHAR(255) NOT NULL COMMENT 'Android package name',
    version_code BIGINT UNSIGNED NOT NULL COMMENT 'Android version code',
    version_name VARCHAR(64) NOT NULL COMMENT 'Android version name',
    apk_url VARCHAR(1024) NOT NULL COMMENT 'APK storage URL',
    submitter VARCHAR(64) NOT NULL COMMENT 'Submitter account',
    review_status TINYINT NOT NULL DEFAULT 0 COMMENT '0 pending, 1 approved, 2 rejected',
    reject_reason VARCHAR(500) DEFAULT NULL COMMENT 'Reason for rejection',
    reviewed_by VARCHAR(64) DEFAULT NULL COMMENT 'Reviewer account',
    reviewed_at DATETIME DEFAULT NULL COMMENT 'Review time',
    submitted_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Submission time',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Creation time',
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Last update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_package_version (package_name, version_code),
    KEY idx_review_status_submitted_at (review_status, submitted_at)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci
  COMMENT = 'APK application review records';

CREATE USER IF NOT EXISTS 'cms_app'@'%'
    IDENTIFIED BY 'CmsApp_2026!';

GRANT SELECT, INSERT, UPDATE, DELETE
ON cms_learning.* TO 'cms_app'@'%';

FLUSH PRIVILEGES;
