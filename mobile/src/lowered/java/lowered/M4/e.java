package lowered.M4;

/** M4.e */
public final class e {
    /** Landroid/view/View; */
    public Object a;
    /** Ljava/lang/Integer; */
    public Object b;
    /** LM4/g; */
    public Object c;
    /** Ljava/util/ArrayList; */
    public Object d;
    /** Landroid/content/Context; */
    public Object e;
    /** Landroid/widget/PopupWindow; */
    public Object f;

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "anchor";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.M4.e) self).a = arg1;
        o0 = api.M4.g$d.a;
        ((api.M4.e) self).c = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.M4.e) self).d = o0;
        o0 = ((api.android.view.View) arg1).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        i2 = api.i3.b.T;
        o0 = api.y3.l.a(o0, i2);
        arg1 = ((api.android.view.View) arg1).getContext();
        api.kotlin.jvm.internal.p.f(arg1, o1);
        i1 = api.i3.b.Q;
        arg1 = api.com.adguard.mobile.multikit.common.ui.extension.e.e(o0, arg1, i1);
        ((api.M4.e) self).e = arg1;
        return;
    }

    /** a(LM4/e;)Ljava/util/ArrayList; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.M4.e) arg1).d;
        return arg1;
    }

    /** b(LM4/e;)Landroid/widget/PopupWindow; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.M4.e) arg1).f;
        return arg1;
    }

    /** c(Lkotlin/jvm/functions/Function1;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.M4.e) self).d;
        o7 = api.M4.a.$allocate();
        i5 = 6;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = o7;
        o2 = arg1;
        ((api.M4.a) o1).$init(o2, o3, o4, i5, o6);
        ((api.java.util.ArrayList) o0).add(o7);
        return;
    }

    /** d(Lkotlin/jvm/functions/Function1;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.M4.e) self).d;
        o7 = api.M4.b.$allocate();
        i5 = 6;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = o7;
        o2 = arg1;
        ((api.M4.b) o1).$init(o2, o3, o4, i5, o6);
        ((api.java.util.ArrayList) o0).add(o7);
        return;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M4.e) self).f;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.PopupWindow) o0).dismiss();
                case 2:
                    return;
            }
        }
    }

    /** f(Lt7/a;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null, o7 = null;
        int i5 = 0, i6 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.M4.e) self).f;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o7 = api.M4.e$a.$allocate();
                    o4 = api.M4.e$b.$allocate();
                    ((api.M4.e$b) o4).$init(arg1, self);
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    l2 = 0L;
                    o1 = o7;
                    ((api.M4.e$a) o1).$init(l2, o4, i5, o6);
                    ((api.android.widget.PopupWindow) o0).setExitTransition(o7);
                case 3:
                    arg1 = ((api.M4.e) self).f;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    ((api.android.widget.PopupWindow) arg1).dismiss();
                case 5:
                    return;
            }
        }
    }

    /** g(Landroid/content/Context;)I */
    public static int g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M4.e) self).b;
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Integer) o0).intValue();
                    block = 10; continue;
                case 2:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    arg1 = ((api.android.content.Context) arg1).getTheme();
                    i2 = api.i3.b.a1;
                    iA1 = ((api.android.content.res.Resources$Theme) arg1).resolveAttribute(i2, o0, i1);
                    i2 = 0;
                    o2 = null;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = o2;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    iA1 = ((api.android.util.TypedValue) o0).data;
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 7:
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    iA1 = ((api.java.lang.Integer) o2).intValue();
                    block = 10; continue;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                case 10:
                    i0 = 0x800005;
                    if (iA1 == 0) { block = 14; continue; }
                case 11:
                    if (iA1 == i1) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i0 = 0x800003;
                case 14:
                    return i0;
            }
        }
    }

    /** h()I */
    public static int h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M4.e) self).c;
                    o1 = api.M4.g$d.a;
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.M4.e) self).e;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
                    i0 = ((api.android.util.DisplayMetrics) o0).widthPixels;
                    i0 = i0 * 3;
                    i0 = i0 / 4;
                    block = 10; continue;
                case 2:
                    o1 = api.M4.g$b.a;
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.M4.e) self).e;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
                    i0 = ((api.android.util.DisplayMetrics) o0).widthPixels;
                    i0 = i0 / 2;
                    block = 10; continue;
                case 4:
                    o1 = api.M4.g$c.a;
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i0 = -1;
                    block = 10; continue;
                case 6:
                    o1 = api.M4.g$e.a;
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i0 = -2;
                    block = 10; continue;
                case 8:
                    i1 = (o0 instanceof api.M4.g$a ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.M4.g$a.class);
                    i0 = ((api.M4.g$a) o0).a();
                case 10:
                    return i0;
                case 11:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** i()LM4/d; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = ((api.M4.e) self).e;
        o0 = api.android.view.LayoutInflater.from(o0);
        i1 = api.i3.g.y;
        i2 = 0;
        o2 = null;
        o0 = ((api.android.view.LayoutInflater) o0).inflate(i1, o2);
        i1 = api.i3.f.N;
        o1 = ((api.android.view.View) o0).findViewById(i1);
        o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView.class);
        api.kotlin.jvm.internal.p.d(o1);
        o3 = api.M4.e$c.$allocate();
        ((api.M4.e$c) o3).$init(self);
        i4 = 2;
        api.N4.K.d(o1, o2, o3, i4, o2);
        o2 = api.android.widget.PopupWindow.$allocate();
        i3 = ((api.M4.e) self).h();
        i4 = -2;
        i5 = 1;
        ((api.android.widget.PopupWindow) o2).$init(o0, i3, i4, i5);
        ((api.M4.e) self).f = o2;
        i3 = ((api.M4.e) self).h();
        i4 = 0x40000000;
        i3 = api.android.view.View$MeasureSpec.makeMeasureSpec(i3, i4);
        i5 = 0;
        o5 = null;
        i6 = api.android.view.View$MeasureSpec.makeMeasureSpec(i5, i5);
        ((api.android.view.View) o1).measure(i3, i6);
        i1 = ((api.M4.e) self).h();
        i1 = api.android.view.View$MeasureSpec.makeMeasureSpec(i1, i4);
        i3 = api.android.view.View$MeasureSpec.makeMeasureSpec(i5, i5);
        ((api.android.view.View) o0).measure(i1, i3);
        o1 = api.M4.c.$allocate();
        o3 = ((api.M4.e) self).e;
        i3 = ((api.M4.e) self).g(o3);
        o4 = ((api.M4.e) self).a;
        api.kotlin.jvm.internal.p.d(o0);
        ((api.M4.c) o1).$init(o2, i3, o4, o0);
        return o1;
    }
}
