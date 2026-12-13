package p226W5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.airbnb.lottie.LottieComposition;
import java.util.ArrayList;
import java.util.Collections;
import p186S5.AnimatableColorValue;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableIntegerValue;
import p196T5.ShapeStroke;
import p236X5.JsonReader;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: W5.L, reason: use source file name */
/* JADX INFO: compiled from: ShapeStrokeParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeStrokeParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11758a = JsonReader.a.m13549a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", DateTokenConverter.CONVERTER_KEY);

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f11759b = JsonReader.a.m13549a("n", "v");

    /* JADX INFO: renamed from: a */
    public static ShapeStroke m13049a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList();
        float fMo13535O = 0.0f;
        boolean zMo13547v = false;
        String strMo13546s = null;
        AnimatableFloatValue animatableFloatValue = null;
        AnimatableColorValue animatableColorValueM13064c = null;
        AnimatableFloatValue animatableFloatValueM13066e = null;
        ShapeStroke.b bVar = null;
        ShapeStroke.c cVar = null;
        AnimatableIntegerValue animatableIntegerValue = null;
        while (jsonReader.mo13545p()) {
            switch (jsonReader.mo13536R(f11758a)) {
                case 0:
                    strMo13546s = jsonReader.mo13546s();
                    break;
                case 1:
                    animatableColorValueM13064c = AnimatableValueParser.m13064c(jsonReader, lottieComposition);
                    break;
                case 2:
                    animatableFloatValueM13066e = AnimatableValueParser.m13066e(jsonReader, lottieComposition);
                    break;
                case 3:
                    animatableIntegerValue = AnimatableValueParser.m13069h(jsonReader, lottieComposition);
                    break;
                case 4:
                    bVar = ShapeStroke.b.values()[jsonReader.mo13539e0() - 1];
                    break;
                case 5:
                    cVar = ShapeStroke.c.values()[jsonReader.mo13539e0() - 1];
                    break;
                case 6:
                    fMo13535O = (float) jsonReader.mo13535O();
                    break;
                case 7:
                    zMo13547v = jsonReader.mo13547v();
                    break;
                case 8:
                    jsonReader.mo13540i();
                    while (jsonReader.mo13545p()) {
                        jsonReader.mo13543m();
                        String strMo13546s2 = null;
                        AnimatableFloatValue animatableFloatValueM13066e2 = null;
                        while (jsonReader.mo13545p()) {
                            int iMo13536R = jsonReader.mo13536R(f11759b);
                            if (iMo13536R == 0) {
                                strMo13546s2 = jsonReader.mo13546s();
                            } else if (iMo13536R != 1) {
                                jsonReader.mo13537X();
                                jsonReader.mo13548x();
                            } else {
                                animatableFloatValueM13066e2 = AnimatableValueParser.m13066e(jsonReader, lottieComposition);
                            }
                        }
                        jsonReader.mo13541k();
                        strMo13546s2.hashCode();
                        switch (strMo13546s2) {
                            case "d":
                            case "g":
                                lottieComposition.m24638u(true);
                                arrayList.add(animatableFloatValueM13066e2);
                                break;
                            case "o":
                                animatableFloatValue = animatableFloatValueM13066e2;
                                break;
                        }
                    }
                    jsonReader.mo13544n();
                    if (arrayList.size() == 1) {
                        arrayList.add((AnimatableFloatValue) arrayList.get(0));
                    }
                    break;
                default:
                    jsonReader.mo13548x();
                    break;
            }
        }
        if (animatableIntegerValue == null) {
            animatableIntegerValue = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100)));
        }
        return new ShapeStroke(strMo13546s, animatableFloatValue, arrayList, animatableColorValueM13064c, animatableIntegerValue, animatableFloatValueM13066e, bVar, cVar, fMo13535O, zMo13547v);
    }
}
