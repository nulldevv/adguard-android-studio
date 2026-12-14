package f2;

/** BrowserSearchClearableFragment.kt */
public final class l$d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public l$d$c(String text) {
        super(1);
        this.e = text;
    }

    public final Boolean a(f2.l$d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = it.i();
        String text2 = this.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        f2.l$d item = (f2.l$d) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
