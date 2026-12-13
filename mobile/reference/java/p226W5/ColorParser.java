package p226W5;

import android.graphics.Color;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.g, reason: use source file name */
/* JADX INFO: compiled from: ColorParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ColorParser implements ValueParser<Integer> {

    /* JADX INFO: renamed from: a */
    public static final ColorParser f11769a = new ColorParser();

    @Override // p226W5.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo13037a(JsonReader jsonReader, float f10) {
        boolean z9 = jsonReader.mo13533K() == JsonReader.b.BEGIN_ARRAY;
        if (z9) {
            jsonReader.mo13540i();
        }
        double dMo13535O = jsonReader.mo13535O();
        double dMo13535O2 = jsonReader.mo13535O();
        double dMo13535O3 = jsonReader.mo13535O();
        double dMo13535O4 = jsonReader.mo13533K() == JsonReader.b.NUMBER ? jsonReader.mo13535O() : 1.0d;
        if (z9) {
            jsonReader.mo13544n();
        }
        if (dMo13535O <= 1.0d && dMo13535O2 <= 1.0d && dMo13535O3 <= 1.0d) {
            dMo13535O *= 255.0d;
            dMo13535O2 *= 255.0d;
            dMo13535O3 *= 255.0d;
            if (dMo13535O4 <= 1.0d) {
                dMo13535O4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dMo13535O4, (int) dMo13535O, (int) dMo13535O2, (int) dMo13535O3));
    }
}
