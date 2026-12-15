package lowered.androidx.appcompat.widget;

/** DropDownListView.java (androidx.appcompat.widget.DropDownListView) */
public final class DropDownListView {
    public static final int INVALID_POSITION = -1;
    public static final int NO_POSITION = -1;
    /** Landroidx/core/view/ViewPropertyAnimatorCompat; */
    public Object mClickAnimation;
    public boolean mDrawsInPressedState;
    public boolean mHijackFocus;
    public boolean mListSelectionHidden;
    public int mMotionPosition;
    /** Landroidx/appcompat/widget/DropDownListView$ResolveHoverRunnable; */
    public Object mResolveHoverRunnable;
    /** Landroidx/core/widget/ListViewAutoScrollHelper; */
    public Object mScrollHelper;
    public int mSelectionBottomPadding;
    public int mSelectionLeftPadding;
    public int mSelectionRightPadding;
    public int mSelectionTopPadding;
    /** Landroidx/appcompat/widget/DropDownListView$GateKeeperDrawable; */
    public Object mSelector;
    /** Landroid/graphics/Rect; */
    public Object mSelectorRect;

    /** <init>(Landroid/content/Context;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        i1 = api.androidx.appcompat.R$attr.dropDownListViewStyle;
        ((api.android.widget.ListView) self).$init(arg1, o0, i1);
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.androidx.appcompat.widget.DropDownListView) self).mSelectorRect = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.widget.DropDownListView) self).mSelectionLeftPadding = iA1;
        ((api.androidx.appcompat.widget.DropDownListView) self).mSelectionTopPadding = iA1;
        ((api.androidx.appcompat.widget.DropDownListView) self).mSelectionRightPadding = iA1;
        ((api.androidx.appcompat.widget.DropDownListView) self).mSelectionBottomPadding = iA1;
        ((api.androidx.appcompat.widget.DropDownListView) self).mHijackFocus = arg2;
        ((api.android.widget.AbsListView) self).setCacheColorHint(iA1);
        return;
    }

    /** clearPressedItem()V */
    public static void clearPressedItem(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.DropDownListView) self).mDrawsInPressedState = i0;
                    ((api.android.view.View) self).setPressed(i0);
                    ((api.androidx.appcompat.widget.DropDownListView) self).drawableStateChanged();
                    i1 = ((api.androidx.appcompat.widget.DropDownListView) self).mMotionPosition;
                    i2 = ((api.android.widget.AdapterView) self).getFirstVisiblePosition();
                    i1 = i1 - i2;
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o1).setPressed(i0);
                case 2:
                    o0 = ((api.androidx.appcompat.widget.DropDownListView) self).mClickAnimation;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).cancel();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.DropDownListView) self).mClickAnimation = o0;
                case 4:
                    return;
            }
        }
    }

    /** clickPressedItem(Landroid/view/View;I)V */
    public static void clickPressedItem(Object self, Object arg1, int arg2) throws Throwable {
        long l0 = 0L;
        l0 = ((api.android.widget.AdapterView) self).getItemIdAtPosition(arg2);
        ((api.android.widget.AdapterView) self).performItemClick(arg1, arg2, l0);
        return;
    }

    /** drawSelectorCompat(Landroid/graphics/Canvas;)V */
    public static void drawSelectorCompat(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.DropDownListView) self).mSelectorRect;
                    i0 = ((api.android.graphics.Rect) o0).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.widget.AbsListView) self).getSelector();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.appcompat.widget.DropDownListView) self).mSelectorRect;
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(o1);
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                case 3:
                    return;
            }
        }
    }

    /** positionSelectorCompat(ILandroid/view/View;)V */
    public static void positionSelectorCompat(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.DropDownListView) self).mSelectorRect;
                    i1 = ((api.android.view.View) arg2).getLeft();
                    i2 = ((api.android.view.View) arg2).getTop();
                    i3 = ((api.android.view.View) arg2).getRight();
                    i4 = ((api.android.view.View) arg2).getBottom();
                    ((api.android.graphics.Rect) o0).set(i1, i2, i3, i4);
                    i1 = ((api.android.graphics.Rect) o0).left;
                    i2 = ((api.androidx.appcompat.widget.DropDownListView) self).mSelectionLeftPadding;
                    i1 = i1 - i2;
                    ((api.android.graphics.Rect) o0).left = i1;
                    i1 = ((api.android.graphics.Rect) o0).top;
                    i2 = ((api.androidx.appcompat.widget.DropDownListView) self).mSelectionTopPadding;
                    i1 = i1 - i2;
                    ((api.android.graphics.Rect) o0).top = i1;
                    i1 = ((api.android.graphics.Rect) o0).right;
                    i2 = ((api.androidx.appcompat.widget.DropDownListView) self).mSelectionRightPadding;
                    i1 = i1 + i2;
                    ((api.android.graphics.Rect) o0).right = i1;
                    i1 = ((api.android.graphics.Rect) o0).bottom;
                    i2 = ((api.androidx.appcompat.widget.DropDownListView) self).mSelectionBottomPadding;
                    i1 = i1 + i2;
                    ((api.android.graphics.Rect) o0).bottom = i1;
                    i0 = ((api.androidx.appcompat.widget.DropDownListView) self).superIsSelectedChildViewEnabled();
                    iA2 = ((api.android.view.View) arg2).isEnabled();
                    if (iA2 == i0) { block = 3; continue; }
                case 1:
                    iA2 = i0 ^ 1;
                    ((api.androidx.appcompat.widget.DropDownListView) self).superSetSelectedChildViewEnabled(iA2);
                    iA2 = -1;
                    if (arg1 == iA2) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) self).refreshDrawableState();
                case 3:
                    return;
            }
        }
    }

    /** positionSelectorLikeFocusCompat(ILandroid/view/View;)V */
    public static void positionSelectorLikeFocusCompat(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.widget.AbsListView) self).getSelector();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i3 = -1;
                    if (arg1 == i3) { block = 3; continue; }
                case 2:
                    i3 = i1;
                    block = 4; continue;
                case 3:
                    i3 = i2;
                case 4:
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    ((api.android.graphics.drawable.Drawable) o0).setVisible(i2, i2);
                case 6:
                    ((api.androidx.appcompat.widget.DropDownListView) self).positionSelectorCompat(arg1, arg2);
                    if (i3 == 0) { block = 11; continue; }
                case 7:
                    oA1 = ((api.androidx.appcompat.widget.DropDownListView) self).mSelectorRect;
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.Rect) oA1).exactCenterX());
                    arg1 = Float.floatToRawIntBits(((api.android.graphics.Rect) oA1).exactCenterY());
                    i3 = ((api.android.view.View) self).getVisibility();
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = i2;
                case 10:
                    ((api.android.graphics.drawable.Drawable) o0).setVisible(i1, i2);
                    api.androidx.core.graphics.drawable.DrawableCompat.setHotspot(o0, Float.intBitsToFloat(iA2), Float.intBitsToFloat(arg1));
                case 11:
                    return;
            }
        }
    }

    /** positionSelectorLikeTouchCompat(ILandroid/view/View;FF)V */
    public static void positionSelectorLikeTouchCompat(Object self, int arg1, Object arg2, float arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.DropDownListView) self).positionSelectorLikeFocusCompat(arg1, arg2);
                    arg2 = ((api.android.widget.AbsListView) self).getSelector();
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = -1;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    api.androidx.core.graphics.drawable.DrawableCompat.setHotspot(arg2, Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                case 3:
                    return;
            }
        }
    }

    /** setPressedItem(Landroid/view/View;IFF)V */
    public static void setPressedItem(Object self, Object arg1, int arg2, float arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.appcompat.widget.DropDownListView) self).mDrawsInPressedState = i0;
                    api.androidx.appcompat.widget.DropDownListView$Api21Impl.drawableHotspotChanged(self, Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    i1 = ((api.android.view.View) self).isPressed();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).setPressed(i0);
                case 2:
                    ((api.android.widget.AbsListView) self).layoutChildren();
                    i1 = ((api.androidx.appcompat.widget.DropDownListView) self).mMotionPosition;
                    i2 = -1;
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 7; continue; }
                case 3:
                    i2 = ((api.android.widget.AdapterView) self).getFirstVisiblePosition();
                    i1 = i1 - i2;
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    if (o1 == null) { block = 7; continue; }
                case 4:
                    if (o1 == arg1) { block = 7; continue; }
                case 5:
                    i2 = ((api.android.view.View) o1).isPressed();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    ((api.android.view.View) o1).setPressed(i3);
                case 7:
                    ((api.androidx.appcompat.widget.DropDownListView) self).mMotionPosition = arg2;
                    i1 = ((api.android.view.View) arg1).getLeft();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i1));
                    i2 = ((api.android.view.View) arg1).getTop();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(i2));
                    api.androidx.appcompat.widget.DropDownListView$Api21Impl.drawableHotspotChanged(arg1, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    i1 = ((api.android.view.View) arg1).isPressed();
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    ((api.android.view.View) arg1).setPressed(i0);
                case 9:
                    ((api.androidx.appcompat.widget.DropDownListView) self).positionSelectorLikeTouchCompat(arg2, arg1, Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    ((api.androidx.appcompat.widget.DropDownListView) self).setSelectorEnabled(i3);
                    ((api.android.view.View) self).refreshDrawableState();
                    return;
            }
        }
    }

    /** setSelectorEnabled(Z)V */
    public static void setSelectorEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.DropDownListView) self).mSelector;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.DropDownListView$GateKeeperDrawable) o0).setEnabled(arg1);
                case 2:
                    return;
            }
        }
    }

    /** superIsSelectedChildViewEnabled()Z */
    public static int superIsSelectedChildViewEnabled(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.appcompat.widget.DropDownListView$Api33Impl.isSelectedChildViewEnabled(self);
                    return i0;
                case 2:
                    i0 = api.androidx.appcompat.widget.DropDownListView$PreApi33Impl.isSelectedChildViewEnabled(self);
                    return i0;
            }
        }
    }

    /** superSetSelectedChildViewEnabled(Z)V */
    public static void superSetSelectedChildViewEnabled(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.appcompat.widget.DropDownListView$Api33Impl.setSelectedChildViewEnabled(self, arg1);
                    block = 3; continue;
                case 2:
                    api.androidx.appcompat.widget.DropDownListView$PreApi33Impl.setSelectedChildViewEnabled(self, arg1);
                case 3:
                    return;
            }
        }
    }

    /** touchModeDrawsInPressedStateCompat()Z */
    public static int touchModeDrawsInPressedStateCompat(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.DropDownListView) self).mDrawsInPressedState;
        return i0;
    }

    /** updateSelectorStateCompat()V */
    public static void updateSelectorStateCompat(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.widget.AbsListView) self).getSelector();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.widget.DropDownListView) self).touchModeDrawsInPressedStateCompat();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i1 = ((api.android.view.View) self).isPressed();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.android.view.View) self).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) o0).setState(o1);
                case 4:
                    return;
            }
        }
    }

    /** dispatchDraw(Landroid/graphics/Canvas;)V */
    public static void dispatchDraw(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.DropDownListView) self).drawSelectorCompat(arg1);
        ((api.android.widget.ListView) self).$parent$dispatchDraw(arg1);
        return;
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.DropDownListView) self).mResolveHoverRunnable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.view.View) self).$parent$drawableStateChanged();
                    i0 = 1;
                    ((api.androidx.appcompat.widget.DropDownListView) self).setSelectorEnabled(i0);
                    ((api.androidx.appcompat.widget.DropDownListView) self).updateSelectorStateCompat();
                    return;
            }
        }
    }

    /** hasFocus()Z */
    public static int hasFocus(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.DropDownListView) self).mHijackFocus;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).$parent$hasFocus();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** hasWindowFocus()Z */
    public static int hasWindowFocus(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.DropDownListView) self).mHijackFocus;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).$parent$hasWindowFocus();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isFocused()Z */
    public static int isFocused(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.DropDownListView) self).mHijackFocus;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).$parent$isFocused();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isInTouchMode()Z */
    public static int isInTouchMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.DropDownListView) self).mHijackFocus;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.DropDownListView) self).mListSelectionHidden;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.android.view.View) self).$parent$isInTouchMode();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** lookForSelectablePosition(IZ)I */
    public static int lookForSelectablePosition(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o3 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.widget.ListView) self).getAdapter();
                    i1 = -1;
                    if (o0 == null) { block = 22; continue; }
                case 1:
                    i2 = ((api.androidx.appcompat.widget.DropDownListView) self).isInTouchMode();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 22; continue;
                case 3:
                    i2 = ((api.android.widget.Adapter) o0).getCount();
                    o3 = ((api.android.widget.ListView) self).getAdapter();
                    i3 = ((api.android.widget.ListAdapter) o3).areAllItemsEnabled();
                    if (i3 != 0) { block = 18; continue; }
                case 4:
                    if (arg2 == 0) { block = 9; continue; }
                case 5:
                    arg2 = 0;
                    oA2 = null;
                    arg1 = api.java.lang.Math.max(arg2, arg1);
                case 6:
                    if (arg1 >= i2) { block = 13; continue; }
                case 7:
                    arg2 = ((api.android.widget.ListAdapter) o0).isEnabled(arg1);
                    if (arg2 != 0) { block = 13; continue; }
                case 8:
                    arg1 = arg1 + 1;
                    block = 6; continue;
                case 9:
                    arg2 = i2 + -1;
                    arg1 = api.java.lang.Math.min(arg1, arg2);
                case 10:
                    if (arg1 < 0) { block = 13; continue; }
                case 11:
                    arg2 = ((api.android.widget.ListAdapter) o0).isEnabled(arg1);
                    if (arg2 != 0) { block = 13; continue; }
                case 12:
                    arg1 = arg1 + -1;
                    block = 10; continue;
                case 13:
                    if (arg1 < 0) { block = 17; continue; }
                case 14:
                    if (arg1 < i2) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    return arg1;
                case 17:
                    return i1;
                case 18:
                    if (arg1 < 0) { block = 22; continue; }
                case 19:
                    if (arg1 < i2) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    return arg1;
                case 22:
                    return i1;
            }
        }
    }

    /** measureHeightOfChildrenCompat(IIIII)I */
    public static int measureHeightOfChildrenCompat(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o6 = null, o8 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.android.widget.AbsListView) self).getListPaddingTop();
                    arg3 = ((api.android.widget.AbsListView) self).getListPaddingBottom();
                    i0 = ((api.android.widget.ListView) self).getDividerHeight();
                    o1 = ((api.android.widget.ListView) self).getDivider();
                    o2 = ((api.android.widget.ListView) self).getAdapter();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    arg2 = arg2 + arg3;
                    return arg2;
                case 2:
                    arg2 = arg2 + arg3;
                    arg3 = 0;
                    oA3 = null;
                    if (i0 <= 0) { block = 5; continue; }
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = arg3;
                case 6:
                    i1 = ((api.android.widget.Adapter) o2).getCount();
                    i3 = 0;
                    o3 = null;
                    i4 = arg3;
                    i5 = i4;
                    i7 = i5;
                    o6 = o3;
                case 7:
                    if (i4 >= i1) { block = 28; continue; }
                case 8:
                    i8 = ((api.android.widget.Adapter) o2).getItemViewType(i4);
                    if (i8 == i5) { block = 10; continue; }
                case 9:
                    o6 = o3;
                    i5 = i8;
                case 10:
                    o6 = ((api.android.widget.Adapter) o2).getView(i4, o6, self);
                    o8 = ((api.android.view.View) o6).getLayoutParams();
                    if (o8 != null) { block = 12; continue; }
                case 11:
                    o8 = ((api.android.view.ViewGroup) self).generateDefaultLayoutParams();
                    ((api.android.view.View) o6).setLayoutParams(o8);
                case 12:
                    i8 = ((api.android.view.ViewGroup$LayoutParams) o8).height;
                    if (i8 <= 0) { block = 14; continue; }
                case 13:
                    i9 = 0x40000000;
                    i8 = api.android.view.View$MeasureSpec.makeMeasureSpec(i8, i9);
                    block = 15; continue;
                case 14:
                    i8 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg3, arg3);
                case 15:
                    ((api.android.view.View) o6).measure(arg1, i8);
                    ((api.android.view.View) o6).forceLayout();
                    if (i4 <= 0) { block = 17; continue; }
                case 16:
                    arg2 = arg2 + i0;
                case 17:
                    i8 = ((api.android.view.View) o6).getMeasuredHeight();
                    arg2 = arg2 + i8;
                    if (arg2 < arg4) { block = 24; continue; }
                case 18:
                    if (arg5 < 0) { block = 23; continue; }
                case 19:
                    if (i4 <= arg5) { block = 23; continue; }
                case 20:
                    if (i7 <= 0) { block = 23; continue; }
                case 21:
                    if (arg2 == arg4) { block = 23; continue; }
                case 22:
                    arg4 = i7;
                case 23:
                    return arg4;
                case 24:
                    if (arg5 < 0) { block = 27; continue; }
                case 25:
                    if (i4 < arg5) { block = 27; continue; }
                case 26:
                    i7 = arg2;
                case 27:
                    i4 = i4 + 1;
                    block = 7; continue;
                case 28:
                    return arg2;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.DropDownListView) self).mResolveHoverRunnable = o0;
        ((api.android.widget.ListView) self).$parent$onDetachedFromWindow();
        return;
    }

    /** onForwardedEvent(Landroid/view/MotionEvent;I)Z */
    public static int onForwardedEvent(Object self, Object arg1, int arg2) throws Throwable {
        Object o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i3 = 2;
                    if (i0 == i3) { block = 5; continue; }
                case 2:
                    arg2 = 3;
                    if (i0 == arg2) { block = 4; continue; }
                case 3:
                    i3 = i1;
                    arg2 = i2;
                    block = 13; continue;
                case 4:
                    arg2 = i2;
                    i3 = arg2;
                    block = 13; continue;
                case 5:
                    i3 = i1;
                    block = 7; continue;
                case 6:
                    i3 = i2;
                case 7:
                    arg2 = ((api.android.view.MotionEvent) arg1).findPointerIndex(arg2);
                    if (arg2 >= 0) { block = 9; continue; }
                case 8:
                    block = 4; continue;
                case 9:
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(arg2));
                    i4 = (int) Float.intBitsToFloat(i4);
                    arg2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(arg2));
                    arg2 = (int) Float.intBitsToFloat(arg2);
                    i5 = ((api.android.widget.AbsListView) self).pointToPosition(i4, arg2);
                    i6 = -1;
                    if (i5 != i6) { block = 11; continue; }
                case 10:
                    arg2 = i1;
                    block = 13; continue;
                case 11:
                    i3 = ((api.android.widget.AdapterView) self).getFirstVisiblePosition();
                    i3 = i5 - i3;
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i3);
                    i4 = Float.floatToRawIntBits((float) i4);
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    ((api.androidx.appcompat.widget.DropDownListView) self).setPressedItem(o3, i5, Float.intBitsToFloat(i4), Float.intBitsToFloat(arg2));
                    if (i0 != i1) { block = 3; continue; }
                case 12:
                    ((api.androidx.appcompat.widget.DropDownListView) self).clickPressedItem(o3, i5);
                    block = 3; continue;
                case 13:
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    if (arg2 == 0) { block = 16; continue; }
                case 15:
                    ((api.androidx.appcompat.widget.DropDownListView) self).clearPressedItem();
                case 16:
                    if (i3 == 0) { block = 20; continue; }
                case 17:
                    oA2 = ((api.androidx.appcompat.widget.DropDownListView) self).mScrollHelper;
                    if (oA2 != null) { block = 19; continue; }
                case 18:
                    oA2 = api.androidx.core.widget.ListViewAutoScrollHelper.$allocate();
                    ((api.androidx.core.widget.ListViewAutoScrollHelper) oA2).$init(self);
                    ((api.androidx.appcompat.widget.DropDownListView) self).mScrollHelper = oA2;
                case 19:
                    oA2 = ((api.androidx.appcompat.widget.DropDownListView) self).mScrollHelper;
                    ((api.androidx.core.widget.AutoScrollHelper) oA2).setEnabled(i1);
                    oA2 = ((api.androidx.appcompat.widget.DropDownListView) self).mScrollHelper;
                    ((api.androidx.core.widget.AutoScrollHelper) oA2).onTouch(self, arg1);
                    block = 22; continue;
                case 20:
                    arg1 = ((api.androidx.appcompat.widget.DropDownListView) self).mScrollHelper;
                    if (arg1 == null) { block = 22; continue; }
                case 21:
                    ((api.androidx.core.widget.AutoScrollHelper) arg1).setEnabled(i2);
                case 22:
                    return i3;
            }
        }
    }

    /** onHoverEvent(Landroid/view/MotionEvent;)Z */
    public static int onHoverEvent(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i2 = 10;
                    if (i1 != i2) { block = 3; continue; }
                case 1:
                    o2 = ((api.androidx.appcompat.widget.DropDownListView) self).mResolveHoverRunnable;
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    o2 = api.androidx.appcompat.widget.DropDownListView$ResolveHoverRunnable.$allocate();
                    ((api.androidx.appcompat.widget.DropDownListView$ResolveHoverRunnable) o2).$init(self);
                    ((api.androidx.appcompat.widget.DropDownListView) self).mResolveHoverRunnable = o2;
                    ((api.androidx.appcompat.widget.DropDownListView$ResolveHoverRunnable) o2).post();
                case 3:
                    i2 = ((api.android.view.View) self).$parent$onHoverEvent(arg1);
                    i3 = 9;
                    i4 = -1;
                    if (i1 == i3) { block = 7; continue; }
                case 4:
                    i3 = 7;
                    if (i1 != i3) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    ((api.android.widget.AdapterView) self).setSelection(i4);
                    block = 15; continue;
                case 7:
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i1 = (int) Float.intBitsToFloat(i1);
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = ((api.android.widget.AbsListView) self).pointToPosition(i1, iA1);
                    if (iA1 == i4) { block = 15; continue; }
                case 8:
                    i1 = ((api.android.widget.AdapterView) self).getSelectedItemPosition();
                    if (iA1 == i1) { block = 15; continue; }
                case 9:
                    i1 = ((api.android.widget.AdapterView) self).getFirstVisiblePosition();
                    i1 = iA1 - i1;
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    i3 = ((api.android.view.View) o1).isEnabled();
                    if (i3 == 0) { block = 14; continue; }
                case 10:
                    ((api.android.view.View) self).requestFocus();
                    i3 = 30;
                    if (i0 < i3) { block = 13; continue; }
                case 11:
                    i0 = api.androidx.appcompat.widget.DropDownListView$Api30Impl.canPositionSelectorForHoveredItem();
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    api.androidx.appcompat.widget.DropDownListView$Api30Impl.positionSelectorForHoveredItem(self, iA1, o1);
                    block = 14; continue;
                case 13:
                    i0 = ((api.android.view.View) o1).getTop();
                    i1 = ((api.android.view.View) self).getTop();
                    i0 = i0 - i1;
                    ((api.android.widget.AbsListView) self).setSelectionFromTop(iA1, i0);
                case 14:
                    ((api.androidx.appcompat.widget.DropDownListView) self).updateSelectorStateCompat();
                case 15:
                    return i2;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getAction();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i0 = (int) Float.intBitsToFloat(i0);
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i1 = (int) Float.intBitsToFloat(i1);
                    i0 = ((api.android.widget.AbsListView) self).pointToPosition(i0, i1);
                    ((api.androidx.appcompat.widget.DropDownListView) self).mMotionPosition = i0;
                case 3:
                    o0 = ((api.androidx.appcompat.widget.DropDownListView) self).mResolveHoverRunnable;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.widget.DropDownListView$ResolveHoverRunnable) o0).cancel();
                case 5:
                    iA1 = ((api.android.view.View) self).$parent$onTouchEvent(arg1);
                    return iA1;
            }
        }
    }

    /** setListSelectionHidden(Z)V */
    public static void setListSelectionHidden(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.DropDownListView) self).mListSelectionHidden = arg1;
        return;
    }

    /** setSelector(Landroid/graphics/drawable/Drawable;)V */
    public static void setSelector(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.DropDownListView$GateKeeperDrawable.$allocate();
                    ((api.androidx.appcompat.widget.DropDownListView$GateKeeperDrawable) o0).$init(arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.androidx.appcompat.widget.DropDownListView) self).mSelector = o0;
                    ((api.android.widget.AbsListView) self).$parent$setSelector(o0);
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    ((api.android.graphics.drawable.Drawable) arg1).getPadding(o0);
                case 5:
                    iA1 = ((api.android.graphics.Rect) o0).left;
                    ((api.androidx.appcompat.widget.DropDownListView) self).mSelectionLeftPadding = iA1;
                    iA1 = ((api.android.graphics.Rect) o0).top;
                    ((api.androidx.appcompat.widget.DropDownListView) self).mSelectionTopPadding = iA1;
                    iA1 = ((api.android.graphics.Rect) o0).right;
                    ((api.androidx.appcompat.widget.DropDownListView) self).mSelectionRightPadding = iA1;
                    iA1 = ((api.android.graphics.Rect) o0).bottom;
                    ((api.androidx.appcompat.widget.DropDownListView) self).mSelectionBottomPadding = iA1;
                    return;
            }
        }
    }
}
