use transactions;
select * from transaction_cart;
CREATE TABLE transaction_cart (
    tID INT AUTO_INCREMENT PRIMARY KEY,
    taxAmount DECIMAL(10, 2),
    totalAmount DECIMAL(10, 2)
);
 select * from transaction_details;