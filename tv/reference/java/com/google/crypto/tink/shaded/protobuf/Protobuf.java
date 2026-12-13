package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0, reason: use source file name */
/* JADX INFO: compiled from: Protobuf.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Protobuf {

    /* JADX INFO: renamed from: c */
    public static final Protobuf f11797c = new Protobuf();

    /* JADX INFO: renamed from: b */
    public final ConcurrentMap<Class<?>, Schema<?>> f11799b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final SchemaFactory f11798a = new ManifestSchemaFactory();

    /* JADX INFO: renamed from: a */
    public static Protobuf m13207a() {
        return f11797c;
    }

    /* JADX INFO: renamed from: b */
    public Schema<?> m13208b(Class<?> cls, Schema<?> schema) {
        Internal2.m12976b(cls, "messageType");
        Internal2.m12976b(schema, "schema");
        return this.f11799b.putIfAbsent(cls, schema);
    }

    /* JADX INFO: renamed from: c */
    public <T> Schema<T> m13209c(Class<T> cls) {
        Internal2.m12976b(cls, "messageType");
        Schema<T> schema = (Schema) this.f11799b.get(cls);
        if (schema != null) {
            return schema;
        }
        Schema<T> schemaMo13045a = this.f11798a.mo13045a(cls);
        Schema<T> schema2 = (Schema<T>) m13208b(cls, schemaMo13045a);
        return schema2 != null ? schema2 : schemaMo13045a;
    }

    /* JADX INFO: renamed from: d */
    public <T> Schema<T> m13210d(T t9) {
        return m13209c(t9.getClass());
    }
}
