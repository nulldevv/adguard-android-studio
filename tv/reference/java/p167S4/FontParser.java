package p167S4;

import p122N4.Font;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.n, reason: use source file name */
/* JADX INFO: compiled from: FontParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class FontParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5307a = JsonReader.a.m6366a("fFamily", "fName", "fStyle", "ascent");

    /* JADX INFO: renamed from: a */
    public static Font m6096a(JsonReader jsonReader) {
        jsonReader.mo6360l();
        String strMo6363q = null;
        String strMo6363q2 = null;
        float fMo6352O = 0.0f;
        String strMo6363q3 = null;
        while (jsonReader.mo6362o()) {
            int iMo6353S = jsonReader.mo6353S(f5307a);
            if (iMo6353S == 0) {
                strMo6363q = jsonReader.mo6363q();
            } else if (iMo6353S == 1) {
                strMo6363q3 = jsonReader.mo6363q();
            } else if (iMo6353S == 2) {
                strMo6363q2 = jsonReader.mo6363q();
            } else if (iMo6353S != 3) {
                jsonReader.mo6354T();
                jsonReader.mo6365w();
            } else {
                fMo6352O = (float) jsonReader.mo6352O();
            }
        }
        jsonReader.mo6359j();
        return new Font(strMo6363q, strMo6363q3, strMo6363q2, fMo6352O);
    }
}
