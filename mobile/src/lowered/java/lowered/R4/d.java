package lowered.R4;

/** R4.d */
public final class d {
    /** LR4/d$a; */
    public static Object v;
    /** Lkotlin/jvm/functions/Function1; */
    public Object l;
    /** Li5/d; */
    public Object m;
    public int n;
    public double o;
    /** Lkotlin/jvm/functions/Function1; */
    public Object p;
    /** Lkotlin/jvm/functions/Function2; */
    public Object q;
    /** Lkotlin/jvm/functions/Function1; */
    public Object r;
    /** Lkotlin/jvm/functions/Function1; */
    public Object s;
    /** LC5/a; */
    public Object t;
    public boolean u;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.R4.d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.R4.d$a) o0).$init(o1);
        api.R4.d.v = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;DLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, double arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13) throws Throwable {
        long bits8 = Double.doubleToRawLongBits(arg8);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0;
        long l0 = 0L;
        o7 = self;
        o8 = arg2;
        o9 = arg4;
        o10 = arg9;
        o11 = arg11;
        o12 = arg12;
        o13 = arg13;
        o0 = "context";
        o1 = arg1;
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "backgroundColorProvider";
        api.kotlin.jvm.internal.p.g(o8, o0);
        o0 = "swipeContentProvider";
        o3 = arg3;
        api.kotlin.jvm.internal.p.g(o3, o0);
        o0 = "message";
        api.kotlin.jvm.internal.p.g(o9, o0);
        o0 = "direction";
        o4 = arg7;
        api.kotlin.jvm.internal.p.g(o4, o0);
        o0 = "processOnSwiped";
        api.kotlin.jvm.internal.p.g(o10, o0);
        o0 = "canSwipe";
        api.kotlin.jvm.internal.p.g(o11, o0);
        o0 = "snackCreated";
        api.kotlin.jvm.internal.p.g(o12, o0);
        o0 = "isItemViewSwipeEnabledHolder";
        api.kotlin.jvm.internal.p.g(o13, o0);
        o0 = self;
        o2 = arg2;
        o5 = arg11;
        o6 = arg13;
        ((api.R4.a) o0).$init(o1, o2, o3, o4, o5, o6);
        ((api.R4.d) o7).l = o8;
        ((api.R4.d) o7).m = o9;
        i0 = arg6;
        ((api.R4.d) o7).n = i0;
        l0 = bits8;
        ((api.R4.d) o7).o = Double.longBitsToDouble(l0);
        ((api.R4.d) o7).p = o10;
        o0 = arg10;
        ((api.R4.d) o7).q = o0;
        ((api.R4.d) o7).r = o11;
        ((api.R4.d) o7).s = o12;
        ((api.R4.d) o7).t = o13;
        return;
    }

    /** <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;DLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, double arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, int arg14, Object arg15) throws Throwable {
        long bits8 = Double.doubleToRawLongBits(arg8);
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i0 = 0, i8 = 0;
        long l0 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg14;
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = 4600877379321698714L;
                    l10 = l0;
                    block = 3; continue;
                case 2:
                    l10 = bits8;
                case 3:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    i8 = arg6;
                    o9 = arg7;
                    o12 = arg9;
                    o13 = arg10;
                    o14 = arg11;
                    o15 = arg12;
                    o16 = arg13;
                    ((api.R4.d) o2).$init(o3, o4, o5, o6, o7, i8, o9, Double.longBitsToDouble(l10), o12, o13, o14, o15, o16);
                    return;
            }
        }
    }

    /** b(Landroid/view/View;Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FZ)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3, Object arg4, float arg5, int arg6) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "itemView";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "canvas";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "recyclerView";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    arg3 = "viewHolder";
                    api.kotlin.jvm.internal.p.g(arg4, arg3);
                    iA3 = 0;
                    arg3 = null;
                    iA3 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits5), Float.intBitsToFloat(iA3));
                    if (iA3 != 0) { block = 4; continue; }
                case 1:
                    if (arg6 != 0) { block = 5; continue; }
                case 2:
                    iA3 = ((api.R4.d) self).u;
                    if (iA3 == 0) { block = 5; continue; }
                case 3:
                    ((api.R4.d) self).g(arg4);
                    block = 5; continue;
                case 4:
                    ((api.R4.d) self).h(arg6, Float.intBitsToFloat(bits5), arg1);
                case 5:
                    ((api.R4.a) self).a(arg2, arg4, arg1, Float.intBitsToFloat(bits5));
                    ((api.R4.a) self).c(arg2, arg4, arg1, Float.intBitsToFloat(bits5));
                    return;
            }
        }
    }

    /** g(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.R4.d) self).u;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.R4.d) self).m;
                    i0 = ((api.R4.d) self).n;
                    o5 = api.java.lang.Integer.valueOf(i0);
                    o6 = ((api.R4.d) self).p;
                    o7 = ((api.R4.d) self).q;
                    o8 = ((api.R4.d) self).s;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o2 = arg1;
                    ((api.R4.a) o1).f(o2, o3, o4, o5, o6, o7, o8);
                    iA1 = 0;
                    arg1 = null;
                    ((api.R4.d) self).u = iA1;
                    return;
            }
        }
    }

    /** getSwipeThreshold(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)F */
    public static float getSwipeThreshold(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "viewHolder";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        iA1 = 0x3f800000;
        return Float.intBitsToFloat(iA1);
    }

    /** getSwipeVelocityThreshold(F)F */
    public static float getSwipeVelocityThreshold(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        bits1 = 0;
        oA1 = null;
        bits1 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) self).$parent$getSwipeVelocityThreshold(Float.intBitsToFloat(bits1)));
        return Float.intBitsToFloat(bits1);
    }

    /** h(ZFLandroid/view/View;)V */
    public static void h(Object self, int arg1, float arg2, Object arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        int iA3 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 5; continue; }
                case 1:
                    arg1 = (int) Float.intBitsToFloat(bits2);
                    arg1 = api.java.lang.Math.abs(arg1);
                    lA1 = Double.doubleToRawLongBits((double) arg1);
                    iA3 = ((api.android.view.View) arg3).getWidth();
                    l0 = Double.doubleToRawLongBits((double) iA3);
                    l2 = Double.doubleToRawLongBits(((api.R4.d) self).o);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    arg1 = bridge.Runtime.cmpl(Double.longBitsToDouble(lA1), Double.longBitsToDouble(l0));
                    if (arg1 <= 0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    ((api.R4.d) self).u = arg1;
                case 5:
                    return;
            }
        }
    }

    /** onSwiped(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public static void onSwiped(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        oA2 = "viewHolder";
        api.kotlin.jvm.internal.p.g(arg1, oA2);
        ((api.R4.d) self).g(arg1);
        return;
    }
}
