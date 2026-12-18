-- 1. Dodanie firm (zgodnie z typem macaddr dla OUI)
INSERT INTO company (name, oui) VALUES 
('TechCorp Sp. z o.o.', '00:1A:2B:00:00:00'),
('Network Solutions S.A.', 'AC:DE:48:00:00:00');

-- 2. Dodanie typów urządzeń (powiązane z firmami)
INSERT INTO device_type (name, description, company_id) VALUES 
('Router X100', 'Dwupasmowy router Wi-Fi', 1),
('Switch Pro 24', 'Przełącznik zarządzalny 24-portowy', 1),
('Access Point A2', 'Punkt dostępowy zewnętrzny', 2);

-- 3. Dodanie urządzeń fizycznych (powiązane z typami)
INSERT INTO device (serial_number, device_type_id) VALUES 
(1001, 1),
(1002, 1),
(2001, 2),
(3001, 3);

-- 4. Dodanie adresów MAC (powiązane z urządzeniami)
INSERT INTO mac_address (mac_address, returned, device_id, company_id) VALUES 
('00:1A:2B:12:34:56', FALSE, 1, 1),
('00:1A:2B:12:34:57', TRUE, 2, 1),
('00:1A:2B:99:88:77', FALSE, 3, 1),
('AC:DE:48:FF:EE:DD', FALSE, 4, 2);