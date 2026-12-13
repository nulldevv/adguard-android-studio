package p226W5;

import com.airbnb.lottie.LottieComposition;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableTransform;
import p196T5.Repeater;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.E, reason: use source file name */
/* JADX INFO: compiled from: RepeaterParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class RepeaterParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11750a = JsonReader.a.m13549a("nm", "c", "o", "tr", "hd");

    /* JADX INFO: renamed from: a */
    public static Repeater m13042a(JsonReader jsonReader, LottieComposition lottieComposition) {
        String strMo13546s = null;
        AnimatableFloatValue animatableFloatValueM13067f = null;
        AnimatableFloatValue animatableFloatValueM13067f2 = null;
        AnimatableTransform animatableTransformM13061g = null;
        boolean zMo13547v = false;
        while (jsonReader.mo13545p()) {
            int iMo13536R = jsonReader.mo13536R(f11750a);
            if (iMo13536R == 0) {
                strMo13546s = jsonReader.mo13546s();
            } else if (iMo13536R == 1) {
                animatableFloatValueM13067f = AnimatableValueParser.m13067f(jsonReader, lottieComposition, false);
            } else if (iMo13536R == 2) {
                animatableFloatValueM13067f2 = AnimatableValueParser.m13067f(jsonReader, lottieComposition, false);
            } else if (iMo13536R == 3) {
                animatableTransformM13061g = AnimatableTransformParser.m13061g(jsonReader, lottieComposition);
            } else if (iMo13536R != 4) {
                jsonReader.mo13548x();
            } else {
                zMo13547v = jsonReader.mo13547v();
            }
        }
        return new Repeater(strMo13546s, animatableFloatValueM13067f, animatableFloatValueM13067f2, animatableTransformM13061g, zMo13547v);
    }
}
