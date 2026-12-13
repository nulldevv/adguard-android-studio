package p167S4;

import android.graphics.Path;
import com.airbnb.lottie.LottieComposition;
import java.util.Collections;
import p131O4.AnimatableGradientColorValue;
import p131O4.AnimatableIntegerValue;
import p131O4.AnimatablePointValue;
import p140P4.GradientFill;
import p140P4.GradientType;
import p176T4.JsonReader;
import p194V4.Keyframe;

/* JADX INFO: renamed from: S4.p, reason: use source file name */
/* JADX INFO: compiled from: GradientFillParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientFillParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5309a = JsonReader.a.m6366a("nm", "g", "o", "t", "s", "e", "r", "hd");

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f5310b = JsonReader.a.m6366a("p", "k");

    /* JADX INFO: renamed from: a */
    public static GradientFill m6102a(JsonReader jsonReader, LottieComposition lottieComposition) {
        AnimatableIntegerValue animatableIntegerValueM6077h = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strMo6363q = null;
        GradientType gradientType = null;
        AnimatableGradientColorValue animatableGradientColorValueM6076g = null;
        AnimatablePointValue animatablePointValueM6078i = null;
        AnimatablePointValue animatablePointValueM6078i2 = null;
        boolean zMo6364u = false;
        while (jsonReader.mo6362o()) {
            switch (jsonReader.mo6353S(f5309a)) {
                case 0:
                    strMo6363q = jsonReader.mo6363q();
                    break;
                case 1:
                    jsonReader.mo6360l();
                    int iMo6356e0 = -1;
                    while (jsonReader.mo6362o()) {
                        int iMo6353S = jsonReader.mo6353S(f5310b);
                        if (iMo6353S == 0) {
                            iMo6356e0 = jsonReader.mo6356e0();
                        } else if (iMo6353S != 1) {
                            jsonReader.mo6354T();
                            jsonReader.mo6365w();
                        } else {
                            animatableGradientColorValueM6076g = AnimatableValueParser.m6076g(jsonReader, lottieComposition, iMo6356e0);
                        }
                    }
                    jsonReader.mo6359j();
                    break;
                case 2:
                    animatableIntegerValueM6077h = AnimatableValueParser.m6077h(jsonReader, lottieComposition);
                    break;
                case 3:
                    gradientType = jsonReader.mo6356e0() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    animatablePointValueM6078i = AnimatableValueParser.m6078i(jsonReader, lottieComposition);
                    break;
                case 5:
                    animatablePointValueM6078i2 = AnimatableValueParser.m6078i(jsonReader, lottieComposition);
                    break;
                case 6:
                    fillType = jsonReader.mo6356e0() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zMo6364u = jsonReader.mo6364u();
                    break;
                default:
                    jsonReader.mo6354T();
                    jsonReader.mo6365w();
                    break;
            }
        }
        return new GradientFill(strMo6363q, gradientType, fillType, animatableGradientColorValueM6076g, animatableIntegerValueM6077h == null ? new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100))) : animatableIntegerValueM6077h, animatablePointValueM6078i, animatablePointValueM6078i2, null, null, zMo6364u);
    }
}
