package p226W5;

import android.graphics.PointF;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.B, reason: use source file name */
/* JADX INFO: compiled from: PointFParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class PointFParser implements ValueParser<PointF> {

    /* JADX INFO: renamed from: a */
    public static final PointFParser f11747a = new PointFParser();

    @Override // p226W5.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF mo13037a(JsonReader jsonReader, float f10) {
        JsonReader.b bVarMo13533K = jsonReader.mo13533K();
        if (bVarMo13533K == JsonReader.b.BEGIN_ARRAY) {
            return JsonUtils.m13101e(jsonReader, f10);
        }
        if (bVarMo13533K == JsonReader.b.BEGIN_OBJECT) {
            return JsonUtils.m13101e(jsonReader, f10);
        }
        if (bVarMo13533K == JsonReader.b.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.mo13535O()) * f10, ((float) jsonReader.mo13535O()) * f10);
            while (jsonReader.mo13545p()) {
                jsonReader.mo13548x();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + bVarMo13533K);
    }
}
