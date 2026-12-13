package p167S4;

import com.airbnb.lottie.LottieComposition;
import p131O4.AnimatableIntegerValue;
import p131O4.AnimatableShapeValue;
import p140P4.Mask;
import p176T4.JsonReader;
import p185U4.Logger3;

/* JADX INFO: renamed from: S4.x, reason: use source file name */
/* JADX INFO: compiled from: MaskParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class MaskParser {
    /* JADX INFO: renamed from: a */
    public static Mask m6130a(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo6360l();
        Mask.a aVar = null;
        AnimatableShapeValue animatableShapeValueM6080k = null;
        AnimatableIntegerValue animatableIntegerValueM6077h = null;
        boolean zMo6364u = false;
        while (jsonReader.mo6362o()) {
            String strMo6355Z = jsonReader.mo6355Z();
            strMo6355Z.hashCode();
            switch (strMo6355Z) {
                case "o":
                    animatableIntegerValueM6077h = AnimatableValueParser.m6077h(jsonReader, lottieComposition);
                    break;
                case "pt":
                    animatableShapeValueM6080k = AnimatableValueParser.m6080k(jsonReader, lottieComposition);
                    break;
                case "inv":
                    zMo6364u = jsonReader.mo6364u();
                    break;
                case "mode":
                    String strMo6363q = jsonReader.mo6363q();
                    strMo6363q.hashCode();
                    switch (strMo6363q) {
                        case "a":
                            aVar = Mask.a.MASK_MODE_ADD;
                            break;
                        case "i":
                            lottieComposition.m12640a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            aVar = Mask.a.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            aVar = Mask.a.MASK_MODE_NONE;
                            break;
                        case "s":
                            aVar = Mask.a.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            Logger3.m6533c("Unknown mask mode " + strMo6355Z + ". Defaulting to Add.");
                            aVar = Mask.a.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    jsonReader.mo6365w();
                    break;
            }
        }
        jsonReader.mo6359j();
        return new Mask(aVar, animatableShapeValueM6080k, animatableIntegerValueM6077h, zMo6364u);
    }
}
