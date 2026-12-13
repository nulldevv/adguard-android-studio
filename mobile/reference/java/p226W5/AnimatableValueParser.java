package p226W5;

import com.airbnb.lottie.LottieComposition;
import java.util.List;
import p186S5.AnimatableColorValue;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableGradientColorValue;
import p186S5.AnimatableIntegerValue;
import p186S5.AnimatablePointValue;
import p186S5.AnimatableScaleValue;
import p186S5.AnimatableShapeValue;
import p186S5.AnimatableTextFrame;
import p236X5.JsonReader;
import p246Y5.Utils2;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: W5.d, reason: use source file name */
/* JADX INFO: compiled from: AnimatableValueParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatableValueParser {
    /* JADX INFO: renamed from: a */
    public static <T> List<Keyframe<T>> m13062a(JsonReader jsonReader, float f10, LottieComposition lottieComposition, ValueParser<T> valueParser) {
        return KeyframesParser.m13112a(jsonReader, lottieComposition, f10, valueParser, false);
    }

    /* JADX INFO: renamed from: b */
    public static <T> List<Keyframe<T>> m13063b(JsonReader jsonReader, LottieComposition lottieComposition, ValueParser<T> valueParser) {
        return KeyframesParser.m13112a(jsonReader, lottieComposition, 1.0f, valueParser, false);
    }

    /* JADX INFO: renamed from: c */
    public static AnimatableColorValue m13064c(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatableColorValue(m13063b(jsonReader, lottieComposition, ColorParser.f11769a));
    }

    /* JADX INFO: renamed from: d */
    public static AnimatableTextFrame m13065d(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatableTextFrame(m13063b(jsonReader, lottieComposition, DocumentDataParser.f11771a));
    }

    /* JADX INFO: renamed from: e */
    public static AnimatableFloatValue m13066e(JsonReader jsonReader, LottieComposition lottieComposition) {
        return m13067f(jsonReader, lottieComposition, true);
    }

    /* JADX INFO: renamed from: f */
    public static AnimatableFloatValue m13067f(JsonReader jsonReader, LottieComposition lottieComposition, boolean z9) {
        return new AnimatableFloatValue(m13062a(jsonReader, z9 ? Utils2.m13865e() : 1.0f, lottieComposition, FloatParser.f11785a));
    }

    /* JADX INFO: renamed from: g */
    public static AnimatableGradientColorValue m13068g(JsonReader jsonReader, LottieComposition lottieComposition, int i10) {
        return new AnimatableGradientColorValue(m13063b(jsonReader, lottieComposition, new GradientColorParser(i10)));
    }

    /* JADX INFO: renamed from: h */
    public static AnimatableIntegerValue m13069h(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatableIntegerValue(m13063b(jsonReader, lottieComposition, IntegerParser.f11795a));
    }

    /* JADX INFO: renamed from: i */
    public static AnimatablePointValue m13070i(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatablePointValue(KeyframesParser.m13112a(jsonReader, lottieComposition, Utils2.m13865e(), PointFParser.f11747a, true));
    }

    /* JADX INFO: renamed from: j */
    public static AnimatableScaleValue m13071j(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatableScaleValue(m13063b(jsonReader, lottieComposition, ScaleXYParser.f11752a));
    }

    /* JADX INFO: renamed from: k */
    public static AnimatableShapeValue m13072k(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatableShapeValue(m13062a(jsonReader, Utils2.m13865e(), lottieComposition, ShapeDataParser.f11753a));
    }
}
