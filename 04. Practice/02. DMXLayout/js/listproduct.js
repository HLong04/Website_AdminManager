const sanPhamMoi = {
    hinhAnh: [
        "images/online-promotion/products/item1.jpg",
        "images/online-promotion/products/item2.jpg",
        "images/online-promotion/products/item3.png",
        "images/online-promotion/products/item4.jpg",
        "images/online-promotion/products/item5.jpg",
        "images/online-promotion/products/item6.png",
        "images/online-promotion/products/item7.jpg",
        "images/online-promotion/products/item8.jpg",
        "images/online-promotion/products/item9.jpg",
        "images/online-promotion/products/item10.jpg",
        "images/online-promotion/products/item11.jpg",
        "images/online-promotion/products/item12.png"
    ],
    ten: "Sharp Inverter 401 lít SJ-FXP480VG-BK",
    dacDiem: "Mặt kính",
    giaMoi: "13.990.000₫",
    giaCu: "20.080.000₫",
    giamGia: "-30%",
    sao: 4.2,
    daBan: "12,8k"
};

function renderDanhSachChung(containerId, soLuong) {
    const container = document.getElementById(containerId);
    for (let i = 1; i <= soLuong; i++) {
        const index = (i - 1) % sanPhamMoi.hinhAnh.length;
        container.innerHTML += `
            <li class="product-item bg-white rounded p-2 position-relative">
                <span class="badge bg-light text-dark border mb-2">Trả chậm 0%</span>
                <div class="product-img text-center my-3">
                    <img src="${sanPhamMoi.hinhAnh[index]}" class="img-fluid" alt="${sanPhamMoi.ten}">
                </div>
                <div class="mb-1">
                    <span class="badge bg-warning text-dark"><i class="bi bi-percent"></i> TRẢ TRƯỚC 0Đ</span>
                </div>
                <h6 class="product-name text-dark mb-1">${sanPhamMoi.ten} (${i})</h6>
                <span class="small border bg-light px-1 text-muted">${sanPhamMoi.dacDiem}</span>
                <div class="price-area mt-2">
                    <div class="text-danger small">Online giá rẻ quá</div>
                    <strong class="text-danger fs-5">${sanPhamMoi.giaMoi}</strong>
                    <div class="old-price small text-muted text-decoration-line-through">
                        ${sanPhamMoi.giaCu} <span class="text-danger ms-1">${sanPhamMoi.giamGia}</span>
                    </div>
                </div>
                <div class="rating-area small text-muted mt-2">
                    <i class="bi bi-star-fill text-warning"></i> ${sanPhamMoi.sao} • Đã bán ${sanPhamMoi.daBan}
                </div>
            </li>
        `;
    }
}
renderDanhSachChung('danh-sach-tu-lanh', 15);
renderDanhSachChung('danh-sach-tivi', 15);
renderDanhSachChung('danh-sach-flash', 15);
renderDanhSachChung('danh-sach-50off', 15);
renderDanhSachChung('goi-y-list', 12);
renderDanhSachChung('cooling-slider', 12);

const duLieuTabHot = [
    { img: "images/muaonline/153ad3af76a4cd9accae090eb9dac81a.png", title: "Flash sale giảm đến 50%" },
    { img: "images/muaonline/deal.png", title: "Deal sốc cuối tuần" },
    { img: "images/muaonline/muahe.png", title: "Giải nhiệt mùa hè" },
    { img: "images/sale2..jpg", title: "Khuyến mãi ngập tràn" },
    { img: "images/sale2..jpg", title: "Tivi xịn giá êm" },
    { img: "images/sale3.jpg", title: "Dàn âm thanh cực chất" }
];

function renderDanhMuc(containerId) {
    const container = document.getElementById(containerId);
    duLieuTabHot.forEach((sanPham) => {
        container.innerHTML += `
            <li class="text-center">
                <a href="#" class="text-decoration-none d-block">
                    <img src="${sanPham.img}" class="img-fluid mb-2" alt="">
                    <p class="small text-dark mb-0">${sanPham.title}</p>
                </a>
            </li>
        `;
    });
}

renderDanhMuc('list-hot');
renderDanhMuc('list-chuan');
renderDanhMuc('list-dientu');
renderDanhMuc('list-diengiadung');
renderDanhMuc('list-lamdep');
renderDanhMuc('list-dientuvienthong');
renderDanhMuc('list-giadung');
renderDanhMuc('list-phukien');
renderDanhMuc('list-trungbay');
renderDanhMuc('list-sanphamkhac');
renderDanhMuc('list-dichvu');

