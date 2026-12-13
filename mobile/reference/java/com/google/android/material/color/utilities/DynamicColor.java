package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import java.util.HashMap;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class DynamicColor {
    public final Function<DynamicScheme, DynamicColor> background;
    public final Function<DynamicScheme, Double> chroma;
    private final HashMap<DynamicScheme, Hct> hctCache = new HashMap<>();
    public final Function<DynamicScheme, Double> hue;
    public final Function<DynamicScheme, Double> opacity;
    public final Function<DynamicScheme, Double> tone;
    public final Function<DynamicScheme, ToneDeltaConstraint> toneDeltaConstraint;
    public final Function<DynamicScheme, Double> toneMaxContrast;
    public final Function<DynamicScheme, Double> toneMinContrast;

    /* JADX INFO: renamed from: com.google.android.material.color.utilities.DynamicColor$1 */
    public static /* synthetic */ class C73021 {

        /* JADX INFO: renamed from: $SwitchMap$com$google$android$material$color$utilities$TonePolarity */
        static final /* synthetic */ int[] f26003x2c744fd;

        static {
            int[] iArr = new int[TonePolarity.values().length];
            f26003x2c744fd = iArr;
            try {
                iArr[TonePolarity.DARKER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26003x2c744fd[TonePolarity.LIGHTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26003x2c744fd[TonePolarity.NO_PREFERENCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public DynamicColor(Function<DynamicScheme, Double> function, Function<DynamicScheme, Double> function2, Function<DynamicScheme, Double> function3, Function<DynamicScheme, Double> function4, Function<DynamicScheme, DynamicColor> function5, Function<DynamicScheme, Double> function6, Function<DynamicScheme, Double> function7, Function<DynamicScheme, ToneDeltaConstraint> function8) {
        this.hue = function;
        this.chroma = function2;
        this.tone = function3;
        this.opacity = function4;
        this.background = function5;
        this.toneMinContrast = function6;
        this.toneMaxContrast = function7;
        this.toneDeltaConstraint = function8;
    }

    public static double calculateDynamicTone(DynamicScheme dynamicScheme, Function<DynamicScheme, Double> function, Function<DynamicColor, Double> function2, BiFunction<Double, Double, Double> biFunction, Function<DynamicScheme, DynamicColor> function3, Function<DynamicScheme, ToneDeltaConstraint> function4, Function<Double, Double> function5, Function<Double, Double> function6) {
        double dDoubleValue = function.apply(dynamicScheme).doubleValue();
        DynamicColor dynamicColorApply = function3 == null ? null : function3.apply(dynamicScheme);
        if (dynamicColorApply == null) {
            return dDoubleValue;
        }
        double dRatioOfTones = Contrast.ratioOfTones(dDoubleValue, dynamicColorApply.tone.apply(dynamicScheme).doubleValue());
        Double dApply = function2.apply(dynamicColorApply);
        double dDoubleValue2 = dApply.doubleValue();
        double dDoubleValue3 = biFunction.apply(Double.valueOf(dRatioOfTones), dApply).doubleValue();
        double dRatioOfTones2 = Contrast.ratioOfTones(dDoubleValue2, dDoubleValue3);
        double dDoubleValue4 = 1.0d;
        if (function5 != null && function5.apply(Double.valueOf(dRatioOfTones)) != null) {
            dDoubleValue4 = function5.apply(Double.valueOf(dRatioOfTones)).doubleValue();
        }
        double dClampDouble = MathUtils.clampDouble(dDoubleValue4, (function6 == null || function6.apply(Double.valueOf(dRatioOfTones)) == null) ? 21.0d : function6.apply(Double.valueOf(dRatioOfTones)).doubleValue(), dRatioOfTones2);
        if (dClampDouble != dRatioOfTones2) {
            dDoubleValue3 = contrastingTone(dDoubleValue2, dClampDouble);
        }
        Function<DynamicScheme, DynamicColor> function7 = dynamicColorApply.background;
        return ensureToneDelta((function7 == null || function7.apply(dynamicScheme) == null) ? enableLightForeground(dDoubleValue3) : dDoubleValue3, dDoubleValue, dynamicScheme, function4, function2);
    }

    public static double contrastingTone(double d10, double d11) {
        double dLighterUnsafe = Contrast.lighterUnsafe(d10, d11);
        double dDarkerUnsafe = Contrast.darkerUnsafe(d10, d11);
        double dRatioOfTones = Contrast.ratioOfTones(dLighterUnsafe, d10);
        double dRatioOfTones2 = Contrast.ratioOfTones(dDarkerUnsafe, d10);
        if (tonePrefersLightForeground(d10)) {
            return (dRatioOfTones >= d11 || dRatioOfTones >= dRatioOfTones2 || ((Math.abs(dRatioOfTones - dRatioOfTones2) > 0.1d ? 1 : (Math.abs(dRatioOfTones - dRatioOfTones2) == 0.1d ? 0 : -1)) < 0 && (dRatioOfTones > d11 ? 1 : (dRatioOfTones == d11 ? 0 : -1)) < 0 && (dRatioOfTones2 > d11 ? 1 : (dRatioOfTones2 == d11 ? 0 : -1)) < 0)) ? dLighterUnsafe : dDarkerUnsafe;
        }
        return (dRatioOfTones2 >= d11 || dRatioOfTones2 >= dRatioOfTones) ? dDarkerUnsafe : dLighterUnsafe;
    }

    public static double enableLightForeground(double d10) {
        if (!tonePrefersLightForeground(d10) || toneAllowsLightForeground(d10)) {
            return d10;
        }
        return 49.0d;
    }

    public static double ensureToneDelta(double d10, double d11, DynamicScheme dynamicScheme, Function<DynamicScheme, ToneDeltaConstraint> function, Function<DynamicColor, Double> function2) {
        ToneDeltaConstraint toneDeltaConstraintApply = function == null ? null : function.apply(dynamicScheme);
        if (toneDeltaConstraintApply == null) {
            return d10;
        }
        double d12 = toneDeltaConstraintApply.delta;
        double dDoubleValue = function2.apply(toneDeltaConstraintApply.keepAway).doubleValue();
        double dAbs = Math.abs(d10 - dDoubleValue);
        if (dAbs >= d12) {
            return d10;
        }
        int i10 = C73021.f26003x2c744fd[toneDeltaConstraintApply.keepAwayPolarity.ordinal()];
        if (i10 == 1) {
            return MathUtils.clampDouble(0.0d, 100.0d, dDoubleValue + d12);
        }
        if (i10 == 2) {
            return MathUtils.clampDouble(0.0d, 100.0d, dDoubleValue - d12);
        }
        if (i10 != 3) {
            return d10;
        }
        boolean z9 = d11 > toneDeltaConstraintApply.keepAway.tone.apply(dynamicScheme).doubleValue();
        double dAbs2 = Math.abs(dAbs - d12);
        return (!z9 ? d10 < dAbs2 : d10 + dAbs2 <= 100.0d) ? d10 - dAbs2 : d10 + dAbs2;
    }

    public static DynamicColor fromArgb(int i10) {
        final Hct hctFromInt = Hct.fromInt(i10);
        final TonalPalette tonalPaletteFromInt = TonalPalette.fromInt(i10);
        return fromPalette(new Function() { // from class: com.google.android.material.color.utilities.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DynamicColor.lambda$fromArgb$0(tonalPaletteFromInt, (DynamicScheme) obj);
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.e
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DynamicColor.lambda$fromArgb$1(hctFromInt, (DynamicScheme) obj);
            }
        });
    }

    public static DynamicColor fromPalette(Function<DynamicScheme, TonalPalette> function, Function<DynamicScheme, Double> function2) {
        return fromPalette(function, function2, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$fromArgb$1(Hct hct, DynamicScheme dynamicScheme) {
        return Double.valueOf(hct.getTone());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TonalPalette lambda$fromArgb$2(int i10, DynamicScheme dynamicScheme) {
        return TonalPalette.fromInt(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TonalPalette lambda$fromArgb$3(int i10, DynamicScheme dynamicScheme) {
        return TonalPalette.fromInt(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TonalPalette lambda$fromArgb$4(int i10, DynamicScheme dynamicScheme) {
        return TonalPalette.fromInt(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$fromPalette$5(Function function, DynamicScheme dynamicScheme) {
        return Double.valueOf(((TonalPalette) function.apply(dynamicScheme)).getHue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$fromPalette$6(Function function, DynamicScheme dynamicScheme) {
        return Double.valueOf(((TonalPalette) function.apply(dynamicScheme)).getChroma());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$fromPalette$7(Function function, Function function2, Function function3, DynamicScheme dynamicScheme) {
        return Double.valueOf(toneMinContrastDefault(function, function2, dynamicScheme, function3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$fromPalette$8(Function function, Function function2, Function function3, DynamicScheme dynamicScheme) {
        return Double.valueOf(toneMaxContrastDefault(function, function2, dynamicScheme, function3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$getTone$10(double d10, Double d11, Double d12) {
        return Double.valueOf(d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$getTone$12(double d10, Double d11) {
        return Double.valueOf(d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$getTone$13(double d10, Double d11) {
        return Double.valueOf(d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$getTone$9(DynamicScheme dynamicScheme, DynamicColor dynamicColor) {
        return Double.valueOf(dynamicColor.getTone(dynamicScheme));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$toneMaxContrastDefault$17(DynamicScheme dynamicScheme, DynamicColor dynamicColor) {
        return dynamicColor.toneMaxContrast.apply(dynamicScheme);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$toneMaxContrastDefault$18(Function function, DynamicScheme dynamicScheme, Double d10, Double d11) {
        return (function == null || function.apply(dynamicScheme) == null || ((DynamicColor) function.apply(dynamicScheme)).background == null || ((DynamicColor) function.apply(dynamicScheme)).background.apply(dynamicScheme) == null) ? Double.valueOf(contrastingTone(d11.doubleValue(), Math.max(7.0d, d10.doubleValue()))) : Double.valueOf(contrastingTone(d11.doubleValue(), 7.0d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$toneMinContrastDefault$14(DynamicScheme dynamicScheme, DynamicColor dynamicColor) {
        return dynamicColor.toneMinContrast.apply(dynamicScheme);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$toneMinContrastDefault$15(Function function, DynamicScheme dynamicScheme, Function function2, Double d10, Double d11) {
        double dDoubleValue = ((Double) function.apply(dynamicScheme)).doubleValue();
        if (d10.doubleValue() >= 7.0d) {
            dDoubleValue = contrastingTone(d11.doubleValue(), 4.5d);
        } else if (d10.doubleValue() >= 3.0d) {
            dDoubleValue = contrastingTone(d11.doubleValue(), 3.0d);
        } else if (function2 != null && function2.apply(dynamicScheme) != null && ((DynamicColor) function2.apply(dynamicScheme)).background != null && ((DynamicColor) function2.apply(dynamicScheme)).background.apply(dynamicScheme) != null) {
            dDoubleValue = contrastingTone(d11.doubleValue(), d10.doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    public static boolean toneAllowsLightForeground(double d10) {
        return Math.round(d10) <= 49;
    }

    public static double toneMaxContrastDefault(Function<DynamicScheme, Double> function, final Function<DynamicScheme, DynamicColor> function2, final DynamicScheme dynamicScheme, Function<DynamicScheme, ToneDeltaConstraint> function3) {
        return calculateDynamicTone(dynamicScheme, function, new Function() { // from class: com.google.android.material.color.utilities.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DynamicColor.lambda$toneMaxContrastDefault$17(dynamicScheme, (DynamicColor) obj);
            }
        }, new BiFunction() { // from class: com.google.android.material.color.utilities.g
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return DynamicColor.lambda$toneMaxContrastDefault$18(function2, dynamicScheme, (Double) obj, (Double) obj2);
            }
        }, function2, function3, null, null);
    }

    public static double toneMinContrastDefault(final Function<DynamicScheme, Double> function, final Function<DynamicScheme, DynamicColor> function2, final DynamicScheme dynamicScheme, Function<DynamicScheme, ToneDeltaConstraint> function3) {
        return calculateDynamicTone(dynamicScheme, function, new Function() { // from class: com.google.android.material.color.utilities.h
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DynamicColor.lambda$toneMinContrastDefault$14(dynamicScheme, (DynamicColor) obj);
            }
        }, new BiFunction() { // from class: com.google.android.material.color.utilities.i
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return DynamicColor.lambda$toneMinContrastDefault$15(function, dynamicScheme, function2, (Double) obj, (Double) obj2);
            }
        }, function2, function3, null, new Function() { // from class: com.google.android.material.color.utilities.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DynamicColor.lambda$toneMinContrastDefault$16((Double) obj);
            }
        });
    }

    public static boolean tonePrefersLightForeground(double d10) {
        return Math.round(d10) <= 60;
    }

    public int getArgb(DynamicScheme dynamicScheme) {
        int i10 = getHct(dynamicScheme).toInt();
        Function<DynamicScheme, Double> function = this.opacity;
        if (function == null) {
            return i10;
        }
        return (MathUtils.clampInt(0, 255, (int) Math.round(function.apply(dynamicScheme).doubleValue() * 255.0d)) << 24) | (i10 & ViewCompat.MEASURED_SIZE_MASK);
    }

    public Hct getHct(DynamicScheme dynamicScheme) {
        Hct hct = this.hctCache.get(dynamicScheme);
        if (hct != null) {
            return hct;
        }
        Hct hctFrom = Hct.from(this.hue.apply(dynamicScheme).doubleValue(), this.chroma.apply(dynamicScheme).doubleValue(), getTone(dynamicScheme));
        if (this.hctCache.size() > 4) {
            this.hctCache.clear();
        }
        this.hctCache.put(dynamicScheme, hctFrom);
        return hctFrom;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c9 A[PHI: r11
  0x00c9: PHI (r11v1 double) = (r11v0 double), (r11v4 double) binds: [B:19:0x0055, B:33:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    public double getTone(final DynamicScheme dynamicScheme) {
        final double dRatioOfTones;
        final double dDoubleValue = this.tone.apply(dynamicScheme).doubleValue();
        double d10 = dynamicScheme.contrastLevel;
        boolean z9 = false;
        boolean z10 = d10 < 0.0d;
        if (d10 != 0.0d) {
            double dDoubleValue2 = this.tone.apply(dynamicScheme).doubleValue();
            dDoubleValue = dDoubleValue2 + (((z10 ? this.toneMinContrast : this.toneMaxContrast).apply(dynamicScheme).doubleValue() - dDoubleValue2) * Math.abs(dynamicScheme.contrastLevel));
        }
        Function<DynamicScheme, DynamicColor> function = this.background;
        final DynamicColor dynamicColorApply = function == null ? null : function.apply(dynamicScheme);
        final double dMin = 1.0d;
        if (dynamicColorApply == null) {
            dRatioOfTones = 21.0d;
        } else {
            Function<DynamicScheme, DynamicColor> function2 = dynamicColorApply.background;
            if (function2 != null && function2.apply(dynamicScheme) != null) {
                z9 = true;
            }
            dRatioOfTones = Contrast.ratioOfTones(this.tone.apply(dynamicScheme).doubleValue(), dynamicColorApply.tone.apply(dynamicScheme).doubleValue());
            if (z10) {
                double dRatioOfTones2 = Contrast.ratioOfTones(this.toneMinContrast.apply(dynamicScheme).doubleValue(), dynamicColorApply.toneMinContrast.apply(dynamicScheme).doubleValue());
                if (z9) {
                    dMin = dRatioOfTones2;
                }
            } else {
                double dRatioOfTones3 = Contrast.ratioOfTones(this.toneMaxContrast.apply(dynamicScheme).doubleValue(), dynamicColorApply.toneMaxContrast.apply(dynamicScheme).doubleValue());
                dMin = z9 ? Math.min(dRatioOfTones3, dRatioOfTones) : 1.0d;
                if (z9) {
                    dRatioOfTones = Math.max(dRatioOfTones3, dRatioOfTones);
                } else {
                    dRatioOfTones = 21.0d;
                }
            }
        }
        return calculateDynamicTone(dynamicScheme, this.tone, new Function() { // from class: com.google.android.material.color.utilities.l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DynamicColor.lambda$getTone$9(dynamicScheme, (DynamicColor) obj);
            }
        }, new BiFunction() { // from class: com.google.android.material.color.utilities.m
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return DynamicColor.lambda$getTone$10(dDoubleValue, (Double) obj, (Double) obj2);
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.n
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DynamicColor.lambda$getTone$11(this.f26036a, (DynamicScheme) obj);
            }
        }, this.toneDeltaConstraint, new Function() { // from class: com.google.android.material.color.utilities.o
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DynamicColor.lambda$getTone$12(dMin, (Double) obj);
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.p
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DynamicColor.lambda$getTone$13(dRatioOfTones, (Double) obj);
            }
        });
    }

    public static DynamicColor fromPalette(Function<DynamicScheme, TonalPalette> function, Function<DynamicScheme, Double> function2, Function<DynamicScheme, DynamicColor> function3) {
        return fromPalette(function, function2, function3, null);
    }

    public static DynamicColor fromPalette(final Function<DynamicScheme, TonalPalette> function, final Function<DynamicScheme, Double> function2, final Function<DynamicScheme, DynamicColor> function3, final Function<DynamicScheme, ToneDeltaConstraint> function4) {
        return new DynamicColor(new Function() { // from class: com.google.android.material.color.utilities.r
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DynamicColor.lambda$fromPalette$5(function, (DynamicScheme) obj);
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.s
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DynamicColor.lambda$fromPalette$6(function, (DynamicScheme) obj);
            }
        }, function2, null, function3, new Function() { // from class: com.google.android.material.color.utilities.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DynamicColor.lambda$fromPalette$7(function2, function3, function4, (DynamicScheme) obj);
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DynamicColor.lambda$fromPalette$8(function2, function3, function4, (DynamicScheme) obj);
            }
        }, function4);
    }

    public static DynamicColor fromArgb(final int i10, Function<DynamicScheme, Double> function) {
        return fromPalette(new Function() { // from class: com.google.android.material.color.utilities.k
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DynamicColor.lambda$fromArgb$2(i10, (DynamicScheme) obj);
            }
        }, function);
    }

    public static DynamicColor fromArgb(final int i10, Function<DynamicScheme, Double> function, Function<DynamicScheme, DynamicColor> function2) {
        return fromPalette(new Function() { // from class: com.google.android.material.color.utilities.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DynamicColor.lambda$fromArgb$3(i10, (DynamicScheme) obj);
            }
        }, function, function2);
    }

    public static DynamicColor fromArgb(final int i10, Function<DynamicScheme, Double> function, Function<DynamicScheme, DynamicColor> function2, Function<DynamicScheme, ToneDeltaConstraint> function3) {
        return fromPalette(new Function() { // from class: com.google.android.material.color.utilities.q
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DynamicColor.lambda$fromArgb$4(i10, (DynamicScheme) obj);
            }
        }, function, function2, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$toneMinContrastDefault$16(Double d10) {
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TonalPalette lambda$fromArgb$0(TonalPalette tonalPalette, DynamicScheme dynamicScheme) {
        return tonalPalette;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$getTone$11(DynamicColor dynamicColor, DynamicScheme dynamicScheme) {
        return dynamicColor;
    }
}
