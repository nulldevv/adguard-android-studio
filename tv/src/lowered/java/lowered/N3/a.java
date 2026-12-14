package lowered.N3;

/** N3.a */
public final class a {
    /** Lkotlin/jvm/functions/Function1; */
    public Object a;
    /** Lkotlin/jvm/functions/Function2; */
    public Object b;
    /** Landroid/graphics/drawable/Drawable; */
    public Object c;
    /** Ljava/util/HashMap; */
    public Object d;
    /** Landroid/graphics/Rect; */
    public Object e;

    /** <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "getEntityForSwipedView";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "hideIf";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.androidx.recyclerview.widget.RecyclerView$ItemDecoration) self).$init();
        ((api.N3.a) self).a = arg2;
        ((api.N3.a) self).b = arg3;
        iA2 = api.l2.d.b;
        arg1 = api.androidx.core.content.ContextCompat.getDrawable(arg1, iA2);
        ((api.N3.a) self).c = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.N3.a) self).d = arg1;
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.N3.a) self).e = arg1;
        return;
    }

    /** a(ILandroidx/recyclerview/widget/RecyclerView;)Z */
    public static int a(Object self, int arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getAdapter();
                    i0 = 1;
                    if (arg2 == null) { block = 6; continue; }
                case 1:
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) arg2).getItemCount();
                    iA2 = iA2 - i0;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != iA2) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    arg2 = ((api.N3.a) self).a;
                    o2 = api.java.lang.Integer.valueOf(arg1);
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o2);
                    arg2 = bridge.Runtime.cast(arg2, api.L3.p.class);
                    if (arg2 == null) { block = 6; continue; }
                case 4:
                    o2 = ((api.N3.a) self).b;
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.kotlin.jvm.functions.Function2) o2).invoke(arg2, oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Boolean.class);
                    arg1 = ((api.java.lang.Boolean) oA1).booleanValue();
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    return i0;
            }
        }
    }

    /** getItemOffsets(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void getItemOffsets(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outRect";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "parent";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = "state";
                    api.kotlin.jvm.internal.p.f(arg4, o0);
                    arg4 = ((api.N3.a) self).c;
                    if (arg4 != null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.Rect) arg1).setEmpty();
                    return;
                case 2:
                    iA4 = ((api.androidx.recyclerview.widget.RecyclerView) arg3).getChildAdapterPosition(arg2);
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    if (iA4 != i0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.N3.a) self).c;
                    iA2 = ((api.android.graphics.drawable.Drawable) arg2).getIntrinsicHeight();
                    ((api.android.graphics.Rect) arg1).set(i1, i1, i1, iA2);
                    return;
                case 4:
                    iA3 = ((api.N3.a) self).a(iA4, arg3);
                    arg4 = api.java.lang.Boolean.valueOf(iA3);
                    o0 = ((api.N3.a) self).d;
                    iA2 = ((api.java.lang.Object) arg2).$hashCode();
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    ((api.java.util.Map) o0).put(arg2, arg4);
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
                    arg2 = ((api.N3.a) self).c;
                    iA2 = ((api.android.graphics.drawable.Drawable) arg2).getIntrinsicHeight();
                    ((api.android.graphics.Rect) arg1).set(i1, i1, i1, iA2);
                    return;
                case 6:
                    ((api.android.graphics.Rect) arg1).setEmpty();
                    return;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onDraw(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "parent";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "state";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    arg3 = ((api.N3.a) self).c;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.graphics.Canvas) arg1).save();
                    iA3 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getClipToPadding();
                    i0 = 0;
                    o0 = null;
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    iA3 = ((api.android.view.View) arg2).getPaddingLeft();
                    i1 = ((api.android.view.View) arg2).getWidth();
                    i2 = ((api.android.view.View) arg2).getPaddingRight();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) arg2).getPaddingTop();
                    i3 = ((api.android.view.View) arg2).getHeight();
                    i4 = ((api.android.view.View) arg2).getPaddingBottom();
                    i3 = i3 - i4;
                    ((api.android.graphics.Canvas) arg1).clipRect(iA3, i2, i1, i3);
                    block = 5; continue;
                case 4:
                    i1 = ((api.android.view.View) arg2).getWidth();
                    iA3 = i0;
                case 5:
                    i2 = ((api.android.view.ViewGroup) arg2).getChildCount();
                case 6:
                    if (i0 >= i2) { block = 10; continue; }
                case 7:
                    o3 = ((api.android.view.ViewGroup) arg2).getChildAt(i0);
                    o4 = ((api.N3.a) self).d;
                    i5 = ((api.java.lang.Object) o3).$hashCode();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    o4 = ((api.java.util.HashMap) o4).get(o5);
                    o5 = api.java.lang.Boolean.TRUE;
                    i4 = api.kotlin.jvm.internal.p.a(o4, o5);
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o4 = ((api.N3.a) self).e;
                    ((api.androidx.recyclerview.widget.RecyclerView) arg2).getDecoratedBoundsWithMargins(o3, o4);
                    o4 = ((api.N3.a) self).e;
                    i4 = ((api.android.graphics.Rect) o4).bottom;
                    i3 = Float.floatToRawIntBits(((api.android.view.View) o3).getTranslationY());
                    i3 = api.java.lang.Math.round(Float.intBitsToFloat(i3));
                    i4 = i4 + i3;
                    o3 = ((api.N3.a) self).c;
                    i3 = ((api.android.graphics.drawable.Drawable) o3).getIntrinsicHeight();
                    i3 = i4 - i3;
                    o5 = ((api.N3.a) self).c;
                    ((api.android.graphics.drawable.Drawable) o5).setBounds(iA3, i3, i1, i4);
                    o3 = ((api.N3.a) self).c;
                    ((api.android.graphics.drawable.Drawable) o3).draw(arg1);
                case 9:
                    i0 = i0 + 1;
                    block = 6; continue;
                case 10:
                    ((api.android.graphics.Canvas) arg1).restore();
                    return;
            }
        }
    }
}
