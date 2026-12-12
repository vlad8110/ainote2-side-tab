package dev.vlad.ainote2sidetab;
import android.app.*;import android.content.*;import android.os.*;import android.view.*;import android.widget.*;import java.util.*;
/** Shared lifecycle for the floating launcher and the lock-screen handoff. */
public abstract class MenuActivity extends Activity {
 static final Set<MenuActivity> visibleCards=Collections.newSetFromMap(new IdentityHashMap<MenuActivity,Boolean>());
 static java.lang.ref.WeakReference<MenuActivity> activeMenu=new java.lang.ref.WeakReference<>(null);
 int dp(float value){return Math.round(getResources().getDisplayMetrics().density*value);}
 @Override public void onCreate(Bundle state){super.onCreate(state);MenuActivity old=activeMenu.get();if(old!=null&&old!=this)old.finish();activeMenu=new java.lang.ref.WeakReference<>(this);setFinishOnTouchOutside(true);getWindow().setWindowAnimations(0);}
 @Override protected void onStart(){super.onStart();visibleCards.add(this);EdgeTabService.cardsChanged();}
 @Override protected void onStop(){visibleCards.remove(this);EdgeTabService.cardsChanged();super.onStop();}
 @Override protected void onDestroy(){visibleCards.remove(this);if(activeMenu.get()==this)activeMenu.clear();EdgeTabService.cardsChanged();super.onDestroy();}
 @Override protected void onResume(){super.onResume();if(getSystemService(KeyguardManager.class).isKeyguardLocked()){finish();return;}showMenu();}
 @Override protected void onNewIntent(Intent intent){super.onNewIntent(intent);setIntent(intent);showMenu();}
 @Override public void setContentView(View view){TabletAppearance.apply(this,view);super.setContentView(view);}
 boolean launchable(String pkg){try{return getPackageManager().getApplicationInfo(pkg,0).enabled&&getPackageManager().getLaunchIntentForPackage(pkg)!=null;}catch(Exception e){return false;}}
 void launch(AppCatalog.Entry app){try{Intent target=getPackageManager().getLaunchIntentForPackage(app.pkg);if(target==null)throw new ActivityNotFoundException();startActivity(target.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));finish();overridePendingTransition(0,0);}catch(Exception e){Toast.makeText(this,"App is no longer available",Toast.LENGTH_SHORT).show();showMenu();}}
 static Intent homeIntent(){return new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);}
 void home(){try{startActivity(homeIntent());finish();overridePendingTransition(0,0);}catch(ActivityNotFoundException e){Toast.makeText(this,"Set a default Home app in Android Settings",Toast.LENGTH_LONG).show();}}
 abstract void showMenu();
}
