package lowered.androidx.appcompat.widget;

/** AppCompatSpinner.java (androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) */
public final class AppCompatSpinner$DropdownPopup {
    /** Landroid/widget/ListAdapter; */
    public Object mAdapter;
    /** Ljava/lang/CharSequence; */
    public Object mHintText;
    public int mOriginalHorizontalOffset;
    /** Landroid/graphics/Rect; */
    public Object mVisibleRect;
    /** Landroidx/appcompat/widget/AppCompatSpinner; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/AppCompatSpinner;Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int iA2 = 0;
        ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).this$0 = arg1;
        ((api.androidx.appcompat.widget.ListPopupWindow) self).$init(arg2, arg3, arg4);
        arg2 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg2).$init();
        ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).mVisibleRect = arg2;
        ((api.androidx.appcompat.widget.ListPopupWindow) self).setAnchorView(arg1);
        iA2 = 1;
        ((api.androidx.appcompat.widget.ListPopupWindow) self).setModal(iA2);
        iA2 = 0;
        arg2 = null;
        ((api.androidx.appcompat.widget.ListPopupWindow) self).setPromptPosition(iA2);
        arg2 = api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup$1.$allocate();
        ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup$1) arg2).$init(self, arg1);
        ((api.androidx.appcompat.widget.ListPopupWindow) self).setOnItemClickListener(arg2);
        return;
    }

    /** access$001(Landroidx/appcompat/widget/AppCompatSpinner$DropdownPopup;)V */
    public static void access$001(Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow) arg1).$parent$show();
        return;
    }

    /** computeContentWidth()V */
    public static void computeContentWidth(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).getBackground();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).this$0;
                    o1 = ((api.androidx.appcompat.widget.AppCompatSpinner) o1).mTempRect;
                    ((api.android.graphics.drawable.Drawable) o0).getPadding(o1);
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).this$0;
                    i0 = api.androidx.appcompat.widget.ViewUtils.isLayoutRtl(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).this$0;
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) o0).mTempRect;
                    i0 = ((api.android.graphics.Rect) o0).right;
                    block = 5; continue;
                case 3:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).this$0;
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) o0).mTempRect;
                    i0 = ((api.android.graphics.Rect) o0).left;
                    i0 = -i0;
                    block = 5; continue;
                case 4:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).this$0;
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) o0).mTempRect;
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.Rect) o0).right = i1;
                    ((api.android.graphics.Rect) o0).left = i1;
                    i0 = i1;
                case 5:
                    o1 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).this$0;
                    i1 = ((api.android.view.View) o1).getPaddingLeft();
                    o2 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).this$0;
                    i2 = ((api.android.view.View) o2).getPaddingRight();
                    o3 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).this$0;
                    i3 = ((api.android.view.View) o3).getWidth();
                    o4 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).this$0;
                    i5 = ((api.androidx.appcompat.widget.AppCompatSpinner) o4).mDropDownWidth;
                    i6 = -2;
                    if (i5 != i6) { block = 9; continue; }
                case 6:
                    o5 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).mAdapter;
                    o5 = bridge.Runtime.cast(o5, api.android.widget.SpinnerAdapter.class);
                    o6 = ((api.androidx.appcompat.widget.ListPopupWindow) self).getBackground();
                    i4 = ((api.androidx.appcompat.widget.AppCompatSpinner) o4).compatMeasureContentWidth(o5, o6);
                    o5 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).this$0;
                    o5 = ((api.android.view.View) o5).getContext();
                    o5 = ((api.android.content.Context) o5).getResources();
                    o5 = ((api.android.content.res.Resources) o5).getDisplayMetrics();
                    i5 = ((api.android.util.DisplayMetrics) o5).widthPixels;
                    o6 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).this$0;
                    o6 = ((api.androidx.appcompat.widget.AppCompatSpinner) o6).mTempRect;
                    i7 = ((api.android.graphics.Rect) o6).left;
                    i5 = i5 - i7;
                    i6 = ((api.android.graphics.Rect) o6).right;
                    i5 = i5 - i6;
                    if (i4 <= i5) { block = 8; continue; }
                case 7:
                    i4 = i5;
                case 8:
                    i5 = i3 - i1;
                    i5 = i5 - i2;
                    i4 = api.java.lang.Math.max(i4, i5);
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).setContentWidth(i4);
                    block = 12; continue;
                case 9:
                    i4 = -1;
                    if (i5 != i4) { block = 11; continue; }
                case 10:
                    i4 = i3 - i1;
                    i4 = i4 - i2;
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).setContentWidth(i4);
                    block = 12; continue;
                case 11:
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).setContentWidth(i5);
                case 12:
                    o4 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).this$0;
                    i4 = api.androidx.appcompat.widget.ViewUtils.isLayoutRtl(o4);
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    i3 = i3 - i2;
                    i1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).getWidth();
                    i3 = i3 - i1;
                    i1 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).getHorizontalOriginalOffset();
                    i3 = i3 - i1;
                    i0 = i0 + i3;
                    block = 15; continue;
                case 14:
                    i2 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).getHorizontalOriginalOffset();
                    i1 = i1 + i2;
                    i0 = i0 + i1;
                case 15:
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).setHorizontalOffset(i0);
                    return;
            }
        }
    }

    /** getHintText()Ljava/lang/CharSequence; */
    public static Object getHintText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).mHintText;
        return o0;
    }

    /** getHorizontalOriginalOffset()I */
    public static int getHorizontalOriginalOffset(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).mOriginalHorizontalOffset;
        return i0;
    }

    /** isVisibleToUser(Landroid/view/View;)Z */
    public static int isVisibleToUser(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).isAttachedToWindow();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).mVisibleRect;
                    iA1 = ((api.android.view.View) arg1).getGlobalVisibleRect(o0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** setAdapter(Landroid/widget/ListAdapter;)V */
    public static void setAdapter(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow) self).$parent$setAdapter(arg1);
        ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).mAdapter = arg1;
        return;
    }

    /** setHorizontalOriginalOffset(I)V */
    public static void setHorizontalOriginalOffset(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).mOriginalHorizontalOffset = arg1;
        return;
    }

    /** setPromptText(Ljava/lang/CharSequence;)V */
    public static void setPromptText(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).mHintText = arg1;
        return;
    }

    /** show(II)V */
    public static void show(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).isShowing();
                    ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).computeContentWidth();
                    i1 = 2;
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).setInputMethodMode(i1);
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).$parent$show();
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).getListView();
                    i2 = 1;
                    ((api.android.widget.AbsListView) o1).setChoiceMode(i2);
                    ((api.android.view.View) o1).setTextDirection(arg1);
                    ((api.android.view.View) o1).setTextAlignment(arg2);
                    oA1 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).this$0;
                    arg1 = ((api.android.widget.AdapterView) oA1).getSelectedItemPosition();
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).setSelection(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) self).this$0;
                    oA1 = ((api.android.view.View) oA1).getViewTreeObserver();
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    oA2 = api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup$2.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup$2) oA2).$init(self);
                    ((api.android.view.ViewTreeObserver) oA1).addOnGlobalLayoutListener(oA2);
                    oA1 = api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup$3.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup$3) oA1).$init(self, oA2);
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).setOnDismissListener(oA1);
                case 4:
                    return;
            }
        }
    }
}
