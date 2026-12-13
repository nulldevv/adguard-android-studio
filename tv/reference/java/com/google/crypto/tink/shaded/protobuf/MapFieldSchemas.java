package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.O, reason: use source file name */
/* JADX INFO: compiled from: MapFieldSchemas.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MapFieldSchemas {

    /* JADX INFO: renamed from: a */
    public static final MapFieldSchema f11764a = m13075c();

    /* JADX INFO: renamed from: b */
    public static final MapFieldSchema f11765b = new MapFieldSchemaLite();

    /* JADX INFO: renamed from: a */
    public static MapFieldSchema m13073a() {
        return f11764a;
    }

    /* JADX INFO: renamed from: b */
    public static MapFieldSchema m13074b() {
        return f11765b;
    }

    /* JADX INFO: renamed from: c */
    public static MapFieldSchema m13075c() {
        try {
            return (MapFieldSchema) Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
