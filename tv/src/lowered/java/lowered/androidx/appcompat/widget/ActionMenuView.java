package lowered.androidx.appcompat.widget;

/** ActionMenuView.java (androidx.appcompat.widget.ActionMenuView) */
public final class ActionMenuView {
    public static final int GENERATED_ITEM_PADDING = 4;
    public static final int MIN_CELL_SIZE = 56;
    public static final String TAG = "ActionMenuView";
    /** Landroidx/appcompat/view/menu/MenuPresenter$Callback; */
    public Object mActionMenuPresenterCallback;
    public boolean mFormatItems;
    public int mFormatItemsWidth;
    public int mGeneratedItemPadding;
    /** Landroidx/appcompat/view/menu/MenuBuilder; */
    public Object mMenu;
    /** Landroidx/appcompat/view/menu/MenuBuilder$Callback; */
    public Object mMenuBuilderCallback;
    public int mMinCellSize;
    /** Landroidx/appcompat/widget/ActionMenuView$OnMenuItemClickListener; */
    public Object mOnMenuItemClickListener;
    /** Landroid/content/Context; */
    public Object mPopupContext;
    public int mPopupTheme;
    /** Landroidx/appcompat/widget/ActionMenuPresenter; */
    public Object mPresenter;
    public boolean mReserveOverflow;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.ActionMenuView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        ((api.androidx.appcompat.widget.LinearLayoutCompat) self).$init(arg1, arg2);
        iA2 = 0;
        arg2 = null;
        ((api.androidx.appcompat.widget.LinearLayoutCompat) self).setBaselineAligned(iA2);
        o0 = ((api.android.content.Context) arg1).getResources();
        o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
        i0 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o0).density);
        i1 = 0x42600000;
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
        i1 = (int) Float.intBitsToFloat(i1);
        ((api.androidx.appcompat.widget.ActionMenuView) self).mMinCellSize = i1;
        i1 = 0x40800000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
        i0 = (int) Float.intBitsToFloat(i0);
        ((api.androidx.appcompat.widget.ActionMenuView) self).mGeneratedItemPadding = i0;
        ((api.androidx.appcompat.widget.ActionMenuView) self).mPopupContext = arg1;
        ((api.androidx.appcompat.widget.ActionMenuView) self).mPopupTheme = iA2;
        return;
    }

    /** measureChildForCells(Landroid/view/View;IIII)I */
    public static int measureChildForCells(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, oA4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.ActionMenuView$LayoutParams.class);
                    i1 = api.android.view.View$MeasureSpec.getSize(arg4);
                    i1 = i1 - arg5;
                    arg4 = api.android.view.View$MeasureSpec.getMode(arg4);
                    arg4 = api.android.view.View$MeasureSpec.makeMeasureSpec(i1, arg4);
                    arg5 = (arg1 instanceof api.androidx.appcompat.view.menu.ActionMenuItemView ? 1 : 0);
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    oA4 = arg1;
                    oA4 = bridge.Runtime.cast(oA4, api.androidx.appcompat.view.menu.ActionMenuItemView.class);
                    block = 3; continue;
                case 2:
                    arg5 = 0;
                    oA4 = null;
                case 3:
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (oA4 == null) { block = 6; continue; }
                case 4:
                    arg5 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) oA4).hasText();
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg5 = i2;
                    block = 7; continue;
                case 6:
                    arg5 = i1;
                case 7:
                    if (arg3 <= 0) { block = 16; continue; }
                case 8:
                    i3 = 2;
                    if (arg5 == 0) { block = 10; continue; }
                case 9:
                    if (arg3 < i3) { block = 16; continue; }
                case 10:
                    arg3 = arg3 * arg2;
                    i4 = -2147483648;
                    arg3 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg3, i4);
                    ((api.android.view.View) arg1).measure(arg3, arg4);
                    arg3 = ((api.android.view.View) arg1).getMeasuredWidth();
                    i4 = arg3 / arg2;
                    arg3 = arg3 % arg2;
                    if (arg3 == 0) { block = 12; continue; }
                case 11:
                    i4 = i4 + 1;
                case 12:
                    if (arg5 == 0) { block = 15; continue; }
                case 13:
                    if (i4 >= i3) { block = 15; continue; }
                case 14:
                    block = 17; continue;
                case 15:
                    i3 = i4;
                    block = 17; continue;
                case 16:
                    i3 = i1;
                case 17:
                    arg3 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o0).isOverflowButton;
                    if (arg3 != 0) { block = 20; continue; }
                case 18:
                    if (arg5 == 0) { block = 20; continue; }
                case 19:
                    i1 = i2;
                case 20:
                    ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o0).expandable = i1;
                    ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o0).cellsUsed = i3;
                    arg2 = arg2 * i3;
                    arg3 = 0x40000000;
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, arg3);
                    ((api.android.view.View) arg1).measure(arg2, arg4);
                    return i3;
            }
        }
    }

    /** onMeasureExactFormat(II)V */
    public static void onMeasureExactFormat(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o9 = null, o10 = null, o11 = null, o14 = null, o24 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i19 = 0, i20 = 0, i22 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0;
        long l1 = 0L, l2 = 0L, l9 = 0L, l12 = 0L, l15 = 0L, l17 = 0L, l20 = 0L, l22 = 0L, l27 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = api.android.view.View$MeasureSpec.getMode(arg2);
                    i2 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i3 = api.android.view.View$MeasureSpec.getSize(arg2);
                    i4 = ((api.android.view.View) self).getPaddingLeft();
                    i5 = ((api.android.view.View) self).getPaddingRight();
                    i4 = i4 + i5;
                    i5 = ((api.android.view.View) self).getPaddingTop();
                    i6 = ((api.android.view.View) self).getPaddingBottom();
                    i5 = i5 + i6;
                    i6 = -2;
                    i7 = arg2;
                    i6 = api.android.view.ViewGroup.getChildMeasureSpec(i7, i5, i6);
                    i2 = i2 - i4;
                    i4 = ((api.androidx.appcompat.widget.ActionMenuView) o0).mMinCellSize;
                    i7 = i2 / i4;
                    i8 = i2 % i4;
                    i9 = 0;
                    o9 = null;
                    if (i7 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).setMeasuredDimension(i2, i9);
                    return;
                case 2:
                    i8 = i8 / i7;
                    i4 = i4 + i8;
                    i8 = ((api.android.view.ViewGroup) self).getChildCount();
                    i10 = i9;
                    i12 = i10;
                    i13 = i12;
                    i14 = i13;
                    i15 = i14;
                    i16 = i15;
                    l17 = 0L;
                case 3:
                    if (i12 >= i8) { block = 25; continue; }
                case 4:
                    o11 = ((api.android.view.ViewGroup) o0).getChildAt(i12);
                    i9 = ((api.android.view.View) o11).getVisibility();
                    i19 = i3;
                    i3 = 8;
                    if (i9 != i3) { block = 6; continue; }
                case 5:
                    block = 24; continue;
                case 6:
                    i3 = (o11 instanceof api.androidx.appcompat.view.menu.ActionMenuItemView ? 1 : 0);
                    i14 = i14 + 1;
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i9 = ((api.androidx.appcompat.widget.ActionMenuView) o0).mGeneratedItemPadding;
                    i20 = i14;
                    i14 = 0;
                    o14 = null;
                    ((api.android.view.View) o11).setPadding(i9, i14, i9, i14);
                    block = 9; continue;
                case 8:
                    i20 = i14;
                    i14 = 0;
                    o14 = null;
                case 9:
                    o9 = ((api.android.view.View) o11).getLayoutParams();
                    o9 = bridge.Runtime.cast(o9, api.androidx.appcompat.widget.ActionMenuView$LayoutParams.class);
                    ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o9).expanded = i14;
                    ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o9).extraPixels = i14;
                    ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o9).cellsUsed = i14;
                    ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o9).expandable = i14;
                    ((api.android.widget.LinearLayout$LayoutParams) o9).leftMargin = i14;
                    ((api.android.widget.LinearLayout$LayoutParams) o9).rightMargin = i14;
                    if (i3 == 0) { block = 12; continue; }
                case 10:
                    o3 = o11;
                    o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.view.menu.ActionMenuItemView.class);
                    i3 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) o3).hasText();
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    i3 = 1;
                    block = 13; continue;
                case 12:
                    i3 = 0;
                    o3 = null;
                case 13:
                    ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o9).preventEdgeOffset = i3;
                    i3 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o9).isOverflowButton;
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    i3 = 1;
                    block = 16; continue;
                case 15:
                    i3 = i7;
                case 16:
                    i3 = api.androidx.appcompat.widget.ActionMenuView.measureChildForCells(o11, i4, i3, i6, i5);
                    i15 = api.java.lang.Math.max(i15, i3);
                    i14 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o9).expandable;
                    if (i14 == 0) { block = 18; continue; }
                case 17:
                    i16 = i16 + 1;
                case 18:
                    i9 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o9).isOverflowButton;
                    if (i9 == 0) { block = 20; continue; }
                case 19:
                    i13 = 1;
                case 20:
                    i7 = i7 - i3;
                    i9 = ((api.android.view.View) o11).getMeasuredHeight();
                    i10 = api.java.lang.Math.max(i10, i9);
                    i9 = 1;
                    if (i3 != i9) { block = 23; continue; }
                case 21:
                    i3 = i9 << i12;
                    i11 = i10;
                    l9 = (long) i3;
                    l9 = l17 | l9;
                    l17 = l9;
                    i10 = i11;
                case 22:
                    i14 = i20;
                    block = 24; continue;
                case 23:
                    i11 = i10;
                    block = 22; continue;
                case 24:
                    i12 = i12 + 1;
                    i3 = i19;
                    i9 = 0;
                    o9 = null;
                    block = 3; continue;
                case 25:
                    i19 = i3;
                    i3 = 2;
                    if (i13 == 0) { block = 28; continue; }
                case 26:
                    if (i14 != i3) { block = 28; continue; }
                case 27:
                    i5 = 1;
                    block = 29; continue;
                case 28:
                    i5 = 0;
                    o5 = null;
                case 29:
                    i9 = 0;
                    o9 = null;
                case 30:
                    if (i16 <= 0) { block = 57; continue; }
                case 31:
                    if (i7 <= 0) { block = 57; continue; }
                case 32:
                    i20 = 0x7fffffff;
                    i12 = i20;
                    i3 = 0;
                    o3 = null;
                    i11 = 0;
                    o11 = null;
                    l20 = 0L;
                case 33:
                    if (i11 >= i8) { block = 41; continue; }
                case 34:
                    o24 = ((api.android.view.ViewGroup) o0).getChildAt(i11);
                    o24 = ((api.android.view.View) o24).getLayoutParams();
                    i25 = i9;
                    o9 = o24;
                    o9 = bridge.Runtime.cast(o9, api.androidx.appcompat.widget.ActionMenuView$LayoutParams.class);
                    i24 = i10;
                    i10 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o9).expandable;
                    if (i10 != 0) { block = 36; continue; }
                case 35:
                    block = 40; continue;
                case 36:
                    i9 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o9).cellsUsed;
                    if (i9 >= i12) { block = 38; continue; }
                case 37:
                    l22 = 1L;
                    l20 = l22 << i11;
                    i12 = i9;
                    i3 = 1;
                    block = 40; continue;
                case 38:
                    l22 = 1L;
                    if (i9 != i12) { block = 40; continue; }
                case 39:
                    l9 = l22 << i11;
                    l9 = l20 | l9;
                    i3 = i3 + 1;
                    l20 = l9;
                case 40:
                    i11 = i11 + 1;
                    i10 = i24;
                    i9 = i25;
                    block = 33; continue;
                case 41:
                    i25 = i9;
                    i24 = i10;
                    l17 = l17 | l20;
                    if (i3 <= i7) { block = 43; continue; }
                case 42:
                    i11 = i1;
                    i26 = i2;
                    block = 58; continue;
                case 43:
                    i12 = i12 + 1;
                    i3 = 0;
                    o3 = null;
                case 44:
                    if (i3 >= i8) { block = 56; continue; }
                case 45:
                    o9 = ((api.android.view.ViewGroup) o0).getChildAt(i3);
                    o10 = ((api.android.view.View) o9).getLayoutParams();
                    o10 = bridge.Runtime.cast(o10, api.androidx.appcompat.widget.ActionMenuView$LayoutParams.class);
                    i26 = i2;
                    i11 = 1;
                    i2 = i11 << i3;
                    i11 = i1;
                    l1 = (long) i2;
                    l22 = l20 & l1;
                    l27 = 0L;
                    i22 = Long.compare(l22, l27);
                    if (i22 != 0) { block = 49; continue; }
                case 46:
                    i9 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o10).cellsUsed;
                    if (i9 != i12) { block = 48; continue; }
                case 47:
                    l17 = l17 | l1;
                case 48:
                    i27 = i5;
                    block = 55; continue;
                case 49:
                    if (i5 == 0) { block = 53; continue; }
                case 50:
                    i1 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o10).preventEdgeOffset;
                    if (i1 == 0) { block = 53; continue; }
                case 51:
                    i1 = 1;
                    if (i7 != i1) { block = 53; continue; }
                case 52:
                    i2 = ((api.androidx.appcompat.widget.ActionMenuView) o0).mGeneratedItemPadding;
                    i1 = i2 + i4;
                    i27 = i5;
                    i5 = 0;
                    o5 = null;
                    ((api.android.view.View) o9).setPadding(i1, i5, i2, i5);
                    block = 54; continue;
                case 53:
                    i27 = i5;
                case 54:
                    i1 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o10).cellsUsed;
                    i2 = 1;
                    i1 = i1 + i2;
                    ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o10).cellsUsed = i1;
                    ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o10).expanded = i2;
                    i7 = i7 + -1;
                case 55:
                    i3 = i3 + 1;
                    i1 = i11;
                    i2 = i26;
                    i5 = i27;
                    block = 44; continue;
                case 56:
                    i10 = i24;
                    i3 = 2;
                    i9 = 1;
                    block = 30; continue;
                case 57:
                    i11 = i1;
                    i26 = i2;
                    i25 = i9;
                    i24 = i10;
                case 58:
                    i1 = 1;
                    if (i13 != 0) { block = 61; continue; }
                case 59:
                    if (i14 != i1) { block = 61; continue; }
                case 60:
                    i2 = i1;
                    block = 62; continue;
                case 61:
                    i2 = 0;
                    o2 = null;
                case 62:
                    if (i7 <= 0) { block = 68; continue; }
                case 63:
                    l9 = 0L;
                    i3 = Long.compare(l17, l9);
                    if (i3 == 0) { block = 68; continue; }
                case 64:
                    i14 = i14 - i1;
                    if (i7 < i14) { block = 69; continue; }
                case 65:
                    if (i2 != 0) { block = 69; continue; }
                case 66:
                    if (i15 <= i1) { block = 68; continue; }
                case 67:
                    block = 69; continue;
                case 68:
                    i14 = 0;
                    o14 = null;
                    block = 97; continue;
                case 69:
                    i1 = api.java.lang.Long.bitCount(l17);
                    i1 = Float.floatToRawIntBits((float) i1);
                    if (i2 != 0) { block = 76; continue; }
                case 70:
                    l2 = 1L;
                    l2 = l17 & l2;
                    l9 = 0L;
                    i2 = Long.compare(l2, l9);
                    i3 = 0x3f000000;
                    i14 = 0;
                    o14 = null;
                    if (i2 == 0) { block = 73; continue; }
                case 71:
                    o2 = ((api.android.view.ViewGroup) o0).getChildAt(i14);
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.widget.ActionMenuView$LayoutParams.class);
                    i2 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o2).preventEdgeOffset;
                    if (i2 != 0) { block = 73; continue; }
                case 72:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i3));
                case 73:
                    i2 = i8 + -1;
                    i5 = 1;
                    i9 = i5 << i2;
                    l9 = (long) i9;
                    l9 = l17 & l9;
                    l12 = 0L;
                    i5 = Long.compare(l9, l12);
                    if (i5 == 0) { block = 77; continue; }
                case 74:
                    o2 = ((api.android.view.ViewGroup) o0).getChildAt(i2);
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.widget.ActionMenuView$LayoutParams.class);
                    i2 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o2).preventEdgeOffset;
                    if (i2 != 0) { block = 77; continue; }
                case 75:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i3));
                    block = 77; continue;
                case 76:
                    i14 = 0;
                    o14 = null;
                case 77:
                    i2 = 0;
                    o2 = null;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i2 <= 0) { block = 79; continue; }
                case 78:
                    i7 = i7 * i4;
                    i2 = Float.floatToRawIntBits((float) i7);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i1));
                    i1 = (int) Float.intBitsToFloat(i2);
                    block = 80; continue;
                case 79:
                    i1 = i14;
                case 80:
                    i2 = i14;
                    i9 = i25;
                case 81:
                    if (i2 >= i8) { block = 98; continue; }
                case 82:
                    i3 = 1;
                    i5 = i3 << i2;
                    l12 = (long) i5;
                    l12 = l17 & l12;
                    l15 = 0L;
                    i3 = Long.compare(l12, l15);
                    if (i3 != 0) { block = 84; continue; }
                case 83:
                    i3 = 1;
                    i7 = 2;
                    block = 96; continue;
                case 84:
                    o3 = ((api.android.view.ViewGroup) o0).getChildAt(i2);
                    o5 = ((api.android.view.View) o3).getLayoutParams();
                    o5 = bridge.Runtime.cast(o5, api.androidx.appcompat.widget.ActionMenuView$LayoutParams.class);
                    i3 = (o3 instanceof api.androidx.appcompat.view.menu.ActionMenuItemView ? 1 : 0);
                    if (i3 == 0) { block = 90; continue; }
                case 85:
                    ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o5).extraPixels = i1;
                    i3 = 1;
                    ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o5).expanded = i3;
                    if (i2 != 0) { block = 88; continue; }
                case 86:
                    i3 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o5).preventEdgeOffset;
                    if (i3 != 0) { block = 88; continue; }
                case 87:
                    i3 = -i1;
                    i7 = 2;
                    i3 = i3 / i7;
                    ((api.android.widget.LinearLayout$LayoutParams) o5).leftMargin = i3;
                    block = 89; continue;
                case 88:
                    i7 = 2;
                case 89:
                    i3 = 1;
                    i9 = 1;
                    block = 96; continue;
                case 90:
                    i7 = 2;
                    i3 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o5).isOverflowButton;
                    if (i3 == 0) { block = 92; continue; }
                case 91:
                    ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o5).extraPixels = i1;
                    i3 = 1;
                    ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o5).expanded = i3;
                    i9 = -i1;
                    i9 = i9 / i7;
                    ((api.android.widget.LinearLayout$LayoutParams) o5).rightMargin = i9;
                    i9 = i3;
                    block = 96; continue;
                case 92:
                    i3 = 1;
                    if (i2 == 0) { block = 94; continue; }
                case 93:
                    i10 = i1 / 2;
                    ((api.android.widget.LinearLayout$LayoutParams) o5).leftMargin = i10;
                case 94:
                    i10 = i8 + -1;
                    if (i2 == i10) { block = 96; continue; }
                case 95:
                    i10 = i1 / 2;
                    ((api.android.widget.LinearLayout$LayoutParams) o5).rightMargin = i10;
                case 96:
                    i2 = i2 + 1;
                    block = 81; continue;
                case 97:
                    i9 = i25;
                case 98:
                    i1 = 0x40000000;
                    if (i9 == 0) { block = 105; continue; }
                case 99:
                    i9 = i14;
                case 100:
                    if (i9 >= i8) { block = 105; continue; }
                case 101:
                    o2 = ((api.android.view.ViewGroup) o0).getChildAt(i9);
                    o3 = ((api.android.view.View) o2).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.widget.ActionMenuView$LayoutParams.class);
                    i5 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o3).expanded;
                    if (i5 != 0) { block = 103; continue; }
                case 102:
                    block = 104; continue;
                case 103:
                    i5 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o3).cellsUsed;
                    i5 = i5 * i4;
                    i3 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o3).extraPixels;
                    i5 = i5 + i3;
                    i3 = api.android.view.View$MeasureSpec.makeMeasureSpec(i5, i1);
                    ((api.android.view.View) o2).measure(i3, i6);
                case 104:
                    i9 = i9 + 1;
                    block = 100; continue;
                case 105:
                    if (i11 == i1) { block = 108; continue; }
                case 106:
                    i3 = i24;
                case 107:
                    i2 = i26;
                    block = 109; continue;
                case 108:
                    i3 = i19;
                    block = 107; continue;
                case 109:
                    ((api.android.view.View) o0).setMeasuredDimension(i2, i3);
                    return;
            }
        }
    }

    /** checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z */
    public static int checkLayoutParams(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.androidx.appcompat.widget.ActionMenuView$LayoutParams ? 1 : 0);
        return iA1;
    }

    /** dismissPopupMenus()V */
    public static void dismissPopupMenus(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).dismissPopupMenus();
                case 2:
                    return;
            }
        }
    }

    /** dispatchPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)Z */
    public static int dispatchPopulateAccessibilityEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).generateDefaultLayoutParams();
        return o0;
    }

    /** generateDefaultLayoutParams()Landroidx/appcompat/widget/ActionMenuView$LayoutParams; */
    public static Object generateDefaultLayoutParams$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.appcompat.widget.ActionMenuView$LayoutParams.$allocate();
        i1 = -2;
        ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o0).$init(i1, i1);
        i1 = 16;
        ((api.android.widget.LinearLayout$LayoutParams) o0).gravity = i1;
        return o0;
    }

    /** generateDefaultLayoutParams()Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams; */
    public static Object generateDefaultLayoutParams$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).generateDefaultLayoutParams();
        return o0;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.ActionMenuView) self).generateLayoutParams$2(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.ActionMenuView) self).generateLayoutParams(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroidx/appcompat/widget/ActionMenuView$LayoutParams; */
    public static Object generateLayoutParams$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.appcompat.widget.ActionMenuView$LayoutParams.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o0).$init(o1, arg1);
        return o0;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroidx/appcompat/widget/ActionMenuView$LayoutParams; */
    public static Object generateLayoutParams$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i0 = (arg1 instanceof api.androidx.appcompat.widget.ActionMenuView$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.appcompat.widget.ActionMenuView$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.ActionMenuView$LayoutParams.class);
                    ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o0).$init(arg1);
                    block = 4; continue;
                case 3:
                    o0 = api.androidx.appcompat.widget.ActionMenuView$LayoutParams.$allocate();
                    ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o0).$init$2(arg1);
                case 4:
                    iA1 = ((api.android.widget.LinearLayout$LayoutParams) o0).gravity;
                    if (iA1 > 0) { block = 6; continue; }
                case 5:
                    iA1 = 16;
                    ((api.android.widget.LinearLayout$LayoutParams) o0).gravity = iA1;
                case 6:
                    return o0;
                case 7:
                    arg1 = ((api.androidx.appcompat.widget.ActionMenuView) self).generateDefaultLayoutParams();
                    return arg1;
            }
        }
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams; */
    public static Object generateLayoutParams$5(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.ActionMenuView) self).generateLayoutParams$2(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams; */
    public static Object generateLayoutParams$6(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.ActionMenuView) self).generateLayoutParams(arg1);
        return arg1;
    }

    /** generateOverflowButtonLayoutParams()Landroidx/appcompat/widget/ActionMenuView$LayoutParams; */
    public static Object generateOverflowButtonLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).generateDefaultLayoutParams();
        i1 = 1;
        ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o0).isOverflowButton = i1;
        return o0;
    }

    /** getMenu()Landroid/view/Menu; */
    public static Object getMenu(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mMenu;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = api.androidx.appcompat.view.menu.MenuBuilder.$allocate();
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o1).$init(o0);
                    ((api.androidx.appcompat.widget.ActionMenuView) self).mMenu = o1;
                    o2 = api.androidx.appcompat.widget.ActionMenuView$MenuBuilderCallback.$allocate();
                    ((api.androidx.appcompat.widget.ActionMenuView$MenuBuilderCallback) o2).$init(self);
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o1).setCallback(o2);
                    o1 = api.androidx.appcompat.widget.ActionMenuPresenter.$allocate();
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) o1).$init(o0);
                    ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter = o1;
                    i0 = 1;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) o1).setReserveOverflow(i0);
                    o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter;
                    o1 = ((api.androidx.appcompat.widget.ActionMenuView) self).mActionMenuPresenterCallback;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = api.androidx.appcompat.widget.ActionMenuView$ActionMenuPresenterCallback.$allocate();
                    ((api.androidx.appcompat.widget.ActionMenuView$ActionMenuPresenterCallback) o1).$init();
                case 4:
                    ((api.androidx.appcompat.view.menu.BaseMenuPresenter) o0).setCallback(o1);
                    o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mMenu;
                    o1 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter;
                    o2 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPopupContext;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).addMenuPresenter(o1, o2);
                    o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).setMenuView(self);
                case 5:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mMenu;
                    return o0;
            }
        }
    }

    /** getOverflowIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getOverflowIcon(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ActionMenuView) self).getMenu();
        o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter;
        o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).getOverflowIcon();
        return o0;
    }

    /** getPopupTheme()I */
    public static int getPopupTheme(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPopupTheme;
        return i0;
    }

    /** getWindowAnimations()I */
    public static int getWindowAnimations(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** hasSupportDividerBeforeChildAt(I)Z */
    public static int hasSupportDividerBeforeChildAt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = arg1 + -1;
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(arg1);
                    i3 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (arg1 >= i3) { block = 5; continue; }
                case 3:
                    i3 = (o1 instanceof api.androidx.appcompat.widget.ActionMenuView$ActionMenuChildView ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.widget.ActionMenuView$ActionMenuChildView.class);
                    i0 = ((api.androidx.appcompat.widget.ActionMenuView$ActionMenuChildView) o1).needsDividerAfter();
                case 5:
                    if (arg1 <= 0) { block = 8; continue; }
                case 6:
                    arg1 = (o2 instanceof api.androidx.appcompat.widget.ActionMenuView$ActionMenuChildView ? 1 : 0);
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.widget.ActionMenuView$ActionMenuChildView.class);
                    arg1 = ((api.androidx.appcompat.widget.ActionMenuView$ActionMenuChildView) o2).needsDividerBefore();
                    i0 = i0 | arg1;
                case 8:
                    return i0;
            }
        }
    }

    /** hideOverflowMenu()Z */
    public static int hideOverflowMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).hideOverflowMenu();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** initialize(Landroidx/appcompat/view/menu/MenuBuilder;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActionMenuView) self).mMenu = arg1;
        return;
    }

    /** invokeItem(Landroidx/appcompat/view/menu/MenuItemImpl;)Z */
    public static int invokeItem(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mMenu;
        i1 = 0;
        o1 = null;
        iA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).performItemAction(arg1, i1);
        return iA1;
    }

    /** isOverflowMenuShowPending()Z */
    public static int isOverflowMenuShowPending(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).isOverflowMenuShowPending();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isOverflowMenuShowing()Z */
    public static int isOverflowMenuShowing(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).isOverflowMenuShowing();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isOverflowReserved()Z */
    public static int isOverflowReserved(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mReserveOverflow;
        return i0;
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onConfigurationChanged(arg1);
                    arg1 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) arg1).updateMenuView(i0);
                    arg1 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter;
                    iA1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) arg1).isOverflowMenuShowing();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) arg1).hideOverflowMenu();
                    arg1 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) arg1).showOverflowMenu();
                case 3:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        ((api.android.view.View) self).$parent$onDetachedFromWindow();
        ((api.androidx.appcompat.widget.ActionMenuView) self).dismissPopupMenus();
        return;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = ((api.androidx.appcompat.widget.ActionMenuView) o0).mFormatItems;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    return;
                case 2:
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    i2 = arg5 - arg3;
                    i2 = i2 / 2;
                    i3 = ((api.androidx.appcompat.widget.LinearLayoutCompat) self).getDividerWidth();
                    i4 = arg4 - arg2;
                    i5 = ((api.android.view.View) self).getPaddingRight();
                    i5 = i4 - i5;
                    i6 = ((api.android.view.View) self).getPaddingLeft();
                    i5 = i5 - i6;
                    i6 = api.androidx.appcompat.widget.ViewUtils.isLayoutRtl(self);
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                case 3:
                    i11 = 8;
                    i12 = 1;
                    if (i8 >= i1) { block = 15; continue; }
                case 4:
                    o13 = ((api.android.view.ViewGroup) o0).getChildAt(i8);
                    i14 = ((api.android.view.View) o13).getVisibility();
                    if (i14 != i11) { block = 6; continue; }
                case 5:
                    block = 14; continue;
                case 6:
                    o11 = ((api.android.view.View) o13).getLayoutParams();
                    o11 = bridge.Runtime.cast(o11, api.androidx.appcompat.widget.ActionMenuView$LayoutParams.class);
                    i14 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o11).isOverflowButton;
                    if (i14 == 0) { block = 13; continue; }
                case 7:
                    i9 = ((api.android.view.View) o13).getMeasuredWidth();
                    i14 = ((api.androidx.appcompat.widget.ActionMenuView) o0).hasSupportDividerBeforeChildAt(i8);
                    if (i14 == 0) { block = 9; continue; }
                case 8:
                    i9 = i9 + i3;
                case 9:
                    i14 = ((api.android.view.View) o13).getMeasuredHeight();
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    i15 = ((api.android.view.View) self).getPaddingLeft();
                    i11 = ((api.android.widget.LinearLayout$LayoutParams) o11).leftMargin;
                    i15 = i15 + i11;
                    i11 = i15 + i9;
                    block = 12; continue;
                case 11:
                    i15 = ((api.android.view.View) self).getWidth();
                    i16 = ((api.android.view.View) self).getPaddingRight();
                    i15 = i15 - i16;
                    i11 = ((api.android.widget.LinearLayout$LayoutParams) o11).rightMargin;
                    i11 = i15 - i11;
                    i15 = i11 - i9;
                case 12:
                    i16 = i14 / 2;
                    i7 = i2 - i16;
                    i14 = i14 + i7;
                    ((api.android.view.View) o13).layout(i15, i7, i11, i14);
                    i5 = i5 - i9;
                    i9 = i12;
                    block = 14; continue;
                case 13:
                    i7 = ((api.android.view.View) o13).getMeasuredWidth();
                    i12 = ((api.android.widget.LinearLayout$LayoutParams) o11).leftMargin;
                    i7 = i7 + i12;
                    i11 = ((api.android.widget.LinearLayout$LayoutParams) o11).rightMargin;
                    i7 = i7 + i11;
                    i5 = i5 - i7;
                    ((api.androidx.appcompat.widget.ActionMenuView) o0).hasSupportDividerBeforeChildAt(i8);
                    i10 = i10 + 1;
                case 14:
                    i8 = i8 + 1;
                    block = 3; continue;
                case 15:
                    if (i1 != i12) { block = 18; continue; }
                case 16:
                    if (i9 != 0) { block = 18; continue; }
                case 17:
                    i3 = 0;
                    o3 = null;
                    o1 = ((api.android.view.ViewGroup) o0).getChildAt(i3);
                    i3 = ((api.android.view.View) o1).getMeasuredWidth();
                    i5 = ((api.android.view.View) o1).getMeasuredHeight();
                    i4 = i4 / 2;
                    i6 = i3 / 2;
                    i4 = i4 - i6;
                    i6 = i5 / 2;
                    i2 = i2 - i6;
                    i3 = i3 + i4;
                    i5 = i5 + i2;
                    ((api.android.view.View) o1).layout(i4, i2, i3, i5);
                    return;
                case 18:
                    i3 = i9 ^ 1;
                    i10 = i10 - i3;
                    if (i10 <= 0) { block = 21; continue; }
                case 19:
                    i3 = i5 / i10;
                case 20:
                    i4 = 0;
                    o4 = null;
                    block = 22; continue;
                case 21:
                    i3 = 0;
                    o3 = null;
                    block = 20; continue;
                case 22:
                    i3 = api.java.lang.Math.max(i4, i3);
                    if (i6 == 0) { block = 30; continue; }
                case 23:
                    i5 = ((api.android.view.View) self).getWidth();
                    i6 = ((api.android.view.View) self).getPaddingRight();
                    i5 = i5 - i6;
                    i7 = i4;
                case 24:
                    if (i7 >= i1) { block = 37; continue; }
                case 25:
                    o4 = ((api.android.view.ViewGroup) o0).getChildAt(i7);
                    o6 = ((api.android.view.View) o4).getLayoutParams();
                    o6 = bridge.Runtime.cast(o6, api.androidx.appcompat.widget.ActionMenuView$LayoutParams.class);
                    i8 = ((api.android.view.View) o4).getVisibility();
                    if (i8 == i11) { block = 29; continue; }
                case 26:
                    i8 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o6).isOverflowButton;
                    if (i8 == 0) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    i8 = ((api.android.widget.LinearLayout$LayoutParams) o6).rightMargin;
                    i5 = i5 - i8;
                    i8 = ((api.android.view.View) o4).getMeasuredWidth();
                    i9 = ((api.android.view.View) o4).getMeasuredHeight();
                    i10 = i9 / 2;
                    i10 = i2 - i10;
                    i12 = i5 - i8;
                    i9 = i9 + i10;
                    ((api.android.view.View) o4).layout(i12, i10, i5, i9);
                    i4 = ((api.android.widget.LinearLayout$LayoutParams) o6).leftMargin;
                    i8 = i8 + i4;
                    i8 = i8 + i3;
                    i5 = i5 - i8;
                case 29:
                    i7 = i7 + 1;
                    block = 24; continue;
                case 30:
                    i5 = ((api.android.view.View) self).getPaddingLeft();
                    i7 = i4;
                case 31:
                    if (i7 >= i1) { block = 37; continue; }
                case 32:
                    o4 = ((api.android.view.ViewGroup) o0).getChildAt(i7);
                    o6 = ((api.android.view.View) o4).getLayoutParams();
                    o6 = bridge.Runtime.cast(o6, api.androidx.appcompat.widget.ActionMenuView$LayoutParams.class);
                    i8 = ((api.android.view.View) o4).getVisibility();
                    if (i8 == i11) { block = 36; continue; }
                case 33:
                    i8 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) o6).isOverflowButton;
                    if (i8 == 0) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    i8 = ((api.android.widget.LinearLayout$LayoutParams) o6).leftMargin;
                    i5 = i5 + i8;
                    i8 = ((api.android.view.View) o4).getMeasuredWidth();
                    i9 = ((api.android.view.View) o4).getMeasuredHeight();
                    i10 = i9 / 2;
                    i10 = i2 - i10;
                    i12 = i5 + i8;
                    i9 = i9 + i10;
                    ((api.android.view.View) o4).layout(i5, i10, i12, i9);
                    i4 = ((api.android.widget.LinearLayout$LayoutParams) o6).rightMargin;
                    i8 = i8 + i4;
                    i8 = i8 + i3;
                    i5 = i5 + i8;
                case 36:
                    i7 = i7 + 1;
                    block = 31; continue;
                case 37:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mFormatItems;
                    i1 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i2 = 0x40000000;
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i1 = i3;
                    block = 3; continue;
                case 2:
                    i1 = i4;
                case 3:
                    ((api.androidx.appcompat.widget.ActionMenuView) self).mFormatItems = i1;
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.widget.ActionMenuView) self).mFormatItemsWidth = i4;
                case 5:
                    i0 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i1 = ((api.androidx.appcompat.widget.ActionMenuView) self).mFormatItems;
                    if (i1 == 0) { block = 9; continue; }
                case 6:
                    o1 = ((api.androidx.appcompat.widget.ActionMenuView) self).mMenu;
                    if (o1 == null) { block = 9; continue; }
                case 7:
                    i2 = ((api.androidx.appcompat.widget.ActionMenuView) self).mFormatItemsWidth;
                    if (i0 == i2) { block = 9; continue; }
                case 8:
                    ((api.androidx.appcompat.widget.ActionMenuView) self).mFormatItemsWidth = i0;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o1).onItemsChanged(i3);
                case 9:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = ((api.androidx.appcompat.widget.ActionMenuView) self).mFormatItems;
                    if (i1 == 0) { block = 12; continue; }
                case 10:
                    if (i0 <= 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.appcompat.widget.ActionMenuView) self).onMeasureExactFormat(arg1, arg2);
                    block = 16; continue;
                case 12:
                    i1 = i4;
                case 13:
                    if (i1 >= i0) { block = 15; continue; }
                case 14:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.widget.ActionMenuView$LayoutParams.class);
                    ((api.android.widget.LinearLayout$LayoutParams) o2).rightMargin = i4;
                    ((api.android.widget.LinearLayout$LayoutParams) o2).leftMargin = i4;
                    i1 = i1 + 1;
                    block = 13; continue;
                case 15:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).$parent$onMeasure(arg1, arg2);
                case 16:
                    return;
            }
        }
    }

    /** peekMenu()Landroidx/appcompat/view/menu/MenuBuilder; */
    public static Object peekMenu(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mMenu;
        return o0;
    }

    /** setExpandedActionViewsExclusive(Z)V */
    public static void setExpandedActionViewsExclusive(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter;
        ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).setExpandedActionViewsExclusive(arg1);
        return;
    }

    /** setMenuCallbacks(Landroidx/appcompat/view/menu/MenuPresenter$Callback;Landroidx/appcompat/view/menu/MenuBuilder$Callback;)V */
    public static void setMenuCallbacks(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.widget.ActionMenuView) self).mActionMenuPresenterCallback = arg1;
        ((api.androidx.appcompat.widget.ActionMenuView) self).mMenuBuilderCallback = arg2;
        return;
    }

    /** setOnMenuItemClickListener(Landroidx/appcompat/widget/ActionMenuView$OnMenuItemClickListener;)V */
    public static void setOnMenuItemClickListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActionMenuView) self).mOnMenuItemClickListener = arg1;
        return;
    }

    /** setOverflowIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setOverflowIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ActionMenuView) self).getMenu();
        o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter;
        ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).setOverflowIcon(arg1);
        return;
    }

    /** setOverflowReserved(Z)V */
    public static void setOverflowReserved(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActionMenuView) self).mReserveOverflow = arg1;
        return;
    }

    /** setPopupTheme(I)V */
    public static void setPopupTheme(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPopupTheme;
                    if (i0 == arg1) { block = 4; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionMenuView) self).mPopupTheme = arg1;
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.android.view.View) self).getContext();
                    ((api.androidx.appcompat.widget.ActionMenuView) self).mPopupContext = oA1;
                    block = 4; continue;
                case 3:
                    o0 = api.android.view.ContextThemeWrapper.$allocate();
                    o1 = ((api.android.view.View) self).getContext();
                    ((api.android.view.ContextThemeWrapper) o0).$init(o1, arg1);
                    ((api.androidx.appcompat.widget.ActionMenuView) self).mPopupContext = o0;
                case 4:
                    return;
            }
        }
    }

    /** setPresenter(Landroidx/appcompat/widget/ActionMenuPresenter;)V */
    public static void setPresenter(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter = arg1;
        ((api.androidx.appcompat.widget.ActionMenuPresenter) arg1).setMenuView(self);
        return;
    }

    /** showOverflowMenu()Z */
    public static int showOverflowMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuView) self).mPresenter;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).showOverflowMenu();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }
}
