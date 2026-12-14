package I5;

/** RootShell.kt */
public final class a$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I5.a$b e;

    public a$b$a(I5.a$b item) {
        super(1);
        this.e = item;
    }

    public final void a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I5.a$b item = this.e;
        I5.a$b.a(item, it);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        e7.E item = e7.E.a;
        return item;
    }
}
