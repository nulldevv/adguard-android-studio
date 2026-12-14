package lowered.com.adguard.android.ui.activity;

/** com.adguard.android.ui.activity.MigrationSplashActivity */
public final class MigrationSplashActivity {
    /** Lcom/adguard/android/ui/activity/MigrationSplashActivity$a; */
    public static Object r;
    /** LC3/a; */
    public static Object s;
    /** Landroid/widget/ImageView; */
    public Object e;
    /** Landroid/widget/TextView; */
    public Object i;
    /** Landroid/widget/TextView; */
    public Object j;
    /** Landroid/widget/ProgressBar; */
    public Object k;
    /** Landroid/widget/Button; */
    public Object l;
    /** LJ5/a; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** Le7/g; */
    public Object o;
    /** Le7/g; */
    public Object p;
    public boolean q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.activity.MigrationSplashActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.MigrationSplashActivity$a) o0).$init(o1);
        api.com.adguard.android.ui.activity.MigrationSplashActivity.r = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.com.adguard.android.ui.activity.MigrationSplashActivity.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.com.adguard.android.ui.activity.MigrationSplashActivity.s = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.O1.d) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.activity.MigrationSplashActivity$j.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.MigrationSplashActivity$j) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).n = o0;
        o0 = api.com.adguard.android.ui.activity.MigrationSplashActivity$k.$allocate();
        ((api.com.adguard.android.ui.activity.MigrationSplashActivity$k) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).o = o0;
        o0 = api.com.adguard.android.ui.activity.MigrationSplashActivity$l.$allocate();
        ((api.com.adguard.android.ui.activity.MigrationSplashActivity$l) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).p = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/activity/MigrationSplashActivity;)Landroid/widget/TextView; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) arg1).i;
        return arg1;
    }

    /** B(Lcom/adguard/android/ui/activity/MigrationSplashActivity;)LU2/b; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) arg1).K();
        return arg1;
    }

    /** G(LU2/a;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U2.a$b.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = api.com.adguard.android.ui.activity.MigrationSplashActivity.s;
                    o0 = "The migration is in progress, let\'s show the processing state";
                    ((api.C3.a) arg1).info(o0);
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).m;
                    if (arg1 == null) { block = 15; continue; }
                case 2:
                    o0 = api.com.adguard.android.ui.activity.MigrationSplashActivity$b.Processing;
                    ((api.J5.a) arg1).a(o0);
                    block = 15; continue;
                case 3:
                    i0 = (arg1 instanceof api.U2.a$c ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    o0 = api.com.adguard.android.ui.activity.MigrationSplashActivity.s;
                    arg1 = bridge.Runtime.cast(arg1, api.U2.a$c.class);
                    i1 = ((api.U2.a$c) arg1).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The migration outcome is known, succeeded: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(i1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.a) o0).info(o1);
                    o0 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).m;
                    if (o0 == null) { block = 15; continue; }
                case 5:
                    iA1 = ((api.U2.a$c) arg1).a();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.com.adguard.android.ui.activity.MigrationSplashActivity$b.Success;
                    block = 8; continue;
                case 7:
                    arg1 = api.com.adguard.android.ui.activity.MigrationSplashActivity$b.Error;
                case 8:
                    ((api.J5.a) o0).a(arg1);
                    block = 15; continue;
                case 9:
                    o0 = api.U2.a$d.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    block = 14; continue;
                case 11:
                    o0 = api.U2.a$e.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o0 = api.U2.a$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).H(arg1);
                case 15:
                    return;
            }
        }
    }

    /** I()LO1/c; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).o;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.O1.c.class);
        return o0;
    }

    /** J()Lm3/N; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).p;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.N.class);
        return o0;
    }

    /** K()LU2/b; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.U2.b.class);
        return o0;
    }

    /** M(Landroid/widget/Button;Lcom/adguard/android/ui/activity/MigrationSplashActivity;Landroid/view/View;)V */
    public static void M(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o7 = null;
        int i2 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        long l3 = 0L;
        arg3 = "$this_apply";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        arg3 = "this$0";
        api.kotlin.jvm.internal.p.g(arg2, arg3);
        o0 = api.h5.a.a;
        iA2 = 1;
        o1 = new api.android.view.View[iA2];
        iA2 = 0;
        arg3 = null;
        ((Object[]) o1)[iA2] = arg1;
        i6 = 12;
        i7 = 0;
        o7 = null;
        i2 = 1;
        l3 = 0L;
        i5 = 0;
        o5 = null;
        api.h5.a.l(o0, o1, i2, l3, o5, i6, o7);
        arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) arg2).K();
        ((api.U2.b) arg1).v();
        return;
    }

    /** r(Landroid/widget/Button;Lcom/adguard/android/ui/activity/MigrationSplashActivity;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.activity.MigrationSplashActivity.M(arg1, arg2, arg3);
        return;
    }

    /** s(Lcom/adguard/android/ui/activity/MigrationSplashActivity;LU2/b;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.activity.MigrationSplashActivity) arg1).F(arg2);
        return;
    }

    /** t(Lcom/adguard/android/ui/activity/MigrationSplashActivity;LU2/a;)V */
    public static void t(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.activity.MigrationSplashActivity) arg1).G(arg2);
        return;
    }

    /** u(Lcom/adguard/android/ui/activity/MigrationSplashActivity;)Landroid/widget/ImageView; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) arg1).e;
        return arg1;
    }

    /** v()LC3/a; */
    public static Object v() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.activity.MigrationSplashActivity.s;
        return o0;
    }

    /** w(Lcom/adguard/android/ui/activity/MigrationSplashActivity;)Landroid/widget/Button; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) arg1).l;
        return arg1;
    }

    /** x(Lcom/adguard/android/ui/activity/MigrationSplashActivity;)Landroid/widget/ProgressBar; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) arg1).k;
        return arg1;
    }

    /** y(Lcom/adguard/android/ui/activity/MigrationSplashActivity;)LO1/c; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) arg1).I();
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/activity/MigrationSplashActivity;)Landroid/widget/TextView; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) arg1).j;
        return arg1;
    }

    /** C(LJ5/b;)LJ5/b; */
    public static Object C(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.ui.activity.MigrationSplashActivity$b.Error;
        o1 = api.com.adguard.android.ui.activity.MigrationSplashActivity$c.$allocate();
        ((api.com.adguard.android.ui.activity.MigrationSplashActivity$c) o1).$init(self);
        arg1 = ((api.J5.b) arg1).a(o0, o1);
        return arg1;
    }

    /** D(LJ5/b;)LJ5/b; */
    public static Object D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.ui.activity.MigrationSplashActivity$b.Processing;
        o1 = api.com.adguard.android.ui.activity.MigrationSplashActivity$d.$allocate();
        ((api.com.adguard.android.ui.activity.MigrationSplashActivity$d) o1).$init(self);
        arg1 = ((api.J5.b) arg1).a(o0, o1);
        return arg1;
    }

    /** E(LJ5/b;)LJ5/b; */
    public static Object E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.ui.activity.MigrationSplashActivity$b.Success;
        o1 = api.com.adguard.android.ui.activity.MigrationSplashActivity$e.$allocate();
        ((api.com.adguard.android.ui.activity.MigrationSplashActivity$e) o1).$init(self);
        arg1 = ((api.J5.b) arg1).a(o0, o1);
        return arg1;
    }

    /** F(LU2/b;)V */
    public static void F(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.app.Activity) self).isFinishing();
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.android.app.Activity) self).isDestroyed();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.U2.b) arg1).n();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).G(o0);
                case 5:
                    o0 = ((api.U2.b) arg1).o();
                    o1 = api.com.adguard.android.ui.activity.MigrationSplashActivity$f.$allocate();
                    ((api.com.adguard.android.ui.activity.MigrationSplashActivity$f) o1).$init(self);
                    o2 = api.com.adguard.android.ui.activity.MigrationSplashActivity$i.$allocate();
                    ((api.com.adguard.android.ui.activity.MigrationSplashActivity$i) o2).$init(o1);
                    ((api.g5.l) o0).observe(self, o2);
                    i0 = ((api.U2.b) arg1).m();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    ((api.U2.b) arg1).u();
                case 7:
                    return;
            }
        }
    }

    /** H(LU2/a;)V */
    public static void H(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).q;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).q = i0;
                    o1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).l;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = api.h5.a.a;
                    o3 = new api.android.view.View[i0];
                    i0 = 0;
                    o0 = null;
                    ((Object[]) o3)[i0] = o1;
                    i8 = 12;
                    i9 = 0;
                    o9 = null;
                    i4 = 1;
                    l5 = 0L;
                    i7 = 0;
                    o7 = null;
                    api.h5.a.l(o2, o3, i4, l5, o7, i8, o9);
                case 4:
                    o0 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).J();
                    o0 = ((api.m3.N) o0).getBackground();
                    o1 = api.com.adguard.android.ui.activity.MigrationSplashActivity$g.$allocate();
                    ((api.com.adguard.android.ui.activity.MigrationSplashActivity$g) o1).$init(arg1, self);
                    ((api.m3.P) o0).d(o1);
                    return;
            }
        }
    }

    /** L()V */
    public static void L(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.V5;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).e = o0;
                    i0 = api.e.f.z9;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).i = o0;
                    i0 = api.e.f.m9;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).j = o0;
                    i0 = api.e.f.u7;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ProgressBar.class);
                    ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).k = o0;
                    i0 = api.e.f.t7;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.Button.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = api.e.l.Of;
                    o1 = ((api.android.content.Context) self).getString(i1);
                    ((api.android.widget.TextView) o0).setText(o1);
                    o1 = api.N1.l.$allocate();
                    ((api.N1.l) o1).$init(o0, self);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).l = o0;
                    return;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.O1.d) self).$parent$onCreate(arg1);
                    iA1 = api.e.g.P4;
                    ((api.androidx.appcompat.app.AppCompatActivity) self).setContentView(iA1);
                    ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).L();
                    arg1 = api.J5.b.$allocate();
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    ((api.J5.b) arg1).$init(o0);
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).D(arg1);
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).C(arg1);
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).E(arg1);
                    arg1 = ((api.J5.b) arg1).b();
                    ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).m = arg1;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.activity.MigrationSplashActivity$b.Processing;
                    ((api.J5.a) arg1).a(o0);
                case 2:
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity) self).J();
                    arg1 = ((api.m3.N) arg1).getBackground();
                    o0 = api.com.adguard.android.ui.activity.MigrationSplashActivity$h.$allocate();
                    ((api.com.adguard.android.ui.activity.MigrationSplashActivity$h) o0).$init(self);
                    ((api.m3.P) arg1).d(o0);
                    return;
            }
        }
    }

    /** q()I */
    public static int q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g5.t.a;
                    i0 = ((api.g5.t) o0).a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = api.e.m.f;
                    block = 3; continue;
                case 2:
                    i0 = api.e.m.i;
                case 3:
                    return i0;
            }
        }
    }
}
