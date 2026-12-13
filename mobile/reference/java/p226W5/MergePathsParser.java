package p226W5;

import p196T5.MergePaths;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.y, reason: use source file name */
/* JADX INFO: compiled from: MergePathsParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class MergePathsParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11811a = JsonReader.a.m13549a("nm", "mm", "hd");

    /* JADX INFO: renamed from: a */
    public static MergePaths m13123a(JsonReader jsonReader) {
        String strMo13546s = null;
        boolean zMo13547v = false;
        MergePaths.a aVarForId = null;
        while (jsonReader.mo13545p()) {
            int iMo13536R = jsonReader.mo13536R(f11811a);
            if (iMo13536R == 0) {
                strMo13546s = jsonReader.mo13546s();
            } else if (iMo13536R == 1) {
                aVarForId = MergePaths.a.forId(jsonReader.mo13539e0());
            } else if (iMo13536R != 2) {
                jsonReader.mo13537X();
                jsonReader.mo13548x();
            } else {
                zMo13547v = jsonReader.mo13547v();
            }
        }
        return new MergePaths(strMo13546s, aVarForId, zMo13547v);
    }
}
