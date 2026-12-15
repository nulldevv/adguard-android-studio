package lowered.com.google.android.material.internal;

/** VisibilityAwareImageButton.java (com.google.android.material.internal.VisibilityAwareImageButton) */
public final class VisibilityAwareImageButton {
    public int userSetVisibility;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.VisibilityAwareImageButton) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.VisibilityAwareImageButton) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.android.widget.ImageButton) self).$init(arg1, arg2, arg3);
        iA1 = ((api.android.view.View) self).getVisibility();
        ((api.com.google.android.material.internal.VisibilityAwareImageButton) self).userSetVisibility = iA1;
        return;
    }

    /** getUserSetVisibility()I */
    public static int getUserSetVisibility(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.VisibilityAwareImageButton) self).userSetVisibility;
        return i0;
    }

    /** internalSetVisibility(IZ)V */
    public static void internalSetVisibility(Object self, int arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setVisibility(arg1);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.VisibilityAwareImageButton) self).userSetVisibility = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setVisibility(I)V */
    public static void setVisibility(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.internal.VisibilityAwareImageButton) self).internalSetVisibility(arg1, i0);
        return;
    }
}
