package com.squareup.wire;

/** ProtoAdapter.kt */
public final class b extends com.squareup.wire.q {
    public b() {
        super(com.squareup.wire.d.FIXED64, kotlin.jvm.internal.G.b(Double.TYPE), (String) null, com.squareup.wire.y.PROTO_2, (Object) Double.valueOf(0.0d));
    }

    public Double a(com.squareup.wire.t reader) {
        kotlin.jvm.internal.p.f((Object) reader, "reader");
        kotlin.jvm.internal.i item = kotlin.jvm.internal.i.a;
        long value = reader.n();
        double value2 = Double.longBitsToDouble(value);
        return Double.valueOf(value2);
    }

    public void b(com.squareup.wire.u writer, double value) {
        kotlin.jvm.internal.p.f((Object) writer, "writer");
        long value2 = Double.doubleToLongBits(value);
        writer.c(value2);
    }

    public void c(com.squareup.wire.w writer, double value) {
        kotlin.jvm.internal.p.f((Object) writer, "writer");
        long value2 = Double.doubleToLongBits(value);
        writer.i(value2);
    }

    public int d(double value) {
        return 8;
    }

    public Object decode(com.squareup.wire.t item) {
        Double item2 = this.a(item);
        return item2;
    }

    public Double e(double value) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public void encode(com.squareup.wire.u item, Object object) {
        Number number = (Number) object;
        double value = number.doubleValue();
        this.b(item, value);
    }

    public void encode(com.squareup.wire.w item, Object object) {
        Number number = (Number) object;
        double value = number.doubleValue();
        this.c(item, value);
    }

    public int encodedSize(Object object) {
        Number number = (Number) object;
        double value = number.doubleValue();
        return this.d(value);
    }

    public Object redact(Object object) {
        Number number = (Number) object;
        double value = number.doubleValue();
        Double item = this.e(value);
        return item;
    }
}
