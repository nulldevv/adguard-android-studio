package f2;

/** TabFragment.kt */
public final class L$y$a$a$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public L$y$a$a$c$b(String text) {
        super(1);
        this.e = text;
    }

    public final Boolean a(f2.L$y$a$a$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = it.i();
        String text2 = this.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        f2.L$y$a$a$c item = (f2.L$y$a$a$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
