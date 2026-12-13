package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s, reason: use source file name */
/* JADX INFO: compiled from: ExtensionSchemas.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ExtensionSchemas {

    /* JADX INFO: renamed from: a */
    public static final ExtensionSchema<?> f26306a = new ExtensionSchemaLite();

    /* JADX INFO: renamed from: b */
    public static final ExtensionSchema<?> f26307b = m25726c();

    /* JADX INFO: renamed from: a */
    public static ExtensionSchema<?> m25724a() {
        ExtensionSchema<?> extensionSchema = f26307b;
        if (extensionSchema != null) {
            return extensionSchema;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* JADX INFO: renamed from: b */
    public static ExtensionSchema<?> m25725b() {
        return f26306a;
    }

    /* JADX INFO: renamed from: c */
    public static ExtensionSchema<?> m25726c() {
        try {
            return (ExtensionSchema) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
