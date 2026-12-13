package p226W5;

import android.graphics.Path;
import com.airbnb.lottie.LottieComposition;
import java.util.Collections;
import p186S5.AnimatableGradientColorValue;
import p186S5.AnimatableIntegerValue;
import p186S5.AnimatablePointValue;
import p196T5.GradientFill;
import p196T5.GradientType;
import p236X5.JsonReader;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: W5.p, reason: use source file name */
/* JADX INFO: compiled from: GradientFillParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientFillParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11790a = JsonReader.a.m13549a("nm", "g", "o", "t", "s", "e", "r", "hd");

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f11791b = JsonReader.a.m13549a("p", "k");

    /* JADX INFO: renamed from: a */
    public static GradientFill m13094a(JsonReader jsonReader, LottieComposition lottieComposition) {
        AnimatableIntegerValue animatableIntegerValueM13069h = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strMo13546s = null;
        GradientType gradientType = null;
        AnimatableGradientColorValue animatableGradientColorValueM13068g = null;
        AnimatablePointValue animatablePointValueM13070i = null;
        AnimatablePointValue animatablePointValueM13070i2 = null;
        boolean zMo13547v = false;
        while (jsonReader.mo13545p()) {
            switch (jsonReader.mo13536R(f11790a)) {
                case 0:
                    strMo13546s = jsonReader.mo13546s();
                    break;
                case 1:
                    jsonReader.mo13543m();
                    int iMo13539e0 = -1;
                    while (jsonReader.mo13545p()) {
                        int iMo13536R = jsonReader.mo13536R(f11791b);
                        if (iMo13536R == 0) {
                            iMo13539e0 = jsonReader.mo13539e0();
                        } else if (iMo13536R != 1) {
                            jsonReader.mo13537X();
                            jsonReader.mo13548x();
                        } else {
                            animatableGradientColorValueM13068g = AnimatableValueParser.m13068g(jsonReader, lottieComposition, iMo13539e0);
                        }
                    }
                    jsonReader.mo13541k();
                    break;
                case 2:
                    animatableIntegerValueM13069h = AnimatableValueParser.m13069h(jsonReader, lottieComposition);
                    break;
                case 3:
                    gradientType = jsonReader.mo13539e0() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    animatablePointValueM13070i = AnimatableValueParser.m13070i(jsonReader, lottieComposition);
                    break;
                case 5:
                    animatablePointValueM13070i2 = AnimatableValueParser.m13070i(jsonReader, lottieComposition);
                    break;
                case 6:
                    fillType = jsonReader.mo13539e0() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zMo13547v = jsonReader.mo13547v();
                    break;
                default:
                    jsonReader.mo13537X();
                    jsonReader.mo13548x();
                    break;
            }
        }
        return new GradientFill(strMo13546s, gradientType, fillType, animatableGradientColorValueM13068g, animatableIntegerValueM13069h == null ? new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100))) : animatableIntegerValueM13069h, animatablePointValueM13070i, animatablePointValueM13070i2, null, null, zMo13547v);
    }
}
