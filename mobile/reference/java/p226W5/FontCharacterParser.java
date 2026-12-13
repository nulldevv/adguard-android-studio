package p226W5;

import com.airbnb.lottie.LottieComposition;
import java.util.ArrayList;
import p176R5.FontCharacter;
import p196T5.ShapeGroup;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.m, reason: use source file name */
/* JADX INFO: compiled from: FontCharacterParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class FontCharacterParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11786a = JsonReader.a.m13549a("ch", "size", "w", "style", "fFamily", "data");

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f11787b = JsonReader.a.m13549a("shapes");

    /* JADX INFO: renamed from: a */
    public static FontCharacter m13087a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList();
        jsonReader.mo13543m();
        double dMo13535O = 0.0d;
        String strMo13546s = null;
        String strMo13546s2 = null;
        char cCharAt = 0;
        double dMo13535O2 = 0.0d;
        while (jsonReader.mo13545p()) {
            int iMo13536R = jsonReader.mo13536R(f11786a);
            if (iMo13536R == 0) {
                cCharAt = jsonReader.mo13546s().charAt(0);
            } else if (iMo13536R == 1) {
                dMo13535O2 = jsonReader.mo13535O();
            } else if (iMo13536R == 2) {
                dMo13535O = jsonReader.mo13535O();
            } else if (iMo13536R == 3) {
                strMo13546s = jsonReader.mo13546s();
            } else if (iMo13536R == 4) {
                strMo13546s2 = jsonReader.mo13546s();
            } else if (iMo13536R != 5) {
                jsonReader.mo13537X();
                jsonReader.mo13548x();
            } else {
                jsonReader.mo13543m();
                while (jsonReader.mo13545p()) {
                    if (jsonReader.mo13536R(f11787b) != 0) {
                        jsonReader.mo13537X();
                        jsonReader.mo13548x();
                    } else {
                        jsonReader.mo13540i();
                        while (jsonReader.mo13545p()) {
                            arrayList.add((ShapeGroup) ContentModelParser.m13077a(jsonReader, lottieComposition));
                        }
                        jsonReader.mo13544n();
                    }
                }
                jsonReader.mo13541k();
            }
        }
        jsonReader.mo13541k();
        return new FontCharacter(arrayList, cCharAt, dMo13535O2, dMo13535O, strMo13546s, strMo13546s2);
    }
}
