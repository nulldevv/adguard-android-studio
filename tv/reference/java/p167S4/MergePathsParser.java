package p167S4;

import p140P4.MergePaths;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.y, reason: use source file name */
/* JADX INFO: compiled from: MergePathsParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class MergePathsParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5330a = JsonReader.a.m6366a("nm", "mm", "hd");

    /* JADX INFO: renamed from: a */
    public static MergePaths m6131a(JsonReader jsonReader) {
        String strMo6363q = null;
        boolean zMo6364u = false;
        MergePaths.a aVarForId = null;
        while (jsonReader.mo6362o()) {
            int iMo6353S = jsonReader.mo6353S(f5330a);
            if (iMo6353S == 0) {
                strMo6363q = jsonReader.mo6363q();
            } else if (iMo6353S == 1) {
                aVarForId = MergePaths.a.forId(jsonReader.mo6356e0());
            } else if (iMo6353S != 2) {
                jsonReader.mo6354T();
                jsonReader.mo6365w();
            } else {
                zMo6364u = jsonReader.mo6364u();
            }
        }
        return new MergePaths(strMo6363q, aVarForId, zMo6364u);
    }
}
