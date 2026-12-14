package lowered.com.google.android.material.button;

/** com.google.android.material.button.MaterialButtonToggleGroup$2 */
public final class MaterialButtonToggleGroup$2 {
    /** Lcom/google/android/material/button/MaterialButtonToggleGroup; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/button/MaterialButtonToggleGroup;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.button.MaterialButtonToggleGroup$2) self).this$0 = arg1;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
        o0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup$2) self).this$0;
        i3 = api.com.google.android.material.button.MaterialButtonToggleGroup.access$100(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.button.MaterialButton.class);
        i6 = ((api.com.google.android.material.button.MaterialButton) arg1).isChecked();
        i1 = 0;
        o1 = null;
        i2 = 1;
        i4 = 1;
        i5 = 0;
        o5 = null;
        arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(i1, i2, i3, i4, i5, i6);
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setCollectionItemInfo(arg1);
        return;
    }
}
