package f2;

/** BrowserSearchClearableFragment.kt */
public final class l$e$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public l$e$c(String text) {
        super(1);
        this.e = text;
    }

    public final Boolean a(f2.l$e it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        String text2 = it.i();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        f2.l$e item = (f2.l$e) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
