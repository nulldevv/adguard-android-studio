package f2;

/** OpenedTabsFragment.kt */
public final class w$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public w$b$b(String text) {
        super(1);
        this.e = text;
    }

    public final Boolean a(f2.w$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        String text2 = it.j();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        f2.w$b item = (f2.w$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
