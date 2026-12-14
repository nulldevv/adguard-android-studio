package I4;

/** SceneDialogViewModel.kt */
public final class k$e extends kotlin.jvm.internal.r implements t7.a {
    public final E4.j e;
    public final android.view.ViewGroup i;
    public final I4.k j;
    public final y4.p k;

    public k$e(E4.j item, android.view.ViewGroup viewGroup, I4.k item2, y4.p item3) {
        super(0);
        this.e = item;
        this.i = viewGroup;
        this.j = item2;
        this.k = item3;
    }

    public static void a(Integer integer, I4.k item, android.view.ViewGroup viewGroup, y4.p item2) {
        I4.k$e.b(integer, item, viewGroup, item2);
    }

    public static final void b(Integer integer, I4.k item, android.view.ViewGroup viewGroup, y4.p item2) {
        kotlin.jvm.internal.p.g((Object) item, "this$0");
        kotlin.jvm.internal.p.g((Object) viewGroup, "$rootView");
        kotlin.jvm.internal.p.g((Object) item2, "$dialog");
        if (integer == null) {
            ((y4.d) item2).dismiss();
            return;
        }
        int value = integer.intValue();
        item.A(viewGroup, item2, value);
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        long value = System.currentTimeMillis();
        E4.j item = this.e;
        kotlin.jvm.functions.Function1 function1 = item.a();
        android.view.ViewGroup viewGroup = this.i;
        Object object = function1.invoke((Object) viewGroup);
        Integer integer = (Integer) object;
        long value2 = System.currentTimeMillis();
        long value3 = (value2 - value);
        double value4 = (double) value3;
        int value5 = (value4 == 450.0d ? 0 : value4 < 450.0d ? -1 : 1);
        if (value5 >= 0) {
            android.view.ViewGroup viewGroup2 = this.i;
            I4.k item2 = this.j;
            y4.p item3 = this.k;
            I4.l item4 = new I4.l(integer, item2, viewGroup2, item3);
            ((android.view.View) viewGroup2).post((Runnable) item4);
            return;
        }
        I4.k item5 = this.j;
        x5.u item6 = I4.k.r(item5);
        item6.b(450L);
        android.view.ViewGroup viewGroup3 = this.i;
        I4.k item7 = this.j;
        y4.p item8 = this.k;
        I4.l item9 = new I4.l(integer, item7, viewGroup3, item8);
        ((android.view.View) viewGroup3).post((Runnable) item9);
    }
}
