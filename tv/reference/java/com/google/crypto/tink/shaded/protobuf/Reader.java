package com.google.crypto.tink.shaded.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.g0, reason: use source file name */
/* JADX INFO: compiled from: Reader.java */
/* JADX INFO: loaded from: classes2.dex */
public interface Reader {
    /* JADX INFO: renamed from: A */
    int mo13273A();

    /* JADX INFO: renamed from: B */
    void mo13274B(List<String> list);

    /* JADX INFO: renamed from: C */
    void mo13275C(List<String> list);

    /* JADX INFO: renamed from: D */
    ByteString mo13276D();

    /* JADX INFO: renamed from: E */
    void mo13277E(List<Float> list);

    /* JADX INFO: renamed from: F */
    int mo13278F();

    /* JADX INFO: renamed from: G */
    boolean mo13279G();

    /* JADX INFO: renamed from: H */
    int mo13280H();

    /* JADX INFO: renamed from: I */
    void mo13281I(List<ByteString> list);

    /* JADX INFO: renamed from: J */
    <K, V> void mo13282J(Map<K, V> map, MapEntryLite.a<K, V> aVar, ExtensionRegistryLite extensionRegistryLite);

    /* JADX INFO: renamed from: K */
    void mo13283K(List<Double> list);

    @Deprecated
    /* JADX INFO: renamed from: L */
    <T> void mo13284L(List<T> list, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite);

    /* JADX INFO: renamed from: M */
    long mo13285M();

    /* JADX INFO: renamed from: N */
    String mo13286N();

    /* JADX INFO: renamed from: O */
    void mo13287O(List<Long> list);

    /* JADX INFO: renamed from: a */
    void mo13288a(List<Integer> list);

    /* JADX INFO: renamed from: b */
    <T> void mo13289b(T t9, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite);

    /* JADX INFO: renamed from: c */
    long mo13290c();

    /* JADX INFO: renamed from: d */
    long mo13291d();

    /* JADX INFO: renamed from: e */
    void mo13292e(List<Integer> list);

    /* JADX INFO: renamed from: f */
    void mo13293f(List<Long> list);

    /* JADX INFO: renamed from: g */
    void mo13294g(List<Integer> list);

    int getTag();

    /* JADX INFO: renamed from: h */
    <T> void mo13295h(List<T> list, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite);

    /* JADX INFO: renamed from: i */
    int mo13296i();

    /* JADX INFO: renamed from: j */
    boolean mo13297j();

    /* JADX INFO: renamed from: k */
    <T> void mo13298k(T t9, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite);

    /* JADX INFO: renamed from: l */
    long mo13299l();

    /* JADX INFO: renamed from: m */
    void mo13300m(List<Long> list);

    /* JADX INFO: renamed from: n */
    int mo13301n();

    /* JADX INFO: renamed from: o */
    void mo13302o(List<Long> list);

    /* JADX INFO: renamed from: p */
    void mo13303p(List<Long> list);

    /* JADX INFO: renamed from: q */
    void mo13304q(List<Integer> list);

    /* JADX INFO: renamed from: r */
    void mo13305r(List<Integer> list);

    double readDouble();

    float readFloat();

    /* JADX INFO: renamed from: s */
    int mo13306s();

    /* JADX INFO: renamed from: t */
    void mo13307t(List<Integer> list);

    /* JADX INFO: renamed from: u */
    int mo13308u();

    /* JADX INFO: renamed from: v */
    long mo13309v();

    @Deprecated
    /* JADX INFO: renamed from: w */
    <T> T mo13310w(Class<T> cls, ExtensionRegistryLite extensionRegistryLite);

    /* JADX INFO: renamed from: x */
    void mo13311x(List<Boolean> list);

    /* JADX INFO: renamed from: y */
    String mo13312y();

    /* JADX INFO: renamed from: z */
    <T> T mo13313z(Class<T> cls, ExtensionRegistryLite extensionRegistryLite);
}
