package I2;

/** AllowListViewModel.kt */
public final class g$j extends kotlin.jvm.internal.r implements t7.a {
    public final I2.g e;
    public final String i;
    public final kotlin.jvm.functions.Function1 j;

    public g$j(I2.g item, String text, kotlin.jvm.functions.Function1 function1) {
        super(0);
        this.e = item;
        this.i = text;
        this.j = function1;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.g item = this.e;
        java.util.List list = item.n();
        String text = this.i;
        int value = list.indexOf((Object) text);
        I2.g item2 = this.e;
        com.adguard.android.management.filtering.a item3 = I2.g.e(item2);
        String text2 = this.i;
        java.util.List list2 = f7.q.E0((Iterable) list, (Object) text2);
        String text3 = f7.q.u0((Iterable) list2, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
        item3.v9(text3);
        I2.g item4 = this.e;
        com.adguard.android.management.filtering.a item5 = I2.g.e(item4);
        I2.g item6 = this.e;
        java.util.List list3 = item6.p();
        String text4 = this.i;
        java.util.List list4 = f7.q.E0((Iterable) list3, (Object) text4);
        String text5 = f7.q.u0((Iterable) list4, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
        item5.R1(text5);
        kotlin.jvm.functions.Function1 function1 = this.j;
        Integer integer = Integer.valueOf(value);
        function1.invoke((Object) integer);
    }
}
