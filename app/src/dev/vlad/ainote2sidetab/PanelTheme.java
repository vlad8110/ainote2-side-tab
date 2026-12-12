package dev.vlad.ainote2sidetab;

import android.content.Context;
import android.graphics.Color;

/** Shared e-ink palette. An absent preference deliberately selects white. */
final class PanelTheme {
 static boolean dark(Context context){return context.getSharedPreferences("appearance",0).getBoolean("dark-background",false);}
 static void setDark(Context context,boolean dark){context.getSharedPreferences("appearance",0).edit().putBoolean("dark-background",dark).apply();}
 static int background(Context context){return dark(context)?0xff181818:Color.WHITE;}
 static int foreground(Context context){return dark(context)?Color.WHITE:Color.BLACK;}
 static int pressed(Context context){return dark(context)?0xff404040:0xffdddddd;}
}
