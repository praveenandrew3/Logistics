show databases;
show schemas; -- see the db avaialbe in the MySql  & databases or schemas are same.

create database program_01;  -- create the db
drop database program_01; -- Remove the db


-- table creation 

use program_01;  -- tell the Mysql use my program_01 database.

create table employee (
	id int,   -- col name and data type
    username varchar(20),  -- col name and data type + size
    salary float(7,2),   -- col name and data type + size and tell sql take 7 number last two digit decimal
    gender enum('male','female'),
    skills set('java','c++','mysql')
);


show tables; -- see the talbes in the db

drop tables employee; -- delete the table from the db


select * from employee;   -- selece means class, to show the what columns needs. * means choose all the columns. from employee menas get the columns from the employee

-- insert command 
-- 3 ways insert the data into the columns

-- 1 way 
/* we can use "" (double quotes ) or '' (singele quotes ) in the string bothe both are accepted */
insert into employee values(1,"praveen",15000.00);

-- 2 way 

insert into employee (id, username, salary)values(2,'mani',20000.00);  -- in future skip any columns use 2 way. 

insert into employee (id, username, salary)values
      (2,'A',20000.00),
      (5,'B',25000.00),
      (6,"C",30000.00),
      (7,"D","25000.20")
      ;
      
   select * from employee where username = 'z';  -- use  where class to get the particular employee details
   
   -- delete command 
   
   -- this delete all the employees data from table.
   drop from employee;
   
   delete from employee where id = 7;
   start truncate; -- it delete the data in the employee tables, but structure will not affect
   
   
   
   create database practice;
   
   
-- UNQI TECH TASH 

show databases;
use unqi;
create table products(
	     Product_id int primary key,
		 Product_name varchar(50) not null,
         Price decimal(8,2),
         Product_description longtext,
         Manufacturing_date datetime,
         Availability_status text
); 
desc products;

ALTER TABLE products MODIFY COLUMN Product_id int auto_increment;

INSERT INTO products (Product_name,Price,Product_description,Manufacturing_date,Availability_status) values('Aachi shon pappadi',75.00,'The shon pappadi is added new flovour of caromendal with colour powder.Many colours flovour are avaiable (green,orange etc)','2026-11-01','In Stock'
);

select * from products;

INSERT INTO products (Product_name,Price,Product_description,Manufacturing_date,Availability_status) values
      ('Portable Bluetooth Speaker',4699.00,'A ultra-compact portable speaker equipped with deep bass output, drop-resistant housing, and AirTouch pairing to link two speakers for stereo sound','2015-12-12','In Stock'),
     ('Keyboard',6469.50,'A Compact 75% layout keyboard designed to reduce typing noise while maintaining hot-swappable key switches and dynamic RGB backlighting','2010-05-02 10:30:20','Pre-order');
   
   
 INSERT INTO products (Product_name,Price,Product_description,Manufacturing_date,Availability_status)values
 ('Smart watch',30900.00,'Includes advanced activity tracking, health insights the vitals app, sleep score tracking and an 18-hour battery life','2016-10-28 18:00:00','In Stock'),
 ('Power Bank',1999.00,'Featurs 12 layers of circuit protection, triple output ports and bi-directional USB-C fast charging','2015-02-24 11:20:30','Pre-order'),
 ('Smart Home Camera',2399,'Offers 2k indoor night vision up to 30 feet, two-way audio, and local storage support microSD card.','2013-11-26 14:45:10','In Stock');
   
  select concat('$', format(Price,2)) from products; 
  
  update student set marks = 99.50 where student_id = 1;
  update products set Availability_status = 'In Stock' where Product_id = 6;
  
  select * from products;
  select Product_id from products;
 delete from products where Product_id = 9;
 
 show databases;
 use unqi;
 
 CREATE TABLE events(
			event_id int primary key auto_increment,
			event_name varchar(200) not null,
            start_date_time datetime,
            ticket_price decimal(7,2) check(ticket_price >= 100),
            event_details mediumtext 
 );
 desc events;
 
 INSERT INTO events(event_name,start_date_time,ticket_price,event_details) values('Global Startup Summit 2026 (chennai)','2026-12-12',100,'A full-day summit bringing together early-stage and growth-stage startup founders, angel investors.');
 SELECT * FROM events;
 
 INSERT INTO events(event_name,start_date_time,ticket_price,event_details)values('Chennai Lit Fest 2026 (Banglore)','2026-11-14',1200,'A two-day celebration focused on literature, cuture, history, digital media, and social perspectives, featuring panel discusisons, author keynotes, and book lauches.');
 
 
 INSERT INTO events(event_name,start_date_time,ticket_price,event_details) values('Teach AI India Summit 2026','2026-11-14','12000','A Conference dedicated to AI integration, technological innovation, captial investement strategies, and emerging business models.');
 
 use crud_operation;
 select * from product;
