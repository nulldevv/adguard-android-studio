package p167S4;

import p176T4.JsonReader;
import p194V4.ScaleXY;

/* JADX INFO: renamed from: S4.G, reason: use source file name */
/* JADX INFO: compiled from: ScaleXYParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ScaleXYParser implements ValueParser<ScaleXY> {

    /* JADX INFO: renamed from: a */
    public static final ScaleXYParser f5271a = new ScaleXYParser();

    @Override // p167S4.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScaleXY mo6045a(JsonReader jsonReader, float f9) {
        boolean z9 = jsonReader.mo6350J() == JsonReader.b.BEGIN_ARRAY;
        if (z9) {
            jsonReader.mo6358i();
        }
        float fMo6352O = (float) jsonReader.mo6352O();
        float fMo6352O2 = (float) jsonReader.mo6352O();
        while (jsonReader.mo6362o()) {
            jsonReader.mo6365w();
        }
        if (z9) {
            jsonReader.mo6361m();
        }
        return new ScaleXY((fMo6352O / 100.0f) * f9, (fMo6352O2 / 100.0f) * f9);
    }
}
