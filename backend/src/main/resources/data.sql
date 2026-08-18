-- Seed Categories
INSERT INTO categories (id, name, slug, parent_id) VALUES (1, 'Apparel & Clothing', 'apparel', NULL);
INSERT INTO categories (id, name, slug, parent_id) VALUES (2, 'Footwear & Boots', 'footwear', NULL);
INSERT INTO categories (id, name, slug, parent_id) VALUES (3, 'Trekking & Camping Gear', 'trekking-gear', NULL);
INSERT INTO categories (id, name, slug, parent_id) VALUES (4, 'Electronics & Power', 'electronics', NULL);
INSERT INTO categories (id, name, slug, parent_id) VALUES (5, 'Safety & Hygiene', 'safety-hygiene', NULL);

-- Seed Products (Mountain Trip, Outdoor, Travel Essentials)
-- 1. Apparel
INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('APP-JKT-001', 'Waterproof All-Weather Mountain Jacket', 'Heavy-duty insulated waterproof windcheater designed for sub-zero temperatures and high altitude trekking.', 2499.00, 25, 1, 'https://images.unsplash.com/photo-1544441893-675973e31985?w=500', 'jacket,mountain,waterproof,cold,winter,apparel,essentials', 4.8, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('APP-JKT-002', 'Lightweight Windproof Fleece Jacket', 'Breathable thermal fleece jacket ideal for moderate mountain chill and layering.', 1299.00, 40, 1, 'https://images.unsplash.com/photo-1591047139829-d91aecb6caea?w=500', 'jacket,fleece,lightweight,cold,winter,cheap,apparel', 4.5, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('APP-THM-001', 'Thermal Innerwear Top & Bottom Set', 'Ultra-soft merino wool blended thermal layer to keep body warm in severe mountain cold.', 999.00, 50, 1, 'https://images.unsplash.com/photo-1578587018452-892bacefd3f2?w=500', 'thermal,innerwear,cold,winter,apparel,essentials', 4.7, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('APP-GLV-001', 'Touchscreen Thermal Waterproof Gloves', 'Insulated fleece-lined waterproof gloves with touchscreen compatible fingertips.', 499.00, 60, 1, 'https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=500', 'gloves,waterproof,thermal,cold,winter,apparel,essentials', 4.4, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('APP-SCK-001', 'Merino Wool Heavyweight Trekking Socks (Pack of 3)', 'Cushioned anti-blister merino wool socks engineered for long mountain walks.', 599.00, 80, 1, 'https://images.unsplash.com/photo-1586350977771-b3b0abd50c82?w=500', 'socks,merino,wool,trekking,cold,apparel,essentials', 4.9, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('APP-CAP-001', 'Fleece Beanie Cap & Neck Warmer Set', 'Windproof knit beanie and polar fleece neck gaiter for complete head/neck protection.', 399.00, 75, 1, 'https://images.unsplash.com/photo-1576871337632-b9aef4c17ab9?w=500', 'cap,beanie,neck-warmer,cold,winter,cheap,apparel', 4.6, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('APP-PNT-001', 'Quick-Dry Convertible Cargo Trekking Pants', 'Water-resistant stretch cargo pants that convert into shorts for versatile hiking.', 1499.00, 30, 1, 'https://images.unsplash.com/photo-1624378439575-d8705ad7ae80?w=500', 'pants,trousers,trekking,hiking,waterproof,apparel', 4.5, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('APP-RN-001', 'Heavy-Duty Rain Poncho Coat', '100% waterproof hooded rain poncho covering user and 60L backpack.', 699.00, 45, 1, 'https://images.unsplash.com/photo-1517677208171-0bc6725a3e60?w=500', 'raincoat,poncho,waterproof,monsoon,apparel,essentials', 4.3, NOW(), NOW());

-- 2. Footwear
INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('FTW-BOT-001', 'High-Ankle Waterproof Trekking Boots', 'Rugged rubber outsole boots with ankle protection and deep lug traction for rocky terrains.', 3299.00, 20, 2, 'https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=500', 'boots,shoes,trekking,waterproof,footwear,essentials', 4.9, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('FTW-BOT-002', 'Lightweight Trail Running Shoes', 'Breathable mesh trail runners with high-grip sole for fast mountain treks.', 1999.00, 35, 2, 'https://images.unsplash.com/photo-1595950653106-6c9ebd614d3a?w=500', 'shoes,running,trail,footwear,lightweight', 4.4, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('FTW-SND-001', 'Anti-Skid Camp Sandals', 'Comfortable water-resistant strap sandals for relaxing at camp night.', 799.00, 50, 2, 'https://images.unsplash.com/photo-1603808033192-082d6919d3e1?w=500', 'sandals,camp,footwear,cheap', 4.2, NOW(), NOW());

-- 3. Trekking & Camping Gear
INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('GAR-BPK-001', '60L Ergonomic Waterproof Rucksack Backpack', 'Heavy-capacity backpack with internal frame, rain cover, and waist support strap.', 2799.00, 18, 3, 'https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=500', 'backpack,rucksack,60L,bag,trekking,gear,essentials', 4.8, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('GAR-BPK-002', '30L Compact Daypack Backpack', 'Lightweight daypack with hydration bladder compartment for day trips.', 1199.00, 40, 3, 'https://images.unsplash.com/photo-1622560480605-d83c853bc5c3?w=500', 'backpack,daypack,bag,trekking,lightweight,gear', 4.5, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('GAR-SLP-001', 'Sub-Zero Sleeping Bag (-5°C Rated)', 'Mummy shape thermal sleeping bag stuffed with synthetic down insulation.', 1899.00, 22, 3, 'https://images.unsplash.com/photo-1510312305653-8ed496efae75?w=500', 'sleeping-bag,camping,cold,winter,gear,essentials', 4.7, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('GAR-POLE-001', 'Aluminum Anti-Shock Trekking Poles (Pair)', 'Telescopic adjustable hiking poles with tungsten tips and EVA foam grip.', 899.00, 45, 3, 'https://images.unsplash.com/photo-1501555088652-021faa106b9b?w=500', 'poles,sticks,trekking,hiking,gear,essentials', 4.6, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('GAR-BTL-001', '1.5L Insulated Stainless Steel Thermos Flask', 'Keeps liquids piping hot for 24 hours in freezing weather.', 799.00, 60, 3, 'https://images.unsplash.com/photo-1602143407151-7111542de6e8?w=500', 'bottle,thermos,water,hot,camping,gear,essentials', 4.9, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('GAR-TNT-001', '2-Person Waterproof Automatic Pop-up Tent', 'Double-layer windproof camping tent with mosquito mesh window.', 2999.00, 12, 3, 'https://images.unsplash.com/photo-1504280390367-361c6d9f38f4?w=500', 'tent,camping,outdoor,gear', 4.6, NOW(), NOW());

-- 4. Electronics & Lighting
INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('ELE-HMP-001', 'Rechargeable 500 Lumens LED Headlamp Torch', 'Waterproof headlamp with motion sensor, red light mode, and 12-hour battery.', 699.00, 50, 4, 'https://images.unsplash.com/photo-1508873696983-2df515122519?w=500', 'headlamp,torch,flashlight,lighting,night,electronics,essentials', 4.8, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('ELE-PWR-001', '20000mAh Rugged Fast Charging Power Bank', 'Shockproof water-resistant high capacity power bank for mobile and camera charging.', 1499.00, 40, 4, 'https://images.unsplash.com/photo-1609592424109-dd9892f1b177?w=500', 'powerbank,battery,charger,electronics,essentials', 4.7, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('ELE-SOL-001', 'Solar Powered Camping Lantern', 'Collapsible solar lantern with USB output port.', 599.00, 35, 4, 'https://images.unsplash.com/photo-1517646287270-a5a9ca602e5c?w=500', 'lantern,solar,lighting,camping,electronics', 4.3, NOW(), NOW());

-- 5. Safety & Hygiene
INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('SFY-KIT-001', 'Compact Mountain First Aid Emergency Kit (45 Pcs)', 'Medical emergency kit containing crepe bandages, antiseptic wipes, painkillers blister pads, and burn ointment.', 499.00, 100, 5, 'https://images.unsplash.com/photo-1603398938378-e54eab446dde?w=500', 'first-aid,medical,safety,emergency,hygiene,essentials', 4.9, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('SFY-TWL-001', 'Quick-Dry Microfiber Compact Travel Towel', 'Super absorbent ultra-compact fast drying towel for travel.', 299.00, 90, 5, 'https://images.unsplash.com/photo-1616627547584-bf28cee262db?w=500', 'towel,microfiber,hygiene,travel,cheap,essentials', 4.5, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('SFY-SUN-001', 'UV Protection SPF 50+ High Altitude Sunscreen (100ml)', 'Water resistant sweatproof non-greasy sunscreen specially formulated for intense altitude sun rays.', 349.00, 75, 5, 'https://images.unsplash.com/photo-1522337360788-8b13dee7a37e?w=500', 'sunscreen,spf50,skincare,hygiene,essentials', 4.7, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('SFY-LIP-001', 'Moisturizing SPF 15 Lip Balm (Pack of 2)', 'Prevents chapped cracked lips in icy cold winds.', 149.00, 120, 5, 'https://images.unsplash.com/photo-1599305445671-ac291c95aaa9?w=500', 'lipbalm,skincare,cold,cheap,essentials', 4.6, NOW(), NOW());

INSERT INTO products (sku, name, description, price, stock_quantity, category_id, image_url, tags, rating, created_at, updated_at)
VALUES ('SFY-WIP-001', 'Biodegradable Wet Wipes (Pack of 30)', 'Alcohol-free travel wipes for waterless cleaning on treks.', 129.00, 150, 5, 'https://images.unsplash.com/photo-1584308666744-24d5c474f2ae?w=500', 'wipes,hygiene,clean,cheap,essentials', 4.4, NOW(), NOW());
