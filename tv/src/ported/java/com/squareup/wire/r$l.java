package com.squareup.wire;

/** ProtoAdapter.kt */
public final class r$l extends com.squareup.wire.q {
    public r$l(com.squareup.wire.d item, kotlin.reflect.KClass kClass, com.squareup.wire.y item2) {
        super(item, kClass, (String) null, item2, (Object) "");
    }

    public String a(com.squareup.wire.t reader) {
        kotlin.jvm.internal.p.f((Object) reader, "reader");
        return reader.o();
    }

    public void b(com.squareup.wire.u writer, String value) {
        kotlin.jvm.internal.p.f((Object) writer, "writer");
        kotlin.jvm.internal.p.f((Object) value, "value");
        writer.e(value);
    }

    public void c(com.squareup.wire.w writer, String value) {
        kotlin.jvm.internal.p.f((Object) writer, "writer");
        kotlin.jvm.internal.p.f((Object) value, "value");
        writer.l(value);
    }

    public int d(String value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        long value2 = h8.u.b(value, 0, 0, 3, (Object) null);
        return (int) value2;
    }

    public Object decode(com.squareup.wire.t item) {
        String text = this.a(item);
        return text;
    }

    public String e(String value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public void encode(com.squareup.wire.u item, Object object) {
        String text = (String) object;
        this.b(item, text);
    }

    public void encode(com.squareup.wire.w item, Object object) {
        String text = (String) object;
        this.c(item, text);
    }

    public int encodedSize(Object object) {
        String text = (String) object;
        return this.d(text);
    }

    public Object redact(Object object) {
        String text = (String) object;
        String text2 = this.e(text);
        return text2;
    }
}
