package p167S4;

import android.graphics.PointF;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.airbnb.lottie.LottieComposition;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableValue;
import p140P4.PolystarShape;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.C, reason: use source file name */
/* JADX INFO: compiled from: PolystarShapeParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class PolystarShapeParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5267a = JsonReader.a.m6366a("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", DateTokenConverter.CONVERTER_KEY);

    /* JADX INFO: renamed from: a */
    public static PolystarShape m6048a(JsonReader jsonReader, LottieComposition lottieComposition, int i9) {
        boolean zMo6364u = false;
        boolean z9 = i9 == 3;
        String strMo6363q = null;
        PolystarShape.a aVarForValue = null;
        AnimatableFloatValue animatableFloatValueM6075f = null;
        AnimatableValue<PointF, PointF> animatableValueM6060b = null;
        AnimatableFloatValue animatableFloatValueM6075f2 = null;
        AnimatableFloatValue animatableFloatValueM6074e = null;
        AnimatableFloatValue animatableFloatValueM6074e2 = null;
        AnimatableFloatValue animatableFloatValueM6075f3 = null;
        AnimatableFloatValue animatableFloatValueM6075f4 = null;
        while (jsonReader.mo6362o()) {
            switch (jsonReader.mo6353S(f5267a)) {
                case 0:
                    strMo6363q = jsonReader.mo6363q();
                    break;
                case 1:
                    aVarForValue = PolystarShape.a.forValue(jsonReader.mo6356e0());
                    break;
                case 2:
                    animatableFloatValueM6075f = AnimatableValueParser.m6075f(jsonReader, lottieComposition, false);
                    break;
                case 3:
                    animatableValueM6060b = AnimatablePathValueParser.m6060b(jsonReader, lottieComposition);
                    break;
                case 4:
                    animatableFloatValueM6075f2 = AnimatableValueParser.m6075f(jsonReader, lottieComposition, false);
                    break;
                case 5:
                    animatableFloatValueM6074e2 = AnimatableValueParser.m6074e(jsonReader, lottieComposition);
                    break;
                case 6:
                    animatableFloatValueM6075f4 = AnimatableValueParser.m6075f(jsonReader, lottieComposition, false);
                    break;
                case 7:
                    animatableFloatValueM6074e = AnimatableValueParser.m6074e(jsonReader, lottieComposition);
                    break;
                case 8:
                    animatableFloatValueM6075f3 = AnimatableValueParser.m6075f(jsonReader, lottieComposition, false);
                    break;
                case 9:
                    zMo6364u = jsonReader.mo6364u();
                    break;
                case 10:
                    z9 = jsonReader.mo6356e0() == 3;
                    break;
                default:
                    jsonReader.mo6354T();
                    jsonReader.mo6365w();
                    break;
            }
        }
        return new PolystarShape(strMo6363q, aVarForValue, animatableFloatValueM6075f, animatableValueM6060b, animatableFloatValueM6075f2, animatableFloatValueM6074e, animatableFloatValueM6074e2, animatableFloatValueM6075f3, animatableFloatValueM6075f4, zMo6364u, z9);
    }
}
