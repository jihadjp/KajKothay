-- Seed Default Roles
INSERT INTO roles (id, name) VALUES (1, 'ROLE_USER'), (2, 'ROLE_ADMIN'), (3, 'CONTENT_EDITOR'), (4, 'CONTENT_REVIEWER')
ON DUPLICATE KEY UPDATE name=VALUES(name);

-- Seed Sample Administrative Divisions
INSERT INTO administrative_divisions (id, name_bn, name_en, code) VALUES
(1, 'ঢাকা', 'Dhaka', 'DIV_DHAKA'),
(2, 'চট্টগ্রাম', 'Chattogram', 'DIV_CTG')
ON DUPLICATE KEY UPDATE name_en=VALUES(name_en);

-- Seed Sample Districts
INSERT INTO districts (id, division_id, name_bn, name_en, code) VALUES
(1, 1, 'ঢাকা', 'Dhaka', 'DIST_DHAKA'),
(2, 2, 'চট্টগ্রাম', 'Chattogram', 'DIST_CTG')
ON DUPLICATE KEY UPDATE name_en=VALUES(name_en);

-- Seed Sample Upazilas
INSERT INTO upazilas (id, district_id, name_bn, name_en, code) VALUES
(1, 1, 'ঢাকা সদর', 'Dhaka Sadar', 'UPZ_DHAKA_SADAR'),
(2, 2, 'পতেঙ্গা', 'Patenga', 'UPZ_PATENGA')
ON DUPLICATE KEY UPDATE name_en=VALUES(name_en);

-- Seed Service Categories
INSERT INTO service_categories (id, name_bn, name_en, code, icon) VALUES
(1, 'জন্ম নিবন্ধন', 'Civil Status', 'civil_status', 'icon_birth'),
(2, 'জাতীয় পরিচয়পত্র', 'Identity', 'identity', 'icon_nid'),
(3, 'পাসপোর্ট ও ইমিগ্রেশন', 'Travel & Passport', 'travel', 'icon_passport'),
(4, 'ভূমি ও সম্পত্তি', 'Land & Property', 'property', 'icon_land')
ON DUPLICATE KEY UPDATE name_en=VALUES(name_en);

-- Seed Services
INSERT INTO services (id, category_id, code, title_bn, title_en, description_bn, description_en, responsible_authority, official_url, processing_time_bn, processing_time_en, status) VALUES
(1, 1, 'birth_reg', 'জন্ম নিবন্ধন আবেদন', 'Birth Registration Application', 'জন্মের ৪৫ দিনের মধ্যে নিবন্ধনের আবেদন প্রক্রিয়া...', 'Registration process within 45 days of birth...', 'Local Government Engineering Department', 'https://bdris.gov.bd', '৭-১৫ কার্যদিবস', '7-15 Working Days', 'VERIFIED'),
(2, 3, 'passport_renew', 'ই-পাসপোর্ট আবেদন', 'e-Passport Application', 'অনলাইনে ই-পাসপোর্ট রি-ইস্যু ও নতুন আবেদনের নিয়মাবলী...', 'Rules for e-passport re-issue and new application online...', 'Department of Immigration & Passports', 'https://epassport.gov.bd', '১৫-২১ কার্যদিবস', '15-21 Working Days', 'VERIFIED'),
(3, 2, 'nid_correction', 'এনআইডি সংশোধন', 'NID Card Correction', 'জাতীয় পরিচয়পত্রের তথ্য সংশোধনের আবেদন...', 'Application for correcting National ID information...', 'Election Commission Bangladesh', 'https://services.nidw.gov.bd', '১০-২০ কার্যদিবস', '10-20 Working Days', 'PENDING_REVIEW')
ON DUPLICATE KEY UPDATE title_en=VALUES(title_en);

-- Seed Service Documents
INSERT INTO service_documents (id, service_id, title_bn, title_en, is_mandatory) VALUES
(1, 1, 'হাসপাতালের ছাড়পত্র / ইপিআই কার্ড', 'Hospital Discharge Summary / EPI Card', 1),
(2, 1, 'পিতামাতার এনআইডি কপি', 'Parents NID Copy', 1),
(3, 2, 'জাতীয় পরিচয়পত্র / জন্ম সনদ কপি', 'NID / Birth Certificate Copy', 1),
(4, 2, 'পূর্ববর্তী পাসপোর্টের মূল কপি', 'Original Previous Passport Copy', 1)
ON DUPLICATE KEY UPDATE title_en=VALUES(title_en);

