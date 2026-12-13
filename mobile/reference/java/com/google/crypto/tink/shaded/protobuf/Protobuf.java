package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0, reason: use source file name */
/* JADX INFO: compiled from: Protobuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Protobuf {

    /* JADX INFO: renamed from: c */
    public static final Protobuf f26184c = new Protobuf();

    /* JADX INFO: renamed from: b */
    public final ConcurrentMap<Class<?>, Schema<?>> f26186b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final SchemaFactory f26185a = new ManifestSchemaFactory();

    /* JADX INFO: renamed from: a */
    public static Protobuf m25186a() {
        return f26184c;
    }

    /* JADX INFO: renamed from: b */
    public Schema<?> m25187b(Class<?> cls, Schema<?> schema) {
        Internal2.m24955b(cls, "messageType");
        Internal2.m24955b(schema, "schema");
        return this.f26186b.putIfAbsent(cls, schema);
    }

    /* JADX INFO: renamed from: c */
    public <T> Schema<T> m25188c(Class<T> cls) {
        Internal2.m24955b(cls, "messageType");
        Schema<T> schema = (Schema) this.f26186b.get(cls);
        if (schema != null) {
            return schema;
        }
        Schema<T> schemaMo25024a = this.f26185a.mo25024a(cls);
        Schema<T> schema2 = (Schema<T>) m25187b(cls, schemaMo25024a);
        return schema2 != null ? schema2 : schemaMo25024a;
    }

    /* JADX INFO: renamed from: d */
    public <T> Schema<T> m25189d(T t10) {
        return m25188c(t10.getClass());
    }
}
