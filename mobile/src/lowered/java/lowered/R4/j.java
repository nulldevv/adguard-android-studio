package lowered.R4;

/** R4.j */
public final class j {
    /** Lkotlin/jvm/functions/Function1; */
    public Object a;
    /** Li5/d; */
    public Object b;
    public int c;
    /** LC5/a; */
    public Object d;

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i7 = 0;
        o0 = "recyclerView";
        o2 = arg1;
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "backgroundColorProvider";
        o3 = arg2;
        api.kotlin.jvm.internal.p.g(o3, o0);
        o0 = "swipeContentProvider";
        o4 = arg3;
        api.kotlin.jvm.internal.p.g(o4, o0);
        o0 = "snackMessageText";
        o5 = arg4;
        api.kotlin.jvm.internal.p.g(o5, o0);
        o0 = "direction";
        o8 = arg7;
        api.kotlin.jvm.internal.p.g(o8, o0);
        o0 = "processOnSwiped";
        o9 = arg8;
        api.kotlin.jvm.internal.p.g(o9, o0);
        o0 = "canSwipe";
        o11 = arg10;
        api.kotlin.jvm.internal.p.g(o11, o0);
        o0 = "snackCreated";
        o12 = arg11;
        api.kotlin.jvm.internal.p.g(o12, o0);
        o13 = api.C5.a.$allocate();
        o0 = api.java.lang.Boolean.TRUE;
        ((api.C5.a) o13).$init(o0);
        o1 = self;
        o6 = arg5;
        i7 = arg6;
        o10 = arg9;
        ((api.R4.j) o1).$init(o2, o3, o4, o5, o6, i7, o8, o9, o10, o11, o12, o13);
        return;
    }

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null, o18 = null;
        int i1 = 0, i7 = 0, i16 = 0, i17 = 0;
        long l9 = 0L;
        o0 = self;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        o6 = arg5;
        i7 = arg6;
        o8 = arg7;
        o11 = arg8;
        o12 = arg9;
        o13 = arg10;
        o14 = arg11;
        o15 = arg12;
        o9 = api.R4.d.$allocate();
        o1 = o9;
        o10 = ((api.android.view.View) arg1).getContext();
        o2 = o10;
        arg3 = o9;
        o9 = "getContext(...)";
        api.kotlin.jvm.internal.p.f(o10, o9);
        i16 = 128;
        i17 = 0;
        o17 = null;
        l9 = 0L;
        o18 = arg3;
        ((api.R4.d) o1).$init(o2, o3, o4, o5, o6, i7, o8, Double.longBitsToDouble(l9), o11, o12, o13, o14, o15, i16, o17);
        o1 = o18;
        ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).$init(o1);
        o1 = arg2;
        ((api.R4.j) o0).a = o1;
        o1 = arg4;
        ((api.R4.j) o0).b = o1;
        i1 = arg6;
        ((api.R4.j) o0).c = i1;
        o1 = arg12;
        ((api.R4.j) o0).d = o1;
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).attachToRecyclerView(arg1);
        return;
    }

    /** a(Z)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.R4.j) self).d;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.C5.a) o0).b(oA1);
        return;
    }
}
