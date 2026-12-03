USE cailu_bom_inventory;

CREATE TABLE IF NOT EXISTS erp_supplier (
    id BIGINT NOT NULL PRIMARY KEY,
    code VARCHAR(64) NOT NULL,
    name VARCHAR(128) NOT NULL,
    contact VARCHAR(64) NULL,
    mobile VARCHAR(32) NULL,
    status TINYINT NOT NULL DEFAULT 1,
    created_at DATETIME NULL,
    updated_at DATETIME NULL,
    created_by BIGINT NULL,
    updated_by BIGINT NULL,
    deleted TINYINT NOT NULL DEFAULT 0,
    UNIQUE KEY uk_erp_supplier_code (code),
    KEY idx_erp_supplier_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS erp_customer (
    id BIGINT NOT NULL PRIMARY KEY,
    code VARCHAR(64) NOT NULL,
    name VARCHAR(128) NOT NULL,
    contact VARCHAR(64) NULL,
    mobile VARCHAR(32) NULL,
    status TINYINT NOT NULL DEFAULT 1,
    created_at DATETIME NULL,
    updated_at DATETIME NULL,
    created_by BIGINT NULL,
    updated_by BIGINT NULL,
    deleted TINYINT NOT NULL DEFAULT 0,
    UNIQUE KEY uk_erp_customer_code (code),
    KEY idx_erp_customer_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO erp_supplier (id, code, name, contact, mobile, status, created_at, updated_at, created_by, updated_by, deleted)
SELECT id, code, name, contact, mobile, status, created_at, updated_at, created_by, updated_by, deleted
FROM erp_partner
WHERE LOWER(type) IN ('supplier', 'both')
ON DUPLICATE KEY UPDATE
    code = VALUES(code), name = VALUES(name), contact = VALUES(contact),
    mobile = VALUES(mobile), status = VALUES(status), deleted = VALUES(deleted);

INSERT INTO erp_customer (id, code, name, contact, mobile, status, created_at, updated_at, created_by, updated_by, deleted)
SELECT id, code, name, contact, mobile, status, created_at, updated_at, created_by, updated_by, deleted
FROM erp_partner
WHERE LOWER(type) IN ('customer', 'both')
ON DUPLICATE KEY UPDATE
    code = VALUES(code), name = VALUES(name), contact = VALUES(contact),
    mobile = VALUES(mobile), status = VALUES(status), deleted = VALUES(deleted);

-- Keep erp_partner as a legacy source for historical references; new records use the split master tables.
