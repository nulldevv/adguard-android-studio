package lowered.com.google.android.material.chip;

/** Chip.java (com.google.android.material.chip.Chip$ChipTouchHelper) */
public final class Chip$ChipTouchHelper {
    /** Lcom/google/android/material/chip/Chip; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/chip/Chip;Lcom/google/android/material/chip/Chip;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0 = arg1;
        ((api.androidx.customview.widget.ExploreByTouchHelper) self).$init(arg2);
        return;
    }

    /** getVirtualViewAt(FF)I */
    public static int getVirtualViewAt(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
                    i0 = api.com.google.android.material.chip.Chip.access$100(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
                    o0 = api.com.google.android.material.chip.Chip.access$200(o0);
                    bits1 = ((api.android.graphics.RectF) o0).contains(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    if (bits1 == 0) { block = 3; continue; }
                case 2:
                    bits1 = 1;
                    block = 4; continue;
                case 3:
                    bits1 = 0;
                    oA1 = null;
                case 4:
                    return bits1;
            }
        }
    }

    /** getVisibleVirtualViews(Ljava/util/List;)V */
    public static void getVisibleVirtualViews(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
                    i0 = api.com.google.android.material.chip.Chip.access$100(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
                    i0 = ((api.com.google.android.material.chip.Chip) o0).isCloseIconVisible();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
                    o0 = api.com.google.android.material.chip.Chip.access$300(o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(o0);
                case 4:
                    return;
            }
        }
    }

    /** onPerformActionForVirtualView(IILandroid/os/Bundle;)Z */
    public static int onPerformActionForVirtualView(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = 16;
                    if (arg2 != iA3) { block = 5; continue; }
                case 1:
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
                    arg1 = ((api.android.view.View) oA1).performClick();
                    return arg1;
                case 3:
                    arg2 = 1;
                    if (arg1 != arg2) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
                    arg1 = ((api.com.google.android.material.chip.Chip) oA1).performCloseIconClick();
                    return arg1;
                case 5:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** onPopulateNodeForHost(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onPopulateNodeForHost(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
        i0 = ((api.com.google.android.material.chip.Chip) o0).isCheckable();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setCheckable(i0);
        o0 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
        i0 = ((api.android.view.View) o0).isClickable();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setClickable(i0);
        o0 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
        o0 = ((api.com.google.android.material.chip.Chip) o0).getAccessibilityClassName();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setClassName(o0);
        o0 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
        o0 = ((api.android.widget.TextView) o0).getText();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setText(o0);
        return;
    }

    /** onPopulateNodeForVirtualView(ILandroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onPopulateNodeForVirtualView(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = "";
                    if (arg1 != i0) { block = 7; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
                    oA1 = ((api.com.google.android.material.chip.Chip) oA1).getCloseIconContentDescription();
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setContentDescription(oA1);
                    block = 6; continue;
                case 3:
                    oA1 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
                    oA1 = ((api.android.widget.TextView) oA1).getText();
                    o0 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
                    o0 = ((api.android.view.View) o0).getContext();
                    i2 = api.com.google.android.material.R$string.mtrl_chip_close_icon_content_description;
                    i3 = api.android.text.TextUtils.isEmpty(oA1);
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    o1 = oA1;
                case 5:
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    oA1 = ((api.android.content.Context) o0).getString(i2, oA1);
                    oA1 = ((api.java.lang.String) oA1).trim();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setContentDescription(oA1);
                case 6:
                    oA1 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
                    oA1 = api.com.google.android.material.chip.Chip.access$500(oA1);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setBoundsInParent(oA1);
                    oA1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_CLICK;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).addAction(oA1);
                    oA1 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
                    arg1 = ((api.android.view.View) oA1).isEnabled();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setEnabled(arg1);
                    block = 8; continue;
                case 7:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setContentDescription(o1);
                    oA1 = api.com.google.android.material.chip.Chip.access$600();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setBoundsInParent(oA1);
                case 8:
                    return;
            }
        }
    }

    /** onVirtualViewKeyboardFocusChanged(IZ)V */
    public static void onVirtualViewKeyboardFocusChanged(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
                    api.com.google.android.material.chip.Chip.access$402(oA1, arg2);
                    oA1 = ((api.com.google.android.material.chip.Chip$ChipTouchHelper) self).this$0;
                    ((api.android.view.View) oA1).refreshDrawableState();
                case 2:
                    return;
            }
        }
    }
}
