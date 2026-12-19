precision highp float;
uniform vec2 u_resolution;
uniform float u_time;
float blob(vec2 p, vec2 c, float r){ return length(p-c)-r; }
void main(){
 vec2 uv=gl_FragCoord.xy/u_resolution;
 vec2 p=(uv-0.5)*vec2(u_resolution.x/u_resolution.y,1.0);
 float t=u_time;
 vec2 c1=vec2(sin(t*.75)*.20,cos(t*.62)*.16);
 vec2 c2=vec2(cos(t*.54)*.22,sin(t*.83)*.18);
 float d=min(blob(p,c1,.24),blob(p,c2,.20));
 float edge=1.0-smoothstep(-.025,.035,d);
 float rim=1.0-smoothstep(.0,.045,abs(d));
 vec2 n=normalize(p-(length(p)>0.001? p/length(p)*0.0:vec2(0.0)));
 float shine=pow(max(0.0,1.0-abs(d)*12.0),3.0);
 vec3 bg=mix(vec3(.025,.045,.095),vec3(.08,.12,.22),uv.y);
 vec3 glass=mix(vec3(.25,.62,.88),vec3(.72,.88,1.0),uv.y);
 glass+=vec3(.28,.36,.48)*shine;
 glass+=vec3(.12,.20,.30)*rim;
 float grain=sin((uv.x+uv.y+t*.04)*900.0)*.008;
 vec3 col=mix(bg,glass,edge*.42)+shine*.20+grain;
 col+=rim*vec3(.20,.32,.48);
 gl_FragColor=vec4(col,1.0);
}