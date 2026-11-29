-- =========================================
-- 1. USERS
-- =========================================

INSERT INTO users (name, password, role) VALUES
                                             ('admin',  '5e884898da280471d0e56f8dc62927', 'ROLE_ADMIN'),
                                             ('jan',    '5e884898da280471d0e56f8dc62927', 'ROLE_USER'),
                                             ('viewer', '5e884898da280471d0e56f8dc62927', 'ROLE_VIEWER');


-- =========================================
-- 2. COMPANY
-- =========================================

INSERT INTO company (name) VALUES
                               ('Cisco Systems'),
                               ('Hewlett Packard Enterprise'),
                               ('Dell Technologies'),
                               ('Ubiquiti Inc.'),
                               ('TP-Link');


-- =========================================
-- 3. COMPANY_OUI
-- =========================================

INSERT INTO company_oui (oui, company_id) VALUES
                                              ('00:00:0C:00:00:00', 1),
                                              ('3C:EC:EF:00:00:00', 2),
                                              ('00:14:22:00:00:00', 3),
                                              ('FC:EC:DA:00:00:00', 4),
                                              ('50:C7:BF:00:00:00', 5);


-- =========================================
-- 4. DEVICE_TYPE
-- =========================================

INSERT INTO device_type (name, description, company_id) VALUES
                                                            ('Router',          'Network router',         1),
                                                            ('Switch',          'Managed network switch', 1),
                                                            ('Server',          'Rack server',            2),
                                                            ('Workstation',     'Desktop workstation',    3),
                                                            ('Access Point',    'Wireless access point',  4),
                                                            ('Wireless Router', 'Home wireless router',   5);


-- =========================================
-- 5. DEVICE (100 rekordów - PostgreSQL)
-- =========================================

INSERT INTO device (serial_number, device_type_id)
SELECT
    1000000 + g AS serial_number,
    ((g - 1) % 6) + 1 AS device_type_id
FROM generate_series(1, 100) AS g;


-- =========================================
-- 6. MAC_ADDRESS (1..4 MAC na urządzenie, wspólne 3 pierwsze oktety w ramach urządzenia)
-- =========================================

WITH device_mac_counts AS (
    SELECT
        g AS device_id,
        -- Liczba adresów MAC dla urządzenia: 1, 2, 3 lub 4
        ((g * 7 + 3) % 4) + 1 AS mac_count,
        -- Wspólny prefiks (pierwsze 3 oktety) dla danego urządzenia
        md5('device-prefix-' || g::text) AS prefix_hash
    FROM generate_series(1, 100) AS g
),
     expanded_macs AS (
         SELECT
             d.device_id,
             d.prefix_hash,
             idx,
             md5(d.device_id::text || '-' || idx::text) AS suffix_hash
         FROM device_mac_counts d
                  CROSS JOIN LATERAL generate_series(1, d.mac_count) AS idx
     )
INSERT INTO mac_address (mac_address, returned, device_id)
SELECT
    (
        upper(
                substring(prefix_hash, 1, 2) || ':' ||
                substring(prefix_hash, 3, 2) || ':' ||
                substring(prefix_hash, 5, 2) || ':' ||
                substring(suffix_hash, 1, 2) || ':' ||
                substring(suffix_hash, 3, 2) || ':' ||
                substring(suffix_hash, 5, 2)
        )
        )::macaddr AS mac_address,
    ((device_id + idx) % 5 = 0) AS returned,
    device_id
FROM expanded_macs;


-- =========================================
-- 7. DEVICE_TYPE_PRODUCER
-- =========================================

INSERT INTO device_type_producer (device_type_id, company_id) VALUES
                                                                  (1, 1),
                                                                  (2, 1),
                                                                  (3, 2),
                                                                  (4, 3),
                                                                  (5, 4),
                                                                  (6, 5),
                                                                  (1, 4),
                                                                  (2, 3);