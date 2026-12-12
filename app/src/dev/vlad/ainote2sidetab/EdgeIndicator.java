package dev.vlad.ainote2sidetab;
import android.graphics.*;
/** Fixed, monochrome handle; this device edition does not read notifications. */
final class EdgeIndicator {static void draw(Canvas canvas,float width,float height,float density,boolean unused){Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);RectF body=new RectF(width-16*density,0,width+10*density,height);p.setColor(Color.WHITE);canvas.drawRoundRect(body,10*density,10*density,p);p.setColor(Color.BLACK);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(density);canvas.drawRoundRect(body,10*density,10*density,p);p.setColor(0xff888888);p.setStrokeWidth(density);p.setStrokeCap(Paint.Cap.ROUND);canvas.drawLine(width-9*density,16*density,width-9*density,height-16*density,p);}}
