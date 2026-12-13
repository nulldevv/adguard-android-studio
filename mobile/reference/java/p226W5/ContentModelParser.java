package p226W5;

import androidx.annotation.Nullable;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.airbnb.lottie.LottieComposition;
import p196T5.ContentModel;
import p236X5.JsonReader;
import p246Y5.Logger3;

/* JADX INFO: renamed from: W5.h, reason: use source file name */
/* JADX INFO: compiled from: ContentModelParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ContentModelParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11770a = JsonReader.a.m13549a("ty", DateTokenConverter.CONVERTER_KEY);

    @Nullable
    /* JADX INFO: renamed from: a */
    public static ContentModel m13077a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ContentModel contentModelM13075a;
        String strMo13546s;
        jsonReader.mo13543m();
        byte b10 = 2;
        int iMo13539e0 = 2;
        while (true) {
            contentModelM13075a = null;
            if (!jsonReader.mo13545p()) {
                strMo13546s = null;
                break;
            }
            int iMo13536R = jsonReader.mo13536R(f11770a);
            if (iMo13536R == 0) {
                strMo13546s = jsonReader.mo13546s();
                break;
            }
            if (iMo13536R != 1) {
                jsonReader.mo13537X();
                jsonReader.mo13548x();
            } else {
                iMo13539e0 = jsonReader.mo13539e0();
            }
        }
        if (strMo13546s == null) {
            return null;
        }
        switch (strMo13546s.hashCode()) {
            case 3239:
                b10 = !strMo13546s.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                b10 = !strMo13546s.equals("fl") ? (byte) -1 : (byte) 1;
                break;
            case 3295:
                if (!strMo13546s.equals("gf")) {
                    b10 = -1;
                }
                break;
            case 3307:
                b10 = !strMo13546s.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b10 = !strMo13546s.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b10 = !strMo13546s.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b10 = !strMo13546s.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b10 = !strMo13546s.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b10 = !strMo13546s.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b10 = !strMo13546s.equals("sh") ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b10 = !strMo13546s.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b10 = !strMo13546s.equals("st") ? (byte) -1 : (byte) 11;
                break;
            case 3705:
                b10 = !strMo13546s.equals("tm") ? (byte) -1 : (byte) 12;
                break;
            case 3710:
                b10 = !strMo13546s.equals("tr") ? (byte) -1 : (byte) 13;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                contentModelM13075a = CircleShapeParser.m13075a(jsonReader, lottieComposition, iMo13539e0);
                break;
            case 1:
                contentModelM13075a = ShapeFillParser.m13046a(jsonReader, lottieComposition);
                break;
            case 2:
                contentModelM13075a = GradientFillParser.m13094a(jsonReader, lottieComposition);
                break;
            case 3:
                contentModelM13075a = ShapeGroupParser.m13047a(jsonReader, lottieComposition);
                break;
            case 4:
                contentModelM13075a = GradientStrokeParser.m13095a(jsonReader, lottieComposition);
                break;
            case 5:
                contentModelM13075a = MergePathsParser.m13123a(jsonReader);
                lottieComposition.m24618a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                contentModelM13075a = RectangleShapeParser.m13041a(jsonReader, lottieComposition);
                break;
            case 7:
                contentModelM13075a = RoundedCornersParser.m13043a(jsonReader, lottieComposition);
                break;
            case 8:
                contentModelM13075a = RepeaterParser.m13042a(jsonReader, lottieComposition);
                break;
            case 9:
                contentModelM13075a = ShapePathParser.m13048a(jsonReader, lottieComposition);
                break;
            case 10:
                contentModelM13075a = PolystarShapeParser.m13040a(jsonReader, lottieComposition, iMo13539e0);
                break;
            case 11:
                contentModelM13075a = ShapeStrokeParser.m13049a(jsonReader, lottieComposition);
                break;
            case 12:
                contentModelM13075a = ShapeTrimPathParser.m13050a(jsonReader, lottieComposition);
                break;
            case 13:
                contentModelM13075a = AnimatableTransformParser.m13061g(jsonReader, lottieComposition);
                break;
            default:
                Logger3.m13824c("Unknown shape type " + strMo13546s);
                break;
        }
        while (jsonReader.mo13545p()) {
            jsonReader.mo13548x();
        }
        jsonReader.mo13541k();
        return contentModelM13075a;
    }
}
