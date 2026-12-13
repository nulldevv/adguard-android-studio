package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class TonalPalette {
    Map<Integer, Integer> cache = new HashMap();
    double chroma;
    double hue;

    private TonalPalette(double d9, double d10) {
        this.hue = d9;
        this.chroma = d10;
    }

    public static final TonalPalette fromHct(Hct hct) {
        return fromHueAndChroma(hct.getHue(), hct.getChroma());
    }

    public static final TonalPalette fromHueAndChroma(double d9, double d10) {
        return new TonalPalette(d9, d10);
    }

    public static final TonalPalette fromInt(int i9) {
        return fromHct(Hct.fromInt(i9));
    }

    public double getChroma() {
        return this.chroma;
    }

    public Hct getHct(double d9) {
        return Hct.from(this.hue, this.chroma, d9);
    }

    public double getHue() {
        return this.hue;
    }

    public int tone(int i9) {
        Integer numValueOf = this.cache.get(Integer.valueOf(i9));
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(Hct.from(this.hue, this.chroma, i9).toInt());
            this.cache.put(Integer.valueOf(i9), numValueOf);
        }
        return numValueOf.intValue();
    }
}
