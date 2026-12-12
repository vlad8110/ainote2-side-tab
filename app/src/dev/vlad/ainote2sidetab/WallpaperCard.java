package dev.vlad.ainote2sidetab;
import android.content.Context;import android.graphics.*;import android.graphics.drawable.Drawable;
/** Opaque, flat panel with a high-contrast outline for e-ink. */
final class WallpaperCard extends Drawable {
 private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
 private final float radius,stroke;private final int background,border;
 WallpaperCard(Context c){float density=c.getResources().getDisplayMetrics().density;radius=24*density;stroke=2*density;background=PanelTheme.background(c);border=PanelTheme.foreground(c);}
 public void draw(Canvas canvas){RectF bounds=new RectF(getBounds());bounds.inset(stroke/2,stroke/2);paint.setStyle(Paint.Style.FILL);paint.setColor(background);canvas.drawRoundRect(bounds,radius,radius,paint);paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(stroke);paint.setColor(border);canvas.drawRoundRect(bounds,radius,radius,paint);}
 public void setAlpha(int alpha){}public void setColorFilter(ColorFilter filter){}public int getOpacity(){return PixelFormat.TRANSLUCENT;}
}
