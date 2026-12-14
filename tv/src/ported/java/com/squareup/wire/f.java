package com.squareup.wire;

/** ProtoAdapter.kt */
public final class f extends com.squareup.wire.q {
    public f() {
        super(com.squareup.wire.d.FIXED32, kotlin.jvm.internal.G.b(Float.TYPE), (String) null, com.squareup.wire.y.PROTO_2, (Object) Float.valueOf(0.0f));
    }

    public Float a(com.squareup.wire.t reader) {
        kotlin.jvm.internal.p.f((Object) reader, "reader");
        kotlin.jvm.internal.j item = kotlin.jvm.internal.j.a;
        int value = reader.m();
        float value2 = Float.intBitsToFloat(value);
        return Float.valueOf(value2);
    }

    public void b(com.squareup.wire.u writer, float value) {
        kotlin.jvm.internal.p.f((Object) writer, "writer");
        int value2 = Float.floatToIntBits(value);
        writer.b(value2);
    }

    public void c(com.squareup.wire.w writer, float value) {
        kotlin.jvm.internal.p.f((Object) writer, "writer");
        int value2 = Float.floatToIntBits(value);
        writer.h(value2);
    }

    public int d(float value) {
        return 4;
    }

    public Object decode(com.squareup.wire.t item) {
        Float item2 = this.a(item);
        return item2;
    }

    public Float e(float value) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public void encode(com.squareup.wire.u item, Object object) {
        Number number = (Number) object;
        float value = number.floatValue();
        this.b(item, value);
    }

    public void encode(com.squareup.wire.w item, Object object) {
        Number number = (Number) object;
        float value = number.floatValue();
        this.c(item, value);
    }

    public int encodedSize(Object object) {
        Number number = (Number) object;
        float value = number.floatValue();
        return this.d(value);
    }

    public Object redact(Object object) {
        Number number = (Number) object;
        float value = number.floatValue();
        Float item = this.e(value);
        return item;
    }
}
