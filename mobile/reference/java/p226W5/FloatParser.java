package p226W5;

import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.l, reason: use source file name */
/* JADX INFO: compiled from: FloatParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class FloatParser implements ValueParser<Float> {

    /* JADX INFO: renamed from: a */
    public static final FloatParser f11785a = new FloatParser();

    @Override // p226W5.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float mo13037a(JsonReader jsonReader, float f10) {
        return Float.valueOf(JsonUtils.m13103g(jsonReader) * f10);
    }
}
