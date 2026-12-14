package com.squareup.wire;

/** ProtoAdapter.kt */
public final class r$k extends com.squareup.wire.q {
    public r$k(com.squareup.wire.d item, kotlin.reflect.KClass kClass, com.squareup.wire.y item2) {
        super(item, kClass, (String) null, item2, (Object) Long.valueOf(0L));
    }

    public Long a(com.squareup.wire.t reader) {
        kotlin.jvm.internal.p.f((Object) reader, "reader");
        com.squareup.wire.u$a item = com.squareup.wire.u.b;
        long value = reader.r();
        long value2 = item.b(value);
        return Long.valueOf(value2);
    }

    public void b(com.squareup.wire.u writer, long value) {
        kotlin.jvm.internal.p.f((Object) writer, "writer");
        com.squareup.wire.u$a item = com.squareup.wire.u.b;
        long value2 = item.d(value);
        writer.h(value2);
    }

    public void c(com.squareup.wire.w writer, long value) {
        kotlin.jvm.internal.p.f((Object) writer, "writer");
        com.squareup.wire.u$a item = com.squareup.wire.u.b;
        long value2 = item.d(value);
        writer.p(value2);
    }

    public int d(long value) {
        com.squareup.wire.u$a item = com.squareup.wire.u.b;
        long value2 = item.d(value);
        return item.i(value2);
    }

    public Object decode(com.squareup.wire.t item) {
        Long item2 = this.a(item);
        return item2;
    }

    public Long e(long value) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public void encode(com.squareup.wire.u item, Object object) {
        Number number = (Number) object;
        long value = number.longValue();
        this.b(item, value);
    }

    public void encode(com.squareup.wire.w item, Object object) {
        Number number = (Number) object;
        long value = number.longValue();
        this.c(item, value);
    }

    public int encodedSize(Object object) {
        Number number = (Number) object;
        long value = number.longValue();
        return this.d(value);
    }

    public Object redact(Object object) {
        Number number = (Number) object;
        long value = number.longValue();
        Long item = this.e(value);
        return item;
    }
}
