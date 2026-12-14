package A4;

/** SceneInflater.kt */
public final class A {
    public y4.d$f a;
    public y4.d$c b;
    public y4.d$a c;
    public y4.d$e d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public t7.a j;
    public volatile boolean k;

    public A() {}

    public final boolean a() {
        return this.e;
    }

    public final int b(android.view.ViewGroup rootView) {
        kotlin.jvm.internal.p.g((Object) rootView, "rootView");
        boolean flag = this.i;
        if (!flag) {
            return 0;
        }
        int value = ((android.view.View) rootView).getHeight();
        return value;
    }

    public final y4.d$a c() {
        return this.c;
    }

    public final y4.d$c d() {
        return this.b;
    }

    public final y4.d$d e() {
        return null;
    }

    public final y4.d$e f() {
        return this.d;
    }

    public final y4.d$f g() {
        return this.a;
    }

    public final void h(android.view.ViewGroup rootView, t7.a dismissImmediately) {
        kotlin.jvm.internal.p.g((Object) rootView, "rootView");
        kotlin.jvm.internal.p.g((Object) dismissImmediately, "dismissImmediately");
        boolean flag = this.f;
        y4.j.k(rootView, flag);
        y4.j.m(rootView);
        android.view.ViewParent viewParent = ((android.view.View) rootView).getParent();
        android.view.ViewParent viewParent2 = viewParent.getParent();
        boolean flag2 = viewParent2 instanceof android.view.ViewGroup;
        if (!flag2) {
            if (0 == 0) {
                y4.j.c(rootView, dismissImmediately);
                return;
            }
            boolean flag3 = this.g;
            t7.a item = this.j;
            y4.j.i((android.view.ViewGroup) null, flag3, item);
            y4.j.c(rootView, dismissImmediately);
            return;
        }
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) viewParent2;
        if (viewGroup == null) {
            y4.j.c(rootView, dismissImmediately);
            return;
        }
        boolean flag4 = this.g;
        t7.a item2 = this.j;
        y4.j.i(viewGroup, flag4, item2);
        y4.j.c(rootView, dismissImmediately);
    }

    public final boolean i() {
        return this.k;
    }

    public final void j(y4.d$f item, y4.d$d item2, y4.d$c item3, y4.d$a item4, y4.d$e item5, boolean flag, boolean flag2, boolean flag3, boolean flag4, boolean flag5) {
        this.a = item;
        this.b = item3;
        this.c = item4;
        this.d = item5;
        this.e = flag;
        this.f = flag2;
        this.g = flag3;
        this.h = flag4;
        this.i = flag5;
        this.k = true;
    }

    public final void k(t7.a dismiss) {
        kotlin.jvm.internal.p.g((Object) dismiss, "dismiss");
        this.j = dismiss;
    }

    public final void l(android.view.ViewGroup rootView) {
        kotlin.jvm.internal.p.g((Object) rootView, "rootView");
        boolean flag = this.h;
        if (!flag) {
            return;
        }
        int value = i3.f.C;
        android.view.View view = ((android.view.View) rootView).findViewById(value);
        if (view == null) {
            return;
        }
        W4.r.c(view);
    }
}