show  tables;
use test;
show tables;
desc product;
select * from product;
use test;
show tables;

desc user_info;
use testing_purpose;

select * from information;

use testing_purpose;
drop database shop_db;
use shop_db;
show tables;

select * from orders;

use unique_tech;
show tables;
desc javacourse;

select * from javacourse;
select * from pythoncourse;

drop database facebook;

use twitter;
select * from register;
desc register;

use export_import_db;
show tables;
desc product;
desc product_category;
SHOW CREATE TABLE product;
SHOW CREATE TABLE product_category;

select * from product_category;
truncate table product_category;

delete from product_category;

select * from supplier;
desc supplier;
INSERT INTO product_category
(category_code, category_name, description)
VALUES
('CAT001', 'Electronics', 'Electronic devices and accessories'),
('CAT002', 'Mobiles', 'Mobile phones and smartphones'),
('CAT003', 'Laptops', 'Laptops and notebook computers'),
('CAT004', 'Computers', 'Desktop computers and computer systems'),
('CAT005', 'Home Appliances', 'Appliances used in households'),
('CAT006', 'Kitchen Appliances', 'Appliances used for cooking and food preparation'),
('CAT007', 'Furniture', 'Indoor and outdoor furniture products'),
('CAT008', 'Clothing', 'Clothing for everyday use'),
('CAT009', 'Mens Wear', 'Clothing products for men'),
('CAT010', 'Womens Wear', 'Clothing products for women'),
('CAT011', 'Kids Wear', 'Clothing products for children'),
('CAT012', 'Footwear', 'Shoes, sandals and slippers'),
('CAT013', 'Watches', 'Wristwatches and smartwatches'),
('CAT014', 'Jewellery', 'Fashion and precious jewellery'),
('CAT015', 'Beauty Products', 'Beauty and personal care products'),
('CAT016', 'Skin Care', 'Products for skin cleansing and care'),
('CAT017', 'Hair Care', 'Shampoos, conditioners and hair products'),
('CAT018', 'Groceries', 'Daily grocery and household food items'),
('CAT019', 'Fruits', 'Fresh and packaged fruits'),
('CAT020', 'Vegetables', 'Fresh vegetables and related products'),
('CAT021', 'Dairy Products', 'Milk, cheese, butter and other dairy products'),
('CAT022', 'Beverages', 'Juices, soft drinks and other beverages'),
('CAT023', 'Snacks', 'Chips, biscuits and packaged snacks'),
('CAT024', 'Bakery Products', 'Bread, cakes and bakery items'),
('CAT025', 'Sports Equipment', 'Equipment used for sports activities'),
('CAT026', 'Fitness Products', 'Fitness accessories and exercise equipment'),
('CAT027', 'Books', 'Educational and general reading books'),
('CAT028', 'Stationery', 'Pens, pencils, notebooks and office supplies'),
('CAT029', 'Toys', 'Toys and play products for children'),
('CAT030', 'Baby Products', 'Products for infant and baby care'),
('CAT031', 'Pet Supplies', 'Food and accessories for pets'),
('CAT032', 'Automotive', 'Automotive parts and accessories'),
('CAT033', 'Car Accessories', 'Accessories for cars and other vehicles'),
('CAT034', 'Motorcycle Accessories', 'Accessories for motorcycles and scooters'),
('CAT035', 'Tools', 'Hand tools and general-purpose tools'),
('CAT036', 'Hardware', 'Building hardware and maintenance supplies'),
('CAT037', 'Garden Supplies', 'Gardening tools and plant care products'),
('CAT038', 'Home Decor', 'Decorative items for homes'),
('CAT039', 'Bedding', 'Bedsheets, pillows and blankets'),
('CAT040', 'Lighting', 'Indoor and outdoor lighting products'),
('CAT041', 'Cleaning Supplies', 'Household cleaning products and equipment'),
('CAT042', 'Travel Accessories', 'Luggage, backpacks and travel essentials'),
('CAT043', 'Bags', 'Handbags, backpacks and other bags'),
('CAT044', 'Sunglasses', 'Sunglasses and protective eyewear'),
('CAT045', 'Musical Instruments', 'Musical instruments and accessories'),
('CAT046', 'Cameras', 'Digital cameras and photography equipment'),
('CAT047', 'Networking Devices', 'Routers, switches and networking equipment'),
('CAT048', 'Security Devices', 'CCTV cameras and electronic security products'),
('CAT049', 'Office Equipment', 'Printers, scanners and office machines'),
('CAT050', 'Electrical Supplies', 'Wires, switches and electrical accessories');
select * from product_category;


SET FOREIGN_KEY_CHECKS = 0;

TRUNCATE table product;
SET FOREIGN_KEY_CHECKS = 1;
select * from product;

INSERT INTO product
(
product_code,
product_name,
description,
category_id,
unit_price,
unit_of_measure,
active,
created_date
)
VALUES

