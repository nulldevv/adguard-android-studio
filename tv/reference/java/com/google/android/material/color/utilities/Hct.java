package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class Hct {
    private int argb;
    private double chroma;
    private double hue;
    private double tone;

    private Hct(int i9) {
        setInternalState(i9);
    }

    public static Hct from(double d9, double d10, double d11) {
        return new Hct(HctSolver.solveToInt(d9, d10, d11));
    }

    public static Hct fromInt(int i9) {
        return new Hct(i9);
    }

    private void setInternalState(int i9) {
        this.argb = i9;
        Cam16 cam16FromInt = Cam16.fromInt(i9);
        this.hue = cam16FromInt.getHue();
        this.chroma = cam16FromInt.getChroma();
        this.tone = ColorUtils.lstarFromArgb(i9);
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

    public Hct inViewingConditions(ViewingConditions viewingConditions) {
        double[] dArrXyzInViewingConditions = Cam16.fromInt(toInt()).xyzInViewingConditions(viewingConditions, null);
        Cam16 cam16FromXyzInViewingConditions = Cam16.fromXyzInViewingConditions(dArrXyzInViewingConditions[0], dArrXyzInViewingConditions[1], dArrXyzInViewingConditions[2], ViewingConditions.DEFAULT);
        return from(cam16FromXyzInViewingConditions.getHue(), cam16FromXyzInViewingConditions.getChroma(), ColorUtils.lstarFromY(dArrXyzInViewingConditions[1]));
    }

    public void setChroma(double d9) {
        setInternalState(HctSolver.solveToInt(this.hue, d9, this.tone));
    }

    public void setHue(double d9) {
        setInternalState(HctSolver.solveToInt(d9, this.chroma, this.tone));
    }

    public void setTone(double d9) {
        setInternalState(HctSolver.solveToInt(this.hue, this.chroma, d9));
    }

    public int toInt() {
        return this.argb;
    }
}
