package p226W5;

import com.airbnb.lottie.LottieComposition;
import p186S5.AnimatableIntegerValue;
import p186S5.AnimatableShapeValue;
import p196T5.Mask;
import p236X5.JsonReader;
import p246Y5.Logger3;

/* JADX INFO: renamed from: W5.x, reason: use source file name */
/* JADX INFO: compiled from: MaskParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class MaskParser {
    /* JADX INFO: renamed from: a */
    public static Mask m13122a(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo13543m();
        Mask.a aVar = null;
        AnimatableShapeValue animatableShapeValueM13072k = null;
        AnimatableIntegerValue animatableIntegerValueM13069h = null;
        boolean zMo13547v = false;
        while (jsonReader.mo13545p()) {
            String strMo13538a0 = jsonReader.mo13538a0();
            strMo13538a0.hashCode();
            switch (strMo13538a0) {
                case "o":
                    animatableIntegerValueM13069h = AnimatableValueParser.m13069h(jsonReader, lottieComposition);
                    break;
                case "pt":
                    animatableShapeValueM13072k = AnimatableValueParser.m13072k(jsonReader, lottieComposition);
                    break;
                case "inv":
                    zMo13547v = jsonReader.mo13547v();
                    break;
                case "mode":
                    String strMo13546s = jsonReader.mo13546s();
                    strMo13546s.hashCode();
                    switch (strMo13546s) {
                        case "a":
                            aVar = Mask.a.MASK_MODE_ADD;
                            break;
                        case "i":
                            lottieComposition.m24618a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            aVar = Mask.a.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            aVar = Mask.a.MASK_MODE_NONE;
                            break;
                        case "s":
                            aVar = Mask.a.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            Logger3.m13824c("Unknown mask mode " + strMo13538a0 + ". Defaulting to Add.");
                            aVar = Mask.a.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    jsonReader.mo13548x();
                    break;
            }
        }
        jsonReader.mo13541k();
        return new Mask(aVar, animatableShapeValueM13072k, animatableIntegerValueM13069h, zMo13547v);
    }
}