-- AGRICULTURAL PRODUCTS

('AGRI001','Basmati Rice',
'Premium Export Grade Basmati Rice',
1,120,'KG',true,NOW()),

('AGRI002','Jasmine Rice',
'Export Quality Jasmine Rice',
1,130,'KG',true,NOW()),

('AGRI003','Assam Tea Leaves',
'Premium Assam Tea Leaves',
1,450,'KG',true,NOW()),

('AGRI004','Darjeeling Tea',
'Premium Darjeeling Tea',
1,850,'KG',true,NOW()),

('AGRI005','Coffee Beans',
'Arabica Export Coffee Beans',
1,650,'KG',true,NOW()),

('AGRI006','Black Pepper',
'Export Quality Black Pepper',
1,550,'KG',true,NOW()),

('AGRI007','Cardamom',
'Premium Green Cardamom',
1,1600,'KG',true,NOW()),

('AGRI008','Turmeric Powder',
'Organic Turmeric Powder',
1,180,'KG',true,NOW()),

('AGRI009','Coconut Oil',
'Virgin Coconut Oil',
1,220,'LTR',true,NOW()),

('AGRI010','Groundnut Oil',
'Refined Groundnut Oil',
1,210,'LTR',true,NOW()),


-- TEXTILES

('TEXT001','Cotton Fabric',
'Export Quality Cotton Fabric',
2,250,'MTR',true,NOW()),

('TEXT002','Polyester Fabric',
'Industrial Polyester Fabric',
2,180,'MTR',true,NOW()),

('TEXT003','Silk Fabric',
'Premium Silk Material',
2,1200,'MTR',true,NOW()),

('TEXT004','Denim Fabric',
'Blue Denim Fabric Roll',
2,350,'MTR',true,NOW()),

('TEXT005','Linen Fabric',
'Natural Linen Fabric',
2,600,'MTR',true,NOW()),

('TEXT006','Cotton Yarn',
'Textile Grade Cotton Yarn',
2,220,'KG',true,NOW()),

('TEXT007','Polyester Yarn',
'Industrial Polyester Yarn',
2,180,'KG',true,NOW()),

('TEXT008','Wool Fabric',
'Export Wool Fabric',
2,950,'MTR',true,NOW()),

('TEXT009','Bed Sheet Set',
'Hotel Grade Bed Sheet',
2,1100,'SET',true,NOW()),

('TEXT010','Towel Set',
'Premium Cotton Towels',
2,450,'SET',true,NOW()),


-- AUTOMOBILE PARTS

('AUTO001','Brake Pad',
'Heavy Duty Brake Pad',
3,1200,'PCS',true,NOW()),

('AUTO002','Clutch Plate',
'Commercial Vehicle Clutch Plate',
3,1800,'PCS',true,NOW()),

('AUTO003','Shock Absorber',
'Heavy Duty Suspension Part',
3,2500,'PCS',true,NOW()),

('AUTO004','Engine Oil Filter',
'Engine Oil Filtration Unit',
3,350,'PCS',true,NOW()),

('AUTO005','Fuel Filter',
'Commercial Vehicle Fuel Filter',
3,550,'PCS',true,NOW()),

('AUTO006','Air Filter',
'Automotive Air Filter',
3,450,'PCS',true,NOW()),

('AUTO007','Vehicle Battery',
'12V Automotive Battery',
3,5000,'PCS',true,NOW()),

('AUTO008','Alloy Wheel',
'Automotive Alloy Wheel',
3,6500,'PCS',true,NOW()),

('AUTO009','Spark Plug',
'Standard Engine Spark Plug',
3,250,'PCS',true,NOW()),

('AUTO010','Headlight Assembly',
'LED Headlight Assembly',
3,3200,'PCS',true,NOW()),


-- ELECTRICAL EQUIPMENT

('ELEC001','Electric Motor',
'Three Phase Electric Motor',
4,18000,'PCS',true,NOW()),

('ELEC002','Power Transformer',
'Industrial Power Transformer',
4,45000,'PCS',true,NOW()),

('ELEC003','Copper Wire',
'Industrial Copper Coil Wire',
4,850,'MTR',true,NOW()),

('ELEC004','Control Panel',
'Industrial Control Panel',
4,65000,'PCS',true,NOW()),

('ELEC005','Circuit Breaker',
'Industrial Breaker Unit',
4,4500,'PCS',true,NOW()),

('ELEC006','Switch Gear',
'Power Distribution Equipment',
4,15000,'PCS',true,NOW()),

('ELEC007','LED Flood Light',
'Industrial Flood Light',
4,3800,'PCS',true,NOW()),

('ELEC008','Cable Tray',
'Cable Management Tray',
4,950,'MTR',true,NOW()),

('ELEC009','Electrical Insulator',
'High Voltage Insulator',
4,450,'PCS',true,NOW()),

