package p167S4;

import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableIntegerValue;
import p131O4.AnimatablePathValue;
import p131O4.AnimatableScaleValue;
import p131O4.AnimatableSplitDimensionPathValue;
import p131O4.AnimatableTransform;
import p131O4.AnimatableValue;
import p176T4.JsonReader;
import p194V4.Keyframe;
import p194V4.ScaleXY;

/* JADX INFO: renamed from: S4.c, reason: use source file name */
/* JADX INFO: compiled from: AnimatableTransformParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatableTransformParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5283a = JsonReader.a.m6366a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f5284b = JsonReader.a.m6366a("k");

    /* JADX INFO: renamed from: a */
    public static boolean m6063a(AnimatablePathValue animatablePathValue) {
        return animatablePathValue == null || (animatablePathValue.mo4730l() && animatablePathValue.mo4732n().get(0).f5921b.equals(0.0f, 0.0f));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6064b(AnimatableValue<PointF, PointF> animatableValue) {
        return animatableValue == null || (!(animatableValue instanceof AnimatableSplitDimensionPathValue) && animatableValue.mo4730l() && animatableValue.mo4732n().get(0).f5921b.equals(0.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static boolean m6065c(AnimatableFloatValue animatableFloatValue) {
        return animatableFloatValue == null || (animatableFloatValue.mo4730l() && ((Float) ((Keyframe) animatableFloatValue.mo4732n().get(0)).f5921b).floatValue() == 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static boolean m6066d(AnimatableScaleValue animatableScaleValue) {
        return animatableScaleValue == null || (animatableScaleValue.mo4730l() && ((ScaleXY) ((Keyframe) animatableScaleValue.mo4732n().get(0)).f5921b).m6969a(1.0f, 1.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static boolean m6067e(AnimatableFloatValue animatableFloatValue) {
        return animatableFloatValue == null || (animatableFloatValue.mo4730l() && ((Float) ((Keyframe) animatableFloatValue.mo4732n().get(0)).f5921b).floatValue() == 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static boolean m6068f(AnimatableFloatValue animatableFloatValue) {
        return animatableFloatValue == null || (animatableFloatValue.mo4730l() && ((Float) ((Keyframe) animatableFloatValue.mo4732n().get(0)).f5921b).floatValue() == 0.0f);
    }

    /* JADX INFO: renamed from: g */
    public static AnimatableTransform m6069g(JsonReader jsonReader, LottieComposition lottieComposition) {
        boolean z9;
        boolean z10 = false;
        boolean z11 = jsonReader.mo6350J() == JsonReader.b.BEGIN_OBJECT;
        if (z11) {
            jsonReader.mo6360l();
        }
        AnimatableFloatValue animatableFloatValue = null;
        AnimatablePathValue animatablePathValueM6059a = null;
        AnimatableValue<PointF, PointF> animatableValueM6060b = null;
        AnimatableScaleValue animatableScaleValueM6079j = null;
        AnimatableFloatValue animatableFloatValueM6075f = null;
        AnimatableFloatValue animatableFloatValueM6075f2 = null;
        AnimatableIntegerValue animatableIntegerValueM6077h = null;
        AnimatableFloatValue animatableFloatValueM6075f3 = null;
        AnimatableFloatValue animatableFloatValueM6075f4 = null;
        while (jsonReader.mo6362o()) {
            switch (jsonReader.mo6353S(f5283a)) {
                case 0:
                    boolean z12 = z10;
                    jsonReader.mo6360l();
                    while (jsonReader.mo6362o()) {
                        if (jsonReader.mo6353S(f5284b) != 0) {
                            jsonReader.mo6354T();
                            jsonReader.mo6365w();
                        } else {
                            animatablePathValueM6059a = AnimatablePathValueParser.m6059a(jsonReader, lottieComposition);
                        }
                    }
                    jsonReader.mo6359j();
                    z10 = z12;
                    continue;
                case 1:
                    animatableValueM6060b = AnimatablePathValueParser.m6060b(jsonReader, lottieComposition);
                    continue;
                case 2:
                    animatableScaleValueM6079j = AnimatableValueParser.m6079j(jsonReader, lottieComposition);
                    continue;
                case 3:
                    lottieComposition.m12640a("Lottie doesn't support 3D layers.");
                    break;
                case 4:
                    break;
                case 5:
                    animatableIntegerValueM6077h = AnimatableValueParser.m6077h(jsonReader, lottieComposition);
                    continue;
                case 6:
                    animatableFloatValueM6075f3 = AnimatableValueParser.m6075f(jsonReader, lottieComposition, z10);
                    continue;
                case 7:
                    animatableFloatValueM6075f4 = AnimatableValueParser.m6075f(jsonReader, lottieComposition, z10);
                    continue;
                case 8:
                    animatableFloatValueM6075f = AnimatableValueParser.m6075f(jsonReader, lottieComposition, z10);
                    continue;
                case 9:
                    animatableFloatValueM6075f2 = AnimatableValueParser.m6075f(jsonReader, lottieComposition, z10);
                    continue;
                default:
                    jsonReader.mo6354T();
                    jsonReader.mo6365w();
                    continue;
            }
            AnimatableFloatValue animatableFloatValueM6075f5 = AnimatableValueParser.m6075f(jsonReader, lottieComposition, z10);
            if (animatableFloatValueM6075f5.mo4732n().isEmpty()) {
                animatableFloatValueM6075f5.mo4732n().add(new Keyframe(lottieComposition, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(lottieComposition.m12645f())));
            } else {
                if (((Keyframe) animatableFloatValueM6075f5.mo4732n().get(0)).f5921b == 0) {
                    z9 = false;
                    animatableFloatValueM6075f5.mo4732n().set(0, new Keyframe(lottieComposition, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(lottieComposition.m12645f())));
                }
                z10 = z9;
                animatableFloatValue = animatableFloatValueM6075f5;
            }
            z9 = false;
            z10 = z9;
            animatableFloatValue = animatableFloatValueM6075f5;
        }
        if (z11) {
            jsonReader.mo6359j();
        }
        AnimatablePathValue animatablePathValue = m6063a(animatablePathValueM6059a) ? null : animatablePathValueM6059a;
        AnimatableValue<PointF, PointF> animatableValue = m6064b(animatableValueM6060b) ? null : animatableValueM6060b;
        AnimatableFloatValue animatableFloatValue2 = m6065c(animatableFloatValue) ? null : animatableFloatValue;
        if (m6066d(animatableScaleValueM6079j)) {
            animatableScaleValueM6079j = null;
        }
        return new AnimatableTransform(animatablePathValue, animatableValue, animatableScaleValueM6079j, animatableFloatValue2, animatableIntegerValueM6077h, animatableFloatValueM6075f3, animatableFloatValueM6075f4, m6068f(animatableFloatValueM6075f) ? null : animatableFloatValueM6075f, m6067e(animatableFloatValueM6075f2) ? null : animatableFloatValueM6075f2);
    }
}
