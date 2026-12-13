package p167S4;

import p122N4.DocumentData;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.i, reason: use source file name */
/* JADX INFO: compiled from: DocumentDataParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class DocumentDataParser implements ValueParser<DocumentData> {

    /* JADX INFO: renamed from: a */
    public static final DocumentDataParser f5290a = new DocumentDataParser();

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f5291b = JsonReader.a.m6366a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    @Override // p167S4.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DocumentData mo6045a(JsonReader jsonReader, float f9) {
        DocumentData.a aVar = DocumentData.a.CENTER;
        jsonReader.mo6360l();
        DocumentData.a aVar2 = aVar;
        String strMo6363q = null;
        String strMo6363q2 = null;
        float fMo6352O = 0.0f;
        float fMo6352O2 = 0.0f;
        float fMo6352O3 = 0.0f;
        float fMo6352O4 = 0.0f;
        int iMo6356e0 = 0;
        int iM6108d = 0;
        int iM6108d2 = 0;
        boolean zMo6364u = true;
        while (jsonReader.mo6362o()) {
            switch (jsonReader.mo6353S(f5291b)) {
                case 0:
                    strMo6363q = jsonReader.mo6363q();
                    break;
                case 1:
                    strMo6363q2 = jsonReader.mo6363q();
                    break;
                case 2:
                    fMo6352O = (float) jsonReader.mo6352O();
                    break;
                case 3:
                    int iMo6356e1 = jsonReader.mo6356e0();
                    aVar2 = DocumentData.a.CENTER;
                    if (iMo6356e1 <= aVar2.ordinal() && iMo6356e1 >= 0) {
                        aVar2 = DocumentData.a.values()[iMo6356e1];
                    }
                    break;
                case 4:
                    iMo6356e0 = jsonReader.mo6356e0();
                    break;
                case 5:
                    fMo6352O2 = (float) jsonReader.mo6352O();
                    break;
                case 6:
                    fMo6352O3 = (float) jsonReader.mo6352O();
                    break;
                case 7:
                    iM6108d = JsonUtils.m6108d(jsonReader);
                    break;
                case 8:
                    iM6108d2 = JsonUtils.m6108d(jsonReader);
                    break;
                case 9:
                    fMo6352O4 = (float) jsonReader.mo6352O();
                    break;
                case 10:
                    zMo6364u = jsonReader.mo6364u();
                    break;
                default:
                    jsonReader.mo6354T();
                    jsonReader.mo6365w();
                    break;
            }
        }
        jsonReader.mo6359j();
        return new DocumentData(strMo6363q, strMo6363q2, fMo6352O, aVar2, iMo6356e0, fMo6352O2, fMo6352O3, iM6108d, iM6108d2, fMo6352O4, zMo6364u);
    }
}
