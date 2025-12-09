CREATE TABLE Users (
    UserID INT unique,
    Username VARCHAR(50) UNIQUE NOT NULL,
    Password VARCHAR(255) NOT NULL,
    Role VARCHAR(20) NOT NULL,
    eMail varchar(50) UNIQUE NOT NULL DEFAULT 'Email',
    Address VARCHAR(255) UNIQUE NOT NULL DEFAULT 'Address',
    ContactNumber VARCHAR(15)UNIQUE NOT NULL DEFAULT 'ContactNumber',
	primary key(UserID)
);

select* from Users;

drop table Users;


CREATE TABLE Products (
    ProductID INT unique auto_increment,
    Name VARCHAR(20) unique NOT NULL,
    Type VARCHAR(20) NOT NULL, -- 'Vegetable' or 'Fruit'
    ImageURL VARCHAR(255),-- uygun linkler konulacak
    Price DECIMAL(10, 2),
    StockQuantity_kg DECIMAL(10, 2),
    Threshold_kg DECIMAL(10, 2),
	SProductID VARCHAR(100) unique NOT NULL,
    Status VARCHAR(20) NOT NULL,
	PRIMARY KEY(ProductID)
);
select * from Products;

drop table Products;

CREATE TABLE ShoppingCart (
    OrderID INT,
    UserID INT,
    ProductName VARCHAR(20),
    ProductID INT,
    TotalAmount_kg DECIMAL(10, 2),
    ReqDeliveryDate TIMESTAMP,
    Price DECIMAL(10, 2),
    Tax INT,
    primary key (OrderID),
    FOREIGN KEY (UserID) REFERENCES Users(UserID) ON DELETE SET NULL,
    FOREIGN KEY (ProductID) REFERENCES Products(ProductID) ON DELETE SET NULL,
	FOREIGN KEY (ProductName) REFERENCES Products(Name) ON DELETE SET NULL
);

select * from ShoppingCart;

drop table ShoppingCart;


CREATE TABLE Orders (
    OrderID INT,
    UserID INT,
    OrderDate DATETIME DEFAULT CURRENT_TIMESTAMP,
    DeliveryDate DATETIME,
    TotalAmount DECIMAL(10, 2),
    TotalPrice DECIMAL(10, 2),
    Status VARCHAR(20) DEFAULT 'Pending',
	primary key (OrderID),
    FOREIGN KEY (OrderID) REFERENCES ShoppingCart(OrderID) on delete cascade,
    FOREIGN KEY (UserID) REFERENCES Users(UserID) ON DELETE SET NULL
);


select * from Orders;

drop table Orders;


	
  
    
CREATE TABLE OrdersForCarriers (
    OrderID INT PRIMARY KEY,
    StatusForCarriers VARCHAR(20) NOT NULL,
    CustomerName VARCHAR(100),
    ProductName VARCHAR(100),
    CustomerAddress VARCHAR(255),
    TotalPrice DECIMAL(10, 2),
    RequestedDeliveryDate DATETIME,
	FOREIGN KEY (OrderID) REFERENCES ShoppingCart(OrderID) on delete cascade,
    FOREIGN KEY (CustomerName) REFERENCES Users(FullName) ON DELETE SET NULL,
    FOREIGN KEY (ProductName) REFERENCES Products(Name) ON DELETE SET NULL,
    FOREIGN KEY (CustomerAddress) REFERENCES Users(Address) ON DELETE SET NULL
);


select * from OrdersForCarriers;

drop table OrdersForCarriers;



INSERT INTO Products (Name, Type, ImageURL, Price, StockQuantity_kg, Threshold_kg, SProductID, Status)
VALUES 
    ('Apple', 'Fruit', 'apple_image.jpg', 2.5, 50, 10,'1','In the Stock'),
    ('Banana', 'Fruit', 'banana_image.jpg', 1.8, 75, 15,'2','In the Stock'),
    ('Orange', 'Fruit', 'orange_image.jpg', 3.0, 40, 12,'3','In the Stock'),
    ('Grape', 'Fruit', 'grape_image.jpg', 4.5, 60, 20,'4','In the Stock'),
    ('Pineapple', 'Fruit', 'pineapple_image.jpg', 5.0, 30, 8,'5','In the Stock'),
    ('Mango', 'Fruit', 'mango_image.jpg', 3.5, 45, 10,'6','In the Stock'),
    ('Strawberry', 'Fruit', 'strawberry_image.jpg', 6.0, 55, 15,'7','In the Stock'),
    ('Watermelon', 'Fruit', 'watermelon_image.jpg', 7.5, 25, 10,'8','In the Stock'),
    ('Kiwi', 'Fruit', 'kiwi_image.jpg', 4.0, 50, 12,'9','In the Stock'),
    ('Blueberry', 'Fruit', 'blueberry_image.jpg', 5.5, 35, 10,'10','In the Stock'),
    ('Raspberry', 'Fruit', 'raspberry_image.jpg', 6.5, 40, 15,'11','In the Stock'),
    ('Pear', 'Fruit', 'pear_image.jpg', 3.8, 70, 18,'12','In the Stock');

-- Inserting vegetables into Products Table
INSERT INTO Products (Name, Type, ImageURL, Price, StockQuantity_kg, Threshold_kg,SProductID,Status)
VALUES 
    ('Carrot', 'Vegetable', 'carrot_image.jpg', 1.2, 80, 20,'13','In the Stock'),
    ('Broccoli', 'Vegetable', 'broccoli_image.jpg', 2.0, 65, 15,'14','In the Stock'),
    ('Tomato', 'Vegetable', 'tomato_image.jpg', 1.5, 90, 25,'15','In the Stock'),
    ('Spinach', 'Vegetable', 'spinach_image.jpg', 2.2, 55, 18,'16','In the Stock'),
    ('Potato', 'Vegetable', 'potato_image.jpg', 1.0, 100, 30,'17','In the Stock'),
    ('Bell pepper', 'Vegetable', 'bell_pepper_image.jpg', 2.3, 70, 20,'18','In the Stock'),
    ('Cucumber', 'Vegetable', 'cucumber_image.jpg', 1.8, 75, 22,'19','In the Stock'),
    ('Cauliflower', 'Vegetable', 'cauliflower_image.jpg', 2.5, 60, 18,'20','In the Stock'),
    ('Zucchini', 'Vegetable', 'zucchini_image.jpg', 2.0, 80, 25,'21','In the Stock'),
    ('Sweet potato', 'Vegetable', 'sweet_potato_image.jpg', 1.7, 85, 20,'22','In the Stock'),
    ('Onion', 'Vegetable', 'onion_image.jpg', 1.3, 95, 28,'23','In the Stock'),
    ('Eggplant', 'Vegetable', 'eggplant_image.jpg', 2.4, 50, 15,'24','In the Stock');



-- Sample data for Users Table
INSERT INTO Users (UserID, Username, Password, Role, eMail, Address, ContactNumber)
VALUES 
    (1,'customer1', 'password123', 'Customer','customer1@hotmail.com', '123 Main St, Cityville', '555-1234'),
    (2,'carrier1', 'securepass', 'Carrier','carrier1@hotmail.com', '456 Oak St, Townsville', '555-5678'),
    (3,'owner1', 'adminpass', 'Owner','owner1@hotmail.com', '789 Maple St, Villagetown', '555-9876');