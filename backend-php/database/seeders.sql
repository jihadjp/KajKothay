-- Seed Default Roles
INSERT INTO roles (name) VALUES ('ROLE_USER'), ('ROLE_ADMIN')
ON DUPLICATE KEY UPDATE name=name;

-- Seed Sample Service Categories
INSERT INTO service_categories (id, name_bn, name_en, code, icon) VALUES
(1, 'জন্ম নিবন্ধন', 'Civil Status', 'civil_status', 'icon_birth'),
(2, 'জাতীয় পরিচয়পত্র', 'Identity', 'identity', 'icon_nid'),
(3, 'পাসপোর্ট ও ইমিগ্রেশন', 'Travel & Passport', 'travel', 'icon_passport'),
(4, 'ভূমি ও সম্পত্তি', 'Land & Property', 'property', 'icon_land')
ON DUPLICATE KEY UPDATE code=code;
