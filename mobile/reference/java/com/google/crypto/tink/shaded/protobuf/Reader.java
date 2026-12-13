package com.google.crypto.tink.shaded.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.g0, reason: use source file name */
/* JADX INFO: compiled from: Reader.java */
/* JADX INFO: loaded from: classes3.dex */
public interface Reader {
    /* JADX INFO: renamed from: A */
    int mo25252A();

    /* JADX INFO: renamed from: B */
    void mo25253B(List<String> list);

    /* JADX INFO: renamed from: C */
    void mo25254C(List<String> list);

    /* JADX INFO: renamed from: D */
    ByteString3 mo25255D();

    /* JADX INFO: renamed from: E */
    void mo25256E(List<Float> list);

    /* JADX INFO: renamed from: F */
    int mo25257F();

    /* JADX INFO: renamed from: G */
    boolean mo25258G();

    /* JADX INFO: renamed from: H */
    int mo25259H();

    /* JADX INFO: renamed from: I */
    void mo25260I(List<ByteString3> list);

    /* JADX INFO: renamed from: J */
    <K, V> void mo25261J(Map<K, V> map, MapEntryLite.a<K, V> aVar, ExtensionRegistryLite extensionRegistryLite);

    /* JADX INFO: renamed from: K */
    void mo25262K(List<Double> list);

    @Deprecated
    /* JADX INFO: renamed from: L */
    <T> void mo25263L(List<T> list, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite);

    /* JADX INFO: renamed from: M */
    long mo25264M();

    /* JADX INFO: renamed from: N */
    String mo25265N();

    /* JADX INFO: renamed from: O */
    void mo25266O(List<Long> list);

    /* JADX INFO: renamed from: a */
    void mo25267a(List<Integer> list);

    /* JADX INFO: renamed from: b */
    <T> void mo25268b(T t10, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite);

    /* JADX INFO: renamed from: c */
    long mo25269c();

    /* JADX INFO: renamed from: d */
    long mo25270d();

    /* JADX INFO: renamed from: e */
    void mo25271e(List<Integer> list);

    /* JADX INFO: renamed from: f */
    void mo25272f(List<Long> list);

    /* JADX INFO: renamed from: g */
    void mo25273g(List<Integer> list);

    int getTag();

    /* JADX INFO: renamed from: h */
    <T> void mo25274h(List<T> list, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite);

    /* JADX INFO: renamed from: i */
    int mo25275i();

    /* JADX INFO: renamed from: j */
    boolean mo25276j();

    /* JADX INFO: renamed from: k */
    <T> void mo25277k(T t10, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite);

    /* JADX INFO: renamed from: l */
    long mo25278l();

    /* JADX INFO: renamed from: m */
    void mo25279m(List<Long> list);

    /* JADX INFO: renamed from: n */
    int mo25280n();

    /* JADX INFO: renamed from: o */
    void mo25281o(List<Long> list);

    /* JADX INFO: renamed from: p */
    void mo25282p(List<Long> list);

    /* JADX INFO: renamed from: q */
    void mo25283q(List<Integer> list);

    /* JADX INFO: renamed from: r */
    void mo25284r(List<Integer> list);

    double readDouble();

    float readFloat();

    /* JADX INFO: renamed from: s */
    int mo25285s();

    /* JADX INFO: renamed from: t */
    void mo25286t(List<Integer> list);

    /* JADX INFO: renamed from: u */
    int mo25287u();

    /* JADX INFO: renamed from: v */
    long mo25288v();

    @Deprecated
    /* JADX INFO: renamed from: w */
    <T> T mo25289w(Class<T> cls, ExtensionRegistryLite extensionRegistryLite);

    /* JADX INFO: renamed from: x */
    void mo25290x(List<Boolean> list);

    /* JADX INFO: renamed from: y */
    String mo25291y();

    /* JADX INFO: renamed from: z */
    <T> T mo25292z(Class<T> cls, ExtensionRegistryLite extensionRegistryLite);
}
