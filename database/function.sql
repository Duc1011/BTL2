-- Hàm 1: Tính điểm trung bình các môn của một sinh viên
DELIMITER $$
CREATE FUNCTION fn_TinhDiemTrungBinh(p_MaSV VARCHAR(10))
RETURNS DECIMAL(4,2)
DETERMINISTIC
READS SQL DATA
BEGIN
    DECLARE done INT DEFAULT 0;
    DECLARE tong FLOAT DEFAULT 0;
    DECLARE dem INT DEFAULT 0;
    DECLARE diem FLOAT;
    DECLARE cur CURSOR FOR SELECT DiemTongKet FROM KETQUA WHERE MaSV = p_MaSV;
    DECLARE CONTINUE HANDLER FOR NOT FOUND SET done = 1;

    OPEN cur;
    read_loop: LOOP
        FETCH cur INTO diem;
        IF done THEN
            LEAVE read_loop;
        END IF;
        SET tong = tong + diem;
        SET dem = dem + 1;
    END LOOP;
    CLOSE cur;
    IF dem = 0 THEN
        RETURN NULL;
    END IF;
    RETURN tong/dem;
END $$
DELIMITER ;

SELECT fn_TinhDiemTrungBinh('23090036');

-- ------------------------------

-- Hàm 2: Xếp loại học lực sinh viên

DELIMITER $$
CREATE FUNCTION fn_XepLoaiHocLuc(p_MaSV VARCHAR(10))
RETURNS VARCHAR(20)
DETERMINISTIC
READS SQL DATA
BEGIN
    DECLARE dtb FLOAT;
    SET dtb = fn_TinhDiemTrungBinh(p_MaSV);
    IF dtb IS NULL THEN
        RETURN 'Chưa có điểm';
    ELSEIF dtb >= 8.5 THEN
        RETURN 'Giỏi';
    ELSEIF dtb >= 7.0 THEN
        RETURN 'Khá';
    ELSEIF dtb >= 5.5 THEN
        RETURN 'Trung bình';
    ELSEIF dtb >= 4.0 THEN
        RETURN 'Trung bình yếu';
    ELSE
        RETURN 'Kém';
    END IF;
END $$
DELIMITER ;

SELECT fn_XepLoaiHocLuc('23090008');