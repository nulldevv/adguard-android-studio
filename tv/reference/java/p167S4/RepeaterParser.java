package p167S4;

import com.airbnb.lottie.LottieComposition;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableTransform;
import p140P4.Repeater;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.E, reason: use source file name */
/* JADX INFO: compiled from: RepeaterParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class RepeaterParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5269a = JsonReader.a.m6366a("nm", "c", "o", "tr", "hd");

    /* JADX INFO: renamed from: a */
    public static Repeater m6050a(JsonReader jsonReader, LottieComposition lottieComposition) {
        String strMo6363q = null;
        AnimatableFloatValue animatableFloatValueM6075f = null;
        AnimatableFloatValue animatableFloatValueM6075f2 = null;
        AnimatableTransform animatableTransformM6069g = null;
        boolean zMo6364u = false;
        while (jsonReader.mo6362o()) {
            int iMo6353S = jsonReader.mo6353S(f5269a);
            if (iMo6353S == 0) {
                strMo6363q = jsonReader.mo6363q();
            } else if (iMo6353S == 1) {
                animatableFloatValueM6075f = AnimatableValueParser.m6075f(jsonReader, lottieComposition, false);
            } else if (iMo6353S == 2) {
                animatableFloatValueM6075f2 = AnimatableValueParser.m6075f(jsonReader, lottieComposition, false);
            } else if (iMo6353S == 3) {
                animatableTransformM6069g = AnimatableTransformParser.m6069g(jsonReader, lottieComposition);
            } else if (iMo6353S != 4) {
                jsonReader.mo6365w();
            } else {
                zMo6364u = jsonReader.mo6364u();
            }
        }
        return new Repeater(strMo6363q, animatableFloatValueM6075f, animatableFloatValueM6075f2, animatableTransformM6069g, zMo6364u);
    }
}
