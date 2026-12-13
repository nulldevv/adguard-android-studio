package p167S4;

import android.graphics.PointF;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.B, reason: use source file name */
/* JADX INFO: compiled from: PointFParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class PointFParser implements ValueParser<PointF> {

    /* JADX INFO: renamed from: a */
    public static final PointFParser f5266a = new PointFParser();

    @Override // p167S4.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF mo6045a(JsonReader jsonReader, float f9) {
        JsonReader.b bVarMo6350J = jsonReader.mo6350J();
        if (bVarMo6350J == JsonReader.b.BEGIN_ARRAY) {
            return JsonUtils.m6109e(jsonReader, f9);
        }
        if (bVarMo6350J == JsonReader.b.BEGIN_OBJECT) {
            return JsonUtils.m6109e(jsonReader, f9);
        }
        if (bVarMo6350J == JsonReader.b.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.mo6352O()) * f9, ((float) jsonReader.mo6352O()) * f9);
            while (jsonReader.mo6362o()) {
                jsonReader.mo6365w();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + bVarMo6350J);
    }
}
