package n3;

/** SimpleButler.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final m3.N e;

    public d$a(m3.N item) {
        super(1);
        this.e = item;
    }

    public final void a(t7.a block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        m3.N item = this.e;
        m3.P item2 = item.getBackground();
        n3.d$a$a item3 = new n3.d$a$a(block);
        item2.d((t7.a) item3);
    }

    public Object invoke(Object object) {
        t7.a item = (t7.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
