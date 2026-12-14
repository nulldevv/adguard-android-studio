package lowered.com.google.android.material.bottomappbar;

/** com.google.android.material.bottomappbar.BottomAppBar$3 */
public final class BottomAppBar$3 {
    /** Lcom/google/android/material/bottomappbar/BottomAppBar; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/bottomappbar/BottomAppBar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar$3) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;Lcom/google/android/material/internal/ViewUtils$RelativePadding;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object onApplyWindowInsets(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$3) self).this$0;
                    iA1 = api.com.google.android.material.bottomappbar.BottomAppBar.access$700(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$3) self).this$0;
                    iA3 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getSystemWindowInsetBottom();
                    api.com.google.android.material.bottomappbar.BottomAppBar.access$802(arg1, iA3);
                case 2:
                    arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$3) self).this$0;
                    iA1 = api.com.google.android.material.bottomappbar.BottomAppBar.access$900(arg1);
                    iA3 = 1;
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 7; continue; }
                case 3:
                    arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$3) self).this$0;
                    iA1 = api.com.google.android.material.bottomappbar.BottomAppBar.access$1000(arg1);
                    i1 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getSystemWindowInsetLeft();
                    if (iA1 == i1) { block = 5; continue; }
                case 4:
                    iA1 = iA3;
                    block = 6; continue;
                case 5:
                    iA1 = i0;
                case 6:
                    o1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$3) self).this$0;
                    i2 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getSystemWindowInsetLeft();
                    api.com.google.android.material.bottomappbar.BottomAppBar.access$1002(o1, i2);
                    block = 8; continue;
                case 7:
                    iA1 = i0;
                case 8:
                    o1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$3) self).this$0;
                    i1 = api.com.google.android.material.bottomappbar.BottomAppBar.access$1100(o1);
                    if (i1 == 0) { block = 13; continue; }
                case 9:
                    o1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$3) self).this$0;
                    i1 = api.com.google.android.material.bottomappbar.BottomAppBar.access$1200(o1);
                    i2 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getSystemWindowInsetRight();
                    if (i1 == i2) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    iA3 = i0;
                case 12:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar$3) self).this$0;
                    i1 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getSystemWindowInsetRight();
                    api.com.google.android.material.bottomappbar.BottomAppBar.access$1202(o0, i1);
                    i0 = iA3;
                case 13:
                    if (iA1 != 0) { block = 15; continue; }
                case 14:
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$3) self).this$0;
                    api.com.google.android.material.bottomappbar.BottomAppBar.access$1300(arg1);
                    arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$3) self).this$0;
                    api.com.google.android.material.bottomappbar.BottomAppBar.access$1400(arg1);
                    arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$3) self).this$0;
                    api.com.google.android.material.bottomappbar.BottomAppBar.access$1500(arg1);
                case 16:
                    return arg2;
            }
        }
    }
}
