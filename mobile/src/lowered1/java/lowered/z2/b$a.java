package lowered.z2;

/** z2.b$a */
public final class b$a {
    /** Lz2/b; */
    public Object a;

    /** <init>(Lz2/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.z2.b$a) self).a = arg1;
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback) self).$init();
        return;
    }

    /** onDismissed(Lcom/google/android/material/snackbar/Snackbar;I)V */
    public static void onDismissed(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback) self).$parent$onDismissed(arg1, arg2);
                    if (arg2 != 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.z2.b$a) self).a;
                    arg1 = api.z2.b.a(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    arg1 = ((api.z2.a) arg1).b();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.t7.a) arg1).invoke();
                case 4:
                    return;
            }
        }
    }

    /** onDismissed(Ljava/lang/Object;I)V */
    public static void onDismissed$2(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.snackbar.Snackbar.class);
        ((api.z2.b$a) self).onDismissed(arg1, arg2);
        return;
    }
}
