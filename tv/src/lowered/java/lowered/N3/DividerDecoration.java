package lowered.N3;

/** DividerDecoration.kt (N3.a) */
public final class DividerDecoration {
    /** Lkotlin/jvm/functions/Function1; */
    public Object getEntityForSwipedView;
    /** Lkotlin/jvm/functions/Function2; */
    public Object hideIf;
    /** Landroid/graphics/drawable/Drawable; */
    public Object divider;
    /** Ljava/util/HashMap; */
    public Object dividerStates;
    /** Landroid/graphics/Rect; */
    public Object bounds;

    /** <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object context, Object getEntityForSwipedView, Object hideIf) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "getEntityForSwipedView";
        api.kotlin.jvm.internal.Intrinsics.f(getEntityForSwipedView, o0);
        o0 = "hideIf";
        api.kotlin.jvm.internal.Intrinsics.f(hideIf, o0);
        ((api.androidx.recyclerview.widget.RecyclerView$ItemDecoration) self).$init();
        ((api.N3.DividerDecoration) self).getEntityForSwipedView = getEntityForSwipedView;
        ((api.N3.DividerDecoration) self).hideIf = hideIf;
        iA2 = api.l2.d.b;
        context = api.androidx.core.content.ContextCompat.getDrawable(context, iA2);
        ((api.N3.DividerDecoration) self).divider = context;
        context = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) context).$init();
        ((api.N3.DividerDecoration) self).dividerStates = context;
        context = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) context).$init();
        ((api.N3.DividerDecoration) self).bounds = context;
        return;
    }

    /** a(ILandroidx/recyclerview/widget/RecyclerView;)Z */
    public static int a(Object self, int position, Object parent) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    parent = ((api.androidx.recyclerview.widget.RecyclerView) parent).getAdapter();
                    i0 = 1;
                    if (parent == null) { block = 6; continue; }
                case 1:
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) parent).getItemCount();
                    iA2 = iA2 - i0;
                    i1 = 0;
                    o1 = null;
                    if (position != iA2) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    parent = ((api.N3.DividerDecoration) self).getEntityForSwipedView;
                    o2 = api.java.lang.Integer.valueOf(position);
                    parent = ((api.kotlin.jvm.functions.Function1) parent).invoke(o2);
                    parent = bridge.Runtime.cast(parent, api.L3.RecyclerEntities$p.class);
                    if (parent == null) { block = 6; continue; }
                case 4:
                    o2 = ((api.N3.DividerDecoration) self).hideIf;
                    oA1 = api.java.lang.Integer.valueOf(position);
                    oA1 = ((api.kotlin.jvm.functions.Function2) o2).invoke(parent, oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Boolean.class);
                    position = ((api.java.lang.Boolean) oA1).booleanValue();
                    if (position == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    return i0;
            }
        }
    }

    /** getItemOffsets(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void getItemOffsets(Object self, Object outRect, Object view, Object parent, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outRect";
                    api.kotlin.jvm.internal.Intrinsics.f(outRect, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = "parent";
                    api.kotlin.jvm.internal.Intrinsics.f(parent, o0);
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    state = ((api.N3.DividerDecoration) self).divider;
                    if (state != null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.Rect) outRect).setEmpty();
                    return;
                case 2:
                    iA4 = ((api.androidx.recyclerview.widget.RecyclerView) parent).getChildAdapterPosition(view);
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    if (iA4 != i0) { block = 4; continue; }
                case 3:
                    view = ((api.N3.DividerDecoration) self).divider;
                    iA2 = ((api.android.graphics.drawable.Drawable) view).getIntrinsicHeight();
                    ((api.android.graphics.Rect) outRect).set(i1, i1, i1, iA2);
                    return;
                case 4:
                    iA3 = ((api.N3.DividerDecoration) self).a(iA4, parent);
                    state = api.java.lang.Boolean.valueOf(iA3);
                    o0 = ((api.N3.DividerDecoration) self).dividerStates;
                    iA2 = ((api.java.lang.Object) view).$hashCode();
                    view = api.java.lang.Integer.valueOf(iA2);
                    ((api.java.util.Map) o0).put(view, state);
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
                    view = ((api.N3.DividerDecoration) self).divider;
                    iA2 = ((api.android.graphics.drawable.Drawable) view).getIntrinsicHeight();
                    ((api.android.graphics.Rect) outRect).set(i1, i1, i1, iA2);
                    return;
                case 6:
                    ((api.android.graphics.Rect) outRect).setEmpty();
                    return;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onDraw(Object self, Object canvas, Object parent, Object state) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.Intrinsics.f(canvas, o0);
                    o0 = "parent";
                    api.kotlin.jvm.internal.Intrinsics.f(parent, o0);
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    state = ((api.N3.DividerDecoration) self).divider;
                    if (state != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.graphics.Canvas) canvas).save();
                    iA3 = ((api.androidx.recyclerview.widget.RecyclerView) parent).getClipToPadding();
                    i0 = 0;
                    o0 = null;
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    iA3 = ((api.android.view.View) parent).getPaddingLeft();
                    i1 = ((api.android.view.View) parent).getWidth();
                    i2 = ((api.android.view.View) parent).getPaddingRight();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) parent).getPaddingTop();
                    i3 = ((api.android.view.View) parent).getHeight();
                    i4 = ((api.android.view.View) parent).getPaddingBottom();
                    i3 = i3 - i4;
                    ((api.android.graphics.Canvas) canvas).clipRect(iA3, i2, i1, i3);
                    block = 5; continue;
                case 4:
                    i1 = ((api.android.view.View) parent).getWidth();
                    iA3 = i0;
                case 5:
                    i2 = ((api.android.view.ViewGroup) parent).getChildCount();
                case 6:
                    if (i0 >= i2) { block = 10; continue; }
                case 7:
                    o3 = ((api.android.view.ViewGroup) parent).getChildAt(i0);
                    o4 = ((api.N3.DividerDecoration) self).dividerStates;
                    i5 = ((api.java.lang.Object) o3).$hashCode();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    o4 = ((api.java.util.HashMap) o4).get(o5);
                    o5 = api.java.lang.Boolean.TRUE;
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o4, o5);
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o4 = ((api.N3.DividerDecoration) self).bounds;
                    ((api.androidx.recyclerview.widget.RecyclerView) parent).getDecoratedBoundsWithMargins(o3, o4);
                    o4 = ((api.N3.DividerDecoration) self).bounds;
                    i4 = ((api.android.graphics.Rect) o4).bottom;
                    i3 = Float.floatToRawIntBits(((api.android.view.View) o3).getTranslationY());
                    i3 = api.java.lang.Math.round(Float.intBitsToFloat(i3));
                    i4 = i4 + i3;
                    o3 = ((api.N3.DividerDecoration) self).divider;
                    i3 = ((api.android.graphics.drawable.Drawable) o3).getIntrinsicHeight();
                    i3 = i4 - i3;
                    o5 = ((api.N3.DividerDecoration) self).divider;
                    ((api.android.graphics.drawable.Drawable) o5).setBounds(iA3, i3, i1, i4);
                    o3 = ((api.N3.DividerDecoration) self).divider;
                    ((api.android.graphics.drawable.Drawable) o3).draw(canvas);
                case 9:
                    i0 = i0 + 1;
                    block = 6; continue;
                case 10:
                    ((api.android.graphics.Canvas) canvas).restore();
                    return;
            }
        }
    }
}
