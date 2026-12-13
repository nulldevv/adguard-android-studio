package p226W5;

import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.r, reason: use source file name */
/* JADX INFO: compiled from: IntegerParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class IntegerParser implements ValueParser<Integer> {

    /* JADX INFO: renamed from: a */
    public static final IntegerParser f11795a = new IntegerParser();

    @Override // p226W5.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo13037a(JsonReader jsonReader, float f10) {
        return Integer.valueOf(Math.round(JsonUtils.m13103g(jsonReader) * f10));
    }
}
