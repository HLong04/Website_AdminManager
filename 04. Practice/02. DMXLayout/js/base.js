//tự động hiển thị list tên sản phẩm trên thanh tìm kiếm
const listSearch = [
    "Máy sấy áo quần",
    "Tủ lanh Toshiba",
    "Đặt trước tivi SamSung 2026",
    "Máy giặt",
    "Điều hoà",
    "Nồi chiên không dầu"
]
let index = 0;
const searchInput = document.getElementById('search-input');
if (listSearch.length > 0) {
    setInterval(() => {
        searchInput.innerHTML = `
        <i class="bi bi-search"></i> ${listSearch[index]}
        `;
        index++;
        if (index === listSearch.length) {
            index = 0;
        }
    }, 5000);
}

function setupSmartSlider(trackSelector, prevSelector, nextSelector) {
    const track = document.querySelector(trackSelector);
    const btnPrev = document.querySelector(prevSelector);
    const btnNext = document.querySelector(nextSelector);

    if (!track || !btnPrev || !btnNext) return;

    btnPrev.addEventListener('click', () => {
        track.scrollBy({ left: -track.clientWidth, behavior: 'smooth' });
    });

    btnNext.addEventListener('click', () => {
        track.scrollBy({ left: track.clientWidth, behavior: 'smooth' });
    });
}

setupSmartSlider('.small-promo-list', '.prev-btn-small', '.next-btn-small');
setupSmartSlider('#cooling-slider', '#btn-prev-cooling', '#btn-next-cooling');
setupSmartSlider('#main-banner-slider', '#btn-prev-banner', '#btn-next-banner');
setupSmartSlider('.sale-products-grid', '#btn-prev-listproduct', '#btn-next-listproduct');

const danhSachCacTab = document.querySelectorAll('.menu-left .nav-link');

danhSachCacTab.forEach((nutTab) => {
    nutTab.addEventListener('mouseenter', () => {
        const theHienThiTab = new bootstrap.Tab(nutTab);
        theHienThiTab.show();
    });
});


const btnAddress = document.getElementById('address');
const boxAddress = document.getElementById('box-address');
const btnCloseAddress = document.querySelector('.come-back');

if (btnAddress && boxAddress && btnCloseAddress) {
    btnAddress.addEventListener('click', (e) => {
        e.stopPropagation();
        if (boxAddress.style.display === 'none') {
            boxAddress.style.display = 'block';
        } else {
            boxAddress.style.display = 'none';
        }
    });

    btnCloseAddress.addEventListener('click', () => {
        boxAddress.style.display = 'none';
    });
    document.addEventListener('click', (e) => {
        if (!boxAddress.contains(e.target) && e.target !== btnAddress) {
            boxAddress.style.display = 'none';
        }
    });
    boxAddress.addEventListener('click', (e) => {
        e.stopPropagation();
    });
}

$(document).ready(() => {
    $('#chat-trigger-btn').on('click', () => {
        $('#chat-wrapper').fadeToggle(200);
    });

    $('#close-chat-btn').on('click', () => {
        $('#chat-wrapper').fadeOut(200);
    });
});
