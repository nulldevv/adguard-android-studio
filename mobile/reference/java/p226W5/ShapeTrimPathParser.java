package p226W5;

import com.airbnb.lottie.LottieComposition;
import p186S5.AnimatableFloatValue;
import p196T5.ShapeTrimPath;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.M, reason: use source file name */
/* JADX INFO: compiled from: ShapeTrimPathParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeTrimPathParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11760a = JsonReader.a.m13549a("s", "e", "o", "nm", "m", "hd");

    /* JADX INFO: renamed from: a */
    public static ShapeTrimPath m13050a(JsonReader jsonReader, LottieComposition lottieComposition) {
        String strMo13546s = null;
        ShapeTrimPath.a aVarForId = null;
        AnimatableFloatValue animatableFloatValueM13067f = null;
        AnimatableFloatValue animatableFloatValueM13067f2 = null;
        AnimatableFloatValue animatableFloatValueM13067f3 = null;
        boolean zMo13547v = false;
        while (jsonReader.mo13545p()) {
            int iMo13536R = jsonReader.mo13536R(f11760a);
            if (iMo13536R == 0) {
                animatableFloatValueM13067f = AnimatableValueParser.m13067f(jsonReader, lottieComposition, false);
            } else if (iMo13536R == 1) {
                animatableFloatValueM13067f2 = AnimatableValueParser.m13067f(jsonReader, lottieComposition, false);
            } else if (iMo13536R == 2) {
                animatableFloatValueM13067f3 = AnimatableValueParser.m13067f(jsonReader, lottieComposition, false);
            } else if (iMo13536R == 3) {
                strMo13546s = jsonReader.mo13546s();
            } else if (iMo13536R == 4) {
                aVarForId = ShapeTrimPath.a.forId(jsonReader.mo13539e0());
            } else if (iMo13536R != 5) {
                jsonReader.mo13548x();
            } else {
                zMo13547v = jsonReader.mo13547v();
            }
        }
        return new ShapeTrimPath(strMo13546s, aVarForId, animatableFloatValueM13067f, animatableFloatValueM13067f2, animatableFloatValueM13067f3, zMo13547v);
    }
}
