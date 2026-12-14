package E6;

/** FieldBinding.kt */
public final class a$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.squareup.wire.A e;

    public a$d(com.squareup.wire.A item) {
        super(2);
        this.e = item;
    }

    public final void a(com.squareup.wire.m$a builder, Object object) {
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        com.squareup.wire.h item = (com.squareup.wire.h) builder;
        com.squareup.wire.A item2 = this.e;
        item.i(item2, object);
    }

    public Object invoke(Object object, Object object2) {
        com.squareup.wire.m$a item = (com.squareup.wire.m$a) object;
        this.a(item, object2);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
