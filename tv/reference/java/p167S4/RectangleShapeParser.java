package p167S4;

import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatablePointValue;
import p131O4.AnimatableValue;
import p140P4.RectangleShape;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.D, reason: use source file name */
/* JADX INFO: compiled from: RectangleShapeParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class RectangleShapeParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5268a = JsonReader.a.m6366a("nm", "p", "s", "r", "hd");

    /* JADX INFO: renamed from: a */
    public static RectangleShape m6049a(JsonReader jsonReader, LottieComposition lottieComposition) {
        String strMo6363q = null;
        AnimatableValue<PointF, PointF> animatableValueM6060b = null;
        AnimatablePointValue animatablePointValueM6078i = null;
        AnimatableFloatValue animatableFloatValueM6074e = null;
        boolean zMo6364u = false;
        while (jsonReader.mo6362o()) {
            int iMo6353S = jsonReader.mo6353S(f5268a);
            if (iMo6353S == 0) {
                strMo6363q = jsonReader.mo6363q();
            } else if (iMo6353S == 1) {
                animatableValueM6060b = AnimatablePathValueParser.m6060b(jsonReader, lottieComposition);
            } else if (iMo6353S == 2) {
                animatablePointValueM6078i = AnimatableValueParser.m6078i(jsonReader, lottieComposition);
            } else if (iMo6353S == 3) {
                animatableFloatValueM6074e = AnimatableValueParser.m6074e(jsonReader, lottieComposition);
            } else if (iMo6353S != 4) {
                jsonReader.mo6365w();
            } else {
                zMo6364u = jsonReader.mo6364u();
            }
        }
        return new RectangleShape(strMo6363q, animatableValueM6060b, animatablePointValueM6078i, animatableFloatValueM6074e, zMo6364u);
    }
}
