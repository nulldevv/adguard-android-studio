package I3;

/** SceneDialogViewModel.kt */
public final class k$e extends kotlin.jvm.internal.r implements B6.a {
    public final F3.c e;
    public final android.view.ViewGroup i;
    public final I3.k j;
    public final z3.n k;

    public k$e(F3.c item, android.view.ViewGroup viewGroup, I3.k item2, z3.n item3) {
        super(0);
        this.e = item;
        this.i = viewGroup;
        this.j = item2;
        this.k = item3;
    }

    public static void a(Integer integer, I3.k item, android.view.ViewGroup viewGroup, z3.n item2) {
        I3.k$e.b(integer, item, viewGroup, item2);
    }

    public static final void b(Integer integer, I3.k item, android.view.ViewGroup viewGroup, z3.n item2) {
        kotlin.jvm.internal.p.f((Object) item, "this$0");
        kotlin.jvm.internal.p.f((Object) viewGroup, "$rootView");
        kotlin.jvm.internal.p.f((Object) item2, "$dialog");
        if (integer == null) {
            ((z3.c) item2).dismiss();
            return;
        }
        int value = integer.intValue();
        item.A(viewGroup, item2, value);
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        long value = System.currentTimeMillis();
        F3.c item = this.e;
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
            I3.k item2 = this.j;
            z3.n item3 = this.k;
            I3.l item4 = new I3.l(integer, item2, viewGroup2, item3);
            ((android.view.View) viewGroup2).post((Runnable) item4);
            return;
        }
        I3.k item5 = this.j;
        t4.t item6 = I3.k.r(item5);
        item6.b(450L);
        android.view.ViewGroup viewGroup3 = this.i;
        I3.k item7 = this.j;
        z3.n item8 = this.k;
        I3.l item9 = new I3.l(integer, item7, viewGroup3, item8);
        ((android.view.View) viewGroup3).post((Runnable) item9);
    }
}
