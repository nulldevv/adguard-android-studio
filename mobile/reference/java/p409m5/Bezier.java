package p409m5;

import androidx.annotation.FloatRange;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m5.b, reason: use source file name */
/* JADX INFO: compiled from: Bezier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u00032\b\b\u0001\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n\u001aO\u0010\u0010\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u00032\b\b\u0001\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u00032\b\b\u0001\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u00032\b\b\u0001\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0013\u0010\n\u001aO\u0010\u0015\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u00032\b\b\u0001\u0010\r\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u00032\b\b\u0001\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, m34209d2 = {"Lm5/e;", "previousPoint", "currentPoint", "", "c", "(Lm5/e;Lm5/e;)F", "endPoint", "dX", "radiusVectorLength", DateTokenConverter.CONVERTER_KEY, "(Lm5/e;FF)Lm5/e;", "", "growth", "dY", "nextSlopeRatio", "currentSlopeRatio", "e", "(ZLm5/e;FFLjava/lang/Float;FF)Lm5/e;", "startPoint", "a", "prevSlopeRatio", "b", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class Bezier {
    /* JADX INFO: renamed from: a */
    public static final Points2 m35079a(Points2 startPoint, @FloatRange(from = 0.0d) float f10, @FloatRange(from = 0.0d) float f11) {
        Intrinsics3.m34267g(startPoint, "startPoint");
        return new Points2(startPoint.m35075a().floatValue() + _Ranges.m40821e(f11, f10 / 2), startPoint.m35076b().floatValue());
    }

    /* JADX INFO: renamed from: b */
    public static final Points2 m35080b(boolean z9, Points2 startPoint, @FloatRange(from = 0.0d) float f10, @FloatRange(from = 0.0d) float f11, Float f12, float f13, @FloatRange(from = 0.0d) float f14) {
        Intrinsics3.m34267g(startPoint, "startPoint");
        double dFloatValue = ((f12 != null ? f12.floatValue() : f13) + f13) / 2;
        float f15 = 1;
        double d10 = -1;
        float fSqrt = (float) Math.sqrt((float) Math.pow(((float) Math.pow(dFloatValue, 2)) + f15, d10));
        float fSqrt2 = (float) Math.sqrt((float) Math.pow(((float) Math.pow(dFloatValue, -2)) + f15, d10));
        return new Points2(startPoint.m35075a().floatValue() + _Ranges.m40821e(fSqrt * f14, f10), z9 ? startPoint.m35076b().floatValue() - _Ranges.m40821e(f14 * fSqrt2, Math.abs(f11)) : startPoint.m35076b().floatValue() + _Ranges.m40821e(f14 * fSqrt2, f11));
    }

    /* JADX INFO: renamed from: c */
    public static final float m35081c(Points2 previousPoint, Points2 currentPoint) {
        Intrinsics3.m34267g(previousPoint, "previousPoint");
        Intrinsics3.m34267g(currentPoint, "currentPoint");
        double d10 = 2;
        return ((float) Math.sqrt(((float) Math.pow(currentPoint.m35075a().floatValue() - previousPoint.m35075a().floatValue(), d10)) + ((float) Math.pow(currentPoint.m35076b().floatValue() - previousPoint.m35076b().floatValue(), d10)))) / 2;
    }

    /* JADX INFO: renamed from: d */
    public static final Points2 m35082d(Points2 endPoint, @FloatRange(from = 0.0d) float f10, @FloatRange(from = 0.0d) float f11) {
        Intrinsics3.m34267g(endPoint, "endPoint");
        return new Points2(endPoint.m35075a().floatValue() - _Ranges.m40821e(f11, f10 / 2), endPoint.m35076b().floatValue());
    }

    /* JADX INFO: renamed from: e */
    public static final Points2 m35083e(boolean z9, Points2 endPoint, @FloatRange(from = 0.0d) float f10, @FloatRange(from = 0.0d) float f11, Float f12, float f13, @FloatRange(from = 0.0d) float f14) {
        Intrinsics3.m34267g(endPoint, "endPoint");
        double dFloatValue = ((f12 != null ? f12.floatValue() : f13) + f13) / 2;
        float f15 = 1;
        double d10 = -1;
        float fSqrt = (float) Math.sqrt((float) Math.pow(((float) Math.pow(dFloatValue, 2)) + f15, d10));
        float fSqrt2 = (float) Math.sqrt((float) Math.pow(((float) Math.pow(dFloatValue, -2)) + f15, d10));
        return new Points2(endPoint.m35075a().floatValue() - _Ranges.m40821e(fSqrt * f14, f10), z9 ? endPoint.m35076b().floatValue() + _Ranges.m40821e(f14 * fSqrt2, Math.abs(f11)) : endPoint.m35076b().floatValue() - _Ranges.m40821e(f14 * fSqrt2, Math.abs(f11)));
    }
}
