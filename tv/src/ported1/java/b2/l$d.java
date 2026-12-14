package b2;

/** TvDialogAllowlistViewModel.kt */
public final class l$d extends kotlin.jvm.internal.r implements B6.a {
    public final b2.l e;
    public final String i;
    public final boolean j;

    public l$d(b2.l item, String text, boolean flag) {
        super(0);
        this.e = item;
        this.i = text;
        this.j = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        b2.l item = this.e;
        java.util.List list = b2.l.c(item);
        String text = this.i;
        boolean flag = list.contains((Object) text);
        boolean flag2 = (flag ^ true);
        boolean flag3 = this.j;
        if (flag2 != flag3) {
            if (!flag3) {
                String text2 = this.i;
                list.add((Object) text2);
                b2.l item2 = this.e;
                com.adguard.android.management.filtering.a item3 = b2.l.d(item2);
                String text3 = n6.q.v0((Iterable) list, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
                item3.N(text3);
                return;
            }
            String text4 = this.i;
            list.remove((Object) text4);
            b2.l item4 = this.e;
            com.adguard.android.management.filtering.a item5 = b2.l.d(item4);
            String text5 = n6.q.v0((Iterable) list, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
            item5.N(text5);
            return;
        }
    }
}
