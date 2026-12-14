package com.google.android.material.circularreveal;

/** CircularRevealWidget.java */
public class CircularRevealWidget$CircularRevealScrimColorProperty extends android.util.Property {
    public static final android.util.Property CIRCULAR_REVEAL_SCRIM_COLOR;

    static {
        com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealScrimColorProperty circularRevealScrimColorProperty = new com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealScrimColorProperty("circularRevealScrimColor");
        CIRCULAR_REVEAL_SCRIM_COLOR = circularRevealScrimColorProperty;
    }

    private CircularRevealWidget$CircularRevealScrimColorProperty(String text) {
        super(Integer.class, text);
    }

    public Integer get(com.google.android.material.circularreveal.CircularRevealWidget circularRevealWidget) {
        int value = circularRevealWidget.getCircularRevealScrimColor();
        return Integer.valueOf(value);
    }

    public Object get(Object object) {
        com.google.android.material.circularreveal.CircularRevealWidget circularRevealWidget = (com.google.android.material.circularreveal.CircularRevealWidget) object;
        Integer integer = this.get(circularRevealWidget);
        return integer;
    }

    public void set(com.google.android.material.circularreveal.CircularRevealWidget circularRevealWidget, Integer integer) {
        int value = integer.intValue();
        circularRevealWidget.setCircularRevealScrimColor(value);
    }

    public void set(Object object, Object object2) {
        com.google.android.material.circularreveal.CircularRevealWidget circularRevealWidget = (com.google.android.material.circularreveal.CircularRevealWidget) object;
        Integer integer = (Integer) object2;
        this.set(circularRevealWidget, integer);
    }
}
