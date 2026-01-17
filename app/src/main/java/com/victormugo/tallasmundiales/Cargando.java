package com.victormugo.tallasmundiales;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.StrictMode;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.TextView;

public class Cargando extends Activity{
	private ProgressBar	 	mProgress;
	private long			tiempo1 = 500; 	//0.5 segundos;
	private long			tiempo2 = 1000; //1 segundos;
	private long			tiempo3 = 1500; //1.5 segundos;
	private TextView		tituloCargando;
	
	@Override
	public void onBackPressed() {
		// TODO Auto-generated method stub
		super.onBackPressed();
	}

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
		
		//Permitir conexiones a WebService para todas las versiones de android.
    	if (android.os.Build.VERSION.SDK_INT >= 11) 
    	{
    		StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
    		StrictMode.setThreadPolicy(policy);
    	}
		
		//Quitar la barra del titulo
	    this.requestWindowFeature(Window.FEATURE_NO_TITLE);
	    this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
	    
	    setContentView(R.layout.cargando);
	    
		tituloCargando = (TextView)findViewById(R.id.tituloCargando);
	    Typeface face = Typeface.createFromAsset(getAssets(),"fonts/IndieFlower.ttf");
	    tituloCargando.setTypeface(face);
	    
		//Activar barra de progreso.
    	mProgress = (ProgressBar) findViewById(R.id.progressBar);
    	mProgress.setProgress(10); //10%
    	
    	new Thread() {
            public void run() {
            	mProgress.setProgress(15); //15%
            	
            	try {
        			Thread.sleep(tiempo1);
        		} catch (InterruptedException e) {
        			// TODO Auto-generated catch block
        			e.printStackTrace();
        		}
            	
            	mProgress.setProgress(30); //15%
            	
            	try {
        			Thread.sleep(tiempo2);
        		} catch (InterruptedException e) {
        			// TODO Auto-generated catch block
        			e.printStackTrace();
        		}
            	
            	mProgress.setProgress(45); //15%
            	
            	try {
        			Thread.sleep(tiempo3);
        		} catch (InterruptedException e) {
        			// TODO Auto-generated catch block
        			e.printStackTrace();
        		}
            	
            	mProgress.setProgress(75); //15%
            	
            	try {
        			Thread.sleep(tiempo1);
        		} catch (InterruptedException e) {
        			// TODO Auto-generated catch block
        			e.printStackTrace();
        		}
            	
            	mProgress.setProgress(80); //15%
            	
            	try {
        			Thread.sleep(tiempo1);
        		} catch (InterruptedException e) {
        			// TODO Auto-generated catch block
        			e.printStackTrace();
        		}
            	
            	mProgress.setProgress(95); //15%
            	
            	try {
        			Thread.sleep(tiempo1);
        		} catch (InterruptedException e) {
        			// TODO Auto-generated catch block
        			e.printStackTrace();
        		}
            	
            	mProgress.setProgress(100); //15%
            	
            	Intent intent = new Intent(Cargando.this, MainActivity.class); //Pantalla lectura de tags
            	startActivity(intent);
            	finish();
            }
    	}.start();
	}

	@Override
	protected void onDestroy() {
		// TODO Auto-generated method stub
		super.onDestroy();
	}

	@Override
	protected void onPause() {
		// TODO Auto-generated method stub
		super.onPause();
	}

	@Override
	protected void onRestart() {
		// TODO Auto-generated method stub
		super.onRestart();
	}

	@Override
	protected void onResume() {
		// TODO Auto-generated method stub
		super.onResume();
	}

	@Override
	protected void onStart() {
		// TODO Auto-generated method stub
		super.onStart();
	}

	@Override
	protected void onStop() {
		// TODO Auto-generated method stub
		super.onStop();
	}
}