-- Seed Service Fees
INSERT INTO service_fees (id, service_id, fee_amount, currency, fee_details_bn, fee_details_en) VALUES
(1, 1, 0.00, 'BDT', 'বিনামূল্যে (৪৫ দিনের মধ্যে)', 'Free of cost (within 45 days)'),
(2, 2, 5750.00, 'BDT', '৪৮ পৃষ্ঠা, ৫ বছর মেয়াদী (জরুরী: ৮050 টাকা)', '48 Pages, 5 Years validity (Express: 8050 BDT)')
ON DUPLICATE KEY UPDATE fee_amount=VALUES(fee_amount);

-- Seed Service Steps
INSERT INTO service_steps (id, service_id, step_number, title_bn, title_en, description_bn, description_en) VALUES
(1, 1, 1, 'অনলাইন আবেদন', 'Online Application', 'bdris.gov.bd ওয়েবসাইটে আবেদন ফরম পূরণ করুন', 'Fill out the application form on bdris.gov.bd'),
(2, 1, 2, 'কাগজপত্র জমা', 'Document Submission', 'প্রিন্টকৃত ফরম ও সংলগ্ন কাগজপত্র ইউনিয়ন/পৌরসভা কার্যালয়ে জমা দিন', 'Submit printed form and attached documents to Union/Paurashava office'),
(3, 2, 1, 'অনলাইনে আবেদন ফরম পূরণ', 'Fill Online Form', 'epassport.gov.bd ওয়েবসাইটে এনরোলমেন্ট ফরম জমা দিন', 'Submit enrollment form on epassport.gov.bd portal'),
(4, 2, 2, 'বায়োমেট্রিক প্রদান', 'Biometric Enrollment', 'পাসপোর্ট অফিসে নির্দিষ্ট দিনে বায়োমেট্রিক ও ছবি প্রদান করুন', 'Provide biometrics and photo at passport office on scheduled date')
ON DUPLICATE KEY UPDATE title_en=VALUES(title_en);

-- Seed Service Sources
INSERT INTO service_sources (id, service_id, name, url, official_flag) VALUES
(1, 1, 'BDRIS Portal', 'https://bdris.gov.bd', 1),
(2, 2, 'e-Passport Portal', 'https://epassport.gov.bd', 1)
ON DUPLICATE KEY UPDATE name=VALUES(name);

-- Seed Offices
INSERT INTO offices (id, name_bn, name_en, phone, email, address_bn, address_en, latitude, longitude, opening_hours_bn, opening_hours_en, division_id, district_id, upazila_id) VALUES
(1, 'জেলা প্রশাসকের কার্যালয়, ঢাকা', 'DC Office Dhaka', '02-9661111', 'dc@dhaka.gov.bd', 'কোর্ট হাউজ স্ট্রিট, ঢাকা', 'Court House Street, Dhaka', 23.7099, 90.4071, 'রবি-বৃহস্পতিবার: সকাল ৯:০০ - বিকাল ৪:০০', 'Sun-Thu: 9:00 AM - 4:00 PM', 1, 1, 1),
(2, 'আঞ্চলিক পাসপোর্ট অফিস, আগারগাঁও', 'Regional Passport Office, Agargaon', '02-8123456', 'passport.agargaon@dip.gov.bd', 'আগারগাঁও, শেরেবাংলা নগর, ঢাকা', 'Agargaon, Sher-e-Bangla Nagar, Dhaka', 23.7785, 90.3794, 'রবি-বৃহস্পতিবার: সকাল ৯:০০ - বিকাল ৩:৩০', 'Sun-Thu: 9:00 AM - 3:30 PM', 1, 1, 1)
ON DUPLICATE KEY UPDATE name_en=VALUES(name_en);

-- Seed Office Services
INSERT INTO office_services (office_id, service_id) VALUES
(1, 1),
(2, 2)
ON DUPLICATE KEY UPDATE office_id=VALUES(office_id);
