package B3;

/** SceneInflater.kt */
public final class t {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public B6.a f;
    public volatile boolean g;

    public t() {}

    public final boolean a() {
        return this.a;
    }

    public final int b(android.view.ViewGroup rootView) {
        kotlin.jvm.internal.p.f((Object) rootView, "rootView");
        boolean flag = this.e;
        if (!flag) {
            return 0;
        }
        int value = ((android.view.View) rootView).getHeight();
        return value;
    }

    public final z3.c$a c() {
        return null;
    }

    public final z3.c$b d() {
        return null;
    }

    public final z3.c$c e() {
        return null;
    }

    public final z3.c$d f() {
        return null;
    }

    public final z3.c$e g() {
        return null;
    }

    public final void h(android.view.ViewGroup rootView, B6.a dismissImmediately) {
        kotlin.jvm.internal.p.f((Object) rootView, "rootView");
        kotlin.jvm.internal.p.f((Object) dismissImmediately, "dismissImmediately");
        boolean flag = this.b;
        z3.h.k(rootView, flag);
        z3.h.m(rootView);
        android.view.ViewParent viewParent = ((android.view.View) rootView).getParent();
        android.view.ViewParent viewParent2 = viewParent.getParent();
        boolean flag2 = viewParent2 instanceof android.view.ViewGroup;
        if (!flag2) {
            if (0 == 0) {
                z3.h.c(rootView, dismissImmediately);
                return;
            }
            boolean flag3 = this.c;
            B6.a item = this.f;
            z3.h.i((android.view.ViewGroup) null, flag3, item);
            z3.h.c(rootView, dismissImmediately);
            return;
        }
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) viewParent2;
        if (viewGroup == null) {
            z3.h.c(rootView, dismissImmediately);
            return;
        }
        boolean flag4 = this.c;
        B6.a item2 = this.f;
        z3.h.i(viewGroup, flag4, item2);
        z3.h.c(rootView, dismissImmediately);
    }

    public final boolean i() {
        return this.g;
    }

    public final void j(B6.a dismiss) {
        kotlin.jvm.internal.p.f((Object) dismiss, "dismiss");
        this.f = dismiss;
    }

    public final void k(android.view.ViewGroup rootView) {
        kotlin.jvm.internal.p.f((Object) rootView, "rootView");
        boolean flag = this.d;
        if (!flag) {
            return;
        }
        int value = l2.e.B;
        android.view.View view = ((android.view.View) rootView).findViewById(value);
        if (view == null) {
            return;
        }
        T3.p.c(view);
    }
}