('ELEC010','Industrial Sensor',
'Factory Sensor Device',
4,1800,'PCS',true,NOW()),


-- MACHINERY

('MACH001','Industrial Pump',
'Heavy Duty Water Pump',
5,45000,'PCS',true,NOW()),

('MACH002','Hydraulic Pump',
'Industrial Hydraulic Pump',
5,35000,'PCS',true,NOW()),

('MACH003','Air Compressor',
'Industrial Air Compressor',
5,85000,'PCS',true,NOW()),

('MACH004','Forklift Truck',
'Warehouse Forklift',
5,950000,'PCS',true,NOW()),

('MACH005','Packaging Machine',
'Automatic Packaging Equipment',
5,280000,'PCS',true,NOW()),

('MACH006','Conveyor Belt',
'Industrial Conveyor System',
5,9500,'MTR',true,NOW()),

('MACH007','CNC Machine',
'CNC Manufacturing Machine',
5,450000,'PCS',true,NOW()),

('MACH008','Lathe Machine',
'Industrial Lathe Machine',
5,320000,'PCS',true,NOW()),

('MACH009','Welding Machine',
'Industrial Welding Equipment',
5,45000,'PCS',true,NOW()),

('MACH010','Boiler System',
'Industrial Boiler Unit',
5,850000,'PCS',true,NOW());

select * from product;
select * from product_category;

INSERT INTO product_category
(category_code, category_name, description)
VALUES

('ELE', 'Electronics',
 'Electronic Devices and Components'),

('FOOD', 'Food',
 'Food and Agricultural Products'),

('TEXT', 'Textiles',
 'Clothing, Fabrics and Textile Products'),

('AUTO', 'Automobile',
 'Automobile and Vehicle Products'),

('MACH', 'Machinery',
 'Industrial Machinery and Equipment');
 
 select * from product_category;

select * from product;

INSERT INTO product
(product_code, product_name, description, category_id,
 unit_price, unit_of_measure, active, created_date)
VALUES

-- Electronics (1-20)

('ELE001','Dell Latitude 5440','Dell Business Laptop',1,65000,'PCS',true,NOW()),
('ELE002','HP ProBook 450','HP Business Laptop',1,62000,'PCS',true,NOW()),
('ELE003','Lenovo ThinkPad E14','Lenovo Laptop',1,68000,'PCS',true,NOW()),
('ELE004','MacBook Air M2','Apple Laptop',1,95000,'PCS',true,NOW()),
('ELE005','Acer Aspire 7','Gaming Laptop',1,70000,'PCS',true,NOW()),
('ELE006','Samsung Galaxy S24','Android Smartphone',1,75000,'PCS',true,NOW()),
('ELE007','iPhone 15','Apple Smartphone',1,82000,'PCS',true,NOW()),
('ELE008','OnePlus 12','OnePlus Smartphone',1,55000,'PCS',true,NOW()),
('ELE009','Vivo X100','Vivo Smartphone',1,50000,'PCS',true,NOW()),
('ELE010','Oppo Reno','Oppo Smartphone',1,35000,'PCS',true,NOW()),
('ELE011','Canon EOS R50','Mirrorless Camera',1,78000,'PCS',true,NOW()),
('ELE012','Sony Alpha A6400','Digital Camera',1,82000,'PCS',true,NOW()),
('ELE013','LG Monitor 27','LED Monitor',1,18000,'PCS',true,NOW()),
('ELE014','Samsung Monitor 24','LED Monitor',1,15000,'PCS',true,NOW()),
('ELE015','Logitech Keyboard','Wireless Keyboard',1,2500,'PCS',true,NOW()),
('ELE016','Logitech Mouse','Wireless Mouse',1,1200,'PCS',true,NOW()),
('ELE017','JBL Speaker','Bluetooth Speaker',1,4500,'PCS',true,NOW()),
('ELE018','Sony Headphones','Noise Cancelling Headphones',1,8500,'PCS',true,NOW()),
('ELE019','Seagate HDD 1TB','External Hard Disk',1,4500,'PCS',true,NOW()),
('ELE020','SanDisk SSD 1TB','Portable SSD',1,8500,'PCS',true,NOW()),

-- Food (21-40)

