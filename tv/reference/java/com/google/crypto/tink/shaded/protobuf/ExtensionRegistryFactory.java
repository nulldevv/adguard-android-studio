package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o, reason: use source file name */
/* JADX INFO: compiled from: ExtensionRegistryFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ExtensionRegistryFactory {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f11899a = m13671c();

    /* JADX INFO: renamed from: a */
    public static ExtensionRegistryLite m13669a() {
        ExtensionRegistryLite extensionRegistryLiteM13670b = m13670b("getEmptyRegistry");
        return extensionRegistryLiteM13670b != null ? extensionRegistryLiteM13670b : ExtensionRegistryLite.f11902d;
    }

    /* JADX INFO: renamed from: b */
    public static final ExtensionRegistryLite m13670b(String str) {
        Class<?> cls = f11899a;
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
    public static Class<?> m13671c() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
