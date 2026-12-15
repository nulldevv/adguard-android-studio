package lowered.com.google.android.material.floatingactionbutton;

/** BorderDrawable.java (com.google.android.material.floatingactionbutton.BorderDrawable$BorderState) */
public final class BorderDrawable$BorderState {
    /** Lcom/google/android/material/floatingactionbutton/BorderDrawable; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/floatingactionbutton/BorderDrawable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.BorderDrawable$BorderState) self).this$0 = arg1;
        ((api.android.graphics.drawable.Drawable$ConstantState) self).$init();
        return;
    }

    /** <init>(Lcom/google/android/material/floatingactionbutton/BorderDrawable;Lcom/google/android/material/floatingactionbutton/BorderDrawable$1;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.BorderDrawable$BorderState) self).$init(arg1);
        return;
    }

    /** getChangingConfigurations()I */
    public static int getChangingConfigurations(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** newDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object newDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.BorderDrawable$BorderState) self).this$0;
        return o0;
    }
}