('FOOD001','Basmati Rice','Premium Export Rice',2,120,'KG',true,NOW()),
('FOOD002','Ponni Rice','South Indian Rice',2,70,'KG',true,NOW()),
('FOOD003','Brown Rice','Healthy Rice',2,110,'KG',true,NOW()),
('FOOD004','Jasmine Rice','Thai Rice',2,140,'KG',true,NOW()),
('FOOD005','White Rice','Regular Rice',2,60,'KG',true,NOW()),
('FOOD006','Assam Tea','Black Tea Leaves',2,450,'KG',true,NOW()),
('FOOD007','Darjeeling Tea','Premium Tea Leaves',2,900,'KG',true,NOW()),
('FOOD008','Green Tea','Organic Green Tea',2,600,'KG',true,NOW()),
('FOOD009','Masala Tea','Spice Tea Blend',2,350,'KG',true,NOW()),
('FOOD010','Herbal Tea','Natural Herbal Tea',2,700,'KG',true,NOW()),
('FOOD011','Black Pepper','Export Quality Pepper',2,550,'KG',true,NOW()),
('FOOD012','Cardamom','Green Cardamom',2,1600,'KG',true,NOW()),
('FOOD013','Turmeric Powder','Organic Turmeric',2,180,'KG',true,NOW()),
('FOOD014','Red Chilli Powder','Spicy Chilli Powder',2,200,'KG',true,NOW()),
('FOOD015','Cumin Seeds','Whole Cumin',2,300,'KG',true,NOW()),
('FOOD016','Coriander Seeds','Coriander Seeds',2,160,'KG',true,NOW()),
('FOOD017','Mango Pulp','Export Mango Pulp',2,90,'LTR',true,NOW()),
('FOOD018','Coconut Oil','Virgin Coconut Oil',2,220,'LTR',true,NOW()),
('FOOD019','Sunflower Oil','Refined Oil',2,180,'LTR',true,NOW()),
('FOOD020','Groundnut Oil','Peanut Oil',2,210,'LTR',true,NOW()),

-- Textiles (41-60)

('TEXT001','Cotton Shirt Blue','Men Cotton Shirt',3,799,'PCS',true,NOW()),
('TEXT002','Cotton Shirt White','Men Cotton Shirt',3,799,'PCS',true,NOW()),
('TEXT003','Cotton Shirt Black','Men Cotton Shirt',3,799,'PCS',true,NOW()),
('TEXT004','Formal Pant Grey','Office Wear Pant',3,1299,'PCS',true,NOW()),
('TEXT005','Formal Pant Black','Office Wear Pant',3,1299,'PCS',true,NOW()),
('TEXT006','Round Neck T-Shirt','Casual T Shirt',3,499,'PCS',true,NOW()),
('TEXT007','Polo T-Shirt','Premium Polo Shirt',3,699,'PCS',true,NOW()),
('TEXT008','Denim Jeans','Mens Jeans',3,1499,'PCS',true,NOW()),
('TEXT009','Hoodie Black','Winter Hoodie',3,999,'PCS',true,NOW()),
('TEXT010','Leather Jacket','Men Jacket',3,2999,'PCS',true,NOW()),
('TEXT011','Cotton Fabric','Cotton Textile Fabric',3,250,'MTR',true,NOW()),
('TEXT012','Silk Fabric','Premium Silk Fabric',3,1200,'MTR',true,NOW()),
('TEXT013','Linen Fabric','Linen Material',3,700,'MTR',true,NOW()),
('TEXT014','School Uniform','Student Uniform',3,899,'SET',true,NOW()),
('TEXT015','Hospital Uniform','Medical Uniform',3,950,'SET',true,NOW()),
('TEXT016','Safety Jacket','Construction Jacket',3,650,'PCS',true,NOW()),
('TEXT017','Sports Jersey','Football Jersey',3,899,'PCS',true,NOW()),
('TEXT018','Hand Towel','Cotton Towel',3,120,'PCS',true,NOW()),
('TEXT019','Bath Towel','Premium Bath Towel',3,350,'PCS',true,NOW()),
('TEXT020','Bed Sheet Set','King Size Bedsheet',3,1200,'SET',true,NOW()),

-- Automobile (61-80)

('AUTO001','Car Battery','12V Battery',4,4500,'PCS',true,NOW()),
('AUTO002','Bike Battery','Bike Battery',4,2200,'PCS',true,NOW()),
('AUTO003','Car Tyre','Radial Tyre',4,6500,'PCS',true,NOW()),
('AUTO004','Bike Tyre','Tubeless Tyre',4,1800,'PCS',true,NOW()),
('AUTO005','Brake Pad','Car Brake Pad',4,1200,'PCS',true,NOW()),
('AUTO006','Engine Oil','Synthetic Oil',4,850,'LTR',true,NOW()),
('AUTO007','Air Filter','Vehicle Air Filter',4,650,'PCS',true,NOW()),
('AUTO008','Fuel Filter','Fuel Filter',4,750,'PCS',true,NOW()),
('AUTO009','Spark Plug','Engine Spark Plug',4,350,'PCS',true,NOW()),
('AUTO010','Clutch Plate','Vehicle Clutch Plate',4,1800,'PCS',true,NOW()),
('AUTO011','Headlight Assembly','LED Headlight',4,2800,'PCS',true,NOW()),
('AUTO012','Rear View Mirror','Mirror Assembly',4,750,'PCS',true,NOW()),
('AUTO013','Shock Absorber','Suspension Unit',4,2500,'PCS',true,NOW()),
('AUTO014','Radiator','Cooling Radiator',4,4200,'PCS',true,NOW()),
('AUTO015','Wheel Rim','Alloy Rim',4,5800,'PCS',true,NOW()),
('AUTO016','Car Seat Cover','Leather Seat Cover',4,3500,'SET',true,NOW()),
('AUTO017','Horn Assembly','Vehicle Horn',4,450,'PCS',true,NOW()),
('AUTO018','Indicator Lamp','Signal Light',4,350,'PCS',true,NOW()),
('AUTO019','Wiper Blade','Windshield Wiper',4,500,'PCS',true,NOW()),
('AUTO020','Gear Knob','Gear Lever Knob',4,300,'PCS',true,NOW()),

