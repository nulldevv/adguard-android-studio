package p167S4;

import android.graphics.Path;
import com.airbnb.lottie.LottieComposition;
import java.util.Collections;
import p131O4.AnimatableColorValue;
import p131O4.AnimatableIntegerValue;
import p140P4.ShapeFill;
import p176T4.JsonReader;
import p194V4.Keyframe;

/* JADX INFO: renamed from: S4.I, reason: use source file name */
/* JADX INFO: compiled from: ShapeFillParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeFillParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5274a = JsonReader.a.m6366a("nm", "c", "o", "fillEnabled", "r", "hd");

    /* JADX INFO: renamed from: a */
    public static ShapeFill m6054a(JsonReader jsonReader, LottieComposition lottieComposition) {
        AnimatableIntegerValue animatableIntegerValue = null;
        String strMo6363q = null;
        AnimatableColorValue animatableColorValueM6072c = null;
        boolean zMo6364u = false;
        boolean zMo6364u2 = false;
        int iMo6356e0 = 1;
        while (jsonReader.mo6362o()) {
            int iMo6353S = jsonReader.mo6353S(f5274a);
            if (iMo6353S == 0) {
                strMo6363q = jsonReader.mo6363q();
            } else if (iMo6353S == 1) {
                animatableColorValueM6072c = AnimatableValueParser.m6072c(jsonReader, lottieComposition);
            } else if (iMo6353S == 2) {
                animatableIntegerValue = AnimatableValueParser.m6077h(jsonReader, lottieComposition);
            } else if (iMo6353S == 3) {
                zMo6364u = jsonReader.mo6364u();
            } else if (iMo6353S == 4) {
                iMo6356e0 = jsonReader.mo6356e0();
            } else if (iMo6353S != 5) {
                jsonReader.mo6354T();
                jsonReader.mo6365w();
            } else {
                zMo6364u2 = jsonReader.mo6364u();
            }
        }
        if (animatableIntegerValue == null) {
            animatableIntegerValue = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100)));
        }
        return new ShapeFill(strMo6363q, zMo6364u, iMo6356e0 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, animatableColorValueM6072c, animatableIntegerValue, zMo6364u2);
    }
}
