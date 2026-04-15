-- Câu 1: Liệt kê MaDatPhong, MaDV, SoLuong của tất cả các dịch vụ có số lượng lớn hơn 3 và nhỏ hơn 10.
Select MaDatPhong, MaDV, SoLuong
from CHI_TIET_SU_DUNG_DV
where soluong > 3 and soluong < 10;

-- Câu 2: Cập nhật dữ liệu trên trường GiaPhong thuộc bảng PHONG tăng lên 10,000 VNĐ so với giá phòng hiện tại, 
-- chỉ cập nhật giá phòng của những phòng có số khách tối đa lớn hơn 10.
Update PHONG
Set GiaPhong = GiaPhong + 10000
Where SoKhachToiDa > 10;
Select * from PHONG where sokhachtoida > 10;

-- Câu 3: Xóa tất cả những đơn đặt phòng (từ bảng DAT_PHONG) có trạng thái đặt (TrangThaiDat) là “Da huy”.
Delete from DAT_PHONG 
Where TrangThaiDat = N'Đã hủy';
Select * from dat_phong;

-- Câu 4: Hiển thị TenKH của những khách hàng có tên bắt đầu là một trong các ký tự “H”, “N”, “M” và có độ dài tối đa là 12 ký tự.
Select TenKH 
From KHACH_HANG 
Where (TenKH like 'H%' or TenKH like 'N%' or TenKH like 'M%') 
	and char_length(TenKH) <= 12;
    
-- Câu 5: Hiển thị TenKH của tất cả các khách hàng có trong hệ thống, TenKH nào trùng nhau thì chỉ hiển thị một lần.
Select TenKH 
From KHACH_HANG
Group by TenKH;

-- Câu 6:Hiển thị MaDV, TenDV, DonViTinh, DonGia của những dịch vụ đi kèm có 
-- DonViTinh là “lon” và có DonGia lớn hơn 10,000 VNĐ 
-- hoặc những dịch vụ đi kèm có DonViTinh là “Cai” và có DonGia nhỏ hơn 5,000 VNĐ.
Select MaDV, TenDV, DonViTinh, DonGia 
From DICH_VU_DI_KEM 
Where DonViTinh = N'Lon' and DonGia > 10000
   or DonViTinh = N'Cái' and DonGia < 5000;
   
-- Câu 7: Hiển thị MaDatPhong, MaPhong, LoaiPhong, SoKhachToiDa, GiaPhong, 
-- MaKH, TenKH, SoDT, NgayDat, GioBatDau, GioKetThuc, MaDichVu, SoLuong, DonGia 
-- của những đơn đặt phòng có năm đặt phòng là “2016”, “2017” 
-- và đặt những phòng có giá phòng > 50,000 VNĐ/ 1 giờ.
Select
    dp.MaDatPhong, p.MaPhong, p.LoaiPhong, p.SoKhachToiDa, p.GiaPhong, 
    kh.MaKH, kh.TenKH, kh.SoDT, 
    dp.NgayDat, dp.GioBatDau, dp.GioKetThuc, 
    ct.MaDV, ct.SoLuong, dv.DonGia
From DAT_PHONG dp
join PHONG p on dp.MaPhong = p.MaPhong
join KHACH_HANG kh on dp.MaKH = kh.MaKH
join CHI_TIET_SU_DUNG_DV ct on dp.MaDatPhong = ct.MaDatPhong
join DICH_VU_DI_KEM dv on ct.MaDV = dv.MaDV
Where year(dp.NgayDat) in (2016, 2017) 
  and p.GiaPhong > 50000;
  
-- Câu 8: Hiển thị MaDatPhong, MaPhong, LoaiPhong, GiaPhong, TenKH, NgayDat, TongTienHat, TongTienSuDungDichVu, TongTienThanhToan
-- tương ứng với từng mã đặt phòng có trong bảng DAT_PHONG. 
-- Những đơn đặt phòng nào không sử dụng dịch vụ đi kèm thì cũng liệt kê thông tin của đơn đặt phòng đó ra.
Select
    dp.MaDatPhong, p.MaPhong, p.LoaiPhong, p.GiaPhong, kh.TenKH, dp.NgayDat,
    -- Tính tiền phòng = Giá phòng * Số giờ thuê
    (timestampdiff(hour, dp.GioBatDau, dp.GioKetThuc) * p.GiaPhong) as TongTienPhong,
    -- Tính tiền dịch vụ = Tổng (Số lượng * Đơn giá), nếu không dùng thì = 0
    ifnull(sum(ct.SoLuong * dv.DonGia), 0) as TongTienSuDungDichVu,
    -- Tổng thanh toán = Tiền phòng + Tiền dịch vụ
    (timestampdiff(hour, dp.GioBatDau, dp.GioKetThuc) * p.GiaPhong) + ifnull(sum(ct.SoLuong * dv.DonGia), 0) as TongTienThanhToan
From DAT_PHONG dp
join PHONG p on dp.MaPhong = p.MaPhong
join KHACH_HANG kh on dp.MaKH = kh.MaKH
left join CHI_TIET_SU_DUNG_DV ct on dp.MaDatPhong = ct.MaDatPhong
left join DICH_VU_DI_KEM dv on ct.MaDV = dv.MaDV
group by 
    dp.MaDatPhong, p.MaPhong, p.LoaiPhong, p.GiaPhong, kh.TenKH, dp.NgayDat, dp.GioBatDau, dp.GioKetThuc;

-- Câu 9: Hiển thị MaKH, TenKH, DiaChi, SoDT của những khách hàng đã từng đặt phòng karaoke có địa chỉ ở “Hoa xuan”.
Select kh.MaKH, kh.TenKH, kh.DiaChi, kh.SoDT 
From KHACH_HANG kh
join DAT_PHONG dp on kh.MaKH = dp.MaKH
join PHONG p on dp.MaPhong = p.MaPhong
Where LoaiPhong = 'Karaoke'
	and kh.DiaChi like N'%Hoa xuan%';

-- Câu 10: Hiển thị MaPhong, LoaiPhong, SoKhachToiDa, GiaPhong, SoLanDat 
-- của những phòng được khách hàng đặt có số lần đặt lớn hơn 1 lần và trạng thái đặt là “Da dat”.
Select 
    p.MaPhong, p.LoaiPhong, p.SoKhachToiDa, p.GiaPhong, 
    count(dp.MaDatPhong) as SoLanDat
From PHONG p
join DAT_PHONG dp on p.MaPhong = dp.MaPhong
Where dp.TrangThaiDat = N'Đã đặt'
Group by p.MaPhong, p.LoaiPhong, p.SoKhachToiDa, p.GiaPhong
Having count(dp.MaDatPhong) > 1;
