package p226W5;

import p236X5.JsonReader;
import p256Z5.ScaleXY;

/* JADX INFO: renamed from: W5.G, reason: use source file name */
/* JADX INFO: compiled from: ScaleXYParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ScaleXYParser implements ValueParser<ScaleXY> {

    /* JADX INFO: renamed from: a */
    public static final ScaleXYParser f11752a = new ScaleXYParser();

    @Override // p226W5.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScaleXY mo13037a(JsonReader jsonReader, float f10) {
        boolean z9 = jsonReader.mo13533K() == JsonReader.b.BEGIN_ARRAY;
        if (z9) {
            jsonReader.mo13540i();
        }
        float fMo13535O = (float) jsonReader.mo13535O();
        float fMo13535O2 = (float) jsonReader.mo13535O();
        while (jsonReader.mo13545p()) {
            jsonReader.mo13548x();
        }
        if (z9) {
            jsonReader.mo13544n();
        }
        return new ScaleXY((fMo13535O / 100.0f) * f10, (fMo13535O2 / 100.0f) * f10);
    }
}
