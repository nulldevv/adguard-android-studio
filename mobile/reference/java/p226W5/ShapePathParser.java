package p226W5;

import com.airbnb.lottie.LottieComposition;
import p186S5.AnimatableShapeValue;
import p196T5.ShapePath2;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.K, reason: use source file name */
/* JADX INFO: compiled from: ShapePathParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapePathParser {

    /* JADX INFO: renamed from: a */
    public static JsonReader.a f11757a = JsonReader.a.m13549a("nm", "ind", "ks", "hd");

    /* JADX INFO: renamed from: a */
    public static ShapePath2 m13048a(JsonReader jsonReader, LottieComposition lottieComposition) {
        String strMo13546s = null;
        int iMo13539e0 = 0;
        boolean zMo13547v = false;
        AnimatableShapeValue animatableShapeValueM13072k = null;
        while (jsonReader.mo13545p()) {
            int iMo13536R = jsonReader.mo13536R(f11757a);
            if (iMo13536R == 0) {
                strMo13546s = jsonReader.mo13546s();
            } else if (iMo13536R == 1) {
                iMo13539e0 = jsonReader.mo13539e0();
            } else if (iMo13536R == 2) {
                animatableShapeValueM13072k = AnimatableValueParser.m13072k(jsonReader, lottieComposition);
            } else if (iMo13536R != 3) {
                jsonReader.mo13548x();
            } else {
                zMo13547v = jsonReader.mo13547v();
            }
        }
        return new ShapePath2(strMo13546s, iMo13539e0, animatableShapeValueM13072k, zMo13547v);
    }
}
