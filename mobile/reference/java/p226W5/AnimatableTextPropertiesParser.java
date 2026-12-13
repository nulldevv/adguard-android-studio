package p226W5;

import com.airbnb.lottie.LottieComposition;
import p186S5.AnimatableColorValue;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableTextProperties;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.b, reason: use source file name */
/* JADX INFO: compiled from: AnimatableTextPropertiesParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatableTextPropertiesParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11762a = JsonReader.a.m13549a("a");

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f11763b = JsonReader.a.m13549a("fc", "sc", "sw", "t");

    /* JADX INFO: renamed from: a */
    public static AnimatableTextProperties m13053a(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo13543m();
        AnimatableTextProperties animatableTextPropertiesM13054b = null;
        while (jsonReader.mo13545p()) {
            if (jsonReader.mo13536R(f11762a) != 0) {
                jsonReader.mo13537X();
                jsonReader.mo13548x();
            } else {
                animatableTextPropertiesM13054b = m13054b(jsonReader, lottieComposition);
            }
        }
        jsonReader.mo13541k();
        return animatableTextPropertiesM13054b == null ? new AnimatableTextProperties(null, null, null, null) : animatableTextPropertiesM13054b;
    }

    /* JADX INFO: renamed from: b */
    public static AnimatableTextProperties m13054b(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo13543m();
        AnimatableColorValue animatableColorValueM13064c = null;
        AnimatableColorValue animatableColorValueM13064c2 = null;
        AnimatableFloatValue animatableFloatValueM13066e = null;
        AnimatableFloatValue animatableFloatValueM13066e2 = null;
        while (jsonReader.mo13545p()) {
            int iMo13536R = jsonReader.mo13536R(f11763b);
            if (iMo13536R == 0) {
                animatableColorValueM13064c = AnimatableValueParser.m13064c(jsonReader, lottieComposition);
            } else if (iMo13536R == 1) {
                animatableColorValueM13064c2 = AnimatableValueParser.m13064c(jsonReader, lottieComposition);
            } else if (iMo13536R == 2) {
                animatableFloatValueM13066e = AnimatableValueParser.m13066e(jsonReader, lottieComposition);
            } else if (iMo13536R != 3) {
                jsonReader.mo13537X();
                jsonReader.mo13548x();
            } else {
                animatableFloatValueM13066e2 = AnimatableValueParser.m13066e(jsonReader, lottieComposition);
            }
        }
        jsonReader.mo13541k();
        return new AnimatableTextProperties(animatableColorValueM13064c, animatableColorValueM13064c2, animatableFloatValueM13066e, animatableFloatValueM13066e2);
    }
}
