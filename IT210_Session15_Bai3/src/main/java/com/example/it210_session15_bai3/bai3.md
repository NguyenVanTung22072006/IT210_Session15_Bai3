# Phần A - Phân tích (I/O)

## 1. Input (từ URL)

* `page`: số trang (int)
* `size`: số bản ghi mỗi trang (int)
* `status`: trạng thái đơn hàng (String)
* `sortBy`: trường sắp xếp (String)
* `direction`: ASC / DESC

---

## 2. Output (trả về View)

* Danh sách đơn hàng (List<Order>)
* Tổng số trang (totalPages)
* Trang hiện tại (currentPage)
* Tổng số bản ghi (totalElements)
* Trạng thái đang lọc (status)
* Thông tin sắp xếp (sortBy, direction)

---

## 3. Giải pháp

* Dùng:

    * `Page` → chứa dữ liệu phân trang
    * `Pageable` → cấu hình page + size + sort
    * `Sort` → xử lý sắp xếp

---

## 4. Luồng xử lý

1. Trình duyệt gửi request (kèm query params)
2. Controller nhận params
3. Service:

    * Validate `page` (>= 0, không vượt quá max)
    * Validate `sortBy` (nếu sai → dùng mặc định)
4. Tạo `Pageable`
5. Gọi Repository lấy `Page<Order>`
6. Controller đưa dữ liệu vào Model
7. View hiển thị danh sách + phân trang

---

## 5. Xử lý bẫy dữ liệu

* `page < 0` → set = 0
* `page > totalPages` → set = last page
* `sortBy` không hợp lệ → dùng mặc định (createdDate)
