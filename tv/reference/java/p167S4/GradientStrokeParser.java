package p167S4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.airbnb.lottie.LottieComposition;
import java.util.ArrayList;
import java.util.Collections;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableGradientColorValue;
import p131O4.AnimatableIntegerValue;
import p131O4.AnimatablePointValue;
import p140P4.GradientStroke;
import p140P4.GradientType;
import p140P4.ShapeStroke;
import p176T4.JsonReader;
import p194V4.Keyframe;

/* JADX INFO: renamed from: S4.q, reason: use source file name */
/* JADX INFO: compiled from: GradientStrokeParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientStrokeParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5311a = JsonReader.a.m6366a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", DateTokenConverter.CONVERTER_KEY);

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f5312b = JsonReader.a.m6366a("p", "k");

    /* JADX INFO: renamed from: c */
    public static final JsonReader.a f5313c = JsonReader.a.m6366a("n", "v");

    /* JADX INFO: renamed from: a */
    public static GradientStroke m6103a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList();
        float fMo6352O = 0.0f;
        String strMo6363q = null;
        GradientType gradientType = null;
        AnimatableGradientColorValue animatableGradientColorValueM6076g = null;
        AnimatablePointValue animatablePointValueM6078i = null;
        AnimatablePointValue animatablePointValueM6078i2 = null;
        AnimatableFloatValue animatableFloatValueM6074e = null;
        ShapeStroke.b bVar = null;
        ShapeStroke.c cVar = null;
        AnimatableFloatValue animatableFloatValue = null;
        boolean zMo6364u = false;
        AnimatableIntegerValue animatableIntegerValue = null;
        while (jsonReader.mo6362o()) {
            switch (jsonReader.mo6353S(f5311a)) {
                case 0:
                    strMo6363q = jsonReader.mo6363q();
                    continue;
                case 1:
                    jsonReader.mo6360l();
                    int iMo6356e0 = -1;
                    while (jsonReader.mo6362o()) {
                        int iMo6353S = jsonReader.mo6353S(f5312b);
                        if (iMo6353S == 0) {
                            iMo6356e0 = jsonReader.mo6356e0();
                        } else if (iMo6353S != 1) {
                            jsonReader.mo6354T();
                            jsonReader.mo6365w();
                        } else {
                            animatableGradientColorValueM6076g = AnimatableValueParser.m6076g(jsonReader, lottieComposition, iMo6356e0);
                        }
                        animatableGradientColorValueM6076g = animatableGradientColorValueM6076g;
                    }
                    jsonReader.mo6359j();
                    break;
                case 2:
                    animatableIntegerValue = AnimatableValueParser.m6077h(jsonReader, lottieComposition);
                    continue;
                case 3:
                    gradientType = jsonReader.mo6356e0() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    animatablePointValueM6078i = AnimatableValueParser.m6078i(jsonReader, lottieComposition);
                    continue;
                case 5:
                    animatablePointValueM6078i2 = AnimatableValueParser.m6078i(jsonReader, lottieComposition);
                    continue;
                case 6:
                    animatableFloatValueM6074e = AnimatableValueParser.m6074e(jsonReader, lottieComposition);
                    continue;
                case 7:
                    bVar = ShapeStroke.b.values()[jsonReader.mo6356e0() - 1];
                    break;
                case 8:
                    cVar = ShapeStroke.c.values()[jsonReader.mo6356e0() - 1];
                    break;
                case 9:
                    fMo6352O = (float) jsonReader.mo6352O();
                    break;
                case 10:
                    zMo6364u = jsonReader.mo6364u();
                    continue;
                case 11:
                    jsonReader.mo6358i();
                    while (jsonReader.mo6362o()) {
                        jsonReader.mo6360l();
                        String strMo6363q2 = null;
                        AnimatableFloatValue animatableFloatValueM6074e2 = null;
                        while (jsonReader.mo6362o()) {
                            int iMo6353S2 = jsonReader.mo6353S(f5313c);
                            if (iMo6353S2 != 0) {
                                AnimatableFloatValue animatableFloatValue2 = animatableFloatValue;
                                if (iMo6353S2 != 1) {
                                    jsonReader.mo6354T();
                                    jsonReader.mo6365w();
                                } else {
                                    animatableFloatValueM6074e2 = AnimatableValueParser.m6074e(jsonReader, lottieComposition);
                                }
                                animatableFloatValue = animatableFloatValue2;
                            } else {
                                strMo6363q2 = jsonReader.mo6363q();
                            }
                        }
                        AnimatableFloatValue animatableFloatValue3 = animatableFloatValue;
                        jsonReader.mo6359j();
                        if (strMo6363q2.equals("o")) {
                            animatableFloatValue = animatableFloatValueM6074e2;
                        } else {
                            if (strMo6363q2.equals(DateTokenConverter.CONVERTER_KEY) || strMo6363q2.equals("g")) {
                                lottieComposition.m12660u(true);
                                arrayList.add(animatableFloatValueM6074e2);
                            }
                            animatableFloatValue = animatableFloatValue3;
                        }
                    }
                    AnimatableFloatValue animatableFloatValue4 = animatableFloatValue;
                    jsonReader.mo6361m();
                    if (arrayList.size() == 1) {
                        arrayList.add((AnimatableFloatValue) arrayList.get(0));
                    }
                    animatableFloatValue = animatableFloatValue4;
                    continue;
                default:
                    jsonReader.mo6354T();
                    jsonReader.mo6365w();
                    continue;
            }
            strMo6363q = strMo6363q;
        }
        String str = strMo6363q;
        if (animatableIntegerValue == null) {
            animatableIntegerValue = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100)));
        }
        return new GradientStroke(str, gradientType, animatableGradientColorValueM6076g, animatableIntegerValue, animatablePointValueM6078i, animatablePointValueM6078i2, animatableFloatValueM6074e, bVar, cVar, fMo6352O, arrayList, animatableFloatValue, zMo6364u);
    }
}
