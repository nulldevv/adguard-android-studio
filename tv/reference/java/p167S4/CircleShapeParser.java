package p167S4;

import android.graphics.PointF;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.airbnb.lottie.LottieComposition;
import p131O4.AnimatablePointValue;
import p131O4.AnimatableValue;
import p140P4.CircleShape;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.f, reason: use source file name */
/* JADX INFO: compiled from: CircleShapeParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class CircleShapeParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5287a = JsonReader.a.m6366a("nm", "p", "s", "hd", DateTokenConverter.CONVERTER_KEY);

    /* JADX INFO: renamed from: a */
    public static CircleShape m6083a(JsonReader jsonReader, LottieComposition lottieComposition, int i9) {
        boolean z9 = i9 == 3;
        boolean zMo6364u = false;
        String strMo6363q = null;
        AnimatableValue<PointF, PointF> animatableValueM6060b = null;
        AnimatablePointValue animatablePointValueM6078i = null;
        while (jsonReader.mo6362o()) {
            int iMo6353S = jsonReader.mo6353S(f5287a);
            if (iMo6353S == 0) {
                strMo6363q = jsonReader.mo6363q();
            } else if (iMo6353S == 1) {
                animatableValueM6060b = AnimatablePathValueParser.m6060b(jsonReader, lottieComposition);
            } else if (iMo6353S == 2) {
                animatablePointValueM6078i = AnimatableValueParser.m6078i(jsonReader, lottieComposition);
            } else if (iMo6353S == 3) {
                zMo6364u = jsonReader.mo6364u();
            } else if (iMo6353S != 4) {
                jsonReader.mo6354T();
                jsonReader.mo6365w();
            } else {
                z9 = jsonReader.mo6356e0() == 3;
            }
        }
        return new CircleShape(strMo6363q, animatableValueM6060b, animatablePointValueM6078i, z9, zMo6364u);
    }
}
