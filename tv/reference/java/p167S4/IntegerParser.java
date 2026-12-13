package p167S4;

import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.r, reason: use source file name */
/* JADX INFO: compiled from: IntegerParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class IntegerParser implements ValueParser<Integer> {

    /* JADX INFO: renamed from: a */
    public static final IntegerParser f5314a = new IntegerParser();

    @Override // p167S4.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo6045a(JsonReader jsonReader, float f9) {
        return Integer.valueOf(Math.round(JsonUtils.m6111g(jsonReader) * f9));
    }
}
