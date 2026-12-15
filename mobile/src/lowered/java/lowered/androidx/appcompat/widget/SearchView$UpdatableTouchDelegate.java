package lowered.androidx.appcompat.widget;

/** SearchView.java (androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) */
public final class SearchView$UpdatableTouchDelegate {
    /** Landroid/graphics/Rect; */
    public Object mActualBounds;
    public boolean mDelegateTargeted;
    /** Landroid/view/View; */
    public Object mDelegateView;
    public int mSlop;
    /** Landroid/graphics/Rect; */
    public Object mSlopBounds;
    /** Landroid/graphics/Rect; */
    public Object mTargetBounds;

    /** <init>(Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.android.view.TouchDelegate) self).$init(arg1, arg3);
        o0 = ((api.android.view.View) arg3).getContext();
        o0 = api.android.view.ViewConfiguration.get(o0);
        i0 = ((api.android.view.ViewConfiguration) o0).getScaledTouchSlop();
        ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mSlop = i0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mTargetBounds = o0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mSlopBounds = o0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mActualBounds = o0;
        ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).setBounds(arg1, arg2);
        ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mDelegateView = arg3;
        return;
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i0 = (int) Float.intBitsToFloat(i0);
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i1 = (int) Float.intBitsToFloat(i1);
                    i2 = ((api.android.view.MotionEvent) arg1).getAction();
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (i2 == 0) { block = 10; continue; }
                case 1:
                    if (i2 == i5) { block = 7; continue; }
                case 2:
                    if (i2 == i3) { block = 7; continue; }
                case 3:
                    i6 = 3;
                    if (i2 == i6) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    i2 = ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mDelegateTargeted;
                    ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mDelegateTargeted = i4;
                case 6:
                    i7 = i5;
                    i5 = i2;
                    i2 = i7;
                    block = 13; continue;
                case 7:
                    i2 = ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mDelegateTargeted;
                    if (i2 == 0) { block = 6; continue; }
                case 8:
                    o6 = ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mSlopBounds;
                    i6 = ((api.android.graphics.Rect) o6).contains(i0, i1);
                    if (i6 != 0) { block = 6; continue; }
                case 9:
                    i5 = i2;
                    i2 = i4;
                    block = 13; continue;
                case 10:
                    o2 = ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mTargetBounds;
                    i2 = ((api.android.graphics.Rect) o2).contains(i0, i1);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mDelegateTargeted = i5;
                    i2 = i5;
                    block = 13; continue;
                case 12:
                    i2 = i5;
                    i5 = i4;
                case 13:
                    if (i5 == 0) { block = 19; continue; }
                case 14:
                    if (i2 == 0) { block = 17; continue; }
                case 15:
                    o2 = ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mActualBounds;
                    i2 = ((api.android.graphics.Rect) o2).contains(i0, i1);
                    if (i2 != 0) { block = 17; continue; }
                case 16:
                    o0 = ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mDelegateView;
                    i0 = ((api.android.view.View) o0).getWidth();
                    i0 = i0 / i3;
                    i0 = Float.floatToRawIntBits((float) i0);
                    o1 = ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mDelegateView;
                    i1 = ((api.android.view.View) o1).getHeight();
                    i1 = i1 / i3;
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.view.MotionEvent) arg1).setLocation(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    block = 18; continue;
                case 17:
                    o2 = ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mActualBounds;
                    i3 = ((api.android.graphics.Rect) o2).left;
                    i0 = i0 - i3;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i2 = ((api.android.graphics.Rect) o2).top;
                    i1 = i1 - i2;
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.view.MotionEvent) arg1).setLocation(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                case 18:
                    o0 = ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mDelegateView;
                    i4 = ((api.android.view.View) o0).dispatchTouchEvent(arg1);
                case 19:
                    return i4;
            }
        }
    }

    /** setBounds(Landroid/graphics/Rect;Landroid/graphics/Rect;)V */
    public static void setBounds(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mTargetBounds;
        ((api.android.graphics.Rect) o0).set(arg1);
        o0 = ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mSlopBounds;
        ((api.android.graphics.Rect) o0).set(arg1);
        arg1 = ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mSlopBounds;
        i0 = ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mSlop;
        i1 = -i0;
        i0 = -i0;
        ((api.android.graphics.Rect) arg1).inset(i1, i0);
        arg1 = ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) self).mActualBounds;
        ((api.android.graphics.Rect) arg1).set(arg2);
        return;
    }
}