-- Machinery (81-100)

('MACH001','CNC Machine','Industrial CNC Machine',5,450000,'PCS',true,NOW()),
('MACH002','Hydraulic Press','Industrial Press',5,320000,'PCS',true,NOW()),
('MACH003','Air Compressor','Industrial Compressor',5,85000,'PCS',true,NOW()),
('MACH004','Generator 50KVA','Power Generator',5,420000,'PCS',true,NOW()),
('MACH005','Diesel Generator','Industrial Generator',5,550000,'PCS',true,NOW()),
('MACH006','Forklift Truck','Warehouse Forklift',5,950000,'PCS',true,NOW()),
('MACH007','Conveyor Belt','Industrial Conveyor',5,95000,'MTR',true,NOW()),
('MACH008','Packaging Machine','Automatic Packaging',5,280000,'PCS',true,NOW()),
('MACH009','Welding Machine','Industrial Welding Machine',5,45000,'PCS',true,NOW()),
('MACH010','Cutting Machine','Metal Cutting Machine',5,120000,'PCS',true,NOW()),
('MACH011','Drilling Machine','Industrial Drill',5,65000,'PCS',true,NOW()),
('MACH012','Lathe Machine','Heavy Duty Lathe',5,300000,'PCS',true,NOW()),
('MACH013','Milling Machine','Industrial Milling',5,350000,'PCS',true,NOW()),
('MACH014','Crane Hook','Lifting Equipment',5,8500,'PCS',true,NOW()),
('MACH015','Hydraulic Pump','Industrial Pump',5,28000,'PCS',true,NOW()),
('MACH016','Electric Motor','Three Phase Motor',5,18000,'PCS',true,NOW()),
('MACH017','Industrial Fan','Factory Fan',5,12000,'PCS',true,NOW()),
('MACH018','Boiler Unit','Industrial Boiler',5,850000,'PCS',true,NOW()),
('MACH019','Pressure Vessel','Manufacturing Equipment',5,650000,'PCS',true,NOW()),
('MACH020','Water Treatment Plant','Industrial Water Plant',5,1200000,'PCS',true,NOW());

select * from product;
select * from product_category;
select * from product where category_id = 1;


INSERT INTO product
(
    product_code,
    product_name,
    description,
    category_id,
    unit_price,
    unit_of_measure,
    active,
    created_date
)
VALUES

-- ELECTRONICS (Category = 1)

('ELE001','Dell Latitude Laptop','Dell Business Laptop',1,65000,'PCS',TRUE,NOW()),
('ELE002','HP ProBook Laptop','HP Business Laptop',1,62000,'PCS',TRUE,NOW()),
('ELE003','Lenovo ThinkPad Laptop','Lenovo Enterprise Laptop',1,68000,'PCS',TRUE,NOW()),
('ELE004','Apple MacBook Air','Apple Laptop',1,95000,'PCS',TRUE,NOW()),
('ELE005','Samsung Galaxy Smartphone','Android Smartphone',1,55000,'PCS',TRUE,NOW()),
('ELE006','Apple iPhone','iOS Smartphone',1,85000,'PCS',TRUE,NOW()),
('ELE007','OnePlus Smartphone','Premium Android Device',1,45000,'PCS',TRUE,NOW()),
('ELE008','Network Router','Enterprise Router',1,12000,'PCS',TRUE,NOW()),
('ELE009','Network Switch','Managed Network Switch',1,18000,'PCS',TRUE,NOW()),
('ELE010','CCTV Camera','Security Camera',1,4500,'PCS',TRUE,NOW()),
('ELE011','Barcode Scanner','Warehouse Scanner',1,3500,'PCS',TRUE,NOW()),
('ELE012','RFID Reader','RFID Tracking Device',1,6500,'PCS',TRUE,NOW()),
('ELE013','Laser Printer','Office Printer',1,22000,'PCS',TRUE,NOW()),
('ELE014','Inkjet Printer','Color Printer',1,12000,'PCS',TRUE,NOW()),
('ELE015','LED Monitor','27 Inch Monitor',1,14500,'PCS',TRUE,NOW()),
('ELE016','Mechanical Keyboard','Mechanical Keyboard',1,2800,'PCS',TRUE,NOW()),
('ELE017','Wireless Mouse','Optical Mouse',1,1200,'PCS',TRUE,NOW()),
('ELE018','UPS System','Power Backup',1,9500,'PCS',TRUE,NOW()),
('ELE019','Server Rack','42U Rack',1,45000,'PCS',TRUE,NOW()),
('ELE020','Video Conferencing System','Meeting Equipment',1,85000,'PCS',TRUE,NOW()),

