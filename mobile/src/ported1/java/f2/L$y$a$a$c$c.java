package f2;

/** TabFragment.kt */
public final class L$y$a$a$c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final String i;

    public L$y$a$a$c$c(String text, String text2) {
        super(1);
        this.e = text;
        this.i = text2;
    }

    public final Boolean a(f2.L$y$a$a$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = it.j();
        String text2 = this.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        String text3 = it.k();
        String text4 = this.i;
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        f2.L$y$a$a$c item = (f2.L$y$a$a$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
