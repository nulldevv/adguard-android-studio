package p167S4;

import com.airbnb.lottie.LottieComposition;
import p131O4.AnimatableFloatValue;
import p140P4.ShapeTrimPath;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.M, reason: use source file name */
/* JADX INFO: compiled from: ShapeTrimPathParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeTrimPathParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5279a = JsonReader.a.m6366a("s", "e", "o", "nm", "m", "hd");

    /* JADX INFO: renamed from: a */
    public static ShapeTrimPath m6058a(JsonReader jsonReader, LottieComposition lottieComposition) {
        String strMo6363q = null;
        ShapeTrimPath.a aVarForId = null;
        AnimatableFloatValue animatableFloatValueM6075f = null;
        AnimatableFloatValue animatableFloatValueM6075f2 = null;
        AnimatableFloatValue animatableFloatValueM6075f3 = null;
        boolean zMo6364u = false;
        while (jsonReader.mo6362o()) {
            int iMo6353S = jsonReader.mo6353S(f5279a);
            if (iMo6353S == 0) {
                animatableFloatValueM6075f = AnimatableValueParser.m6075f(jsonReader, lottieComposition, false);
            } else if (iMo6353S == 1) {
                animatableFloatValueM6075f2 = AnimatableValueParser.m6075f(jsonReader, lottieComposition, false);
            } else if (iMo6353S == 2) {
                animatableFloatValueM6075f3 = AnimatableValueParser.m6075f(jsonReader, lottieComposition, false);
            } else if (iMo6353S == 3) {
                strMo6363q = jsonReader.mo6363q();
            } else if (iMo6353S == 4) {
                aVarForId = ShapeTrimPath.a.forId(jsonReader.mo6356e0());
            } else if (iMo6353S != 5) {
                jsonReader.mo6365w();
            } else {
                zMo6364u = jsonReader.mo6364u();
            }
        }
        return new ShapeTrimPath(strMo6363q, aVarForId, animatableFloatValueM6075f, animatableFloatValueM6075f2, animatableFloatValueM6075f3, zMo6364u);
    }
}
