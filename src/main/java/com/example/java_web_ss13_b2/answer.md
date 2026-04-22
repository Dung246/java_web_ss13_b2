Bắt buộc có @id vì hibernate là ORM(Object–Relational Mapping) mà ORM là Mỗi dòng trong bảng tương ứng với object

hibernate mặc định Class: Medicine → Table: Medicine    
nhưng cần medicines nên dùng
@Table(name = "medicines")