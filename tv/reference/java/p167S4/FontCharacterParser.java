package p167S4;

import com.airbnb.lottie.LottieComposition;
import java.util.ArrayList;
import p122N4.FontCharacter;
import p140P4.ShapeGroup;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.m, reason: use source file name */
/* JADX INFO: compiled from: FontCharacterParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class FontCharacterParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5305a = JsonReader.a.m6366a("ch", "size", "w", "style", "fFamily", "data");

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f5306b = JsonReader.a.m6366a("shapes");

    /* JADX INFO: renamed from: a */
    public static FontCharacter m6095a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList();
        jsonReader.mo6360l();
        double dMo6352O = 0.0d;
        String strMo6363q = null;
        String strMo6363q2 = null;
        char cCharAt = 0;
        double dMo6352O2 = 0.0d;
        while (jsonReader.mo6362o()) {
            int iMo6353S = jsonReader.mo6353S(f5305a);
            if (iMo6353S == 0) {
                cCharAt = jsonReader.mo6363q().charAt(0);
            } else if (iMo6353S == 1) {
                dMo6352O2 = jsonReader.mo6352O();
            } else if (iMo6353S == 2) {
                dMo6352O = jsonReader.mo6352O();
            } else if (iMo6353S == 3) {
                strMo6363q = jsonReader.mo6363q();
            } else if (iMo6353S == 4) {
                strMo6363q2 = jsonReader.mo6363q();
            } else if (iMo6353S != 5) {
                jsonReader.mo6354T();
                jsonReader.mo6365w();
            } else {
                jsonReader.mo6360l();
                while (jsonReader.mo6362o()) {
                    if (jsonReader.mo6353S(f5306b) != 0) {
                        jsonReader.mo6354T();
                        jsonReader.mo6365w();
                    } else {
                        jsonReader.mo6358i();
                        while (jsonReader.mo6362o()) {
                            arrayList.add((ShapeGroup) ContentModelParser.m6085a(jsonReader, lottieComposition));
                        }
                        jsonReader.mo6361m();
                    }
                }
                jsonReader.mo6359j();
            }
        }
        jsonReader.mo6359j();
        return new FontCharacter(arrayList, cCharAt, dMo6352O2, dMo6352O, strMo6363q, strMo6363q2);
    }
}
