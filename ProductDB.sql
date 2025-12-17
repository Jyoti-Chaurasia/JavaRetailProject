CREATE DATABASE Products;

USE Products;

-- Create the Books table
CREATE TABLE Books (
    BID VARCHAR(20) PRIMARY KEY,
    Name VARCHAR(30) NOT NULL,
    Author VARCHAR(30) NOT NULL,
    Publication VARCHAR(30) NOT NULL,
    Price DECIMAL(10, 2) NOT NULL,
    Quantity INT NOT NULL
);

-- Create the CDs table
CREATE TABLE CDs (
    CDID VARCHAR(20) PRIMARY KEY,
    Name VARCHAR(30) NOT NULL,
    Singer VARCHAR(30) NOT NULL,
    Quantity INT NOT NULL,
    Price DECIMAL(10, 2) NOT NULL
);


CREATE TABLE Cosmetics (
    CID VARCHAR(20) PRIMARY KEY,
    Name VARCHAR(30) NOT NULL,
    Brand VARCHAR(30) NOT NULL,
    Price DECIMAL(10, 2) NOT NULL,
    Quantity INT NOT NULL
);





-- Insert values into Books table
INSERT INTO Books (BID, Name, Author, Publication, Price, Quantity) VALUES
('B001', 'The Great Gatsby', 'F. Scott Fitzgerald', 'Scribner', 10.99, 5),
('B002', '1984', 'George Orwell', 'Secker & Warburg', 8.99, 10),
('B003', 'To Kill a Mockingbird', 'Harper Lee', 'J.B. Lippincott & Co.', 7.99, 7),
('B004', 'Pride and Prejudice', 'Jane Austen', 'T. Egerton', 6.99, 12),
('B005', 'The Catcher in the Rye', 'J.D. Salinger', 'Little, Brown and Company', 9.99, 6),
('B006', 'Moby-Dick', 'Herman Melville', 'Harper & Brothers', 11.99, 4),
('B007', 'The Hobbit', 'J.R.R. Tolkien', 'George Allen & Unwin', 12.99, 8),
('B008', 'Fahrenheit 451', 'Ray Bradbury', 'Ballantine Books', 7.99, 10),
('B009', 'Brave New World', 'Aldous Huxley', 'Chatto & Windus', 9.49, 9),
('B010', 'The Lord of the Rings', 'J.R.R. Tolkien', 'George Allen & Unwin', 15.99, 5);

-- Insert values into CDs table
INSERT INTO CDs (CDID, Name, Singer, Quantity, Price) VALUES
('CD001', 'Thriller', 'Michael Jackson', 10, 14.99),
('CD002', 'Back in Black', 'AC/DC', 8, 13.99),
('CD003', 'The Dark Side of the Moon', 'Pink Floyd', 5, 12.99),
('CD004', 'The Wall', 'Pink Floyd', 7, 11.99),
('CD005', 'Hotel California', 'Eagles', 9, 13.49),
('CD006', 'Led Zeppelin IV', 'Led Zeppelin', 6, 14.49),
('CD007', 'Abbey Road', 'The Beatles', 10, 12.49),
('CD008', 'Rumours', 'Fleetwood Mac', 4, 11.99),
('CD009', 'Glory', 'Honey Singh', 8, 13.99),
('CD010', 'The Joshua Tree', 'U2', 7, 12.99);

-- Insert values into Cosmetics table
INSERT INTO Cosmetics (CID, Name, Brand, Price, Quantity) VALUES
('C001', 'Lipstick', 'Brand A', 9.99, 15),
('C002', 'Foundation', 'Brand B', 19.99, 10),
('C003', 'Mascara', 'Brand C', 11.99, 20),
('C004', 'Eyeliner', 'Brand D', 7.99, 25),
('C005', 'Blush', 'Brand E', 8.49, 30),
('C006', 'Concealer', 'Brand F', 12.99, 12),
('C007', 'Eyeshadow Palette', 'Brand G', 14.99, 8),
('C008', 'BB Cream', 'Brand H', 13.49, 18),
('C009', 'Primer', 'Brand I', 10.99, 22),
('C010', 'Highlighter', 'Brand J', 12.49, 16);




