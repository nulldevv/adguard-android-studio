package com.squareup.wire;

/** ProtoAdapter.kt */
public final class r$a extends com.squareup.wire.q {
    public r$a(com.squareup.wire.d item, kotlin.reflect.KClass kClass, com.squareup.wire.y item2) {
        super(item, kClass, (String) null, item2, (Object) Boolean.FALSE);
    }

    public Boolean a(com.squareup.wire.t reader) {
        kotlin.jvm.internal.p.g((Object) reader, "reader");
        int value = reader.q();
        if (value != 0) {
            return Boolean.valueOf(true);
        }
        return Boolean.valueOf(false);
    }

    public void b(com.squareup.wire.u writer, boolean flag) {
        kotlin.jvm.internal.p.g((Object) writer, "writer");
        writer.g((flag ? 1 : 0));
    }

    public void c(com.squareup.wire.w writer, boolean flag) {
        kotlin.jvm.internal.p.g((Object) writer, "writer");
        writer.o((flag ? 1 : 0));
    }

    public int d(boolean flag) {
        return 1;
    }

    public Object decode(com.squareup.wire.t item) {
        Boolean item2 = this.a(item);
        return item2;
    }

    public Boolean e(boolean flag) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public void encode(com.squareup.wire.u item, Object object) {
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        this.b(item, flag);
    }

    public void encode(com.squareup.wire.w item, Object object) {
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        this.c(item, flag);
    }

    public int encodedSize(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        return this.d(flag);
    }

    public Object redact(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        Boolean item2 = this.e(flag);
        return item2;
    }
}
