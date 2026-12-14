package com.squareup.wire;

/** ReverseProtoWriter.kt */
public final class w$c extends kotlin.jvm.internal.r implements t7.a {
    public final com.squareup.wire.w e;

    public w$c(com.squareup.wire.w item) {
        super(0);
        this.e = item;
    }

    public final com.squareup.wire.u a() {
        com.squareup.wire.w item = this.e;
        Z8.b item2 = com.squareup.wire.w.a(item);
        return new com.squareup.wire.u((Z8.c) item2);
    }

    public Object invoke() {
        com.squareup.wire.u item = this.a();
        return item;
    }
}
