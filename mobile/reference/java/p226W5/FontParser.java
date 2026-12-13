package p226W5;

import p176R5.Font;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.n, reason: use source file name */
/* JADX INFO: compiled from: FontParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class FontParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11788a = JsonReader.a.m13549a("fFamily", "fName", "fStyle", "ascent");

    /* JADX INFO: renamed from: a */
    public static Font m13088a(JsonReader jsonReader) {
        jsonReader.mo13543m();
        String strMo13546s = null;
        String strMo13546s2 = null;
        float fMo13535O = 0.0f;
        String strMo13546s3 = null;
        while (jsonReader.mo13545p()) {
            int iMo13536R = jsonReader.mo13536R(f11788a);
            if (iMo13536R == 0) {
                strMo13546s = jsonReader.mo13546s();
            } else if (iMo13536R == 1) {
                strMo13546s3 = jsonReader.mo13546s();
            } else if (iMo13536R == 2) {
                strMo13546s2 = jsonReader.mo13546s();
            } else if (iMo13536R != 3) {
                jsonReader.mo13537X();
                jsonReader.mo13548x();
            } else {
                fMo13535O = (float) jsonReader.mo13535O();
            }
        }
        jsonReader.mo13541k();
        return new Font(strMo13546s, strMo13546s3, strMo13546s2, fMo13535O);
    }
}
