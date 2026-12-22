package com.example.mojaapp;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.webkit.*;
import android.view.Gravity;
import android.widget.FrameLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
  WebView w; ValueCallback<Uri[]> cb;
  @Override protected void onCreate(Bundle b){
    super.onCreate(b);
    if(Build.VERSION.SDK_INT>=21) getWindow().setStatusBarColor(-16777216);
    
    w=new WebView(this);
    FrameLayout root=new FrameLayout(this);
    root.addView(w,new FrameLayout.LayoutParams(-1,-1));
    TextView wm=new TextView(this);
    wm.setText("Generated to apk by TappTechnical"); wm.setTextSize(10); wm.setTextColor(Color.WHITE);
    wm.setBackgroundColor(0x99000000); wm.setPadding(12,4,12,4); wm.setClickable(false);
    root.addView(wm,new FrameLayout.LayoutParams(-2,-2,Gravity.BOTTOM|Gravity.END));
    setContentView(root);
    
    WebSettings s=w.getSettings();
    s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(true);
    s.setAllowFileAccessFromFileURLs(true); s.setAllowUniversalAccessFromFileURLs(true);
    s.setMediaPlaybackRequiresUserGesture(false); s.setGeolocationEnabled(true);
    w.setWebViewClient(new WebViewClient(){
      @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r){
        Uri u=r.getUrl(); String sc=u.getScheme();
        if(true && sc!=null && sc.startsWith("http")){ startActivity(new Intent(Intent.ACTION_VIEW,u)); return true; }
        return false;
      }
    });
    w.setWebChromeClient(new WebChromeClient(){
      @Override public void onPermissionRequest(final PermissionRequest r){
        runOnUiThread(new Runnable(){ public void run(){ r.grant(r.getResources()); }});
      }
      @Override public void onGeolocationPermissionsShowPrompt(String o, GeolocationPermissions.Callback c){ c.invoke(o,true,false); }
      @Override public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> c, FileChooserParams p){
        cb=c; try{ startActivityForResult(p.createIntent(),1); }catch(Exception e){ cb=null; return false; } return true;
      }
    });
    
    w.loadUrl("file:///android_asset/konwerter-offline.html");
  }
  @Override protected void onActivityResult(int q,int r,Intent d){
    if(q==1&&cb!=null){ cb.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(r,d)); cb=null; }
  }
  void hideBars(){
    getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE|View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
  }
  @Override public void onWindowFocusChanged(boolean f){ super.onWindowFocusChanged(f);  }
  @Override public void onBackPressed(){ if(w.canGoBack()) w.goBack(); else super.onBackPressed(); }
  @Override protected void onPause(){ super.onPause(); w.onPause(); }
  @Override protected void onResume(){ super.onResume(); w.onResume(); }
}
