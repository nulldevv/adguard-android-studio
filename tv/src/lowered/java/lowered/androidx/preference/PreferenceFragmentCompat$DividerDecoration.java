package lowered.androidx.preference;

/** androidx.preference.PreferenceFragmentCompat$DividerDecoration */
public final class PreferenceFragmentCompat$DividerDecoration {
    public boolean mAllowDividerAfterLastItem;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mDivider;
    public int mDividerHeight;
    /** Landroidx/preference/PreferenceFragmentCompat; */
    public Object this$0;

    /** <init>(Landroidx/preference/PreferenceFragmentCompat;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.RecyclerView$ItemDecoration) self).$init();
        iA1 = 1;
        ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).mAllowDividerAfterLastItem = iA1;
        return;
    }

    /** shouldDrawDividerBelow(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;)Z */
    public static int shouldDrawDividerBelow(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getChildViewHolder(arg1);
                    i1 = (o0 instanceof api.androidx.preference.PreferenceViewHolder ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 8; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.PreferenceViewHolder.class);
                    i0 = ((api.androidx.preference.PreferenceViewHolder) o0).isDividerAllowedBelow();
                    if (i0 == 0) { block = 8; continue; }
                case 2:
                    i0 = ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).mAllowDividerAfterLastItem;
                    iA1 = ((api.android.view.ViewGroup) arg2).indexOfChild(arg1);
                    i1 = ((api.android.view.ViewGroup) arg2).getChildCount();
                    i3 = 1;
                    i1 = i1 - i3;
                    if (iA1 >= i1) { block = 7; continue; }
                case 3:
                    iA1 = iA1 + i3;
                    arg1 = ((api.android.view.ViewGroup) arg2).getChildAt(iA1);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getChildViewHolder(arg1);
                    iA2 = (arg1 instanceof api.androidx.preference.PreferenceViewHolder ? 1 : 0);
                    if (iA2 == 0) { block = 6; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.preference.PreferenceViewHolder.class);
                    iA1 = ((api.androidx.preference.PreferenceViewHolder) arg1).isDividerAllowedAbove();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    i2 = i3;
                case 6:
                    i0 = i2;
                case 7:
                    return i0;
                case 8:
                    return i2;
            }
        }
    }

    /** getItemOffsets(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void getItemOffsets(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).shouldDrawDividerBelow(arg2, arg3);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    iA2 = ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).mDividerHeight;
                    ((api.android.graphics.Rect) arg1).bottom = iA2;
                case 2:
                    return;
            }
        }
    }

    /** onDrawOver(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onDrawOver(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).mDivider;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA3 = ((api.android.view.ViewGroup) arg2).getChildCount();
                    i0 = ((api.android.view.View) arg2).getWidth();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 3:
                    if (i2 >= iA3) { block = 7; continue; }
                case 4:
                    o3 = ((api.android.view.ViewGroup) arg2).getChildAt(i2);
                    i4 = ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).shouldDrawDividerBelow(o3, arg2);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    i4 = Float.floatToRawIntBits(((api.android.view.View) o3).getY());
                    i4 = (int) Float.intBitsToFloat(i4);
                    i3 = ((api.android.view.View) o3).getHeight();
                    i4 = i4 + i3;
                    o3 = ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).mDivider;
                    i5 = ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).mDividerHeight;
                    i5 = i5 + i4;
                    ((api.android.graphics.drawable.Drawable) o3).setBounds(i1, i4, i0, i5);
                    o3 = ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).mDivider;
                    ((api.android.graphics.drawable.Drawable) o3).draw(arg1);
                case 6:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** setAllowDividerAfterLastItem(Z)V */
    public static void setAllowDividerAfterLastItem(Object self, int arg1) throws Throwable {
        ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).mAllowDividerAfterLastItem = arg1;
        return;
    }

    /** setDivider(Landroid/graphics/drawable/Drawable;)V */
    public static void setDivider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicHeight();
                    ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).mDividerHeight = i0;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).mDividerHeight = i0;
                case 3:
                    ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).mDivider = arg1;
                    arg1 = ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).this$0;
                    arg1 = ((api.androidx.preference.PreferenceFragmentCompat) arg1).mList;
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).invalidateItemDecorations();
                    return;
            }
        }
    }

    /** setDividerHeight(I)V */
    public static void setDividerHeight(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).mDividerHeight = arg1;
        oA1 = ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) self).this$0;
        oA1 = ((api.androidx.preference.PreferenceFragmentCompat) oA1).mList;
        ((api.androidx.recyclerview.widget.RecyclerView) oA1).invalidateItemDecorations();
        return;
    }
}
