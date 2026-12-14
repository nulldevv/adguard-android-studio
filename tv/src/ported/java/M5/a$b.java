package M5;

/** FieldBinding.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.squareup.wire.A e;

    public a$b(com.squareup.wire.A item) {
        super(1);
        this.e = item;
    }

    public final Object a(com.squareup.wire.m$a builder) {
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        com.squareup.wire.h item = (com.squareup.wire.h) builder;
        com.squareup.wire.A item2 = this.e;
        return item.h(item2);
    }

    public Object invoke(Object object) {
        com.squareup.wire.m$a item = (com.squareup.wire.m$a) object;
        return this.a(item);
    }
}
