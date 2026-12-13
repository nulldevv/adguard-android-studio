package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.Z, reason: use source file name */
/* JADX INFO: compiled from: NewInstanceSchemas.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NewInstanceSchemas {

    /* JADX INFO: renamed from: a */
    public static final NewInstanceSchema f11790a = m13186c();

    /* JADX INFO: renamed from: b */
    public static final NewInstanceSchema f11791b = new NewInstanceSchemaLite();

    /* JADX INFO: renamed from: a */
    public static NewInstanceSchema m13184a() {
        return f11790a;
    }

    /* JADX INFO: renamed from: b */
    public static NewInstanceSchema m13185b() {
        return f11791b;
    }

    /* JADX INFO: renamed from: c */
    public static NewInstanceSchema m13186c() {
        try {
            return (NewInstanceSchema) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
