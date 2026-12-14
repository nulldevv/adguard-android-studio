package com.google.crypto.tink.shaded.protobuf;

/** Protobuf.java */
public final class d0 {
    public static final com.google.crypto.tink.shaded.protobuf.d0 c;
    public final com.google.crypto.tink.shaded.protobuf.i0 a;
    public final java.util.concurrent.ConcurrentMap b;

    static {
        com.google.crypto.tink.shaded.protobuf.d0 item = new com.google.crypto.tink.shaded.protobuf.d0();
        c = item;
    }

    public d0() {
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = new java.util.concurrent.ConcurrentHashMap();
        this.b = concurrentHashMap;
        com.google.crypto.tink.shaded.protobuf.J item = new com.google.crypto.tink.shaded.protobuf.J();
        this.a = item;
    }

    public static com.google.crypto.tink.shaded.protobuf.d0 a() {
        return com.google.crypto.tink.shaded.protobuf.d0.c;
    }

    public com.google.crypto.tink.shaded.protobuf.h0 b(Class type, com.google.crypto.tink.shaded.protobuf.h0 item) {
        com.google.crypto.tink.shaded.protobuf.A.b((Object) type, "messageType");
        com.google.crypto.tink.shaded.protobuf.A.b((Object) item, "schema");
        java.util.concurrent.ConcurrentMap concurrentMap = this.b;
        Object object = concurrentMap.putIfAbsent((Object) type, (Object) item);
        return (com.google.crypto.tink.shaded.protobuf.h0) object;
    }

    public com.google.crypto.tink.shaded.protobuf.h0 c(Class type) {
        com.google.crypto.tink.shaded.protobuf.A.b((Object) type, "messageType");
        java.util.concurrent.ConcurrentMap concurrentMap = this.b;
        Object object = ((java.util.Map) concurrentMap).get((Object) type);
        com.google.crypto.tink.shaded.protobuf.h0 item = (com.google.crypto.tink.shaded.protobuf.h0) object;
        if (item != null) {
            return item;
        }
        com.google.crypto.tink.shaded.protobuf.i0 item2 = this.a;
        com.google.crypto.tink.shaded.protobuf.h0 item3 = item2.a(type);
        com.google.crypto.tink.shaded.protobuf.h0 item4 = this.b(type, item3);
        if (item4 == null) {
            return item3;
        }
        return item4;
    }

    public com.google.crypto.tink.shaded.protobuf.h0 d(Object object) {
        Class type = object.getClass();
        return this.c(type);
    }
}
