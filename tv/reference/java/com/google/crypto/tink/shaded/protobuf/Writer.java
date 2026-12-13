package com.google.crypto.tink.shaded.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.v0, reason: use source file name */
/* JADX INFO: compiled from: Writer.java */
/* JADX INFO: loaded from: classes2.dex */
public interface Writer {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.v0$a */
    /* JADX INFO: compiled from: Writer.java */
    public enum a {
        ASCENDING,
        DESCENDING
    }

    /* JADX INFO: renamed from: A */
    void mo13607A(int i9, List<Integer> list, boolean z9);

    /* JADX INFO: renamed from: B */
    void mo13608B(int i9, List<Boolean> list, boolean z9);

    /* JADX INFO: renamed from: C */
    void mo13609C(int i9, ByteString byteString);

    /* JADX INFO: renamed from: D */
    void mo13610D(int i9, List<Integer> list, boolean z9);

    /* JADX INFO: renamed from: E */
    void mo13611E(int i9, List<Long> list, boolean z9);

    /* JADX INFO: renamed from: F */
    void mo13612F(int i9, long j9);

    /* JADX INFO: renamed from: G */
    void mo13613G(int i9, float f9);

    @Deprecated
    /* JADX INFO: renamed from: H */
    void mo13614H(int i9);

    /* JADX INFO: renamed from: I */
    void mo13615I(int i9, List<Integer> list, boolean z9);

    /* JADX INFO: renamed from: J */
    void mo13616J(int i9, int i10);

    /* JADX INFO: renamed from: K */
    void mo13617K(int i9, List<Long> list, boolean z9);

    /* JADX INFO: renamed from: L */
    void mo13618L(int i9, List<Integer> list, boolean z9);

    /* JADX INFO: renamed from: M */
    void mo13619M(int i9, List<Double> list, boolean z9);

    /* JADX INFO: renamed from: N */
    void mo13620N(int i9, int i10);

    /* JADX INFO: renamed from: O */
    void mo13621O(int i9, List<ByteString> list);

    /* JADX INFO: renamed from: a */
    void mo13624a(int i9, List<Float> list, boolean z9);

    /* JADX INFO: renamed from: b */
    void mo13625b(int i9, int i10);

    /* JADX INFO: renamed from: c */
    void mo13626c(int i9, Object obj);

    /* JADX INFO: renamed from: d */
    void mo13627d(int i9, int i10);

    /* JADX INFO: renamed from: e */
    void mo13628e(int i9, double d9);

    /* JADX INFO: renamed from: f */
    void mo13629f(int i9, List<Long> list, boolean z9);

    /* JADX INFO: renamed from: g */
    void mo13630g(int i9, Object obj, Schema schema);

    /* JADX INFO: renamed from: h */
    void mo13631h(int i9, List<Long> list, boolean z9);

    /* JADX INFO: renamed from: i */
    <K, V> void mo13632i(int i9, MapEntryLite.a<K, V> aVar, Map<K, V> map);

    /* JADX INFO: renamed from: j */
    void mo13633j(int i9, long j9);

    /* JADX INFO: renamed from: k */
    a mo13634k();

    /* JADX INFO: renamed from: l */
    void mo13635l(int i9, List<String> list);

    /* JADX INFO: renamed from: m */
    void mo13636m(int i9, String str);

    /* JADX INFO: renamed from: n */
    void mo13637n(int i9, long j9);

    @Deprecated
    /* JADX INFO: renamed from: o */
    void mo13638o(int i9, Object obj, Schema schema);

    @Deprecated
    /* JADX INFO: renamed from: p */
    void mo13639p(int i9, List<?> list, Schema schema);

    /* JADX INFO: renamed from: q */
    void mo13640q(int i9, List<Integer> list, boolean z9);

    /* JADX INFO: renamed from: r */
    void mo13641r(int i9, long j9);

    /* JADX INFO: renamed from: s */
    void mo13642s(int i9, boolean z9);

    /* JADX INFO: renamed from: t */
    void mo13643t(int i9, List<?> list, Schema schema);

    /* JADX INFO: renamed from: u */
    void mo13644u(int i9, int i10);

    @Deprecated
    /* JADX INFO: renamed from: v */
    void mo13645v(int i9);

    /* JADX INFO: renamed from: w */
    void mo13646w(int i9, int i10);

    /* JADX INFO: renamed from: x */
    void mo13647x(int i9, List<Long> list, boolean z9);

    /* JADX INFO: renamed from: y */
    void mo13648y(int i9, List<Integer> list, boolean z9);

    /* JADX INFO: renamed from: z */
    void mo13649z(int i9, long j9);
}
