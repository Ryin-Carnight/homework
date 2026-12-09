let timer;

function show(id) {
    const lay = document.getElementById(id);

    clearTimeout(timer);
    lay.style.display = "flex";

    timer = setTimeout(() => {
        lay.style.display = "none";
    }, 3000);
};


document.addEventListener("DOMContentLoaded",  () => {
	["you-win", "you-lose", "you-draw"].forEach((id) => {
		if(document.getElementById(id)) show(id);
	});
});

if (location.search.includes("vshand")) {
    history.replaceState(null, "", location.pathname);
};