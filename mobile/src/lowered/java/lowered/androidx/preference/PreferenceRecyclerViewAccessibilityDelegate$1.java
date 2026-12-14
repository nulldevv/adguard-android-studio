package lowered.androidx.preference;

/** androidx.preference.PreferenceRecyclerViewAccessibilityDelegate$1 */
public final class PreferenceRecyclerViewAccessibilityDelegate$1 {
    /** Landroidx/preference/PreferenceRecyclerViewAccessibilityDelegate; */
    public Object this$0;

    /** <init>(Landroidx/preference/PreferenceRecyclerViewAccessibilityDelegate;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.PreferenceRecyclerViewAccessibilityDelegate$1) self).this$0 = arg1;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceRecyclerViewAccessibilityDelegate$1) self).this$0;
                    o0 = ((api.androidx.preference.PreferenceRecyclerViewAccessibilityDelegate) o0).mDefaultItemDelegate;
                    ((api.androidx.core.view.AccessibilityDelegateCompat) o0).onInitializeAccessibilityNodeInfo(arg1, arg2);
                    o0 = ((api.androidx.preference.PreferenceRecyclerViewAccessibilityDelegate$1) self).this$0;
                    o0 = ((api.androidx.preference.PreferenceRecyclerViewAccessibilityDelegate) o0).mRecyclerView;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getChildAdapterPosition(arg1);
                    o0 = ((api.androidx.preference.PreferenceRecyclerViewAccessibilityDelegate$1) self).this$0;
                    o0 = ((api.androidx.preference.PreferenceRecyclerViewAccessibilityDelegate) o0).mRecyclerView;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getAdapter();
                    i1 = (o0 instanceof api.androidx.preference.PreferenceGroupAdapter ? 1 : 0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.PreferenceGroupAdapter.class);
                    arg1 = ((api.androidx.preference.PreferenceGroupAdapter) o0).getItem(iA1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.androidx.preference.Preference) arg1).onInitializeAccessibilityNodeInfo(arg2);
                    return;
            }
        }
    }

    /** performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z */
    public static int performAccessibilityAction(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.preference.PreferenceRecyclerViewAccessibilityDelegate$1) self).this$0;
        o0 = ((api.androidx.preference.PreferenceRecyclerViewAccessibilityDelegate) o0).mDefaultItemDelegate;
        iA1 = ((api.androidx.core.view.AccessibilityDelegateCompat) o0).performAccessibilityAction(arg1, arg2, arg3);
        return iA1;
    }
}
