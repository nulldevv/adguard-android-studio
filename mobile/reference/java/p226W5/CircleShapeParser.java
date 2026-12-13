package p226W5;

import android.graphics.PointF;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.airbnb.lottie.LottieComposition;
import p186S5.AnimatablePointValue;
import p186S5.AnimatableValue;
import p196T5.CircleShape;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.f, reason: use source file name */
/* JADX INFO: compiled from: CircleShapeParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class CircleShapeParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11768a = JsonReader.a.m13549a("nm", "p", "s", "hd", DateTokenConverter.CONVERTER_KEY);

    /* JADX INFO: renamed from: a */
    public static CircleShape m13075a(JsonReader jsonReader, LottieComposition lottieComposition, int i10) {
        boolean z9 = i10 == 3;
        boolean zMo13547v = false;
        String strMo13546s = null;
        AnimatableValue<PointF, PointF> animatableValueM13052b = null;
        AnimatablePointValue animatablePointValueM13070i = null;
        while (jsonReader.mo13545p()) {
            int iMo13536R = jsonReader.mo13536R(f11768a);
            if (iMo13536R == 0) {
                strMo13546s = jsonReader.mo13546s();
            } else if (iMo13536R == 1) {
                animatableValueM13052b = AnimatablePathValueParser.m13052b(jsonReader, lottieComposition);
            } else if (iMo13536R == 2) {
                animatablePointValueM13070i = AnimatableValueParser.m13070i(jsonReader, lottieComposition);
            } else if (iMo13536R == 3) {
                zMo13547v = jsonReader.mo13547v();
            } else if (iMo13536R != 4) {
                jsonReader.mo13537X();
                jsonReader.mo13548x();
            } else {
                z9 = jsonReader.mo13539e0() == 3;
            }
        }
        return new CircleShape(strMo13546s, animatableValueM13052b, animatablePointValueM13070i, z9, zMo13547v);
    }
}
