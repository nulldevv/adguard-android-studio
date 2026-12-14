package b2;

/** TvDialogAllowlistRemoveItemViewModel.kt */
public final class k$c extends kotlin.jvm.internal.r implements B6.a {
    public final b2.k e;
    public final String i;

    public k$c(b2.k item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        b2.k item = this.e;
        java.util.List list = b2.k.a(item);
        b2.k item2 = this.e;
        com.adguard.android.management.filtering.a item3 = b2.k.d(item2);
        String text = this.i;
        java.util.List list2 = n6.q.E0((Iterable) list, (Object) text);
        String text2 = n6.q.v0((Iterable) list2, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
        item3.C1(text2);
        b2.k item4 = this.e;
        com.adguard.android.management.filtering.a item5 = b2.k.d(item4);
        b2.k item6 = this.e;
        java.util.List list3 = b2.k.c(item6);
        String text3 = this.i;
        java.util.List list4 = n6.q.E0((Iterable) list3, (Object) text3);
        String text4 = n6.q.v0((Iterable) list4, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
        item5.N(text4);
        b2.k item7 = this.e;
        item7.h();
    }
}
