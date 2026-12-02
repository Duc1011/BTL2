-- Thủ tục 1: Liệt kê sinh viên theo lớp
DELIMITER $$
CREATE PROCEDURE sp_ListSinhVienByLop(
    IN p_MaLop VARCHAR(10)
)
BEGIN
    SELECT sv.MaSV, sv.HoTen, sv.NgaySinh, sv.GioiTinh, sv.DiaChi, sv.Email, sv.Sdt, sv.MaLop, l.TenLop
    FROM SINHVIEN sv
    JOIN LOP l ON sv.MaLop = l.MaLop
    WHERE sv.MaLop = p_MaLop
    ORDER BY sv.HoTen;
END $$
DELIMITER ;

-- Kiểm thử thủ tục 1
CALL sp_ListSinhVienByLop('23SE1');


-- ------------------------------------------------------

-- Thủ tục 2: Thống kê số sinh viên đạt môn theo lớp
DELIMITER $$
CREATE PROCEDURE sp_ThongKeSinhVienDatMon(
    IN p_MaMH VARCHAR(10)
)
BEGIN
    SELECT l.MaLop, l.TenLop, COUNT(DISTINCT kq.MaSV) AS SoSVDat
    FROM KETQUA kq
    JOIN SINHVIEN sv ON kq.MaSV = sv.MaSV
    JOIN LOP l ON sv.MaLop = l.MaLop
    WHERE kq.MaMH = p_MaMH AND kq.DiemTongKet >= 4.0
    GROUP BY l.MaLop, l.TenLop
    HAVING SoSVDat > 0
    ORDER BY SoSVDat DESC;
END $$
DELIMITER ;

CALL sp_ThongKeSinhVienDatMon('MAT101');