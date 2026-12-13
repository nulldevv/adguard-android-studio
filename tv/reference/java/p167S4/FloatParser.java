package p167S4;

import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.l, reason: use source file name */
/* JADX INFO: compiled from: FloatParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class FloatParser implements ValueParser<Float> {

    /* JADX INFO: renamed from: a */
    public static final FloatParser f5304a = new FloatParser();

    @Override // p167S4.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float mo6045a(JsonReader jsonReader, float f9) {
        return Float.valueOf(JsonUtils.m6111g(jsonReader) * f9);
    }
}
