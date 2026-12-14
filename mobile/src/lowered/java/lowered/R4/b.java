package lowered.R4;

/** R4.b */
public final class b {
    /** Lkotlin/jvm/functions/Function1; */
    public Object a;
    /** Li5/d; */
    public Object b;
    public int c;
    /** LC5/a; */
    public Object d;
    /** LC5/b; */
    public Object e;

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/a;LC5/b;LR4/c;D)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14, double arg15) throws Throwable {
        long bits15 = Double.doubleToRawLongBits(arg15);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i2 = 0, i3 = 0, i8 = 0, i10 = 0;
        long l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg13;
                    o2 = api.R4.b$b.a;
                    i3 = ((api.java.lang.Enum) arg14).ordinal();
                    i2 = ((int[]) o2)[i3];
                    i3 = 1;
                    if (i2 == i3) { block = 4; continue; }
                case 1:
                    i3 = 2;
                    if (i2 != i3) { block = 3; continue; }
                case 2:
                    o5 = ((api.android.view.View) arg1).getContext();
                    o2 = api.R4.d.$allocate();
                    api.kotlin.jvm.internal.p.d(o5);
                    o4 = o2;
                    o6 = arg2;
                    o7 = arg3;
                    o8 = arg4;
                    o9 = arg5;
                    i10 = arg6;
                    o11 = arg7;
                    l12 = bits15;
                    o14 = arg8;
                    o15 = arg9;
                    o16 = arg10;
                    o17 = arg11;
                    o18 = arg12;
                    ((api.R4.d) o4).$init(o5, o6, o7, o8, o9, i10, o11, Double.longBitsToDouble(l12), o14, o15, o16, o17, o18);
                    block = 5; continue;
                case 3:
                    o1 = api.e7.l.$allocate();
                    ((api.e7.l) o1).$init();
                    throw (Throwable) o1;
                case 4:
                    o16 = api.R4.g.$allocate();
                    o3 = ((api.android.view.View) arg1).getContext();
                    o2 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(o3, o2);
                    o15 = api.R4.b$a.$allocate();
                    ((api.R4.b$a) o15).$init(o1);
                    o2 = o16;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    i8 = arg6;
                    o9 = arg7;
                    o10 = arg8;
                    o11 = arg9;
                    o12 = arg10;
                    o13 = arg11;
                    o14 = arg12;
                    ((api.R4.g) o2).$init(o3, o4, o5, o6, o7, i8, o9, o10, o11, o12, o13, o14, o15);
                case 5:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).$init(o2);
                    o2 = arg2;
                    ((api.R4.b) o0).a = o2;
                    o2 = arg4;
                    ((api.R4.b) o0).b = o2;
                    i2 = arg6;
                    ((api.R4.b) o0).c = i2;
                    o2 = arg12;
                    ((api.R4.b) o0).d = o2;
                    ((api.R4.b) o0).e = o1;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).attachToRecyclerView(arg1);
                    return;
            }
        }
    }

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LR4/c;D)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, double arg13) throws Throwable {
        long bits13 = Double.doubleToRawLongBits(arg13);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o17 = null, o18 = null, o19 = null;
        int i1 = 0, i2 = 0, i6 = 0;
        long l15 = 0L;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        i6 = arg6;
        o7 = arg7;
        o8 = arg8;
        o9 = arg9;
        o10 = arg10;
        o11 = arg11;
        o14 = arg12;
        l15 = bits13;
        o12 = "recyclerView";
        o13 = arg1;
        api.kotlin.jvm.internal.p.g(o13, o12);
        o12 = "backgroundColorProvider";
        o13 = arg2;
        api.kotlin.jvm.internal.p.g(o13, o12);
        o12 = "swipeContentProvider";
        o13 = arg3;
        api.kotlin.jvm.internal.p.g(o13, o12);
        o12 = "snackMessageText";
        o13 = arg4;
        api.kotlin.jvm.internal.p.g(o13, o12);
        o12 = "direction";
        o13 = arg7;
        api.kotlin.jvm.internal.p.g(o13, o12);
        o12 = "processOnSwiped";
        o13 = arg8;
        api.kotlin.jvm.internal.p.g(o13, o12);
        o12 = "canSwipe";
        o13 = arg10;
        api.kotlin.jvm.internal.p.g(o13, o12);
        o12 = "snackCreated";
        o13 = arg11;
        api.kotlin.jvm.internal.p.g(o13, o12);
        o12 = "swipeStrategy";
        o13 = arg12;
        api.kotlin.jvm.internal.p.g(o13, o12);
        o13 = api.C5.a.$allocate();
        o12 = o13;
        o17 = o0;
        o0 = api.java.lang.Boolean.TRUE;
        ((api.C5.a) o13).$init(o0);
        o0 = api.C5.b.$allocate();
        o13 = o0;
        o18 = o1;
        i1 = 0;
        o1 = null;
        o19 = o2;
        i2 = 1;
        ((api.C5.b) o0).$init(o1, i2, o1);
        o0 = o17;
        o1 = o18;
        o2 = o19;
        ((api.R4.b) o0).$init(o1, o2, o3, o4, o5, i6, o7, o8, o9, o10, o11, o12, o13, o14, Double.longBitsToDouble(l15));
        return;
    }

    /** a(Z)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.R4.b) self).d;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.C5.a) o0).b(oA1);
        return;
    }
}
