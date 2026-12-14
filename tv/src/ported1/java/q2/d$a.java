package q2;

/** SimpleButler.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final p2.M e;

    public d$a(p2.M item) {
        super(1);
        this.e = item;
    }

    public final void a(B6.a block) {
        kotlin.jvm.internal.p.f((Object) block, "block");
        p2.M item = this.e;
        p2.O item2 = item.getBackground();
        q2.d$a$a item3 = new q2.d$a$a(block);
        item2.a((B6.a) item3);
    }

    public Object invoke(Object object) {
        B6.a item = (B6.a) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
