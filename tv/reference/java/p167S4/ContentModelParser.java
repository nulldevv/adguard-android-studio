package p167S4;

import androidx.annotation.Nullable;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.airbnb.lottie.LottieComposition;
import p140P4.ContentModel;
import p176T4.JsonReader;
import p185U4.Logger3;

/* JADX INFO: renamed from: S4.h, reason: use source file name */
/* JADX INFO: compiled from: ContentModelParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ContentModelParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5289a = JsonReader.a.m6366a("ty", DateTokenConverter.CONVERTER_KEY);

    @Nullable
    /* JADX INFO: renamed from: a */
    public static ContentModel m6085a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ContentModel contentModelM6083a;
        String strMo6363q;
        jsonReader.mo6360l();
        byte b9 = 2;
        int iMo6356e0 = 2;
        while (true) {
            contentModelM6083a = null;
            if (!jsonReader.mo6362o()) {
                strMo6363q = null;
                break;
            }
            int iMo6353S = jsonReader.mo6353S(f5289a);
            if (iMo6353S == 0) {
                strMo6363q = jsonReader.mo6363q();
                break;
            }
            if (iMo6353S != 1) {
                jsonReader.mo6354T();
                jsonReader.mo6365w();
            } else {
                iMo6356e0 = jsonReader.mo6356e0();
            }
        }
        if (strMo6363q == null) {
            return null;
        }
        switch (strMo6363q.hashCode()) {
            case 3239:
                b9 = !strMo6363q.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                b9 = !strMo6363q.equals("fl") ? (byte) -1 : (byte) 1;
                break;
            case 3295:
                if (!strMo6363q.equals("gf")) {
                    b9 = -1;
                }
                break;
            case 3307:
                b9 = !strMo6363q.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b9 = !strMo6363q.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b9 = !strMo6363q.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b9 = !strMo6363q.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b9 = !strMo6363q.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b9 = !strMo6363q.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b9 = !strMo6363q.equals("sh") ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b9 = !strMo6363q.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b9 = !strMo6363q.equals("st") ? (byte) -1 : (byte) 11;
                break;
            case 3705:
                b9 = !strMo6363q.equals("tm") ? (byte) -1 : (byte) 12;
                break;
            case 3710:
                b9 = !strMo6363q.equals("tr") ? (byte) -1 : (byte) 13;
                break;
            default:
                b9 = -1;
                break;
        }
        switch (b9) {
            case 0:
                contentModelM6083a = CircleShapeParser.m6083a(jsonReader, lottieComposition, iMo6356e0);
                break;
            case 1:
                contentModelM6083a = ShapeFillParser.m6054a(jsonReader, lottieComposition);
                break;
            case 2:
                contentModelM6083a = GradientFillParser.m6102a(jsonReader, lottieComposition);
                break;
            case 3:
                contentModelM6083a = ShapeGroupParser.m6055a(jsonReader, lottieComposition);
                break;
            case 4:
                contentModelM6083a = GradientStrokeParser.m6103a(jsonReader, lottieComposition);
                break;
            case 5:
                contentModelM6083a = MergePathsParser.m6131a(jsonReader);
                lottieComposition.m12640a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                contentModelM6083a = RectangleShapeParser.m6049a(jsonReader, lottieComposition);
                break;
            case 7:
                contentModelM6083a = RoundedCornersParser.m6051a(jsonReader, lottieComposition);
                break;
            case 8:
                contentModelM6083a = RepeaterParser.m6050a(jsonReader, lottieComposition);
                break;
            case 9:
                contentModelM6083a = ShapePathParser.m6056a(jsonReader, lottieComposition);
                break;
            case 10:
                contentModelM6083a = PolystarShapeParser.m6048a(jsonReader, lottieComposition, iMo6356e0);
                break;
            case 11:
                contentModelM6083a = ShapeStrokeParser.m6057a(jsonReader, lottieComposition);
                break;
            case 12:
                contentModelM6083a = ShapeTrimPathParser.m6058a(jsonReader, lottieComposition);
                break;
            case 13:
                contentModelM6083a = AnimatableTransformParser.m6069g(jsonReader, lottieComposition);
                break;
            default:
                Logger3.m6533c("Unknown shape type " + strMo6363q);
                break;
        }
        while (jsonReader.mo6362o()) {
            jsonReader.mo6365w();
        }
        jsonReader.mo6359j();
        return contentModelM6083a;
    }
}
