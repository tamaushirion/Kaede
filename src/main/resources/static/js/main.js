const opening = document.getElementById("opening");
const transition = document.getElementById("pageTransition");
const header = document.getElementById("header") || document.querySelector(".site-header");
const hamburger = document.getElementById("hamburger");
const nav = document.getElementById("nav");
const pageTop = document.getElementById("pageTop");
const revealElements = document.querySelectorAll(".reveal");

window.addEventListener("load", () => {
    if (opening) {
        setTimeout(() => {
            opening.classList.add("hide");
        }, 1800);
    }
});

window.addEventListener("scroll", () => {
    if (window.scrollY > 60) {
        header?.classList.add("scrolled");
        pageTop?.classList.add("show");
    } else {
        header?.classList.remove("scrolled");
        pageTop?.classList.remove("show");
    }
});

hamburger?.addEventListener("click", () => {
    hamburger.classList.toggle("active");
    nav.classList.toggle("active");
});

document.querySelectorAll("a").forEach(link => {
    const href = link.getAttribute("href");

    if (!href || href.startsWith("#") || link.target === "_blank") {
        return;
    }

    link.addEventListener("click", e => {
        e.preventDefault();

        if (transition) {
            transition.classList.add("active");
        }

        setTimeout(() => {
            window.location.href = href;
        }, 450);
    });
});

const revealObserver = new IntersectionObserver(entries => {
    entries.forEach(entry => {
        if (entry.isIntersecting) {
            entry.target.classList.add("active");
        }
    });
}, {
    threshold: 0.16
});

revealElements.forEach(el => revealObserver.observe(el));

const sliderTrack = document.getElementById("sliderTrack");
const prevBtn = document.getElementById("prevBtn");
const nextBtn = document.getElementById("nextBtn");

let slideIndex = 0;

function updateSlider() {
    if (!sliderTrack) return;

    const slides = sliderTrack.querySelectorAll(".staff-slide");
    if (slides.length === 0) return;

    sliderTrack.style.transform = `translateX(-${slideIndex * 100}%)`;
}

nextBtn?.addEventListener("click", () => {
    const slides = sliderTrack.querySelectorAll(".staff-slide");
    slideIndex = (slideIndex + 1) % slides.length;
    updateSlider();
});

prevBtn?.addEventListener("click", () => {
    const slides = sliderTrack.querySelectorAll(".staff-slide");
    slideIndex = (slideIndex - 1 + slides.length) % slides.length;
    updateSlider();
});

setInterval(() => {
    if (!sliderTrack) return;

    const slides = sliderTrack.querySelectorAll(".staff-slide");
    if (slides.length === 0) return;

    slideIndex = (slideIndex + 1) % slides.length;
    updateSlider();
}, 5000);

document.querySelectorAll(".faq-question").forEach(button => {
    button.addEventListener("click", () => {
        button.classList.toggle("active");

        const answer = button.nextElementSibling;
        answer.classList.toggle("open");
    });
});

const instagramApplyBtn = document.getElementById("instagramApplyBtn");

instagramApplyBtn?.addEventListener("click", async () => {
    const message = document.getElementById("instagramMessage")?.value;

    if (message) {
        await navigator.clipboard.writeText(message);
        alert("応募内容をコピーしました。InstagramのDMに貼り付けて送信してください。");
    }

    window.open("https://www.instagram.com/kaedegumi.co.jp/", "_blank");
});

const copyInstagramTextBtn = document.getElementById("copyInstagramTextBtn");

copyInstagramTextBtn?.addEventListener("click", async () => {
    const textArea = document.getElementById("instagramMessage");

    if (!textArea) return;

    try {
        await navigator.clipboard.writeText(textArea.value);
        copyInstagramTextBtn.textContent = "コピーしました";
        copyInstagramTextBtn.classList.add("copied");

        setTimeout(() => {
            copyInstagramTextBtn.textContent = "入力内容をコピーする";
            copyInstagramTextBtn.classList.remove("copied");
        }, 2000);
    } catch (error) {
        textArea.select();
        document.execCommand("copy");
        alert("入力内容をコピーしました。InstagramのDMに貼り付けて送信してください。");
    }
});