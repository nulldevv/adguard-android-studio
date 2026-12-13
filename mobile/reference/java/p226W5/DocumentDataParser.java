package p226W5;

import p176R5.DocumentData;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.i, reason: use source file name */
/* JADX INFO: compiled from: DocumentDataParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class DocumentDataParser implements ValueParser<DocumentData> {

    /* JADX INFO: renamed from: a */
    public static final DocumentDataParser f11771a = new DocumentDataParser();

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f11772b = JsonReader.a.m13549a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    @Override // p226W5.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DocumentData mo13037a(JsonReader jsonReader, float f10) {
        DocumentData.a aVar = DocumentData.a.CENTER;
        jsonReader.mo13543m();
        DocumentData.a aVar2 = aVar;
        String strMo13546s = null;
        String strMo13546s2 = null;
        float fMo13535O = 0.0f;
        float fMo13535O2 = 0.0f;
        float fMo13535O3 = 0.0f;
        float fMo13535O4 = 0.0f;
        int iMo13539e0 = 0;
        int iM13100d = 0;
        int iM13100d2 = 0;
        boolean zMo13547v = true;
        while (jsonReader.mo13545p()) {
            switch (jsonReader.mo13536R(f11772b)) {
                case 0:
                    strMo13546s = jsonReader.mo13546s();
                    break;
                case 1:
                    strMo13546s2 = jsonReader.mo13546s();
                    break;
                case 2:
                    fMo13535O = (float) jsonReader.mo13535O();
                    break;
                case 3:
                    int iMo13539e1 = jsonReader.mo13539e0();
                    aVar2 = DocumentData.a.CENTER;
                    if (iMo13539e1 <= aVar2.ordinal() && iMo13539e1 >= 0) {
                        aVar2 = DocumentData.a.values()[iMo13539e1];
                    }
                    break;
                case 4:
                    iMo13539e0 = jsonReader.mo13539e0();
                    break;
                case 5:
                    fMo13535O2 = (float) jsonReader.mo13535O();
                    break;
                case 6:
                    fMo13535O3 = (float) jsonReader.mo13535O();
                    break;
                case 7:
                    iM13100d = JsonUtils.m13100d(jsonReader);
                    break;
                case 8:
                    iM13100d2 = JsonUtils.m13100d(jsonReader);
                    break;
                case 9:
                    fMo13535O4 = (float) jsonReader.mo13535O();
                    break;
                case 10:
                    zMo13547v = jsonReader.mo13547v();
                    break;
                default:
                    jsonReader.mo13537X();
                    jsonReader.mo13548x();
                    break;
            }
        }
        jsonReader.mo13541k();
        return new DocumentData(strMo13546s, strMo13546s2, fMo13535O, aVar2, iMo13539e0, fMo13535O2, fMo13535O3, iM13100d, iM13100d2, fMo13535O4, zMo13547v);
    }
}
