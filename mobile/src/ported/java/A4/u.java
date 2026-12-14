package A4;

/** DialogInflater.kt */
public abstract class u {
    public static final A4.u$a n;
    public static final C3.a o;
    public final y4.g a;
    public final android.content.Context b;
    public boolean c;
    public y4.d$f d;
    public y4.d$c e;
    public y4.d$a f;
    public y4.d$e g;
    public final java.util.ArrayList h;
    public A4.D i;
    public A4.x j;
    public boolean k;
    public boolean l;
    public volatile boolean m;

    static {
        A4.u$a item = new A4.u$a((kotlin.jvm.internal.h) null);
        n = item;
        C3.q item2 = C3.q.a;
        Class type = A4.u.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        C3.a item4 = new C3.a(item3);
        o = item4;
    }

    public u(y4.g type, android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) type, "type");
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.a = type;
        this.b = context;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.h = arrayList;
    }

    public static final C3.a a() {
        return A4.u.o;
    }

    public static final C3.a h() {
        A4.u$a item = A4.u.n;
        return item.a();
    }

    public abstract void b();

    public abstract void c();

    public final boolean d() {
        return this.l;
    }

    public final java.util.ArrayList e() {
        return this.h;
    }

    public final android.content.Context f() {
        return this.b;
    }

    public final boolean g() {
        return this.c;
    }

    public abstract int i();

    public final A4.x j() {
        return this.j;
    }

    public final y4.d$a k() {
        return this.f;
    }

    public final y4.d$c l() {
        return this.e;
    }

    public final y4.d$d m() {
        return null;
    }

    public final y4.d$e n() {
        return this.g;
    }

    public final y4.d$f o() {
        return this.d;
    }

    public final boolean p() {
        return this.k;
    }

    public final A4.D q() {
        return this.i;
    }

    public final void r(A4.x item, android.view.ViewGroup rootView, int value, y4.b dialogInterface) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) rootView, "rootView");
        kotlin.jvm.internal.p.g((Object) dialogInterface, "dialogInterface");
        int value2 = item.d();
        C4.e item2 = item.e();
        i5.d item3 = item2.d();
        CharSequence charSequence = item3.k();
        C4.e item4 = item.e();
        boolean flag = item4.c();
        android.widget.TextView textView = y4.j.d(rootView, value, value2, charSequence, flag);
        if (textView == null) {
            return;
        }
        C4.e item5 = item.e();
        D4.i item6 = item5.b();
        if (item6 == null) {
            int value3 = ((A4.F) item).a();
            y4.j.g((android.view.View) textView, value3);
            int value4 = item.d();
            W4.a.c(textView, value4);
            C4.e item7 = item.e();
            int value5 = item7.a();
            ((android.view.View) textView).setTextAlignment(value5);
            return;
        }
        item6.a((android.view.View) textView, (y4.d) dialogInterface);
        int value6 = ((A4.F) item).a();
        y4.j.g((android.view.View) textView, value6);
        int value7 = item.d();
        W4.a.c(textView, value7);
        C4.e item8 = item.e();
        int value8 = item8.a();
        ((android.view.View) textView).setTextAlignment(value8);
    }

    public final void s(A4.D item, android.view.ViewGroup rootView, int value) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) rootView, "rootView");
        int value2 = item.d();
        i5.d item2 = item.e();
        CharSequence charSequence = item2.k();
        android.widget.TextView textView = y4.j.e(rootView, value, value2, charSequence, false, 16, (Object) null);
        if (textView == null) {
            return;
        }
        int value3 = ((A4.F) item).a();
        y4.j.g((android.view.View) textView, value3);
        int value4 = item.d();
        W4.a.c(textView, value4);
    }

    public abstract void t(android.view.ViewGroup viewGroup, y4.b item, t7.a item2, t7.a item3);

    public final boolean u() {
        return this.m;
    }

    public abstract void v(C4.j item);

    public final void w(C4.j settingsBundle) {
        kotlin.jvm.internal.p.g((Object) settingsBundle, "settingsBundle");
        boolean flag = settingsBundle.i();
        this.k = flag;
        y4.d$f item = settingsBundle.h();
        this.d = item;
        settingsBundle.f();
        y4.d$c item2 = settingsBundle.e();
        this.e = item2;
        y4.d$a item3 = settingsBundle.d();
        this.f = item3;
        y4.d$e item4 = settingsBundle.g();
        this.g = item4;
        boolean flag2 = settingsBundle.b();
        this.c = flag2;
        boolean flag3 = settingsBundle.a();
        this.l = flag3;
        i5.d item5 = settingsBundle.j();
        boolean flag4 = ((C5.b) item5).c();
        if (!flag4) {
            if (0 == 0) {
                this.i = null;
                C4.e item6 = settingsBundle.c();
                if (item6 == null) {
                    this.j = null;
                    this.v(settingsBundle);
                    this.b();
                    this.c();
                    this.m = true;
                    return;
                }
                boolean flag5 = item6.e();
                if (!flag5) {
                    int value = i3.i.h;
                    A4.x item7 = new A4.x(item6, value);
                    this.j = item7;
                    this.v(settingsBundle);
                    this.b();
                    this.c();
                    this.m = true;
                    return;
                }
                int value2 = i3.i.i;
                A4.x item8 = new A4.x(item6, value2);
                this.j = item8;
                this.v(settingsBundle);
                this.b();
                this.c();
                this.m = true;
                return;
            }
            int value3 = i3.i.j;
            A4.D item9 = new A4.D((i5.d) null, value3);
            this.i = item9;
            C4.e item10 = settingsBundle.c();
            if (item10 == null) {
                this.j = null;
                this.v(settingsBundle);
                this.b();
                this.c();
                this.m = true;
                return;
            }
            boolean flag6 = item10.e();
            if (!flag6) {
                int value4 = i3.i.h;
                A4.x item11 = new A4.x(item10, value4);
                this.j = item11;
                this.v(settingsBundle);
                this.b();
                this.c();
                this.m = true;
                return;
            }
            int value5 = i3.i.i;
            A4.x item12 = new A4.x(item10, value5);
            this.j = item12;
            this.v(settingsBundle);
            this.b();
            this.c();
            this.m = true;
            return;
        }
        if (item5 == null) {
            this.i = null;
            C4.e item13 = settingsBundle.c();
            if (item13 == null) {
                this.j = null;
                this.v(settingsBundle);
                this.b();
                this.c();
                this.m = true;
                return;
            }
            boolean flag7 = item13.e();
            if (!flag7) {
                int value6 = i3.i.h;
                A4.x item14 = new A4.x(item13, value6);
                this.j = item14;
                this.v(settingsBundle);
                this.b();
                this.c();
                this.m = true;
                return;
            }
            int value7 = i3.i.i;
            A4.x item15 = new A4.x(item13, value7);
            this.j = item15;
            this.v(settingsBundle);
            this.b();
            this.c();
            this.m = true;
            return;
        }
        int value8 = i3.i.j;
        A4.D item16 = new A4.D(item5, value8);
        this.i = item16;
        C4.e item17 = settingsBundle.c();
        if (item17 == null) {
            this.j = null;
            this.v(settingsBundle);
            this.b();
            this.c();
            this.m = true;
            return;
        }
        boolean flag8 = item17.e();
        if (!flag8) {
            int value9 = i3.i.h;
            A4.x item18 = new A4.x(item17, value9);
            this.j = item18;
            this.v(settingsBundle);
            this.b();
            this.c();
            this.m = true;
            return;
        }
        int value10 = i3.i.i;
        A4.x item19 = new A4.x(item17, value10);
        this.j = item19;
        this.v(settingsBundle);
        this.b();
        this.c();
        this.m = true;
    }

    public final void x(A4.F item, android.content.Context context, int value) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        if (item == null) {
            return;
        }
        int value2 = item.a();
        if (value2 == 0) {
            int value3 = y3.f.d(context, value);
            item.c(value3);
            return;
        }
    }
}
