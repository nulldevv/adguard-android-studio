package lowered.R4;

/** R4.a */
public abstract class a {
    /** Landroid/content/Context; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;
    /** Lkotlin/jvm/functions/Function1; */
    public Object c;
    /** Lkotlin/jvm/functions/Function1; */
    public Object d;
    /** LC5/a; */
    public Object e;
    /** Landroid/graphics/drawable/ColorDrawable; */
    public Object f;
    /** LR4/h; */
    public Object g;
    /** LN4/S; */
    public Object h;
    public float i;
    /** Le7/g; */
    public Object j;
    /** LR4/i; */
    public Object k;

    /** b(Landroid/view/View;Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FZ)V */
    public abstract void b(Object arg1, Object arg2, Object arg3, Object arg4, float arg5, boolean arg6);

    /** <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LN4/Z;Lkotlin/jvm/functions/Function1;LC5/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA4 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "backgroundColorProvider";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "swipeContentProvider";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "direction";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "canSwipe";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "isItemViewSwipeEnabledHolder";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        i0 = 0;
        o0 = null;
        iA4 = ((api.N4.Z) arg4).getValue();
        ((api.androidx.recyclerview.widget.ItemTouchHelper$SimpleCallback) self).$init(i0, iA4);
        ((api.R4.a) self).a = arg1;
        ((api.R4.a) self).b = arg2;
        ((api.R4.a) self).c = arg3;
        ((api.R4.a) self).d = arg5;
        ((api.R4.a) self).e = arg6;
        arg2 = api.android.graphics.drawable.ColorDrawable.$allocate();
        ((api.android.graphics.drawable.ColorDrawable) arg2).$init();
        ((api.R4.a) self).f = arg2;
        iA2 = api.i3.b.g1;
        iA2 = Float.floatToRawIntBits(api.y3.f.b(arg1, iA2));
        ((api.R4.a) self).i = Float.intBitsToFloat(iA2);
        arg2 = api.R4.a$b.e;
        arg2 = api.e7.h.b(arg2);
        ((api.R4.a) self).j = arg2;
        arg2 = api.R4.i.$allocate();
        ((api.R4.i) arg2).$init(arg1);
        ((api.R4.a) self).k = arg2;
        return;
    }

    /** a(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroid/view/View;F)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3, float arg4) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "viewHolder";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "itemView";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(i0));
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.R4.a) self).i);
                    ((api.android.view.View) arg3).setElevation(Float.intBitsToFloat(i0));
                    o0 = ((api.R4.a) self).f;
                    i1 = ((api.android.view.View) arg3).getLeft();
                    i2 = ((api.android.view.View) arg3).getTop();
                    i3 = ((api.android.view.View) arg3).getLeft();
                    bits4 = (int) Float.intBitsToFloat(bits4);
                    i3 = i3 + bits4;
                    iA3 = ((api.android.view.View) arg3).getBottom();
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(i1, i2, i3, iA3);
                    block = 5; continue;
                case 2:
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits4), Float.intBitsToFloat(i0));
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.R4.a) self).i);
                    ((api.android.view.View) arg3).setElevation(Float.intBitsToFloat(i0));
                    o0 = ((api.R4.a) self).f;
                    i1 = ((api.android.view.View) arg3).getRight();
                    bits4 = (int) Float.intBitsToFloat(bits4);
                    i1 = i1 + bits4;
                    bits4 = ((api.android.view.View) arg3).getTop();
                    i2 = ((api.android.view.View) arg3).getRight();
                    iA3 = ((api.android.view.View) arg3).getBottom();
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(i1, bits4, i2, iA3);
                    block = 5; continue;
                case 4:
                    oA4 = ((api.R4.a) self).f;
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.drawable.Drawable) oA4).setBounds(i1, i1, i1, i1);
                    ((api.android.view.View) arg3).setElevation(Float.intBitsToFloat(i0));
                case 5:
                    iA3 = (arg2 instanceof api.N4.e0 ? 1 : 0);
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    arg2 = bridge.Runtime.cast(arg2, api.N4.e0.class);
                    block = 8; continue;
                case 7:
                    iA2 = 0;
                    arg2 = null;
                case 8:
                    if (arg2 == null) { block = 12; continue; }
                case 9:
                    arg2 = ((api.N4.e0) arg2).c();
                    if (arg2 == null) { block = 12; continue; }
                case 10:
                    arg2 = ((api.C5.c) arg2).a();
                    arg2 = bridge.Runtime.cast(arg2, api.N4.S.class);
                    if (arg2 == null) { block = 12; continue; }
                case 11:
                    arg3 = ((api.R4.a) self).f;
                    oA4 = ((api.R4.a) self).b;
                    arg2 = ((api.kotlin.jvm.functions.Function1) oA4).invoke(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Number.class);
                    iA2 = ((api.java.lang.Number) arg2).intValue();
                    ((api.android.graphics.drawable.ColorDrawable) arg3).setColor(iA2);
                case 12:
                    arg2 = ((api.R4.a) self).f;
                    ((api.android.graphics.drawable.ColorDrawable) arg2).draw(arg1);
                    return;
            }
        }
    }

    /** c(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroid/view/View;F)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3, float arg4) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "viewHolder";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "itemView";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    i0 = 0;
                    o0 = null;
                    bits4 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits4), Float.intBitsToFloat(i0));
                    if (bits4 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = (arg2 instanceof api.N4.e0 ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.N4.e0.class);
                    block = 5; continue;
                case 4:
                    arg2 = o1;
                case 5:
                    if (arg2 == null) { block = 18; continue; }
                case 6:
                    arg2 = ((api.N4.e0) arg2).c();
                    if (arg2 == null) { block = 18; continue; }
                case 7:
                    arg2 = ((api.C5.c) arg2).a();
                    arg2 = bridge.Runtime.cast(arg2, api.N4.S.class);
                    if (arg2 != null) { block = 9; continue; }
                case 8:
                    block = 18; continue;
                case 9:
                    o0 = ((api.R4.a) self).g;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.R4.a) self).h;
                    if (arg2 == o0) { block = 12; continue; }
                case 11:
                    o0 = ((api.R4.a) self).c;
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg2);
                    o0 = bridge.Runtime.cast(o0, api.R4.h.class);
                    ((api.R4.a) self).g = o0;
                    ((api.R4.a) self).h = arg2;
                case 12:
                    arg2 = ((api.R4.a) self).g;
                    if (arg2 == null) { block = 17; continue; }
                case 13:
                    o0 = api.android.graphics.Rect.$allocate();
                    i1 = ((api.android.view.View) arg3).getLeft();
                    i2 = ((api.android.view.View) arg3).getTop();
                    i3 = ((api.android.view.View) arg3).getRight();
                    iA3 = ((api.android.view.View) arg3).getBottom();
                    ((api.android.graphics.Rect) o0).$init(i1, i2, i3, iA3);
                    if (bits4 >= 0) { block = 15; continue; }
                case 14:
                    iA3 = 1;
                    block = 16; continue;
                case 15:
                    iA3 = 0;
                    arg3 = null;
                case 16:
                    oA4 = ((api.R4.a) self).k;
                    ((api.R4.h) arg2).a(arg1, o0, iA3, oA4);
                case 17:
                    return;
                case 18:
                    ((api.R4.a) self).g = o1;
                    ((api.R4.a) self).h = o1;
                    return;
            }
        }
    }

    /** d()Landroid/graphics/drawable/ColorDrawable; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R4.a) self).f;
        return o0;
    }

    /** e()LR4/h; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R4.a) self).g;
        return o0;
    }

    /** f(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Li5/d;LR4/e;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V */
    public static void f(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "viewHolder";
                    api.kotlin.jvm.internal.p.g(arg1, arg3);
                    arg3 = "message";
                    api.kotlin.jvm.internal.p.g(arg2, arg3);
                    arg3 = "processOnSwiped";
                    api.kotlin.jvm.internal.p.g(arg5, arg3);
                    iA3 = (arg1 instanceof api.N4.e0 ? 1 : 0);
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = arg1;
                    arg3 = bridge.Runtime.cast(arg3, api.N4.e0.class);
                    block = 3; continue;
                case 2:
                    iA3 = 0;
                    arg3 = null;
                case 3:
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg5 = ((api.kotlin.jvm.functions.Function1) arg5).invoke(arg3);
                    arg5 = bridge.Runtime.cast(arg5, api.N4.I.class);
                    arg2 = ((api.i5.d) arg2).k();
                    if (arg2 == null) { block = 17; continue; }
                case 6:
                    i0 = ((api.java.lang.CharSequence) arg2).length();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    block = 17; continue;
                case 8:
                    o0 = api.a5.h.$allocate();
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    o1 = "itemView";
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    ((api.a5.h) o0).$init(arg1);
                    arg1 = ((api.a5.b) o0).t(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    if (arg5 == null) { block = 12; continue; }
                case 9:
                    if (arg6 == null) { block = 12; continue; }
                case 10:
                    if (arg4 == null) { block = 12; continue; }
                case 11:
                    iA2 = ((api.java.lang.Number) arg4).intValue();
                    arg4 = api.R4.a$a.$allocate();
                    ((api.R4.a$a) arg4).$init(arg6, arg3, arg5);
                    ((api.a5.e) arg1).D(iA2, arg4);
                case 12:
                    arg1 = ((api.a5.b) arg1).j();
                    arg1 = bridge.Runtime.cast(arg1, api.b5.a.class);
                    if (arg1 == null) { block = 15; continue; }
                case 13:
                    if (arg7 == null) { block = 15; continue; }
                case 14:
                    arg2 = ((api.b5.c) arg1).b();
                    ((api.kotlin.jvm.functions.Function1) arg7).invoke(arg2);
                case 15:
                    if (arg1 == null) { block = 17; continue; }
                case 16:
                    ((api.b5.c) arg1).d();
                case 17:
                    return;
            }
        }
    }

    /** getSwipeDirs(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I */
    public static int getSwipeDirs(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "recyclerView";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "viewHolder";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.R4.a) self).e;
                    o0 = ((api.C5.a) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    o0 = ((api.R4.a) self).d;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg2).getAdapterPosition();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$SimpleCallback) self).$parent$getSwipeDirs(arg1, arg2);
                case 4:
                    return i1;
            }
        }
    }

    /** isItemViewSwipeEnabled()Z */
    public static int isItemViewSwipeEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.R4.a) self).e;
        o0 = ((api.C5.a) o0).a();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** onChildDraw(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FFIZ)V */
    public static void onChildDraw(Object self, Object arg1, Object arg2, Object arg3, float arg4, float arg5, int arg6, int arg7) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA5 = null, oA6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "recyclerView";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "viewHolder";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) self).$parent$onChildDraw(arg1, arg2, arg3, Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits5), arg6, arg7);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg3).itemView;
                    oA5 = "itemView";
                    api.kotlin.jvm.internal.p.f(o2, oA5);
                    bits5 = ((api.android.graphics.Canvas) arg1).save();
                    arg6 = 0;
                    oA6 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(arg6));
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    try {
                        arg6 = ((api.android.view.View) o2).getLeft();
                        arg6 = Float.floatToRawIntBits((float) arg6);
                        i0 = ((api.android.view.View) o2).getTop();
                        i0 = Float.floatToRawIntBits((float) i0);
                        i1 = ((api.android.view.View) o2).getLeft();
                        i1 = Float.floatToRawIntBits((float) i1);
                        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(bits4));
                        i3 = ((api.android.view.View) o2).getBottom();
                        i3 = Float.floatToRawIntBits((float) i3);
                        ((api.android.graphics.Canvas) arg1).clipRect(Float.intBitsToFloat(arg6), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        arg6 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits4), Float.intBitsToFloat(arg6));
                        if (arg6 >= 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        arg6 = ((api.android.view.View) o2).getRight();
                        arg6 = Float.floatToRawIntBits((float) arg6);
                        arg6 = Float.floatToRawIntBits(Float.intBitsToFloat(arg6) + Float.intBitsToFloat(bits4));
                        i0 = ((api.android.view.View) o2).getTop();
                        i0 = Float.floatToRawIntBits((float) i0);
                        i1 = ((api.android.view.View) o2).getRight();
                        i1 = Float.floatToRawIntBits((float) i1);
                        i3 = ((api.android.view.View) o2).getBottom();
                        i3 = Float.floatToRawIntBits((float) i3);
                        ((api.android.graphics.Canvas) arg1).clipRect(Float.intBitsToFloat(arg6), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        o1 = self;
                        o3 = arg1;
                        o4 = arg2;
                        o5 = arg3;
                        i6 = bits4;
                        i7 = arg7;
                        ((api.R4.a) o1).b(o2, o3, o4, o5, Float.intBitsToFloat(i6), i7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(bits5);
                    return;
                case 7:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(bits5);
                    throw (Throwable) arg2;
            }
        }
    }

    /** onMove(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public static int onMove(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "recyclerView";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "viewHolder";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = "target";
        api.kotlin.jvm.internal.p.g(arg3, arg1);
        iA1 = 1;
        return iA1;
    }
}
