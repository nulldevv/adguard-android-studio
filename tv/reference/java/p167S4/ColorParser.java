package p167S4;

import android.graphics.Color;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.g, reason: use source file name */
/* JADX INFO: compiled from: ColorParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ColorParser implements ValueParser<Integer> {

    /* JADX INFO: renamed from: a */
    public static final ColorParser f5288a = new ColorParser();

    @Override // p167S4.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo6045a(JsonReader jsonReader, float f9) {
        boolean z9 = jsonReader.mo6350J() == JsonReader.b.BEGIN_ARRAY;
        if (z9) {
            jsonReader.mo6358i();
        }
        double dMo6352O = jsonReader.mo6352O();
        double dMo6352O2 = jsonReader.mo6352O();
        double dMo6352O3 = jsonReader.mo6352O();
        double dMo6352O4 = jsonReader.mo6350J() == JsonReader.b.NUMBER ? jsonReader.mo6352O() : 1.0d;
        if (z9) {
            jsonReader.mo6361m();
        }
        if (dMo6352O <= 1.0d && dMo6352O2 <= 1.0d && dMo6352O3 <= 1.0d) {
            dMo6352O *= 255.0d;
            dMo6352O2 *= 255.0d;
            dMo6352O3 *= 255.0d;
            if (dMo6352O4 <= 1.0d) {
                dMo6352O4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dMo6352O4, (int) dMo6352O, (int) dMo6352O2, (int) dMo6352O3));
    }
}
