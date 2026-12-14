package I2;

/** AllowListViewModel.kt */
public final class g$m extends kotlin.jvm.internal.r implements t7.a {
    public final I2.g e;
    public final String i;
    public final boolean j;

    public g$m(I2.g item, String text, boolean flag) {
        super(0);
        this.e = item;
        this.i = text;
        this.j = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.g item = this.e;
        java.util.List list = item.p();
        String text = this.i;
        boolean flag = list.contains((Object) text);
        boolean flag2 = (flag ^ true);
        boolean flag3 = this.j;
        if (flag2 != flag3) {
            if (!flag3) {
                String text2 = this.i;
                list.add((Object) text2);
                I2.g item2 = this.e;
                com.adguard.android.management.filtering.a item3 = I2.g.e(item2);
                String text3 = f7.q.u0((Iterable) list, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
                item3.R1(text3);
                return;
            }
            String text4 = this.i;
            list.remove((Object) text4);
            I2.g item4 = this.e;
            com.adguard.android.management.filtering.a item5 = I2.g.e(item4);
            String text5 = f7.q.u0((Iterable) list, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
            item5.R1(text5);
            return;
        }
    }
}
