/* AHМET • Temporary New Year card theme
   Automatically stops after 7 January 2027; the original card styles remain untouched. */
(()=> {
 const now=new Date();
 const end=new Date("2027-01-08T00:00:00");
 if(now>=end)return;
 const css=`
 .holiday-corner{position:fixed;z-index:5;pointer-events:none;font-size:clamp(25px,7vw,42px);filter:drop-shadow(0 3px 8px #0008);animation:holidayBob 3.6s ease-in-out infinite}
 .holiday-corner.tl{top:12px;left:12px}.holiday-corner.tr{top:12px;right:12px;animation-delay:-1.2s}
 .holiday-corner.bl{bottom:12px;left:12px;font-size:clamp(23px,6vw,36px);animation-delay:-2s}
 .holiday-corner.br{bottom:12px;right:12px;font-size:clamp(23px,6vw,36px);animation-delay:-.6s}
 .holiday-snow{position:fixed;inset:0;z-index:4;overflow:hidden;pointer-events:none}
 .holiday-flake{position:absolute;top:-35px;left:var(--x);font-size:var(--s);color:#d9f2ff;text-shadow:0 0 8px #8edcff99;opacity:0;animation:holidayFall var(--d) linear var(--delay) infinite}
 .card{position:relative;z-index:2;border-color:#e6c87988!important;box-shadow:0 25px 80px #0009,0 0 28px #e6c87920!important}
 .avatar{background:linear-gradient(145deg,#0a84da,#b62d48)!important;box-shadow:0 0 28px #19bfff66,0 0 22px #e6c87944!important}
 .btn{background:linear-gradient(110deg,#0a84da,#126cb0 55%,#9b263c)!important;border-color:#e6c879!important;box-shadow:0 5px 18px #087ac544,0 0 12px #e6c87922!important}
 .tag{color:#f4d98e!important}
 @keyframes holidayFall{0%{transform:translate3d(0,-30px,0) rotate(0);opacity:0}10%{opacity:.85}90%{opacity:.8}100%{transform:translate3d(var(--drift),105vh,0) rotate(320deg);opacity:0}}
 @keyframes holidayBob{0%,100%{transform:translateY(0) rotate(-5deg)}50%{transform:translateY(-7px) rotate(5deg)}}
 @media(max-width:520px){.holiday-corner.tl{top:5px;left:5px}.holiday-corner.tr{top:5px;right:5px}.holiday-corner.bl{bottom:5px;left:5px}.holiday-corner.br{bottom:5px;right:5px}.holiday-corner{font-size:25px}}
 @media(prefers-reduced-motion:reduce){.holiday-corner,.holiday-flake{animation:none!important}.holiday-flake{display:none}}
 `;
 const style=document.createElement("style");style.textContent=css;document.head.appendChild(style);
 const deco=[["tl","🎄"],["tr","🎅"],["bl","🎅"],["br","🎄"]];
 deco.forEach(([pos,emoji])=>{const el=document.createElement("span");el.className="holiday-corner "+pos;el.textContent=emoji;el.setAttribute("aria-hidden","true");document.body.appendChild(el)});
 const layer=document.createElement("div");layer.className="holiday-snow";layer.setAttribute("aria-hidden","true");
 for(let i=0;i<24;i++){const f=document.createElement("span");f.className="holiday-flake";f.textContent=i%3===0?"✧":"❄";f.style.setProperty("--x",Math.random()*100+"%");f.style.setProperty("--s",10+Math.random()*13+"px");f.style.setProperty("--d",9+Math.random()*12+"s");f.style.setProperty("--delay",-Math.random()*20+"s");f.style.setProperty("--drift",-35+Math.random()*70+"px");layer.appendChild(f)}
 document.body.appendChild(layer);
})();