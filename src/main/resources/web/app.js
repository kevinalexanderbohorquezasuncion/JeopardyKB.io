const $=id=>document.getElementById(id);
const cats=["GESTION DE DATOS POO","ARCHIVOS","PROTOCOLO HTTP","PROTOCOLOS TCP Y UDP","PROGRAMACION SERVIDORES"];
let room="",token="",me=-1,timer=null,lastPhase="";
async function request(path,data={},method="POST"){
 let url=path;if(method==="GET")url+=`?room=${encodeURIComponent(room)}&token=${encodeURIComponent(token)}`;else data={...data,room:room||data.room,token:token||data.token};
 const r=await fetch(url,{method,headers:{"Content-Type":"application/json"},...(method==="GET"?{}:{body:JSON.stringify(data)})});const j=await r.json();if(!r.ok)throw Error(j.error||"Error de comunicación");return j;
}
function enter(code,t){room=code;token=t;$('lobby').classList.add('hidden');$('waiting').classList.remove('hidden');$('roomCode').textContent=room;$('roomTag').textContent=room;refresh();if(timer)clearInterval(timer);timer=setInterval(refresh,900);}
async function refresh(){try{const s=await request('/api/state',{},'GET');render(s);}catch(e){$('waitMsg').textContent=e.message;}}
function render(s){me=s.me;$('players').textContent=s.names[0]+(s.names[1]?'  VS  '+s.names[1]:'  VS  esperando...');$('waitMsg').textContent=s.message;
 if(s.phase==='WAITING'){$('waiting').classList.remove('hidden');$('game').classList.add('hidden');$('start').classList.toggle('hidden',!(me===0&&s.ready));return;}
 $('waiting').classList.add('hidden');$('game').classList.remove('hidden');$('status').textContent=s.message;$('s0').textContent=`${s.names[0]}: ${s.scores[0]} PUNTOS`;$('s1').textContent=`${s.names[1]||'Jugador 2'}: ${s.scores[1]} PUNTOS`;$('turn').textContent=`TURNO ACTUAL: ${s.names[s.turn]}`;
 drawBoard(s);drawQuestion(s);
 if(s.phase==='FINISHED'){$('final').classList.remove('hidden');$('winner').textContent=s.winner==='EMPATE'?'¡HA SIDO UN EMPATE!':`¡GANADOR: ${s.winner}!`;$('finalScores').textContent=`${s.names[0]}: ${s.scores[0]} puntos | ${s.names[1]}: ${s.scores[1]} puntos`;}else $('final').classList.add('hidden');
}
function drawBoard(s){const b=$('board');b.innerHTML='';cats.forEach(c=>{const d=document.createElement('div');d.className='category';d.textContent=c;b.appendChild(d);});for(let l=0;l<10;l++)for(let c=0;c<5;c++){const btn=document.createElement('button');btn.className='tile';btn.textContent=s.used[c][l]?'USADA':`${(l+1)*100}`;btn.disabled=s.used[c][l]||s.phase!=='PLAYING'||me!==s.turn;btn.onclick=()=>act('/api/select',{cat:c,level:l});b.appendChild(btn);}}
function drawQuestion(s){const active=['QUESTION','CHALLENGE','CHALLENGE_ANSWER'].includes(s.phase);$('question').classList.toggle('hidden',!active);if(!active)return;$('qValue').textContent=`${s.value} PUNTOS`;$('qText').textContent=s.question||'';const a=$('answers');a.innerHTML='';const mayAnswer=(s.phase==='QUESTION'&&me===s.turn)||(s.phase==='CHALLENGE_ANSWER'&&me===s.challenger);if(s.phase==='CHALLENGE'&&me===s.challenger){$('challengeActions').classList.remove('hidden');$('waitAnswer').textContent='Elige si aceptas el desafío.';}else{$('challengeActions').classList.add('hidden');$('waitAnswer').textContent=mayAnswer?'Selecciona tu respuesta.':'Esperando la acción del otro jugador...';}
 (s.options||[]).forEach((op,i)=>{const btn=document.createElement('button');btn.textContent=op;btn.disabled=!mayAnswer;btn.onclick=()=>act('/api/answer',{answer:i+1});a.appendChild(btn);});}
async function act(path,data={}){try{await request(path,data);await refresh();}catch(e){alert(e.message);}}
$('create').onclick=async()=>{try{const j=await request('/api/create',{name:$('name').value});enter(j.room,j.token);}catch(e){$('lobbyMsg').textContent=e.message;}};
$('join').onclick=async()=>{try{const j=await request('/api/join',{room:$('roomInput').value.trim(),name:$('name').value});enter(j.room,j.token);}catch(e){$('lobbyMsg').textContent=e.message;}};
$('copy').onclick=()=>navigator.clipboard.writeText(room).then(()=>$('waitMsg').textContent='Código copiado. Compártelo con el otro jugador.').catch(()=>$('waitMsg').textContent='Copia manualmente el código mostrado.');
$('start').onclick=()=>act('/api/start');$('accept').onclick=()=>act('/api/challenge',{accept:true});$('decline').onclick=()=>act('/api/challenge',{accept:false});$('restart').onclick=()=>act('/api/restart');
