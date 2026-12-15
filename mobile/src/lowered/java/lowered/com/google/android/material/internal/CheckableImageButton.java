package lowered.com.google.android.material.internal;

/** CheckableImageButton.java (com.google.android.material.internal.CheckableImageButton) */
public final class CheckableImageButton {
    /** [I */
    public static int[] DRAWABLE_STATE_CHECKED;
    public boolean checkable;
    public boolean checked;
    public boolean pressable;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0x10100a0;
        o0 = new int[] {i0};
        api.com.google.android.material.internal.CheckableImageButton.DRAWABLE_STATE_CHECKED = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.CheckableImageButton) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.imageButtonStyle;
        ((api.com.google.android.material.internal.CheckableImageButton) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.AppCompatImageButton) self).$init(arg1, arg2, arg3);
        iA1 = 1;
        ((api.com.google.android.material.internal.CheckableImageButton) self).checkable = iA1;
        ((api.com.google.android.material.internal.CheckableImageButton) self).pressable = iA1;
        arg1 = api.com.google.android.material.internal.CheckableImageButton$1.$allocate();
        ((api.com.google.android.material.internal.CheckableImageButton$1) arg1).$init(self);
        api.androidx.core.view.ViewCompat.setAccessibilityDelegate(self, arg1);
        return;
    }

    /** isCheckable()Z */
    public static int isCheckable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.CheckableImageButton) self).checkable;
        return i0;
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.CheckableImageButton) self).checked;
        return i0;
    }

    /** isPressable()Z */
    public static int isPressable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.CheckableImageButton) self).pressable;
        return i0;
    }

    /** onCreateDrawableState(I)[I */
    public static Object onCreateDrawableState(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.CheckableImageButton) self).checked;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.internal.CheckableImageButton.DRAWABLE_STATE_CHECKED;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    arg1 = arg1 + i1;
                    oA1 = ((api.android.view.View) self).$parent$onCreateDrawableState(arg1);
                    oA1 = api.android.view.View.mergeDrawableStates(oA1, o0);
                    return oA1;
                case 2:
                    oA1 = ((api.android.view.View) self).$parent$onCreateDrawableState(arg1);
                    return oA1;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.internal.CheckableImageButton$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.internal.CheckableImageButton$SavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    iA1 = ((api.com.google.android.material.internal.CheckableImageButton$SavedState) arg1).checked;
                    ((api.com.google.android.material.internal.CheckableImageButton) self).setChecked(iA1);
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
        o1 = api.com.google.android.material.internal.CheckableImageButton$SavedState.$allocate();
        ((api.com.google.android.material.internal.CheckableImageButton$SavedState) o1).$init(o0);
        i0 = ((api.com.google.android.material.internal.CheckableImageButton) self).checked;
        ((api.com.google.android.material.internal.CheckableImageButton$SavedState) o1).checked = i0;
        return o1;
    }

    /** setCheckable(Z)V */
    public static void setCheckable(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.CheckableImageButton) self).checkable;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.CheckableImageButton) self).checkable = arg1;
                    arg1 = 0;
                    oA1 = null;
                    ((api.android.view.View) self).sendAccessibilityEvent(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.CheckableImageButton) self).checkable;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.internal.CheckableImageButton) self).checked;
                    if (i0 == arg1) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.internal.CheckableImageButton) self).checked = arg1;
                    ((api.android.view.View) self).refreshDrawableState();
                    arg1 = 2048;
                    ((api.android.view.View) self).sendAccessibilityEvent(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setPressable(Z)V */
    public static void setPressable(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.CheckableImageButton) self).pressable = arg1;
        return;
    }

    /** setPressed(Z)V */
    public static void setPressed(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.CheckableImageButton) self).pressable;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$setPressed(arg1);
                case 2:
                    return;
            }
        }
    }

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.CheckableImageButton) self).checked;
        i0 = i0 ^ 1;
        ((api.com.google.android.material.internal.CheckableImageButton) self).setChecked(i0);
        return;
    }
}
