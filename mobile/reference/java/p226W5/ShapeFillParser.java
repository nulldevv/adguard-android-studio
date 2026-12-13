package p226W5;

import android.graphics.Path;
import com.airbnb.lottie.LottieComposition;
import java.util.Collections;
import p186S5.AnimatableColorValue;
import p186S5.AnimatableIntegerValue;
import p196T5.ShapeFill;
import p236X5.JsonReader;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: W5.I, reason: use source file name */
/* JADX INFO: compiled from: ShapeFillParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeFillParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11755a = JsonReader.a.m13549a("nm", "c", "o", "fillEnabled", "r", "hd");

    /* JADX INFO: renamed from: a */
    public static ShapeFill m13046a(JsonReader jsonReader, LottieComposition lottieComposition) {
        AnimatableIntegerValue animatableIntegerValue = null;
        String strMo13546s = null;
        AnimatableColorValue animatableColorValueM13064c = null;
        boolean zMo13547v = false;
        boolean zMo13547v2 = false;
        int iMo13539e0 = 1;
        while (jsonReader.mo13545p()) {
            int iMo13536R = jsonReader.mo13536R(f11755a);
            if (iMo13536R == 0) {
                strMo13546s = jsonReader.mo13546s();
            } else if (iMo13536R == 1) {
                animatableColorValueM13064c = AnimatableValueParser.m13064c(jsonReader, lottieComposition);
            } else if (iMo13536R == 2) {
                animatableIntegerValue = AnimatableValueParser.m13069h(jsonReader, lottieComposition);
            } else if (iMo13536R == 3) {
                zMo13547v = jsonReader.mo13547v();
            } else if (iMo13536R == 4) {
                iMo13539e0 = jsonReader.mo13539e0();
            } else if (iMo13536R != 5) {
                jsonReader.mo13537X();
                jsonReader.mo13548x();
            } else {
                zMo13547v2 = jsonReader.mo13547v();
            }
        }
        if (animatableIntegerValue == null) {
            animatableIntegerValue = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100)));
        }
        return new ShapeFill(strMo13546s, zMo13547v, iMo13539e0 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, animatableColorValueM13064c, animatableIntegerValue, zMo13547v2);
    }
}
