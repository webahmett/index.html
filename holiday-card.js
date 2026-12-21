/* AHМET • Temporary New Year card theme
   Automatically stops after 7 January 2027; the original card styles remain untouched. */
(()=> {
 const now=new Date();
 const end=new Date("2027-01-08T00:00:00");
 if(now>=end)return;
 const css=`
 .holiday-corner{position:fixed;z-index:1;pointer-events:none;font-size:clamp(25px,7vw,42px);filter:drop-shadow(0 3px 8px #0008);animation:holidayBob 3.6s ease-in-out infinite}
 .holiday-corner.tl{top:12px;left:12px}.holiday-corner.bl{bottom:12px;left:12px;font-size:clamp(23px,6vw,36px);animation-delay:-2s}
 .holiday-big-tree{position:fixed;z-index:1;right:max(8px,calc(50% - 330px));bottom:5vh;font-size:clamp(105px,20vw,190px);line-height:1;pointer-events:none;filter:drop-shadow(0 8px 18px #0008) drop-shadow(0 0 15px #e6c87966);animation:treeSway 4s ease-in-out infinite}
 .holiday-big-tree:after{content:"✦";position:absolute;top:-.28em;left:42%;font-size:.28em;color:#ffe7a0;text-shadow:0 0 12px #ffe7a0;animation:treeStar 2s ease-in-out infinite}
 @keyframes treeSway{0%,100%{transform:rotate(-2deg) translateY(0)}50%{transform:rotate(2deg) translateY(-5px)}}
 @keyframes treeStar{50%{opacity:.45;transform:scale(.8)}}
 .holiday-santa{position:fixed;z-index:8;right:16px;top:16px;width:62px;height:62px;border-radius:50%;display:grid;place-items:center;background:linear-gradient(145deg,#fff8e8,#f4d58a);border:3px solid #b52d43;box-shadow:0 5px 18px #0005,0 0 18px #f4d58a66;font-size:37px;transform:rotate(9deg);animation:santaFloat 3s ease-in-out infinite}
 .holiday-big-tree{position:fixed;z-index:1;right:max(10px,calc((100vw - 440px)/2 - 125px));bottom:5vh;font-size:clamp(100px,18vw,170px);line-height:1;opacity:.9;filter:drop-shadow(0 0 18px #e9c96b88);pointer-events:none;animation:treeGlow 4s ease-in-out infinite}
 .holiday-big-tree:after{content:"✦  •  ✧  •  ✦";position:absolute;left:10%;right:0;bottom:9%;font-size:15px;letter-spacing:4px;color:#ffdf83;text-shadow:0 0 10px #ffdf83}
 @keyframes treeGlow{0%,100%{filter:drop-shadow(0 0 12px #e9c96b55)}50%{filter:drop-shadow(0 0 26px #e9c96bcc)}}
 @media(max-width:520px){.holiday-big-tree{right:2px;bottom:2vh;font-size:90px;opacity:.72}}
 .holiday-santa:after{content:"JINGLE ALL THE WAY";position:absolute;right:42px;top:42px;white-space:nowrap;font-size:7px;font-weight:900;letter-spacing:.5px;color:#ffe6a6;background:#9e263b;border:1px solid #f4d58a;border-radius:20px;padding:4px 7px;transform:rotate(-9deg)}
 @keyframes santaFloat{0%,100%{translate:0 0;rotate:7deg}50%{translate:0 -6px;rotate:13deg}}
 .holiday-snow{position:fixed;inset:0;z-index:4;overflow:hidden;pointer-events:none}
 .holiday-flake{position:absolute;top:-35px;left:var(--x);font-size:var(--s);color:#d9f2ff;text-shadow:0 0 8px #8edcff99;opacity:0;animation:holidayFall var(--d) linear var(--delay) infinite}
 .card{position:relative;z-index:2;border-color:#e6c87988!important;box-shadow:0 25px 80px #0009,0 0 28px #e6c87920!important}
 .avatar{background:linear-gradient(145deg,#0a84da,#b62d48)!important;box-shadow:0 0 28px #19bfff66,0 0 22px #e6c87944!important}
 .btn{background:linear-gradient(110deg,#0a84da,#126cb0 55%,#9b263c)!important;border-color:#e6c879!important;box-shadow:0 5px 18px #087ac544,0 0 12px #e6c87922!important}
 .tag{color:#f4d98e!important}
 .holiday-message{display:inline-block;margin-top:10px;padding:10px 13px;border:1px solid #e6c879;border-radius:14px;background:linear-gradient(120deg,#8d2038dd,#0b4778ee,#8d2038dd);color:#fff4c9;font-weight:800;text-shadow:0 0 10px #ffd978;box-shadow:0 0 18px #e6c87933;animation:holidayGreeting 3s ease-in-out infinite}
 @keyframes holidayGreeting{0%,100%{box-shadow:0 0 10px #e6c87933}50%{box-shadow:0 0 22px #e6c87999}}
 @keyframes holidayFall{0%{transform:translate3d(0,-30px,0) rotate(0);opacity:0}10%{opacity:.85}90%{opacity:.8}100%{transform:translate3d(var(--drift),105vh,0) rotate(320deg);opacity:0}}
 @keyframes holidayBob{0%,100%{transform:translateY(0) rotate(-5deg)}50%{transform:translateY(-7px) rotate(5deg)}}
 @media(max-width:520px){.holiday-corner.tl{top:5px;left:5px}.holiday-corner.bl{bottom:5px;left:5px}.holiday-corner{font-size:25px}.holiday-big-tree{right:-5px;bottom:4vh;font-size:108px;opacity:.9}}
 @media(prefers-reduced-motion:reduce){.holiday-corner,.holiday-flake{animation:none!important}.holiday-flake{display:none}}
 `;
 const style=document.createElement("style");style.textContent=css;document.head.appendChild(style);
 const deco=[["tl","✦"],["bl","✧"]];
 deco.forEach(([pos,emoji])=>{const el=document.createElement("span");el.className="holiday-corner "+pos;el.textContent=emoji;el.setAttribute("aria-hidden","true");document.body.appendChild(el)});
 const tree=document.createElement("span");tree.className="holiday-big-tree";tree.textContent="🎄";tree.setAttribute("aria-hidden","true");document.body.appendChild(tree);
 const santa=document.createElement("span");santa.className="holiday-santa";santa.textContent="🎅";santa.setAttribute("aria-hidden","true");document.querySelector(".card")?.appendChild(santa);
 const bigTree=document.createElement("span");bigTree.className="holiday-big-tree";bigTree.textContent="🎄";bigTree.setAttribute("aria-hidden","true");document.body.appendChild(bigTree);
 const layer=document.createElement("div");layer.className="holiday-snow";layer.setAttribute("aria-hidden","true");
 for(let i=0;i<24;i++){const f=document.createElement("span");f.className="holiday-flake";f.textContent=i%3===0?"✧":"❄";f.style.setProperty("--x",Math.random()*100+"%");f.style.setProperty("--s",10+Math.random()*13+"px");f.style.setProperty("--d",9+Math.random()*12+"s");f.style.setProperty("--delay",-Math.random()*20+"s");f.style.setProperty("--drift",-35+Math.random()*70+"px");layer.appendChild(f)}
 document.body.appendChild(layer);

 // Original synthesized public-domain "Jingle Bells" motif; starts after the visitor's first interaction.
 let bellStarted=false, bellContext=null, bellTimer=null;
 const bellPhrase=[659.25,659.25,659.25,659.25,659.25,659.25,659.25,783.99,523.25,587.33,659.25,0,
  698.46,698.46,698.46,698.46,698.46,659.25,659.25,659.25,659.25,587.33,587.33,659.25,587.33,783.99];
 function ringBell(freq,when,duration){
  if(!freq)return;
  const osc=bellContext.createOscillator(), gain=bellContext.createGain();
  const overtone=bellContext.createOscillator(), og=bellContext.createGain();
  osc.type="sine";osc.frequency.setValueAtTime(freq,when);
  overtone.type="sine";overtone.frequency.setValueAtTime(freq*2.01,when);
  gain.gain.setValueAtTime(0.0001,when);gain.gain.exponentialRampToValueAtTime(0.045,when+.012);
  gain.gain.exponentialRampToValueAtTime(0.0001,when+duration);
  og.gain.setValueAtTime(0.0001,when);og.gain.exponentialRampToValueAtTime(0.009,when+.012);
  og.gain.exponentialRampToValueAtTime(0.0001,when+duration*.7);
  osc.connect(gain).connect(bellContext.destination);overtone.connect(og).connect(bellContext.destination);
  osc.start(when);overtone.start(when);osc.stop(when+duration+.03);overtone.stop(when+duration+.03);
 }
 function startHolidayBells(){
  if(bellStarted)return;bellStarted=true;
  try{
   const AC=window.AudioContext||window.webkitAudioContext;if(!AC)return;
   bellContext=new AC();bellContext.resume();
   const beat=.31;
   const playPhrase=()=>{
    let t=bellContext.currentTime+.1;
    bellPhrase.forEach((note,i)=>{ringBell(note,t,note ? .42 : .08);t+=i===2||i===5||i===11||i===17||i===23?beat*1.45:beat});
    return t-bellContext.currentTime;
   };
   const length=playPhrase();
   bellTimer=window.setInterval(()=>{if(bellContext&&bellContext.state==="running")playPhrase()},Math.max(7000,length*1000+900));
  }catch(e){/* Audio is optional if the browser blocks Web Audio. */}
 }
 window.addEventListener("pointerdown",startHolidayBells,{once:true,passive:true});
 window.addEventListener("keydown",startHolidayBells,{once:true});

})();