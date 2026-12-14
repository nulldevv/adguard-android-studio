package lowered.r5;

/** r5.b */
public final class b {
    /** Lr5/b$a; */
    public static Object e;
    public int a;
    public int b;
    /** Landroid/view/View; */
    public Object c;
    /** Landroid/view/View; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.r5.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.r5.b$a) o0).$init(o1);
        api.r5.b.e = o0;
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function1;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "findViewById";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.r5.b) self).a = arg2;
        ((api.r5.b) self).b = arg3;
        ((api.r5.b) self).a(arg1);
        return;
    }

    /** a(Lkotlin/jvm/functions/Function1;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "findViewById";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = api.i3.f.L;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o0 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.android.view.View) o0).getContext();
                    i3 = ((api.r5.b) self).a;
                    i2 = api.androidx.core.content.ContextCompat.getColor(o2, i3);
                    o2 = api.android.content.res.ColorStateList.valueOf(i2);
                    ((api.android.view.View) o0).setBackgroundTintList(o2);
                    o2 = api.r5.b$b.$allocate();
                    ((api.r5.b$b) o2).$init(o0);
                    api.W4.f.b(o0, o2);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    ((api.r5.b) self).c = o0;
                    i0 = api.i3.f.M;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.android.view.View) arg1).getContext();
                    i1 = ((api.r5.b) self).b;
                    i0 = api.androidx.core.content.ContextCompat.getColor(o0, i1);
                    o0 = api.android.content.res.ColorStateList.valueOf(i0);
                    ((api.android.view.View) arg1).setBackgroundTintList(o0);
                    o1 = arg1;
                case 5:
                    ((api.r5.b) self).d = o1;
                    return;
            }
        }
    }

    /** b(I)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r5.b) self).c;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    o1 = ((api.r5.b) self).d;
                    if (o1 == null) { block = 9; continue; }
                case 2:
                    o2 = ((api.android.view.View) o0).getLayoutParams();
                    i3 = (o2 instanceof api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i1 = ((api.android.view.View) o1).getWidth();
                    i1 = i1 * arg1;
                    i1 = i1 / 100;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o2).width = i1;
                case 8:
                    ((api.android.view.View) o0).setLayoutParams(o2);
                    ((api.android.view.View) o0).requestLayout();
                case 9:
                    api.W4.r.c(o0);
                case 10:
                    return;
            }
        }
    }

    /** c(I)V */
    public static void c(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r5.b) self).d;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
                    ((api.android.view.View) o0).setBackgroundTintList(oA1);
                case 3:
                    return;
            }
        }
    }

    /** d(I)V */
    public static void d(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r5.b) self).c;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
                    ((api.android.view.View) o0).setBackgroundTintList(oA1);
                case 3:
                    return;
            }
        }
    }
}
