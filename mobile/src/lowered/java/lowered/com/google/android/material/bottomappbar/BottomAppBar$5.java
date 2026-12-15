package lowered.com.google.android.material.bottomappbar;

/** BottomAppBar.java (com.google.android.material.bottomappbar.BottomAppBar$5) */
public final class BottomAppBar$5 {
    /** Lcom/google/android/material/bottomappbar/BottomAppBar; */
    public Object this$0;
    public int val$targetMode;

    /** <init>(Lcom/google/android/material/bottomappbar/BottomAppBar;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar$5) self).this$0 = arg1;
        ((api.com.google.android.material.bottomappbar.BottomAppBar$5) self).val$targetMode = arg2;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$OnVisibilityChangedListener) self).$init();
        return;
    }

    /** onHidden(Lcom/google/android/material/floatingactionbutton/FloatingActionButton;)V */
    public static void onHidden(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar$5) self).this$0;
        i1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$5) self).val$targetMode;
        i0 = Float.floatToRawIntBits(api.com.google.android.material.bottomappbar.BottomAppBar.access$1900(o0, i1));
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) arg1).setTranslationX(Float.intBitsToFloat(i0));
        o0 = api.com.google.android.material.bottomappbar.BottomAppBar$5$1.$allocate();
        ((api.com.google.android.material.bottomappbar.BottomAppBar$5$1) o0).$init(self);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) arg1).show(o0);
        return;
    }
}
