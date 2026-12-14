package com.google.android.material.circularreveal;

/** CircularRevealWidget.java */
public interface CircularRevealWidget extends com.google.android.material.circularreveal.CircularRevealHelper$Delegate {
    void buildCircularRevealCache();

    void destroyCircularRevealCache();

    void draw(android.graphics.Canvas canvas);

    android.graphics.drawable.Drawable getCircularRevealOverlayDrawable();

    int getCircularRevealScrimColor();

    com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo getRevealInfo();

    boolean isOpaque();

    void setCircularRevealOverlayDrawable(android.graphics.drawable.Drawable drawable);

    void setCircularRevealScrimColor(int value);

    void setRevealInfo(com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo);
}
