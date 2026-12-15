package androidx.core.view;

import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.ViewParentCompat$Api21Impl;
import io.sentry.android.core.w0;

public final class ViewParentCompat {
    private static final String TAG = "ViewParentCompat";
    private static int[] sTempNestedScrollConsumed;

    private ViewParentCompat() {
    }

    private static int[] getTempNestedScrollConsumed() {
        int[] sTempNestedScrollConsumed2 = sTempNestedScrollConsumed;
        if (sTempNestedScrollConsumed2 == null) {
            sTempNestedScrollConsumed = new int[2];
        } else {
            sTempNestedScrollConsumed2[0] = 0;
            sTempNestedScrollConsumed2[1] = 0;
        }

        return sTempNestedScrollConsumed;
    }

    public static void notifySubtreeAccessibilityStateChanged(ViewParent viewParent, View view, View view2, int number) {
        viewParent.notifySubtreeAccessibilityStateChanged(view, view2, number);
    }

    public static boolean onNestedFling(ViewParent viewParent, View view, float amount, float amount2, boolean flag) {
        try {
            return ViewParentCompat$Api21Impl.onNestedFling(viewParent, view, amount, amount2, flag);
        } catch (AbstractMethodError abstractMethodError) {
            StringBuilder builder = new StringBuilder();
            builder.append("ViewParent ");
            builder.append(viewParent);
            builder.append(" does not implement interface method onNestedFling");
            w0.e("ViewParentCompat", builder.toString(), abstractMethodError);
            return false;
        }
    }

    public static boolean onNestedPreFling(ViewParent viewParent, View view, float amount, float amount2) {
        try {
            return ViewParentCompat$Api21Impl.onNestedPreFling(viewParent, view, amount, amount2);
        } catch (AbstractMethodError abstractMethodError) {
            StringBuilder builder = new StringBuilder();
            builder.append("ViewParent ");
            builder.append(viewParent);
            builder.append(" does not implement interface method onNestedPreFling");
            w0.e("ViewParentCompat", builder.toString(), abstractMethodError);
            return false;
        }
    }

    public static void onNestedPreScroll(ViewParent viewParent, View view, int number, int number2, int[] indices) {
        onNestedPreScroll(viewParent, view, number, number2, indices, 0);
    }

    public static void onNestedPreScroll(ViewParent viewParent, View view, int number, int number2, int[] indices, int number3) {
        if (viewParent instanceof NestedScrollingParent2) {
            ((NestedScrollingParent2)viewParent).onNestedPreScroll(view, number, number2, indices, number3);
        } else if (number3 == 0) {
            try {
                ViewParentCompat$Api21Impl.onNestedPreScroll(viewParent, view, number, number2, indices);
            } catch (AbstractMethodError abstractMethodError) {
                StringBuilder builder = new StringBuilder();
                builder.append("ViewParent ");
                builder.append(viewParent);
                builder.append(" does not implement interface method onNestedPreScroll");
                w0.e("ViewParentCompat", builder.toString(), abstractMethodError);
            }
        }
    }

    public static void onNestedScroll(ViewParent viewParent, View view, int number, int number2, int number3, int number4) {
        onNestedScroll(viewParent, view, number, number2, number3, number4, 0, getTempNestedScrollConsumed());
    }

    public static void onNestedScroll(ViewParent viewParent, View view, int number, int number2, int number3, int number4, int number5) {
        onNestedScroll(viewParent, view, number, number2, number3, number4, number5, getTempNestedScrollConsumed());
    }

    public static void onNestedScroll(ViewParent viewParent, View view, int number, int number2, int number3, int number4, int number5, int[] indices) {
        if (viewParent instanceof NestedScrollingParent3) {
            ((NestedScrollingParent3)viewParent).onNestedScroll(view, number, number2, number3, number4, number5, indices);
        } else {
            indices[0] += number3;
            indices[1] += number4;
            if (viewParent instanceof NestedScrollingParent2) {
                ((NestedScrollingParent2)viewParent).onNestedScroll(view, number, number2, number3, number4, number5);
            } else if (number5 == 0) {
                try {
                    ViewParentCompat$Api21Impl.onNestedScroll(viewParent, view, number, number2, number3, number4);
                } catch (AbstractMethodError abstractMethodError) {
                    StringBuilder builder = new StringBuilder();
                    builder.append("ViewParent ");
                    builder.append(viewParent);
                    builder.append(" does not implement interface method onNestedScroll");
                    w0.e("ViewParentCompat", builder.toString(), abstractMethodError);
                }
            }
        }
    }

    public static void onNestedScrollAccepted(ViewParent viewParent, View view, View view2, int number) {
        onNestedScrollAccepted(viewParent, view, view2, number, 0);
    }

    public static void onNestedScrollAccepted(ViewParent viewParent, View view, View view2, int number, int number2) {
        if (viewParent instanceof NestedScrollingParent2) {
            ((NestedScrollingParent2)viewParent).onNestedScrollAccepted(view, view2, number, number2);
        } else if (number2 == 0) {
            try {
                ViewParentCompat$Api21Impl.onNestedScrollAccepted(viewParent, view, view2, number);
            } catch (AbstractMethodError abstractMethodError) {
                StringBuilder builder = new StringBuilder();
                builder.append("ViewParent ");
                builder.append(viewParent);
                builder.append(" does not implement interface method onNestedScrollAccepted");
                w0.e("ViewParentCompat", builder.toString(), abstractMethodError);
            }
        }
    }

    public static boolean onStartNestedScroll(ViewParent viewParent, View view, View view2, int number) {
        return onStartNestedScroll(viewParent, view, view2, number, 0);
    }

    public static boolean onStartNestedScroll(ViewParent viewParent, View view, View view2, int number, int number2) {
        if (viewParent instanceof NestedScrollingParent2) {
            return ((NestedScrollingParent2)viewParent).onStartNestedScroll(view, view2, number, number2);
        } else {
            if (number2 == 0) {
                try {
                    return ViewParentCompat$Api21Impl.onStartNestedScroll(viewParent, view, view2, number);
                } catch (AbstractMethodError abstractMethodError) {
                    StringBuilder builder = new StringBuilder();
                    builder.append("ViewParent ");
                    builder.append(viewParent);
                    builder.append(" does not implement interface method onStartNestedScroll");
                    w0.e("ViewParentCompat", builder.toString(), abstractMethodError);
                }
            }

            return false;
        }
    }

    public static void onStopNestedScroll(ViewParent viewParent, View view) {
        onStopNestedScroll(viewParent, view, 0);
    }

    public static void onStopNestedScroll(ViewParent viewParent, View view, int number) {
        if (viewParent instanceof NestedScrollingParent2) {
            ((NestedScrollingParent2)viewParent).onStopNestedScroll(view, number);
        } else if (number == 0) {
            try {
                ViewParentCompat$Api21Impl.onStopNestedScroll(viewParent, view);
            } catch (AbstractMethodError abstractMethodError) {
                StringBuilder builder = new StringBuilder();
                builder.append("ViewParent ");
                builder.append(viewParent);
                builder.append(" does not implement interface method onStopNestedScroll");
                w0.e("ViewParentCompat", builder.toString(), abstractMethodError);
            }
        }
    }

    public static boolean requestSendAccessibilityEvent(ViewParent viewParent, View view, AccessibilityEvent accessibilityEvent) {
        return viewParent.requestSendAccessibilityEvent(view, accessibilityEvent);
    }
}
