create table orders(
	
	orderId integer primary key auto_increment,
	userId int not null,
	totalPrice decimal(10,3) not null,
	totalQuantity int not null,
    orderedDate datetime DEFAULT CURRENT_TIMESTAMP,
	 status varchar(10),
	pinNumber int not null,
	street varchar(30),
	city varchar(30),
	 state varchar(30),
	 houseNumber varchar(30)

);


create table order_item(
	
	orderItemId integer primary key auto_increment,
	 productId int not null,
	 itemsQuantity int not null,
	totalOrderedItemsPrice decimal(10,3),
	orderId int not null,
	
	foreign key(orderId) references orders(orderId)
	
)