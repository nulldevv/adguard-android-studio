package p226W5;

import android.graphics.PointF;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.airbnb.lottie.LottieComposition;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableValue;
import p196T5.PolystarShape;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.C, reason: use source file name */
/* JADX INFO: compiled from: PolystarShapeParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class PolystarShapeParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11748a = JsonReader.a.m13549a("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", DateTokenConverter.CONVERTER_KEY);

    /* JADX INFO: renamed from: a */
    public static PolystarShape m13040a(JsonReader jsonReader, LottieComposition lottieComposition, int i10) {
        boolean zMo13547v = false;
        boolean z9 = i10 == 3;
        String strMo13546s = null;
        PolystarShape.a aVarForValue = null;
        AnimatableFloatValue animatableFloatValueM13067f = null;
        AnimatableValue<PointF, PointF> animatableValueM13052b = null;
        AnimatableFloatValue animatableFloatValueM13067f2 = null;
        AnimatableFloatValue animatableFloatValueM13066e = null;
        AnimatableFloatValue animatableFloatValueM13066e2 = null;
        AnimatableFloatValue animatableFloatValueM13067f3 = null;
        AnimatableFloatValue animatableFloatValueM13067f4 = null;
        while (jsonReader.mo13545p()) {
            switch (jsonReader.mo13536R(f11748a)) {
                case 0:
                    strMo13546s = jsonReader.mo13546s();
                    break;
                case 1:
                    aVarForValue = PolystarShape.a.forValue(jsonReader.mo13539e0());
                    break;
                case 2:
                    animatableFloatValueM13067f = AnimatableValueParser.m13067f(jsonReader, lottieComposition, false);
                    break;
                case 3:
                    animatableValueM13052b = AnimatablePathValueParser.m13052b(jsonReader, lottieComposition);
                    break;
                case 4:
                    animatableFloatValueM13067f2 = AnimatableValueParser.m13067f(jsonReader, lottieComposition, false);
                    break;
                case 5:
                    animatableFloatValueM13066e2 = AnimatableValueParser.m13066e(jsonReader, lottieComposition);
                    break;
                case 6:
                    animatableFloatValueM13067f4 = AnimatableValueParser.m13067f(jsonReader, lottieComposition, false);
                    break;
                case 7:
                    animatableFloatValueM13066e = AnimatableValueParser.m13066e(jsonReader, lottieComposition);
                    break;
                case 8:
                    animatableFloatValueM13067f3 = AnimatableValueParser.m13067f(jsonReader, lottieComposition, false);
                    break;
                case 9:
                    zMo13547v = jsonReader.mo13547v();
                    break;
                case 10:
                    z9 = jsonReader.mo13539e0() == 3;
                    break;
                default:
                    jsonReader.mo13537X();
                    jsonReader.mo13548x();
                    break;
            }
        }
        return new PolystarShape(strMo13546s, aVarForValue, animatableFloatValueM13067f, animatableValueM13052b, animatableFloatValueM13067f2, animatableFloatValueM13066e, animatableFloatValueM13066e2, animatableFloatValueM13067f3, animatableFloatValueM13067f4, zMo13547v, z9);
    }
}
