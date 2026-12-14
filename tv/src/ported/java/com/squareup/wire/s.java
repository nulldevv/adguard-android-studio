package com.squareup.wire;

/** ProtoAdapter.kt */
public final class s extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.squareup.wire.q e;
    public final Object i;

    public s(com.squareup.wire.q item, Object object) {
        super(1);
        this.e = item;
        this.i = object;
    }

    public final void a(com.squareup.wire.u forwardWriter) {
        kotlin.jvm.internal.p.f((Object) forwardWriter, "forwardWriter");
        com.squareup.wire.q item = this.e;
        Object object = this.i;
        item.encode(forwardWriter, object);
    }

    public Object invoke(Object object) {
        com.squareup.wire.u item = (com.squareup.wire.u) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
