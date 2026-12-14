package com.google.android.material.circularreveal;

/** CircularRevealWidget.java */
public class CircularRevealWidget$CircularRevealProperty extends android.util.Property {
    public static final android.util.Property CIRCULAR_REVEAL;

    static {
        com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealProperty circularRevealProperty = new com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealProperty("circularReveal");
        CIRCULAR_REVEAL = circularRevealProperty;
    }

    private CircularRevealWidget$CircularRevealProperty(String text) {
        super(com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.class, text);
    }

    public com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo get(com.google.android.material.circularreveal.CircularRevealWidget circularRevealWidget) {
        return circularRevealWidget.getRevealInfo();
    }

    public Object get(Object object) {
        com.google.android.material.circularreveal.CircularRevealWidget circularRevealWidget = (com.google.android.material.circularreveal.CircularRevealWidget) object;
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo = this.get(circularRevealWidget);
        return revealInfo;
    }

    public void set(com.google.android.material.circularreveal.CircularRevealWidget circularRevealWidget, com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo) {
        circularRevealWidget.setRevealInfo(revealInfo);
    }

    public void set(Object object, Object object2) {
        com.google.android.material.circularreveal.CircularRevealWidget circularRevealWidget = (com.google.android.material.circularreveal.CircularRevealWidget) object;
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo = (com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) object2;
        this.set(circularRevealWidget, revealInfo);
    }
}
