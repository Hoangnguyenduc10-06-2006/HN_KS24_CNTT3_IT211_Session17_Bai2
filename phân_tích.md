Phần 1 - Phân tích logic

Lỗi nằm ở đoạn:

if (StringUtils.hasText(jwt) && tokenProvider.validateToken(jwt, null))

Theo cách triển khai JWT trong Spring Security thông thường, phương thức:

boolean validateToken(String token, UserDetails userDetails)

sẽ kiểm tra:

final String username = extractUsername(token);

return username.equals(userDetails.getUsername())
&& !isTokenExpired(token);

Nhưng trong JwtAuthenticationFilter lại truyền:

tokenProvider.validateToken(jwt, null)

Khi đó:

userDetails.getUsername()

sẽ gây:

NullPointerException

hoặc validateToken() trả về false.

Kết quả:

Không load được thông tin người dùng.
Không tạo Authentication.
Không lưu Authentication vào SecurityContextHolder.

Do đó Spring Security xem request là chưa đăng nhập và trả về:

403 Forbidden

hoặc

401 Unauthorized
Một lỗi khác

Trong code hiện tại:

UserDetails userDetails =
userDetailsService.loadUserByUsername(username);

sau khi load được user thì lại không tạo Authentication:

UsernamePasswordAuthenticationToken authentication =
...

và cũng không:

SecurityContextHolder.getContext()
.setAuthentication(authentication);

Nên dù JWT hợp lệ thì Spring Security vẫn không biết người dùng đã xác thực.

Luồng đúng
Request
↓
Lấy JWT từ Header
↓
Trích xuất username từ JWT
↓
Load UserDetails
↓
validateToken(jwt, userDetails)
↓
Tạo Authentication
↓
Đưa vào SecurityContextHolder
↓
Controller được truy cập