-- FOOD (Category = 2)

('FOOD001','Basmati Rice','Premium Export Rice',2,120,'KG',TRUE,NOW()),
('FOOD002','Jasmine Rice','Thai Rice',2,130,'KG',TRUE,NOW()),
('FOOD003','White Rice','Regular Rice',2,80,'KG',TRUE,NOW()),
('FOOD004','Brown Rice','Healthy Rice',2,110,'KG',TRUE,NOW()),
('FOOD005','Wheat Flour','Processed Flour',2,45,'KG',TRUE,NOW()),
('FOOD006','Corn','Export Corn',2,35,'KG',TRUE,NOW()),
('FOOD007','Coffee Beans','Arabica Beans',2,650,'KG',TRUE,NOW()),
('FOOD008','Tea Leaves','Assam Tea',2,450,'KG',TRUE,NOW()),
('FOOD009','Black Pepper','Premium Pepper',2,550,'KG',TRUE,NOW()),
('FOOD010','Cardamom','Green Cardamom',2,1600,'KG',TRUE,NOW()),
('FOOD011','Turmeric Powder','Organic Turmeric',2,180,'KG',TRUE,NOW()),
('FOOD012','Red Chilli Powder','Spice Product',2,200,'KG',TRUE,NOW()),
('FOOD013','Coriander Seeds','Whole Seeds',2,160,'KG',TRUE,NOW()),
('FOOD014','Cumin Seeds','Whole Cumin',2,300,'KG',TRUE,NOW()),
('FOOD015','Coconut Oil','Virgin Coconut Oil',2,220,'LTR',TRUE,NOW()),
('FOOD016','Groundnut Oil','Refined Oil',2,210,'LTR',TRUE,NOW()),
('FOOD017','Sunflower Oil','Cooking Oil',2,180,'LTR',TRUE,NOW()),
('FOOD018','Honey','Natural Honey',2,350,'LTR',TRUE,NOW()),
('FOOD019','Milk Powder','Dairy Product',2,650,'KG',TRUE,NOW()),
('FOOD020','Frozen Green Peas','Frozen Food',2,95,'KG',TRUE,NOW()),

-- TEXTILES (Category = 3)

('TEXT001','Cotton Fabric','Cotton Material',3,250,'MTR',TRUE,NOW()),
('TEXT002','Silk Fabric','Silk Material',3,1200,'MTR',TRUE,NOW()),
('TEXT003','Linen Fabric','Natural Linen',3,600,'MTR',TRUE,NOW()),
('TEXT004','Denim Fabric','Denim Roll',3,350,'MTR',TRUE,NOW()),
('TEXT005','Polyester Fabric','Polyester Roll',3,180,'MTR',TRUE,NOW()),
('TEXT006','Wool Fabric','Premium Wool',3,950,'MTR',TRUE,NOW()),
('TEXT007','Cotton Yarn','Textile Yarn',3,220,'KG',TRUE,NOW()),
('TEXT008','Polyester Yarn','Industrial Yarn',3,180,'KG',TRUE,NOW()),
('TEXT009','Wool Yarn','Premium Yarn',3,450,'KG',TRUE,NOW()),
('TEXT010','Bed Sheet Set','Home Textile',3,1100,'SET',TRUE,NOW()),
('TEXT011','Bath Towel','Cotton Towel',3,350,'PCS',TRUE,NOW()),
('TEXT012','Hand Towel','Small Towel',3,120,'PCS',TRUE,NOW()),
('TEXT013','Hotel Towel Set','Hotel Textile',3,550,'SET',TRUE,NOW()),
('TEXT014','Uniform Fabric','Uniform Cloth',3,280,'MTR',TRUE,NOW()),
('TEXT015','School Uniform Set','Student Uniform',3,850,'SET',TRUE,NOW()),
('TEXT016','Hospital Uniform Set','Medical Uniform',3,950,'SET',TRUE,NOW()),
('TEXT017','Sports Jersey','Sports Wear',3,650,'PCS',TRUE,NOW()),
('TEXT018','Polo T-Shirt','Polo Apparel',3,450,'PCS',TRUE,NOW()),
('TEXT019','Cotton Shirt','Cotton Garment',3,750,'PCS',TRUE,NOW()),
('TEXT020','Denim Jeans','Denim Apparel',3,1200,'PCS',TRUE,NOW()),

