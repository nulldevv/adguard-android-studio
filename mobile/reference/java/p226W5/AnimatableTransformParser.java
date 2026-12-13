package p226W5;

import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableIntegerValue;
import p186S5.AnimatablePathValue;
import p186S5.AnimatableScaleValue;
import p186S5.AnimatableSplitDimensionPathValue;
import p186S5.AnimatableTransform;
import p186S5.AnimatableValue;
import p236X5.JsonReader;
import p256Z5.Keyframe;
import p256Z5.ScaleXY;

/* JADX INFO: renamed from: W5.c, reason: use source file name */
/* JADX INFO: compiled from: AnimatableTransformParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatableTransformParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11764a = JsonReader.a.m13549a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f11765b = JsonReader.a.m13549a("k");

    /* JADX INFO: renamed from: a */
    public static boolean m13055a(AnimatablePathValue animatablePathValue) {
        return animatablePathValue == null || (animatablePathValue.mo10826l() && animatablePathValue.mo10828n().get(0).f12708b.equals(0.0f, 0.0f));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m13056b(AnimatableValue<PointF, PointF> animatableValue) {
        return animatableValue == null || (!(animatableValue instanceof AnimatableSplitDimensionPathValue) && animatableValue.mo10826l() && animatableValue.mo10828n().get(0).f12708b.equals(0.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static boolean m13057c(AnimatableFloatValue animatableFloatValue) {
        return animatableFloatValue == null || (animatableFloatValue.mo10826l() && ((Float) ((Keyframe) animatableFloatValue.mo10828n().get(0)).f12708b).floatValue() == 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static boolean m13058d(AnimatableScaleValue animatableScaleValue) {
        return animatableScaleValue == null || (animatableScaleValue.mo10826l() && ((ScaleXY) ((Keyframe) animatableScaleValue.mo10828n().get(0)).f12708b).m14081a(1.0f, 1.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static boolean m13059e(AnimatableFloatValue animatableFloatValue) {
        return animatableFloatValue == null || (animatableFloatValue.mo10826l() && ((Float) ((Keyframe) animatableFloatValue.mo10828n().get(0)).f12708b).floatValue() == 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static boolean m13060f(AnimatableFloatValue animatableFloatValue) {
        return animatableFloatValue == null || (animatableFloatValue.mo10826l() && ((Float) ((Keyframe) animatableFloatValue.mo10828n().get(0)).f12708b).floatValue() == 0.0f);
    }

    /* JADX INFO: renamed from: g */
    public static AnimatableTransform m13061g(JsonReader jsonReader, LottieComposition lottieComposition) {
        boolean z9;
        boolean z10 = false;
        boolean z11 = jsonReader.mo13533K() == JsonReader.b.BEGIN_OBJECT;
        if (z11) {
            jsonReader.mo13543m();
        }
        AnimatableFloatValue animatableFloatValue = null;
        AnimatablePathValue animatablePathValueM13051a = null;
        AnimatableValue<PointF, PointF> animatableValueM13052b = null;
        AnimatableScaleValue animatableScaleValueM13071j = null;
        AnimatableFloatValue animatableFloatValueM13067f = null;
        AnimatableFloatValue animatableFloatValueM13067f2 = null;
        AnimatableIntegerValue animatableIntegerValueM13069h = null;
        AnimatableFloatValue animatableFloatValueM13067f3 = null;
        AnimatableFloatValue animatableFloatValueM13067f4 = null;
        while (jsonReader.mo13545p()) {
            switch (jsonReader.mo13536R(f11764a)) {
                case 0:
                    boolean z12 = z10;
                    jsonReader.mo13543m();
                    while (jsonReader.mo13545p()) {
                        if (jsonReader.mo13536R(f11765b) != 0) {
                            jsonReader.mo13537X();
                            jsonReader.mo13548x();
                        } else {
                            animatablePathValueM13051a = AnimatablePathValueParser.m13051a(jsonReader, lottieComposition);
                        }
                    }
                    jsonReader.mo13541k();
                    z10 = z12;
                    continue;
                case 1:
                    animatableValueM13052b = AnimatablePathValueParser.m13052b(jsonReader, lottieComposition);
                    continue;
                case 2:
                    animatableScaleValueM13071j = AnimatableValueParser.m13071j(jsonReader, lottieComposition);
                    continue;
                case 3:
                    lottieComposition.m24618a("Lottie doesn't support 3D layers.");
                    break;
                case 4:
                    break;
                case 5:
                    animatableIntegerValueM13069h = AnimatableValueParser.m13069h(jsonReader, lottieComposition);
                    continue;
                case 6:
                    animatableFloatValueM13067f3 = AnimatableValueParser.m13067f(jsonReader, lottieComposition, z10);
                    continue;
                case 7:
                    animatableFloatValueM13067f4 = AnimatableValueParser.m13067f(jsonReader, lottieComposition, z10);
                    continue;
                case 8:
                    animatableFloatValueM13067f = AnimatableValueParser.m13067f(jsonReader, lottieComposition, z10);
                    continue;
                case 9:
                    animatableFloatValueM13067f2 = AnimatableValueParser.m13067f(jsonReader, lottieComposition, z10);
                    continue;
                default:
                    jsonReader.mo13537X();
                    jsonReader.mo13548x();
                    continue;
            }
            AnimatableFloatValue animatableFloatValueM13067f5 = AnimatableValueParser.m13067f(jsonReader, lottieComposition, z10);
            if (animatableFloatValueM13067f5.mo10828n().isEmpty()) {
                animatableFloatValueM13067f5.mo10828n().add(new Keyframe(lottieComposition, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(lottieComposition.m24623f())));
            } else {
                if (((Keyframe) animatableFloatValueM13067f5.mo10828n().get(0)).f12708b == 0) {
                    z9 = false;
                    animatableFloatValueM13067f5.mo10828n().set(0, new Keyframe(lottieComposition, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(lottieComposition.m24623f())));
                }
                z10 = z9;
                animatableFloatValue = animatableFloatValueM13067f5;
            }
            z9 = false;
            z10 = z9;
            animatableFloatValue = animatableFloatValueM13067f5;
        }
        if (z11) {
            jsonReader.mo13541k();
        }
        AnimatablePathValue animatablePathValue = m13055a(animatablePathValueM13051a) ? null : animatablePathValueM13051a;
        AnimatableValue<PointF, PointF> animatableValue = m13056b(animatableValueM13052b) ? null : animatableValueM13052b;
        AnimatableFloatValue animatableFloatValue2 = m13057c(animatableFloatValue) ? null : animatableFloatValue;
        if (m13058d(animatableScaleValueM13071j)) {
            animatableScaleValueM13071j = null;
        }
        return new AnimatableTransform(animatablePathValue, animatableValue, animatableScaleValueM13071j, animatableFloatValue2, animatableIntegerValueM13069h, animatableFloatValueM13067f3, animatableFloatValueM13067f4, m13060f(animatableFloatValueM13067f) ? null : animatableFloatValueM13067f, m13059e(animatableFloatValueM13067f2) ? null : animatableFloatValueM13067f2);
    }
}
