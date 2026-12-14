package I2;

/** AllowListViewModel.kt */
public final class g$k extends kotlin.jvm.internal.r implements t7.a {
    public final I2.g e;
    public final int i;
    public final String j;
    public final boolean k;

    public g$k(I2.g item, int value, String text, boolean flag) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = text;
        this.k = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.g item = this.e;
        java.util.List list = item.n();
        int value = this.i;
        if (value == -1) {
            int value2 = list.size();
            String text = this.j;
            list.add(value2, (Object) text);
            I2.g item2 = this.e;
            com.adguard.android.management.filtering.a item3 = I2.g.e(item2);
            String text2 = f7.q.u0((Iterable) list, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
            item3.v9(text2);
            boolean flag = this.k;
            if (flag) {
                return;
            }
            I2.g item4 = this.e;
            com.adguard.android.management.filtering.a item5 = I2.g.e(item4);
            I2.g item6 = this.e;
            java.util.List list2 = item6.p();
            String text3 = this.j;
            java.util.List list3 = f7.q.I0((java.util.Collection) list2, (Object) text3);
            String text4 = f7.q.u0((Iterable) list3, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
            item5.R1(text4);
            return;
        }
        int value3 = list.size();
        int value4 = this.i;
        if (value3 > value4) {
            String text5 = this.j;
            list.add(value4, (Object) text5);
            I2.g item7 = this.e;
            com.adguard.android.management.filtering.a item8 = I2.g.e(item7);
            String text6 = f7.q.u0((Iterable) list, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
            item8.v9(text6);
            boolean flag2 = this.k;
            if (flag2) {
                return;
            }
            I2.g item9 = this.e;
            com.adguard.android.management.filtering.a item10 = I2.g.e(item9);
            I2.g item11 = this.e;
            java.util.List list4 = item11.p();
            String text7 = this.j;
            java.util.List list5 = f7.q.I0((java.util.Collection) list4, (Object) text7);
            String text8 = f7.q.u0((Iterable) list5, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
            item10.R1(text8);
            return;
        }
        int value5 = list.size();
        String text9 = this.j;
        list.add(value5, (Object) text9);
        I2.g item12 = this.e;
        com.adguard.android.management.filtering.a item13 = I2.g.e(item12);
        String text10 = f7.q.u0((Iterable) list, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
        item13.v9(text10);
        boolean flag3 = this.k;
        if (flag3) {
            return;
        }
        I2.g item14 = this.e;
        com.adguard.android.management.filtering.a item15 = I2.g.e(item14);
        I2.g item16 = this.e;
        java.util.List list6 = item16.p();
        String text11 = this.j;
        java.util.List list7 = f7.q.I0((java.util.Collection) list6, (Object) text11);
        String text12 = f7.q.u0((Iterable) list7, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
        item15.R1(text12);
    }
}