-- AUTOMOBILE (Category = 4)

('AUTO001','Brake Pad','Brake Component',4,1200,'PCS',TRUE,NOW()),
('AUTO002','Clutch Plate','Clutch Component',4,1800,'PCS',TRUE,NOW()),
('AUTO003','Shock Absorber','Suspension Component',4,2500,'PCS',TRUE,NOW()),
('AUTO004','Vehicle Battery','12V Battery',4,5000,'PCS',TRUE,NOW()),
('AUTO005','Alloy Wheel','Wheel Component',4,6500,'PCS',TRUE,NOW()),
('AUTO006','Fuel Filter','Fuel Filter',4,550,'PCS',TRUE,NOW()),
('AUTO007','Air Filter','Air Filter',4,450,'PCS',TRUE,NOW()),
('AUTO008','Spark Plug','Engine Part',4,250,'PCS',TRUE,NOW()),
('AUTO009','Headlight Assembly','Vehicle Lighting',4,3200,'PCS',TRUE,NOW()),
('AUTO010','Tail Light Assembly','Rear Lighting',4,1800,'PCS',TRUE,NOW()),
('AUTO011','Engine Oil','Lubricant Oil',4,850,'LTR',TRUE,NOW()),
('AUTO012','Gear Oil','Transmission Oil',4,950,'LTR',TRUE,NOW()),
('AUTO013','Radiator','Cooling System',4,4500,'PCS',TRUE,NOW()),
('AUTO014','Windshield Wiper','Wiper Blade',4,450,'PCS',TRUE,NOW()),
('AUTO015','Side Mirror','Mirror Assembly',4,850,'PCS',TRUE,NOW()),
('AUTO016','Car Seat Cover','Seat Accessory',4,3500,'SET',TRUE,NOW()),
('AUTO017','Steering Wheel','Steering Component',4,4200,'PCS',TRUE,NOW()),
('AUTO018','Horn Assembly','Vehicle Horn',4,550,'PCS',TRUE,NOW()),
('AUTO019','Ignition Coil','Engine Component',4,1200,'PCS',TRUE,NOW()),
('AUTO020','Timing Belt','Engine Belt',4,1500,'PCS',TRUE,NOW()),

-- MACHINERY (Category = 5)

('MACH001','Industrial Pump','Water Pump',5,45000,'PCS',TRUE,NOW()),
('MACH002','Hydraulic Pump','Hydraulic Equipment',5,35000,'PCS',TRUE,NOW()),
('MACH003','Air Compressor','Compressed Air System',5,85000,'PCS',TRUE,NOW()),
('MACH004','Forklift Truck','Material Handling',5,950000,'PCS',TRUE,NOW()),
('MACH005','Packaging Machine','Packaging Equipment',5,280000,'PCS',TRUE,NOW()),
('MACH006','Conveyor Belt','Conveyor System',5,9500,'MTR',TRUE,NOW()),
('MACH007','CNC Machine','Manufacturing Machine',5,450000,'PCS',TRUE,NOW()),
('MACH008','Lathe Machine','Machining Equipment',5,320000,'PCS',TRUE,NOW()),
('MACH009','Welding Machine','Welding Equipment',5,45000,'PCS',TRUE,NOW()),
('MACH010','Boiler System','Industrial Boiler',5,850000,'PCS',TRUE,NOW()),
('MACH011','Industrial Generator','Power Generator',5,650000,'PCS',TRUE,NOW()),
('MACH012','Drilling Machine','Industrial Drill',5,55000,'PCS',TRUE,NOW()),
('MACH013','Milling Machine','Industrial Mill',5,390000,'PCS',TRUE,NOW()),
('MACH014','Hydraulic Press','Press Machine',5,420000,'PCS',TRUE,NOW()),
('MACH015','Crusher Machine','Crushing Equipment',5,520000,'PCS',TRUE,NOW()),
('MACH016','Industrial Mixer','Mixing Machine',5,145000,'PCS',TRUE,NOW()),
('MACH017','Water Treatment Plant','Treatment Equipment',5,1250000,'PCS',TRUE,NOW()),
('MACH018','Diesel Engine','Industrial Engine',5,250000,'PCS',TRUE,NOW()),
('MACH019','Industrial Fan','Factory Fan',5,18000,'PCS',TRUE,NOW()),
('MACH020','Storage Silo','Bulk Storage Unit',5,850000,'PCS',TRUE,NOW());

select * from product where category_id = 6;

use export_import_db;

show tables;
desc product;
desc supplier;
select * from product where category_id = 1;
select * from product_category;
select * from supplier;

ALTER TABLE product
ADD COLUMN image_name VARCHAR(255);

INSERT INTO product_category
(category_code, category_name, description)
VALUES
('BIB', 'Book',
 'Printed Book with Paper and Knowledge')

