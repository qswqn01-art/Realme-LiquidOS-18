package com.qswqn.liquidos18;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.opengl.GLES20;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

public class LiquidGlassView extends GLSurfaceView {
    public LiquidGlassView(Context context) {
        super(context);
        setEGLContextClientVersion(2);
        setRenderer(new GlassRenderer(context));
        setRenderMode(GLSurfaceView.RENDERMODE_CONTINUOUSLY);
    }

    private static class GlassRenderer implements GLSurfaceView.Renderer {
        private final Context context;
        private int program, resolution, time, surfaceWidth, surfaceHeight;
        private long start;
        private final FloatBuffer vertices = ByteBuffer.allocateDirect(8*4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        GlassRenderer(Context c) {
            context=c;
            vertices.put(new float[]{-1,-1, 1,-1, -1,1, 1,1}).position(0);
        }
        public void onSurfaceCreated(javax.microedition.khronos.opengles.GL10 gl, javax.microedition.khronos.egl.EGLConfig cfg) {
            String vs="attribute vec2 a_position; void main(){ gl_Position=vec4(a_position,0.0,1.0); }";
            String fs=readAsset("liquid_glass.frag");
            int v=shader(GLES20.GL_VERTEX_SHADER,vs), f=shader(GLES20.GL_FRAGMENT_SHADER,fs);
            program=GLES20.glCreateProgram(); GLES20.glAttachShader(program,v); GLES20.glAttachShader(program,f); GLES20.glLinkProgram(program);
            resolution=GLES20.glGetUniformLocation(program,"u_resolution");
            time=GLES20.glGetUniformLocation(program,"u_time");
            start=System.nanoTime();
        }
        private String readAsset(String name) {
            try(InputStream in=context.getAssets().open(name)){
                byte[] b=new byte[in.available()]; int n=in.read(b); return new String(b,0,n,"UTF-8");
            } catch(Exception e){ return "precision mediump float; void main(){ gl_FragColor=vec4(0.1,0.3,0.5,1.0); }"; }
        }
        private int shader(int type,String src){
            int s=GLES20.glCreateShader(type); GLES20.glShaderSource(s,src); GLES20.glCompileShader(s); return s;
        }
        public void onSurfaceChanged(javax.microedition.khronos.opengles.GL10 gl,int w,int h){
            surfaceWidth=w; surfaceHeight=h; GLES20.glViewport(0,0,w,h);
        }
        public void onDrawFrame(javax.microedition.khronos.opengles.GL10 gl){
            GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT); GLES20.glUseProgram(program);
            GLES20.glUniform2f(resolution,Math.max(1,surfaceWidth),Math.max(1,surfaceHeight));
            GLES20.glUniform1f(time,(System.nanoTime()-start)/1_000_000_000f);
            int pos=GLES20.glGetAttribLocation(program,"a_position");
            GLES20.glEnableVertexAttribArray(pos); GLES20.glVertexAttribPointer(pos,2,GLES20.GL_FLOAT,false,0,vertices);
            GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP,0,4); GLES20.glDisableVertexAttribArray(pos);
        }
    }
}