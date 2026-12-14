package M5;

/** FieldOrOneOfBinding.kt */
public final class b$a extends kotlin.jvm.internal.r implements B6.a {
    public final M5.b e;

    public b$a(M5.b item) {
        super(0);
        this.e = item;
    }

    public final com.squareup.wire.q a() {
        M5.b item = this.e;
        boolean flag = item.l();
        if (!flag) {
            M5.b item2 = this.e;
            com.squareup.wire.q item3 = item2.i();
            M5.b item4 = this.e;
            com.squareup.wire.A.a item5 = item4.f();
            com.squareup.wire.q item6 = item3.withLabel$wire_runtime(item5);
            kotlin.jvm.internal.p.d((Object) item6, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
            return item6;
        }
        com.squareup.wire.q$a item7 = com.squareup.wire.q.Companion;
        M5.b item8 = this.e;
        com.squareup.wire.q item9 = item8.e();
        kotlin.jvm.internal.p.d((Object) item9, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
        M5.b item10 = this.e;
        com.squareup.wire.q item11 = item10.i();
        kotlin.jvm.internal.p.d((Object) item11, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
        com.squareup.wire.q item12 = item7.f(item9, item11);
        kotlin.jvm.internal.p.d((Object) item12, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
        return item12;
    }

    public Object invoke() {
        com.squareup.wire.q item = this.a();
        return item;
    }
}
