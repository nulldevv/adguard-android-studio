package lowered.com.google.android.material.bottomsheet;

/** BottomSheetBehavior.java (com.google.android.material.bottomsheet.BottomSheetBehavior$3) */
public final class BottomSheetBehavior$3 {
    /** Lcom/google/android/material/bottomsheet/BottomSheetBehavior; */
    public Object this$0;
    public boolean val$shouldHandleGestureInsets;

    /** <init>(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) self).this$0 = arg1;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) self).val$shouldHandleGestureInsets = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;Lcom/google/android/material/internal/ViewUtils$RelativePadding;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object onApplyWindowInsets(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.WindowInsetsCompat$Type.systemBars();
                    o0 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getInsets(i0);
                    i1 = api.androidx.core.view.WindowInsetsCompat$Type.mandatorySystemGestures();
                    o1 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getInsets(i1);
                    o2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) self).this$0;
                    i3 = ((api.androidx.core.graphics.Insets) o0).top;
                    api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$302(o2, i3);
                    i2 = api.com.google.android.material.internal.ViewUtils.isLayoutRtl(arg1);
                    i3 = ((api.android.view.View) arg1).getPaddingBottom();
                    i4 = ((api.android.view.View) arg1).getPaddingLeft();
                    i5 = ((api.android.view.View) arg1).getPaddingRight();
                    o6 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) self).this$0;
                    i6 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$400(o6);
                    if (i6 == 0) { block = 2; continue; }
                case 1:
                    o3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) self).this$0;
                    i6 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getSystemWindowInsetBottom();
                    api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$502(o3, i6);
                    i3 = ((api.com.google.android.material.internal.ViewUtils$RelativePadding) arg3).bottom;
                    o6 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) self).this$0;
                    i6 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$500(o6);
                    i3 = i3 + i6;
                case 2:
                    o6 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) self).this$0;
                    i6 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$600(o6);
                    if (i6 == 0) { block = 7; continue; }
                case 3:
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i4 = ((api.com.google.android.material.internal.ViewUtils$RelativePadding) arg3).end;
                    block = 6; continue;
                case 5:
                    i4 = ((api.com.google.android.material.internal.ViewUtils$RelativePadding) arg3).start;
                case 6:
                    i6 = ((api.androidx.core.graphics.Insets) o0).left;
                    i4 = i4 + i6;
                case 7:
                    o6 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) self).this$0;
                    i6 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$700(o6);
                    if (i6 == 0) { block = 12; continue; }
                case 8:
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    iA3 = ((api.com.google.android.material.internal.ViewUtils$RelativePadding) arg3).start;
                    block = 11; continue;
                case 10:
                    iA3 = ((api.com.google.android.material.internal.ViewUtils$RelativePadding) arg3).end;
                case 11:
                    i2 = ((api.androidx.core.graphics.Insets) o0).right;
                    i5 = iA3 + i2;
                case 12:
                    arg3 = ((api.android.view.View) arg1).getLayoutParams();
                    arg3 = bridge.Runtime.cast(arg3, api.android.view.ViewGroup$MarginLayoutParams.class);
                    o2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) self).this$0;
                    i2 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$800(o2);
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    if (i2 == 0) { block = 15; continue; }
                case 13:
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) arg3).leftMargin;
                    i8 = ((api.androidx.core.graphics.Insets) o0).left;
                    if (i2 == i8) { block = 15; continue; }
                case 14:
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg3).leftMargin = i8;
                    i2 = i6;
                    block = 16; continue;
                case 15:
                    i2 = i7;
                case 16:
                    o8 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) self).this$0;
                    i8 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$900(o8);
                    if (i8 == 0) { block = 19; continue; }
                case 17:
                    i8 = ((api.android.view.ViewGroup$MarginLayoutParams) arg3).rightMargin;
                    i9 = ((api.androidx.core.graphics.Insets) o0).right;
                    if (i8 == i9) { block = 19; continue; }
                case 18:
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg3).rightMargin = i9;
                    block = 20; continue;
                case 19:
                    i6 = i2;
                case 20:
                    o2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) self).this$0;
                    i2 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$1000(o2);
                    if (i2 == 0) { block = 23; continue; }
                case 21:
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) arg3).topMargin;
                    i0 = ((api.androidx.core.graphics.Insets) o0).top;
                    if (i2 == i0) { block = 23; continue; }
                case 22:
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg3).topMargin = i0;
                    block = 24; continue;
                case 23:
                    if (i6 == 0) { block = 25; continue; }
                case 24:
                    ((api.android.view.View) arg1).setLayoutParams(arg3);
                case 25:
                    iA3 = ((api.android.view.View) arg1).getPaddingTop();
                    ((api.android.view.View) arg1).setPadding(i4, iA3, i5, i3);
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) self).val$shouldHandleGestureInsets;
                    if (iA1 == 0) { block = 27; continue; }
                case 26:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) self).this$0;
                    iA3 = ((api.androidx.core.graphics.Insets) o1).bottom;
                    api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$1102(arg1, iA3);
                case 27:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) self).this$0;
                    iA1 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$400(arg1);
                    if (iA1 != 0) { block = 29; continue; }
                case 28:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) self).val$shouldHandleGestureInsets;
                    if (iA1 == 0) { block = 30; continue; }
                case 29:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) self).this$0;
                    api.com.google.android.material.bottomsheet.BottomSheetBehavior.access$1200(arg1, i7);
                case 30:
                    return arg2;
            }
        }
    }
}
