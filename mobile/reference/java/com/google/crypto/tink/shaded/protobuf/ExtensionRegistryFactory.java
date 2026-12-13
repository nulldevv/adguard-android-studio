package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o, reason: use source file name */
/* JADX INFO: compiled from: ExtensionRegistryFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ExtensionRegistryFactory {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f26286a = m25650c();

    /* JADX INFO: renamed from: a */
    public static ExtensionRegistryLite m25648a() {
        ExtensionRegistryLite extensionRegistryLiteM25649b = m25649b("getEmptyRegistry");
        return extensionRegistryLiteM25649b != null ? extensionRegistryLiteM25649b : ExtensionRegistryLite.f26289d;
    }

    /* JADX INFO: renamed from: b */
    public static final ExtensionRegistryLite m25649b(String str) {
        Class<?> cls = f26286a;
        if (cls == null) {
            return null;
        }
        try {
            return (ExtensionRegistryLite) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Class<?> m25650c() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
