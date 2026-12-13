package p167S4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.airbnb.lottie.LottieComposition;
import java.util.ArrayList;
import java.util.Collections;
import p131O4.AnimatableColorValue;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableIntegerValue;
import p140P4.ShapeStroke;
import p176T4.JsonReader;
import p194V4.Keyframe;

/* JADX INFO: renamed from: S4.L, reason: use source file name */
/* JADX INFO: compiled from: ShapeStrokeParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeStrokeParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5277a = JsonReader.a.m6366a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", DateTokenConverter.CONVERTER_KEY);

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f5278b = JsonReader.a.m6366a("n", "v");

    /* JADX INFO: renamed from: a */
    public static ShapeStroke m6057a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList();
        float fMo6352O = 0.0f;
        boolean zMo6364u = false;
        String strMo6363q = null;
        AnimatableFloatValue animatableFloatValue = null;
        AnimatableColorValue animatableColorValueM6072c = null;
        AnimatableFloatValue animatableFloatValueM6074e = null;
        ShapeStroke.b bVar = null;
        ShapeStroke.c cVar = null;
        AnimatableIntegerValue animatableIntegerValue = null;
        while (jsonReader.mo6362o()) {
            switch (jsonReader.mo6353S(f5277a)) {
                case 0:
                    strMo6363q = jsonReader.mo6363q();
                    break;
                case 1:
                    animatableColorValueM6072c = AnimatableValueParser.m6072c(jsonReader, lottieComposition);
                    break;
                case 2:
                    animatableFloatValueM6074e = AnimatableValueParser.m6074e(jsonReader, lottieComposition);
                    break;
                case 3:
                    animatableIntegerValue = AnimatableValueParser.m6077h(jsonReader, lottieComposition);
                    break;
                case 4:
                    bVar = ShapeStroke.b.values()[jsonReader.mo6356e0() - 1];
                    break;
                case 5:
                    cVar = ShapeStroke.c.values()[jsonReader.mo6356e0() - 1];
                    break;
                case 6:
                    fMo6352O = (float) jsonReader.mo6352O();
                    break;
                case 7:
                    zMo6364u = jsonReader.mo6364u();
                    break;
                case 8:
                    jsonReader.mo6358i();
                    while (jsonReader.mo6362o()) {
                        jsonReader.mo6360l();
                        String strMo6363q2 = null;
                        AnimatableFloatValue animatableFloatValueM6074e2 = null;
                        while (jsonReader.mo6362o()) {
                            int iMo6353S = jsonReader.mo6353S(f5278b);
                            if (iMo6353S == 0) {
                                strMo6363q2 = jsonReader.mo6363q();
                            } else if (iMo6353S != 1) {
                                jsonReader.mo6354T();
                                jsonReader.mo6365w();
                            } else {
                                animatableFloatValueM6074e2 = AnimatableValueParser.m6074e(jsonReader, lottieComposition);
                            }
                        }
                        jsonReader.mo6359j();
                        strMo6363q2.hashCode();
                        switch (strMo6363q2) {
                            case "d":
                            case "g":
                                lottieComposition.m12660u(true);
                                arrayList.add(animatableFloatValueM6074e2);
                                break;
                            case "o":
                                animatableFloatValue = animatableFloatValueM6074e2;
                                break;
                        }
                    }
                    jsonReader.mo6361m();
                    if (arrayList.size() == 1) {
                        arrayList.add((AnimatableFloatValue) arrayList.get(0));
                    }
                    break;
                default:
                    jsonReader.mo6365w();
                    break;
            }
        }
        if (animatableIntegerValue == null) {
            animatableIntegerValue = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100)));
        }
        return new ShapeStroke(strMo6363q, animatableFloatValue, arrayList, animatableColorValueM6072c, animatableIntegerValue, animatableFloatValueM6074e, bVar, cVar, fMo6352O, zMo6364u);
    }
}
