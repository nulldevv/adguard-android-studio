package com.squareup.wire;

/** ProtoAdapter.kt */
public final class r$b extends com.squareup.wire.q {
    public r$b(com.squareup.wire.d item, kotlin.reflect.KClass kClass, com.squareup.wire.y item2, h8.e item3) {
        super(item, kClass, (String) null, item2, (Object) item3);
    }

    public h8.e a(com.squareup.wire.t reader) {
        kotlin.jvm.internal.p.f((Object) reader, "reader");
        return reader.l();
    }

    public void b(com.squareup.wire.u writer, h8.e value) {
        kotlin.jvm.internal.p.f((Object) writer, "writer");
        kotlin.jvm.internal.p.f((Object) value, "value");
        writer.a(value);
    }

    public void c(com.squareup.wire.w writer, h8.e value) {
        kotlin.jvm.internal.p.f((Object) writer, "writer");
        kotlin.jvm.internal.p.f((Object) value, "value");
        writer.g(value);
    }

    public int d(h8.e value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        return value.u();
    }

    public Object decode(com.squareup.wire.t item) {
        h8.e item2 = this.a(item);
        return item2;
    }

    public h8.e e(h8.e value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public void encode(com.squareup.wire.u item, Object object) {
        h8.e item2 = (h8.e) object;
        this.b(item, item2);
    }

    public void encode(com.squareup.wire.w item, Object object) {
        h8.e item2 = (h8.e) object;
        this.c(item, item2);
    }

    public int encodedSize(Object object) {
        h8.e item = (h8.e) object;
        return this.d(item);
    }

    public Object redact(Object object) {
        h8.e item = (h8.e) object;
        h8.e item2 = this.e(item);
        return item2;
    }
}
