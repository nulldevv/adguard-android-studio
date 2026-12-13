package p167S4;

import com.airbnb.lottie.LottieComposition;
import java.util.List;
import p131O4.AnimatableColorValue;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableGradientColorValue;
import p131O4.AnimatableIntegerValue;
import p131O4.AnimatablePointValue;
import p131O4.AnimatableScaleValue;
import p131O4.AnimatableShapeValue;
import p131O4.AnimatableTextFrame;
import p176T4.JsonReader;
import p185U4.Utils2;
import p194V4.Keyframe;

/* JADX INFO: renamed from: S4.d, reason: use source file name */
/* JADX INFO: compiled from: AnimatableValueParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatableValueParser {
    /* JADX INFO: renamed from: a */
    public static <T> List<Keyframe<T>> m6070a(JsonReader jsonReader, float f9, LottieComposition lottieComposition, ValueParser<T> valueParser) {
        return KeyframesParser.m6120a(jsonReader, lottieComposition, f9, valueParser, false);
    }

    /* JADX INFO: renamed from: b */
    public static <T> List<Keyframe<T>> m6071b(JsonReader jsonReader, LottieComposition lottieComposition, ValueParser<T> valueParser) {
        return KeyframesParser.m6120a(jsonReader, lottieComposition, 1.0f, valueParser, false);
    }

    /* JADX INFO: renamed from: c */
    public static AnimatableColorValue m6072c(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatableColorValue(m6071b(jsonReader, lottieComposition, ColorParser.f5288a));
    }

    /* JADX INFO: renamed from: d */
    public static AnimatableTextFrame m6073d(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatableTextFrame(m6071b(jsonReader, lottieComposition, DocumentDataParser.f5290a));
    }

    /* JADX INFO: renamed from: e */
    public static AnimatableFloatValue m6074e(JsonReader jsonReader, LottieComposition lottieComposition) {
        return m6075f(jsonReader, lottieComposition, true);
    }

    /* JADX INFO: renamed from: f */
    public static AnimatableFloatValue m6075f(JsonReader jsonReader, LottieComposition lottieComposition, boolean z9) {
        return new AnimatableFloatValue(m6070a(jsonReader, z9 ? Utils2.m6574e() : 1.0f, lottieComposition, FloatParser.f5304a));
    }

    /* JADX INFO: renamed from: g */
    public static AnimatableGradientColorValue m6076g(JsonReader jsonReader, LottieComposition lottieComposition, int i9) {
        return new AnimatableGradientColorValue(m6071b(jsonReader, lottieComposition, new GradientColorParser(i9)));
    }

    /* JADX INFO: renamed from: h */
    public static AnimatableIntegerValue m6077h(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatableIntegerValue(m6071b(jsonReader, lottieComposition, IntegerParser.f5314a));
    }

    /* JADX INFO: renamed from: i */
    public static AnimatablePointValue m6078i(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatablePointValue(KeyframesParser.m6120a(jsonReader, lottieComposition, Utils2.m6574e(), PointFParser.f5266a, true));
    }

    /* JADX INFO: renamed from: j */
    public static AnimatableScaleValue m6079j(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatableScaleValue(m6071b(jsonReader, lottieComposition, ScaleXYParser.f5271a));
    }

    /* JADX INFO: renamed from: k */
    public static AnimatableShapeValue m6080k(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatableShapeValue(m6070a(jsonReader, Utils2.m6574e(), lottieComposition, ShapeDataParser.f5272a));
    }
}
