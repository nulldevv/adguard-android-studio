package p167S4;

import com.airbnb.lottie.LottieComposition;
import p131O4.AnimatableShapeValue;
import p140P4.ShapePath2;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.K, reason: use source file name */
/* JADX INFO: compiled from: ShapePathParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapePathParser {

    /* JADX INFO: renamed from: a */
    public static JsonReader.a f5276a = JsonReader.a.m6366a("nm", "ind", "ks", "hd");

    /* JADX INFO: renamed from: a */
    public static ShapePath2 m6056a(JsonReader jsonReader, LottieComposition lottieComposition) {
        String strMo6363q = null;
        int iMo6356e0 = 0;
        boolean zMo6364u = false;
        AnimatableShapeValue animatableShapeValueM6080k = null;
        while (jsonReader.mo6362o()) {
            int iMo6353S = jsonReader.mo6353S(f5276a);
            if (iMo6353S == 0) {
                strMo6363q = jsonReader.mo6363q();
            } else if (iMo6353S == 1) {
                iMo6356e0 = jsonReader.mo6356e0();
            } else if (iMo6353S == 2) {
                animatableShapeValueM6080k = AnimatableValueParser.m6080k(jsonReader, lottieComposition);
            } else if (iMo6353S != 3) {
                jsonReader.mo6365w();
            } else {
                zMo6364u = jsonReader.mo6364u();
            }
        }
        return new ShapePath2(strMo6363q, iMo6356e0, animatableShapeValueM6080k, zMo6364u);
    }
}
