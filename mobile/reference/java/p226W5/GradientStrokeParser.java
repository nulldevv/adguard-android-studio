package p226W5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.airbnb.lottie.LottieComposition;
import java.util.ArrayList;
import java.util.Collections;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableGradientColorValue;
import p186S5.AnimatableIntegerValue;
import p186S5.AnimatablePointValue;
import p196T5.GradientStroke;
import p196T5.GradientType;
import p196T5.ShapeStroke;
import p236X5.JsonReader;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: W5.q, reason: use source file name */
/* JADX INFO: compiled from: GradientStrokeParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientStrokeParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11792a = JsonReader.a.m13549a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", DateTokenConverter.CONVERTER_KEY);

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f11793b = JsonReader.a.m13549a("p", "k");

    /* JADX INFO: renamed from: c */
    public static final JsonReader.a f11794c = JsonReader.a.m13549a("n", "v");

    /* JADX INFO: renamed from: a */
    public static GradientStroke m13095a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList();
        float fMo13535O = 0.0f;
        String strMo13546s = null;
        GradientType gradientType = null;
        AnimatableGradientColorValue animatableGradientColorValueM13068g = null;
        AnimatablePointValue animatablePointValueM13070i = null;
        AnimatablePointValue animatablePointValueM13070i2 = null;
        AnimatableFloatValue animatableFloatValueM13066e = null;
        ShapeStroke.b bVar = null;
        ShapeStroke.c cVar = null;
        AnimatableFloatValue animatableFloatValue = null;
        boolean zMo13547v = false;
        AnimatableIntegerValue animatableIntegerValue = null;
        while (jsonReader.mo13545p()) {
            switch (jsonReader.mo13536R(f11792a)) {
                case 0:
                    strMo13546s = jsonReader.mo13546s();
                    continue;
                case 1:
                    jsonReader.mo13543m();
                    int iMo13539e0 = -1;
                    while (jsonReader.mo13545p()) {
                        int iMo13536R = jsonReader.mo13536R(f11793b);
                        if (iMo13536R == 0) {
                            iMo13539e0 = jsonReader.mo13539e0();
                        } else if (iMo13536R != 1) {
                            jsonReader.mo13537X();
                            jsonReader.mo13548x();
                        } else {
                            animatableGradientColorValueM13068g = AnimatableValueParser.m13068g(jsonReader, lottieComposition, iMo13539e0);
                        }
                        animatableGradientColorValueM13068g = animatableGradientColorValueM13068g;
                    }
                    jsonReader.mo13541k();
                    break;
                case 2:
                    animatableIntegerValue = AnimatableValueParser.m13069h(jsonReader, lottieComposition);
                    continue;
                case 3:
                    gradientType = jsonReader.mo13539e0() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    animatablePointValueM13070i = AnimatableValueParser.m13070i(jsonReader, lottieComposition);
                    continue;
                case 5:
                    animatablePointValueM13070i2 = AnimatableValueParser.m13070i(jsonReader, lottieComposition);
                    continue;
                case 6:
                    animatableFloatValueM13066e = AnimatableValueParser.m13066e(jsonReader, lottieComposition);
                    continue;
                case 7:
                    bVar = ShapeStroke.b.values()[jsonReader.mo13539e0() - 1];
                    break;
                case 8:
                    cVar = ShapeStroke.c.values()[jsonReader.mo13539e0() - 1];
                    break;
                case 9:
                    fMo13535O = (float) jsonReader.mo13535O();
                    break;
                case 10:
                    zMo13547v = jsonReader.mo13547v();
                    continue;
                case 11:
                    jsonReader.mo13540i();
                    while (jsonReader.mo13545p()) {
                        jsonReader.mo13543m();
                        String strMo13546s2 = null;
                        AnimatableFloatValue animatableFloatValueM13066e2 = null;
                        while (jsonReader.mo13545p()) {
                            int iMo13536R2 = jsonReader.mo13536R(f11794c);
                            if (iMo13536R2 != 0) {
                                AnimatableFloatValue animatableFloatValue2 = animatableFloatValue;
                                if (iMo13536R2 != 1) {
                                    jsonReader.mo13537X();
                                    jsonReader.mo13548x();
                                } else {
                                    animatableFloatValueM13066e2 = AnimatableValueParser.m13066e(jsonReader, lottieComposition);
                                }
                                animatableFloatValue = animatableFloatValue2;
                            } else {
                                strMo13546s2 = jsonReader.mo13546s();
                            }
                        }
                        AnimatableFloatValue animatableFloatValue3 = animatableFloatValue;
                        jsonReader.mo13541k();
                        if (strMo13546s2.equals("o")) {
                            animatableFloatValue = animatableFloatValueM13066e2;
                        } else {
                            if (strMo13546s2.equals(DateTokenConverter.CONVERTER_KEY) || strMo13546s2.equals("g")) {
                                lottieComposition.m24638u(true);
                                arrayList.add(animatableFloatValueM13066e2);
                            }
                            animatableFloatValue = animatableFloatValue3;
                        }
                    }
                    AnimatableFloatValue animatableFloatValue4 = animatableFloatValue;
                    jsonReader.mo13544n();
                    if (arrayList.size() == 1) {
                        arrayList.add((AnimatableFloatValue) arrayList.get(0));
                    }
                    animatableFloatValue = animatableFloatValue4;
                    continue;
                default:
                    jsonReader.mo13537X();
                    jsonReader.mo13548x();
                    continue;
            }
            strMo13546s = strMo13546s;
        }
        String str = strMo13546s;
        if (animatableIntegerValue == null) {
            animatableIntegerValue = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100)));
        }
        return new GradientStroke(str, gradientType, animatableGradientColorValueM13068g, animatableIntegerValue, animatablePointValueM13070i, animatablePointValueM13070i2, animatableFloatValueM13066e, bVar, cVar, fMo13535O, arrayList, animatableFloatValue, zMo13547v);
    }
}
