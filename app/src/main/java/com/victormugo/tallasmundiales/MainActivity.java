package com.victormugo.tallasmundiales;

import com.google.android.gms.ads.*;
import com.tjeannin.apprate.AppRate;

import android.os.Bundle;
import android.app.Activity;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;


public class MainActivity extends Activity {
	private AdView adView;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.main);
		
		// Buscar AdView como recurso y cargar una solicitud.
        adView = (AdView)this.findViewById(R.id.adView);
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);

		// Init AppRater.
		new AppRate(this)
				.setMinDaysUntilPrompt(0)
				.setMinLaunchesUntilPrompt(3)
				.setShowIfAppHasCrashed(false)
				.init();
	}

	@Override
	  public void onPause() {
	    adView.pause();
	    super.onPause();
	  }

	  @Override
	  public void onResume() {
	    super.onResume();
	    adView.resume();
	  }

	  @Override
	  public void onDestroy() {
	    adView.destroy();
	    super.onDestroy();
	  }

	@Override
	protected void onRestart() {
		// TODO Auto-generated method stub
		super.onRestart();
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
	
	public void zapatosHombre(View v) {
		Intent zapHombres = new Intent(this, zapatosHombre.class);
		MainActivity.this.startActivity(zapHombres);
	}
	
	public void zapatosMujer(View v) {
		Intent zapMujeres = new Intent(this, zapatosMujer.class);
		MainActivity.this.startActivity(zapMujeres);       
	}
	
	public void camisasHombre(View v) {
		Intent camisasHombre = new Intent(this, camisasHombre.class);
		MainActivity.this.startActivity(camisasHombre);       
	}
	
	public void ropaMujer(View v) {
		Intent ropaMujer = new Intent(this, ropaMujer.class);
		MainActivity.this.startActivity(ropaMujer);       
	}
	
	public void camisetasHombre(View v) {
		Intent camisetasHombre = new Intent(this, camisetasHombre.class);
		MainActivity.this.startActivity(camisetasHombre);       
	}
	
	public void vestidosMujer(View v) {
		Intent vestidosMujer = new Intent(this, vestidosMujer.class);
		MainActivity.this.startActivity(vestidosMujer);       
	}
	
	public void suetersHombre(View v) {
		Intent suetersHombre = new Intent(this, suetersHombre.class);
		MainActivity.this.startActivity(suetersHombre);       
	}
	
	public void suetersMujer(View v) {
		Intent suetersMujer = new Intent(this, suetersMujer.class);
		MainActivity.this.startActivity(suetersMujer);       
	}
	
	public void blusasMujer(View v) {
		Intent blusasMujer = new Intent(this, blusasMujer.class);
		MainActivity.this.startActivity(blusasMujer);       
	}
	
	public void trajesHombre(View v) {
		Intent trajesHombre = new Intent(this, trajesHombre.class);
		MainActivity.this.startActivity(trajesHombre);       
	}
	
	public void pantalonesHombre(View v) {
		Intent pantalonesHombre = new Intent(this, pantalonesHombre.class);
		MainActivity.this.startActivity(pantalonesHombre);       
	}
	
	public void ropaInteriorHombre(View v) {
		Intent ropaInteriorHombre = new Intent(this, ropaInteriorHombre.class);
		MainActivity.this.startActivity(ropaInteriorHombre);       
	}
	
	public void ropaInteriorMujer(View v) {
		Intent ropaInteriorMujer = new Intent(this, ropaInteriorMujer.class);
		MainActivity.this.startActivity(ropaInteriorMujer);       
	}
	
	public void calcetinesHombre(View v) {
		Intent calcetinesHombre = new Intent(this, calcetinesHombre.class);
		MainActivity.this.startActivity(calcetinesHombre);       
	}
	
	public void mediasMujer(View v) {
		Intent mediasMujer = new Intent(this, mediasMujer.class);
		MainActivity.this.startActivity(mediasMujer);       
	}
	
	public void corpinosMujer(View v) {
		Intent corpinosMujer = new Intent(this, corpinosMujer.class);
		MainActivity.this.startActivity(corpinosMujer);
	}
	
	public void sujetadorMujer(View v) {
		Intent sujetadorMujer = new Intent(this, sujetadorMujer.class);
		MainActivity.this.startActivity(sujetadorMujer);
	}
	
	public void jerseyHombre(View v) {
		Intent jerseyHombre = new Intent(this, jerseyHombre.class);
		MainActivity.this.startActivity(jerseyHombre);
	}
	
	public void trajesMujer(View v) {
		Intent trajesMujer = new Intent(this, trajesMujer.class);
		MainActivity.this.startActivity(trajesMujer);
	}
	
	public void sombrerosHombre(View v) {
		Intent sombrerosHombre = new Intent(this, sombrerosHombre.class);
		MainActivity.this.startActivity(sombrerosHombre);
	}
	
	public void sombrerosMujer(View v) {
		Intent sombrerosMujer = new Intent(this, sombrerosMujer.class);
		MainActivity.this.startActivity(sombrerosMujer);
	}
	
	public void chaquetasHombre(View v) {
		Intent chaquetasHombre = new Intent(this, chaquetasHombre.class);
		MainActivity.this.startActivity(chaquetasHombre);
	}
	
	public void chaquetasMujer(View v) {
		Intent chaquetasMujer = new Intent(this, chaquetasMujer.class);
		MainActivity.this.startActivity(chaquetasMujer);
	}
	
	public void anillos(View v) {
		Intent anillos = new Intent(this, anillos.class);
		MainActivity.this.startActivity(anillos);
	}
	
	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
	    MenuInflater inflater = getMenuInflater();
	    inflater.inflate(R.menu.menu, menu);
	    return true;
	}
	
	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
	    // Handle item selection
	    switch (item.getItemId()) {
	        case R.id.info:
	        	Intent intent = new Intent(this, AcercaDe.class); //Pantalla principal de la App
            	startActivity(intent);
	            return true;
	        default:
	            return super.onOptionsItemSelected(item);
	    }
	}
}
