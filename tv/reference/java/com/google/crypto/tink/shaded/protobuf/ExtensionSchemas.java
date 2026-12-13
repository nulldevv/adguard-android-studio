package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s, reason: use source file name */
/* JADX INFO: compiled from: ExtensionSchemas.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ExtensionSchemas {

    /* JADX INFO: renamed from: a */
    public static final ExtensionSchema<?> f11919a = new ExtensionSchemaLite();

    /* JADX INFO: renamed from: b */
    public static final ExtensionSchema<?> f11920b = m13747c();

    /* JADX INFO: renamed from: a */
    public static ExtensionSchema<?> m13745a() {
        ExtensionSchema<?> extensionSchema = f11920b;
        if (extensionSchema != null) {
            return extensionSchema;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* JADX INFO: renamed from: b */
    public static ExtensionSchema<?> m13746b() {
        return f11919a;
    }

    /* JADX INFO: renamed from: c */
    public static ExtensionSchema<?> m13747c() {
        try {
            return (ExtensionSchema) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
