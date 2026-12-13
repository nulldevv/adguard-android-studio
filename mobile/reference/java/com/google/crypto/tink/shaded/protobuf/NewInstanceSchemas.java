package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.Z, reason: use source file name */
/* JADX INFO: compiled from: NewInstanceSchemas.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NewInstanceSchemas {

    /* JADX INFO: renamed from: a */
    public static final NewInstanceSchema f26177a = m25165c();

    /* JADX INFO: renamed from: b */
    public static final NewInstanceSchema f26178b = new NewInstanceSchemaLite();

    /* JADX INFO: renamed from: a */
    public static NewInstanceSchema m25163a() {
        return f26177a;
    }

    /* JADX INFO: renamed from: b */
    public static NewInstanceSchema m25164b() {
        return f26178b;
    }

    /* JADX INFO: renamed from: c */
    public static NewInstanceSchema m25165c() {
        try {
            return (NewInstanceSchema) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
