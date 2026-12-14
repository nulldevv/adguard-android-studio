package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.DividerItemDecoration */
public final class DividerItemDecoration {
    /** [I */
    public static int[] ATTRS;
    public static final int HORIZONTAL = 0;
    public static final String TAG = "DividerItem";
    public static final int VERTICAL = 1;
    /** Landroid/graphics/Rect; */
    public Object mBounds;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mDivider;
    public int mOrientation;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0x1010214;
        o0 = new int[] {i0};
        api.androidx.recyclerview.widget.DividerItemDecoration.ATTRS = o0;
        return;
    }

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemDecoration) self).$init();
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mBounds = o0;
                    o0 = api.androidx.recyclerview.widget.DividerItemDecoration.ATTRS;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(o0);
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.android.content.res.TypedArray) arg1).getDrawable(i0);
                    ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mDivider = o0;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "DividerItem";
                    o1 = "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()";
                    api.io.sentry.android.core.w0.f(o0, o1);
                case 2:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    ((api.androidx.recyclerview.widget.DividerItemDecoration) self).setOrientation(arg2);
                    return;
            }
        }
    }

    /** drawHorizontal(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void drawHorizontal(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.Canvas) arg1).save();
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getClipToPadding();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg2).getPaddingTop();
                    i2 = ((api.android.view.View) arg2).getHeight();
                    i3 = ((api.android.view.View) arg2).getPaddingBottom();
                    i2 = i2 - i3;
                    i3 = ((api.android.view.View) arg2).getPaddingLeft();
                    i4 = ((api.android.view.View) arg2).getWidth();
                    i5 = ((api.android.view.View) arg2).getPaddingRight();
                    i4 = i4 - i5;
                    ((api.android.graphics.Canvas) arg1).clipRect(i3, i0, i4, i2);
                    block = 3; continue;
                case 2:
                    i2 = ((api.android.view.View) arg2).getHeight();
                    i0 = i1;
                case 3:
                    i3 = ((api.android.view.ViewGroup) arg2).getChildCount();
                case 4:
                    if (i1 >= i3) { block = 6; continue; }
                case 5:
                    o4 = ((api.android.view.ViewGroup) arg2).getChildAt(i1);
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getLayoutManager();
                    o6 = ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mBounds;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o5).getDecoratedBoundsWithMargins(o4, o6);
                    o5 = ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mBounds;
                    i5 = ((api.android.graphics.Rect) o5).right;
                    i4 = Float.floatToRawIntBits(((api.android.view.View) o4).getTranslationX());
                    i4 = api.java.lang.Math.round(Float.intBitsToFloat(i4));
                    i5 = i5 + i4;
                    o4 = ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mDivider;
                    i4 = ((api.android.graphics.drawable.Drawable) o4).getIntrinsicWidth();
                    i4 = i5 - i4;
                    o6 = ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mDivider;
                    ((api.android.graphics.drawable.Drawable) o6).setBounds(i4, i0, i5, i2);
                    o4 = ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mDivider;
                    ((api.android.graphics.drawable.Drawable) o4).draw(arg1);
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    ((api.android.graphics.Canvas) arg1).restore();
                    return;
            }
        }
    }

    /** drawVertical(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void drawVertical(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.Canvas) arg1).save();
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getClipToPadding();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg2).getPaddingLeft();
                    i2 = ((api.android.view.View) arg2).getWidth();
                    i3 = ((api.android.view.View) arg2).getPaddingRight();
                    i2 = i2 - i3;
                    i3 = ((api.android.view.View) arg2).getPaddingTop();
                    i4 = ((api.android.view.View) arg2).getHeight();
                    i5 = ((api.android.view.View) arg2).getPaddingBottom();
                    i4 = i4 - i5;
                    ((api.android.graphics.Canvas) arg1).clipRect(i0, i3, i2, i4);
                    block = 3; continue;
                case 2:
                    i2 = ((api.android.view.View) arg2).getWidth();
                    i0 = i1;
                case 3:
                    i3 = ((api.android.view.ViewGroup) arg2).getChildCount();
                case 4:
                    if (i1 >= i3) { block = 6; continue; }
                case 5:
                    o4 = ((api.android.view.ViewGroup) arg2).getChildAt(i1);
                    o5 = ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mBounds;
                    ((api.androidx.recyclerview.widget.RecyclerView) arg2).getDecoratedBoundsWithMargins(o4, o5);
                    o5 = ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mBounds;
                    i5 = ((api.android.graphics.Rect) o5).bottom;
                    i4 = Float.floatToRawIntBits(((api.android.view.View) o4).getTranslationY());
                    i4 = api.java.lang.Math.round(Float.intBitsToFloat(i4));
                    i5 = i5 + i4;
                    o4 = ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mDivider;
                    i4 = ((api.android.graphics.drawable.Drawable) o4).getIntrinsicHeight();
                    i4 = i5 - i4;
                    o6 = ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mDivider;
                    ((api.android.graphics.drawable.Drawable) o6).setBounds(i0, i4, i2, i5);
                    o4 = ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mDivider;
                    ((api.android.graphics.drawable.Drawable) o4).draw(arg1);
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    ((api.android.graphics.Canvas) arg1).restore();
                    return;
            }
        }
    }

    /** getDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mDivider;
        return o0;
    }

    /** getItemOffsets(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void getItemOffsets(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0, iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mDivider;
                    iA3 = 0;
                    arg3 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.Rect) arg1).set(iA3, iA3, iA3, iA3);
                    return;
                case 2:
                    iA4 = ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mOrientation;
                    i0 = 1;
                    if (iA4 != i0) { block = 4; continue; }
                case 3:
                    iA2 = ((api.android.graphics.drawable.Drawable) arg2).getIntrinsicHeight();
                    ((api.android.graphics.Rect) arg1).set(iA3, iA3, iA3, iA2);
                    block = 5; continue;
                case 4:
                    iA2 = ((api.android.graphics.drawable.Drawable) arg2).getIntrinsicWidth();
                    ((api.android.graphics.Rect) arg1).set(iA3, iA3, iA2, iA3);
                case 5:
                    return;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onDraw(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getLayoutManager();
                    if (arg3 == null) { block = 6; continue; }
                case 1:
                    arg3 = ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mDivider;
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    iA3 = ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mOrientation;
                    i0 = 1;
                    if (iA3 != i0) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.DividerItemDecoration) self).drawVertical(arg1, arg2);
                    block = 6; continue;
                case 5:
                    ((api.androidx.recyclerview.widget.DividerItemDecoration) self).drawHorizontal(arg1, arg2);
                case 6:
                    return;
            }
        }
    }

    /** setDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mDivider = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Drawable cannot be null.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setOrientation(I)V */
    public static void setOrientation(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Invalid orientation. It should be either HORIZONTAL or VERTICAL";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 4:
                    ((api.androidx.recyclerview.widget.DividerItemDecoration) self).mOrientation = arg1;
                    return;
            }
        }
    }
}
