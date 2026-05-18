So sánh @PathVariable và @RequestParam

@PathVariable
Nằm trên URL path
Dùng để lấy 1 tài nguyên cụ thể
Ví dụ:
GET /api/v1/movies/M001
GET /users/{userId}

@RequestParam
Nằm ở query string
Dùng để lọc hoặc tìm kiếm dữ liệu
Ví dụ:
GET /api/v1/movies?genre=Sci-Fi
GET /products?category=phone

Tại sao không hoán đổi cho nhau?

Nếu dùng @RequestParam cho ID:
GET /api/v1/movies?movieId=M001
Không chuẩn REST bằng dùng path
Nếu dùng @PathVariable cho filter:
GET /api/v1/movies/genre/Sci-Fi
Vẫn chạy nhưng khó mở rộng thêm điều kiện lọc

URL chuẩn RESTful
Xem chi tiết phim:
GET /api/v1/movies/{movieId}
Dùng @PathVariable
Lọc phim theo thể loại:
GET /api/v1/movies?genre=Sci-Fi
Dùng @RequestParam
