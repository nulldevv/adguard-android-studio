package com.squareup.wire;

/** ProtoAdapter.kt */
public final class r$b extends com.squareup.wire.q {
    public r$b(com.squareup.wire.d item, kotlin.reflect.KClass kClass, com.squareup.wire.y item2, Z8.e item3) {
        super(item, kClass, (String) null, item2, (Object) item3);
    }

    public Z8.e a(com.squareup.wire.t reader) {
        kotlin.jvm.internal.p.g((Object) reader, "reader");
        return reader.l();
    }

    public void b(com.squareup.wire.u writer, Z8.e value) {
        kotlin.jvm.internal.p.g((Object) writer, "writer");
        kotlin.jvm.internal.p.g((Object) value, "value");
        writer.a(value);
    }

    public void c(com.squareup.wire.w writer, Z8.e value) {
        kotlin.jvm.internal.p.g((Object) writer, "writer");
        kotlin.jvm.internal.p.g((Object) value, "value");
        writer.g(value);
    }

    public int d(Z8.e value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        return value.u();
    }

    public Object decode(com.squareup.wire.t item) {
        Z8.e item2 = this.a(item);
        return item2;
    }

    public Z8.e e(Z8.e value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public void encode(com.squareup.wire.u item, Object object) {
        Z8.e item2 = (Z8.e) object;
        this.b(item, item2);
    }

    public void encode(com.squareup.wire.w item, Object object) {
        Z8.e item2 = (Z8.e) object;
        this.c(item, item2);
    }

    public int encodedSize(Object object) {
        Z8.e item = (Z8.e) object;
        return this.d(item);
    }

    public Object redact(Object object) {
        Z8.e item = (Z8.e) object;
        Z8.e item2 = this.e(item);
        return item2;
    }
}
