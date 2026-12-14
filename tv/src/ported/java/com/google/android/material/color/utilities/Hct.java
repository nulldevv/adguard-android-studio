package com.google.android.material.color.utilities;

/** Hct.java */
public final class Hct {
    private int argb;
    private double chroma;
    private double hue;
    private double tone;

    private Hct(int value) {
        this.setInternalState(value);
    }

    public static com.google.android.material.color.utilities.Hct from(double value, double value2, double value3) {
        int value4 = com.google.android.material.color.utilities.HctSolver.solveToInt(value, value2, value3);
        return new com.google.android.material.color.utilities.Hct(value4);
    }

    public static com.google.android.material.color.utilities.Hct fromInt(int value) {
        return new com.google.android.material.color.utilities.Hct(value);
    }

    private void setInternalState(int value) {
        this.argb = value;
        com.google.android.material.color.utilities.Cam16 cam16 = com.google.android.material.color.utilities.Cam16.fromInt(value);
        double value2 = cam16.getHue();
        this.hue = value2;
        double value3 = cam16.getChroma();
        this.chroma = value3;
        double value4 = com.google.android.material.color.utilities.ColorUtils.lstarFromArgb(value);
        this.tone = value4;
    }

    public double getChroma() {
        return this.chroma;
    }

    public double getHue() {
        return this.hue;
    }

    public double getTone() {
        return this.tone;
    }

    public com.google.android.material.color.utilities.Hct inViewingConditions(com.google.android.material.color.utilities.ViewingConditions viewingConditions) {
        int value = this.toInt();
        com.google.android.material.color.utilities.Cam16 cam16 = com.google.android.material.color.utilities.Cam16.fromInt(value);
        double[] array = cam16.xyzInViewingConditions(viewingConditions, (double[]) null);
        double value2 = array[0];
        double value3 = array[1];
        double value4 = array[2];
        com.google.android.material.color.utilities.ViewingConditions viewingConditions2 = com.google.android.material.color.utilities.ViewingConditions.DEFAULT;
        com.google.android.material.color.utilities.Cam16 cam162 = com.google.android.material.color.utilities.Cam16.fromXyzInViewingConditions(value2, value3, value4, viewingConditions2);
        double value5 = cam162.getHue();
        double value6 = cam162.getChroma();
        double value7 = array[1];
        double value8 = com.google.android.material.color.utilities.ColorUtils.lstarFromY(value7);
        return com.google.android.material.color.utilities.Hct.from(value5, value6, value8);
    }

    public void setChroma(double value) {
        double value2 = this.hue;
        double value3 = this.tone;
        int value4 = com.google.android.material.color.utilities.HctSolver.solveToInt(value2, value, value3);
        this.setInternalState(value4);
    }

    public void setHue(double value) {
        double value2 = this.chroma;
        double value3 = this.tone;
        int value4 = com.google.android.material.color.utilities.HctSolver.solveToInt(value, value2, value3);
        this.setInternalState(value4);
    }

    public void setTone(double value) {
        double value2 = this.hue;
        double value3 = this.chroma;
        int value4 = com.google.android.material.color.utilities.HctSolver.solveToInt(value2, value3, value);
        this.setInternalState(value4);
    }

    public int toInt() {
        return this.argb;
    }
}
