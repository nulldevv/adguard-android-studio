package com.squareup.wire;

/** ProtoAdapter.kt */
public final class r$j extends com.squareup.wire.q {
    public r$j(com.squareup.wire.d item, kotlin.reflect.KClass kClass, com.squareup.wire.y item2) {
        super(item, kClass, (String) null, item2, (Object) Integer.valueOf(0));
    }

    public Integer a(com.squareup.wire.t reader) {
        kotlin.jvm.internal.p.f((Object) reader, "reader");
        com.squareup.wire.u$a item = com.squareup.wire.u.b;
        int value = reader.q();
        int value2 = item.a(value);
        return Integer.valueOf(value2);
    }

    public void b(com.squareup.wire.u writer, int value) {
        kotlin.jvm.internal.p.f((Object) writer, "writer");
        com.squareup.wire.u$a item = com.squareup.wire.u.b;
        int value2 = item.c(value);
        writer.g(value2);
    }

    public void c(com.squareup.wire.w writer, int value) {
        kotlin.jvm.internal.p.f((Object) writer, "writer");
        com.squareup.wire.u$a item = com.squareup.wire.u.b;
        int value2 = item.c(value);
        writer.o(value2);
    }

    public int d(int value) {
        com.squareup.wire.u$a item = com.squareup.wire.u.b;
        int value2 = item.c(value);
        return item.h(value2);
    }

    public Object decode(com.squareup.wire.t item) {
        Integer integer = this.a(item);
        return integer;
    }

    public Integer e(int value) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public void encode(com.squareup.wire.u item, Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.b(item, value);
    }

    public void encode(com.squareup.wire.w item, Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.c(item, value);
    }

    public int encodedSize(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        return this.d(value);
    }

    public Object redact(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        Integer integer = this.e(value);
        return integer;
    }
}
