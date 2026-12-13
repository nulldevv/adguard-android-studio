package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.O, reason: use source file name */
/* JADX INFO: compiled from: MapFieldSchemas.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MapFieldSchemas {

    /* JADX INFO: renamed from: a */
    public static final MapFieldSchema f26151a = m25054c();

    /* JADX INFO: renamed from: b */
    public static final MapFieldSchema f26152b = new MapFieldSchemaLite();

    /* JADX INFO: renamed from: a */
    public static MapFieldSchema m25052a() {
        return f26151a;
    }

    /* JADX INFO: renamed from: b */
    public static MapFieldSchema m25053b() {
        return f26152b;
    }

    /* JADX INFO: renamed from: c */
    public static MapFieldSchema m25054c() {
        try {
            return (MapFieldSchema) Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
