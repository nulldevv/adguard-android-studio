package p226W5;

import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatablePointValue;
import p186S5.AnimatableValue;
import p196T5.RectangleShape;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.D, reason: use source file name */
/* JADX INFO: compiled from: RectangleShapeParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class RectangleShapeParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11749a = JsonReader.a.m13549a("nm", "p", "s", "r", "hd");

    /* JADX INFO: renamed from: a */
    public static RectangleShape m13041a(JsonReader jsonReader, LottieComposition lottieComposition) {
        String strMo13546s = null;
        AnimatableValue<PointF, PointF> animatableValueM13052b = null;
        AnimatablePointValue animatablePointValueM13070i = null;
        AnimatableFloatValue animatableFloatValueM13066e = null;
        boolean zMo13547v = false;
        while (jsonReader.mo13545p()) {
            int iMo13536R = jsonReader.mo13536R(f11749a);
            if (iMo13536R == 0) {
                strMo13546s = jsonReader.mo13546s();
            } else if (iMo13536R == 1) {
                animatableValueM13052b = AnimatablePathValueParser.m13052b(jsonReader, lottieComposition);
            } else if (iMo13536R == 2) {
                animatablePointValueM13070i = AnimatableValueParser.m13070i(jsonReader, lottieComposition);
            } else if (iMo13536R == 3) {
                animatableFloatValueM13066e = AnimatableValueParser.m13066e(jsonReader, lottieComposition);
            } else if (iMo13536R != 4) {
                jsonReader.mo13548x();
            } else {
                zMo13547v = jsonReader.mo13547v();
            }
        }
        return new RectangleShape(strMo13546s, animatableValueM13052b, animatablePointValueM13070i, animatableFloatValueM13066e, zMo13547v);
    }
}
