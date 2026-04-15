const listSearch = [
    "Máy sấy quần áo", "Tủ lạnh Toshiba", "Đặt trước tivi SamSung 2026",
    "Máy giặt", "Điều hoà", "Nồi chiên không dầu"
];
let indexSearch = 0;
const searchInput = document.getElementById('search-input');

if (searchInput && listSearch.length > 0) {
    setInterval(() => {
        searchInput.placeholder = listSearch[indexSearch];
        indexSearch++;
        if (indexSearch === listSearch.length) {
            indexSearch = 0;
        }
    }, 5000);
}

function setupSmartSlider(trackSelector, prevSelector, nextSelector) {
    const track = document.querySelector(trackSelector);
    const btnPrev = document.querySelector(prevSelector);
    const btnNext = document.querySelector(nextSelector);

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



const btnPrevProduct = document.getElementById('btn-prev-listproduct');
const btnNextProduct = document.getElementById('btn-next-listproduct');

btnPrevProduct.addEventListener('click', () => {
    const activeTrack = document.querySelector('#sale-tabContent .tab-pane.active .sale-products-grid');
    activeTrack.scrollBy({ left: -activeTrack.clientWidth, behavior: 'smooth' })
});

btnNextProduct.addEventListener('click', () => {
    const activeTrack = document.querySelector('#sale-tabContent .tab-pane.active .sale-products-grid');
    activeTrack.scrollBy({ left: activeTrack.clientWidth, behavior: 'smooth' })

});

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

function kiemTraNutTruot() {
    document.querySelectorAll('.position-relative').forEach(wrapper => {
        const track = wrapper.querySelector('.tab-pane.active .sale-products-grid, .product-list, #main-banner-slider, .small-promo-list');
        const btnPrev = wrapper.querySelector('.prev-btn, .prev-btn-small');
        const btnNext = wrapper.querySelector('.next-btn, .next-btn-small');
        if (track.scrollLeft <= 0) {
            btnPrev.style.display = 'none';
        } else {
            btnPrev.style.display = 'flex';
        }
        if (track.scrollLeft >= track.scrollWidth - track.clientWidth - 2) {
            btnNext.style.display = 'none';
        } else {
            btnNext.style.display = 'flex';
        }
    });
}

document.querySelectorAll('.sale-products-grid, .product-list, #main-banner-slider, .small-promo-list').forEach(track => {
    track.addEventListener('scroll', kiemTraNutTruot);
});

document.querySelectorAll('.prev-btn, .prev-btn-small').forEach(btn => {
    btn.addEventListener('click', () => {
        const wrapper = this.closest('.position-relative') || this.parentElement;
        const track = wrapper.querySelector('.tab-pane.active .sale-products-grid, .product-list, #main-banner-slider, .small-promo-list');
        track.scrollBy({ left: -track.clientWidth, behavior: 'smooth' });
    });
});

document.querySelectorAll('.next-btn, .next-btn-small').forEach(btn => {
    btn.addEventListener('click', () => {
        const wrapper = this.closest('.position-relative') || this.parentElement;
        const track = wrapper.querySelector('.tab-pane.active .sale-products-grid, .product-list, #main-banner-slider, .small-promo-list');
        track.scrollBy({ left: track.clientWidth, behavior: 'smooth' });
    });
});

kiemTraNutTruot();
document.querySelectorAll('button[data-bs-toggle="pill"]').forEach(tab => {
    tab.addEventListener('shown.bs.tab', kiemTraNutTruot);
});