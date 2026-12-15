package lowered.com.google.android.material.badge;

/** BadgeUtils.java (com.google.android.material.badge.BadgeUtils) */
public final class BadgeUtils {
    public static final String LOG_TAG = "BadgeUtils";
    public static boolean USE_COMPAT_PARENT;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        api.com.google.android.material.badge.BadgeUtils.USE_COMPAT_PARENT = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** access$000(Lcom/google/android/material/badge/BadgeDrawable;Landroid/view/View;)V */
    public static void access$000(Object arg1, Object arg2) throws Throwable {
        api.com.google.android.material.badge.BadgeUtils.attachBadgeContentDescription(arg1, arg2);
        return;
    }

    /** attachBadgeContentDescription(Lcom/google/android/material/badge/BadgeDrawable;Landroid/view/View;)V */
    public static void attachBadgeContentDescription(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    i0 = api.androidx.core.view.ViewCompat.hasAccessibilityDelegate(arg2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.com.google.android.material.badge.BadgeUtils$2.$allocate();
                    o1 = api.com.google.android.material.badge.a.a(arg2);
                    ((api.com.google.android.material.badge.BadgeUtils$2) o0).$init(o1, arg1);
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(arg2, o0);
                    block = 4; continue;
                case 3:
                    o0 = api.com.google.android.material.badge.BadgeUtils$3.$allocate();
                    ((api.com.google.android.material.badge.BadgeUtils$3) o0).$init(arg1);
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(arg2, o0);
                case 4:
                    return;
            }
        }
    }

    /** attachBadgeDrawable(Lcom/google/android/material/badge/BadgeDrawable;Landroid/view/View;)V */
    public static void attachBadgeDrawable(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        api.com.google.android.material.badge.BadgeUtils.attachBadgeDrawable(arg1, arg2, o0);
        return;
    }

    /** attachBadgeDrawable(Lcom/google/android/material/badge/BadgeDrawable;Landroid/view/View;Landroid/widget/FrameLayout;)V */
    public static void attachBadgeDrawable$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.com.google.android.material.badge.BadgeUtils.setBadgeDrawableBounds(arg1, arg2, arg3);
                    arg3 = ((api.com.google.android.material.badge.BadgeDrawable) arg1).getCustomBadgeParent();
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.google.android.material.badge.BadgeDrawable) arg1).getCustomBadgeParent();
                    ((api.android.view.View) arg2).setForeground(arg1);
                    block = 4; continue;
                case 2:
                    iA2 = api.com.google.android.material.badge.BadgeUtils.USE_COMPAT_PARENT;
                    if (iA2 != 0) { block = 5; continue; }
                case 3:
                    arg2 = ((api.android.view.View) arg2).getOverlay();
                    ((api.android.view.ViewOverlay) arg2).add(arg1);
                case 4:
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Trying to reference null customBadgeParent";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** attachBadgeDrawable(Lcom/google/android/material/badge/BadgeDrawable;Landroidx/appcompat/widget/Toolbar;I)V */
    public static void attachBadgeDrawable$3(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        api.com.google.android.material.badge.BadgeUtils.attachBadgeDrawable(arg1, arg2, arg3, o0);
        return;
    }

    /** attachBadgeDrawable(Lcom/google/android/material/badge/BadgeDrawable;Landroidx/appcompat/widget/Toolbar;ILandroid/widget/FrameLayout;)V */
    public static void attachBadgeDrawable$4(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.badge.BadgeUtils$1.$allocate();
        ((api.com.google.android.material.badge.BadgeUtils$1) o0).$init(arg2, arg3, arg1, arg4);
        ((api.android.view.View) arg2).post(o0);
        return;
    }

    /** createBadgeDrawablesFromSavedStates(Landroid/content/Context;Lcom/google/android/material/internal/ParcelableSparseArray;)Landroid/util/SparseArray; */
    public static Object createBadgeDrawablesFromSavedStates(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.SparseArray.$allocate();
                    i1 = ((api.android.util.SparseArray) arg2).size();
                    ((api.android.util.SparseArray) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.android.util.SparseArray) arg2).size();
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    i2 = ((api.android.util.SparseArray) arg2).keyAt(i1);
                    o3 = ((api.android.util.SparseArray) arg2).valueAt(i1);
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.badge.BadgeState$State.class);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    o3 = api.com.google.android.material.badge.BadgeDrawable.createFromSavedState(arg1, o3);
                    ((api.android.util.SparseArray) o0).put(i2, o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "BadgeDrawable\'s savedState cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    return o0;
            }
        }
    }

    /** createParcelableBadgeStates(Landroid/util/SparseArray;)Lcom/google/android/material/internal/ParcelableSparseArray; */
    public static Object createParcelableBadgeStates(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.internal.ParcelableSparseArray.$allocate();
                    ((api.com.google.android.material.internal.ParcelableSparseArray) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.android.util.SparseArray) arg1).size();
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    i2 = ((api.android.util.SparseArray) arg1).keyAt(i1);
                    o3 = ((api.android.util.SparseArray) arg1).valueAt(i1);
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.badge.BadgeDrawable.class);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    o3 = ((api.com.google.android.material.badge.BadgeDrawable) o3).getSavedState();
                    ((api.android.util.SparseArray) o0).put(i2, o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "badgeDrawable cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    return o0;
            }
        }
    }

    /** detachBadgeContentDescription(Landroid/view/View;)V */
    public static void detachBadgeContentDescription(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    i0 = api.androidx.core.view.ViewCompat.hasAccessibilityDelegate(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.com.google.android.material.badge.BadgeUtils$4.$allocate();
                    o1 = api.com.google.android.material.badge.a.a(arg1);
                    ((api.com.google.android.material.badge.BadgeUtils$4) o0).$init(o1);
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(arg1, o0);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(arg1, o0);
                case 4:
                    return;
            }
        }
    }

    /** detachBadgeDrawable(Lcom/google/android/material/badge/BadgeDrawable;Landroid/view/View;)V */
    public static void detachBadgeDrawable(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = api.com.google.android.material.badge.BadgeUtils.USE_COMPAT_PARENT;
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) arg1).getCustomBadgeParent();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = ((api.android.view.View) arg2).getOverlay();
                    ((api.android.view.ViewOverlay) arg2).remove(arg1);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.com.google.android.material.badge.BadgeDrawable) arg1).getCustomBadgeParent();
                    iA1 = 0;
                    arg2 = null;
                    ((api.android.view.View) arg1).setForeground(arg2);
                case 7:
                    return;
            }
        }
    }

    /** detachBadgeDrawable(Lcom/google/android/material/badge/BadgeDrawable;Landroidx/appcompat/widget/Toolbar;I)V */
    public static void detachBadgeDrawable$2(Object arg1, Object arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = api.com.google.android.material.internal.ToolbarUtils.getActionMenuItemView(arg2, arg3);
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    api.com.google.android.material.badge.BadgeUtils.removeToolbarOffset(arg1);
                    api.com.google.android.material.badge.BadgeUtils.detachBadgeDrawable(arg1, arg2);
                    api.com.google.android.material.badge.BadgeUtils.detachBadgeContentDescription(arg2);
                    block = 5; continue;
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "Trying to remove badge from a null menuItemView: ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = "BadgeUtils";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(arg2, arg1);
                case 5:
                    return;
            }
        }
    }

    /** removeToolbarOffset(Lcom/google/android/material/badge/BadgeDrawable;)V */
    public static void removeToolbarOffset(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.badge.BadgeDrawable) arg1).setAdditionalHorizontalOffset(i0);
        ((api.com.google.android.material.badge.BadgeDrawable) arg1).setAdditionalVerticalOffset(i0);
        return;
    }

    /** setBadgeDrawableBounds(Lcom/google/android/material/badge/BadgeDrawable;Landroid/view/View;Landroid/widget/FrameLayout;)V */
    public static void setBadgeDrawableBounds(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.android.view.View) arg2).getDrawingRect(o0);
        ((api.android.graphics.drawable.Drawable) arg1).setBounds(o0);
        ((api.com.google.android.material.badge.BadgeDrawable) arg1).updateBadgeCoordinates(arg2, arg3);
        return;
    }

    /** setToolbarOffset(Lcom/google/android/material/badge/BadgeDrawable;Landroid/content/res/Resources;)V */
    public static void setToolbarOffset(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = api.com.google.android.material.R$dimen.mtrl_badge_toolbar_action_menu_item_horizontal_offset;
        i0 = ((api.android.content.res.Resources) arg2).getDimensionPixelOffset(i0);
        ((api.com.google.android.material.badge.BadgeDrawable) arg1).setAdditionalHorizontalOffset(i0);
        i0 = api.com.google.android.material.R$dimen.mtrl_badge_toolbar_action_menu_item_vertical_offset;
        iA1 = ((api.android.content.res.Resources) arg2).getDimensionPixelOffset(i0);
        ((api.com.google.android.material.badge.BadgeDrawable) arg1).setAdditionalVerticalOffset(iA1);
        return;
    }

    /** updateBadgeBounds(Landroid/graphics/Rect;FFFF)V */
    public static void updateBadgeBounds(Object arg1, float arg2, float arg3, float arg4, float arg5) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        int i0 = 0, i1 = 0;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(bits3));
        i0 = (int) Float.intBitsToFloat(i0);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(bits4));
        i1 = (int) Float.intBitsToFloat(i1);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits3));
        bits1 = (int) Float.intBitsToFloat(bits1);
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits4));
        bits2 = (int) Float.intBitsToFloat(bits2);
        ((api.android.graphics.Rect) arg1).set(i0, i1, bits1, bits2);
        return;
    }
}
