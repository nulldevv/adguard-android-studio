package lowered.androidx.core.app;

/** ActivityCompat.java (androidx.core.app.ActivityCompat$1) */
public final class ActivityCompat$1 {
    /** Landroid/app/Activity; */
    public Object val$activity;
    /** [Ljava/lang/String; */
    public String[] val$permissionsArray;
    public int val$requestCode;

    /** <init>([Ljava/lang/String;Landroid/app/Activity;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.androidx.core.app.ActivityCompat$1) self).val$permissionsArray = arg1;
        ((api.androidx.core.app.ActivityCompat$1) self).val$activity = arg2;
        ((api.androidx.core.app.ActivityCompat$1) self).val$requestCode = arg3;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.ActivityCompat$1) self).val$permissionsArray;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    o1 = ((api.androidx.core.app.ActivityCompat$1) self).val$activity;
                    o1 = ((api.android.content.Context) o1).getPackageManager();
                    o2 = ((api.androidx.core.app.ActivityCompat$1) self).val$activity;
                    o2 = ((api.android.content.Context) o2).getPackageName();
                    o3 = ((api.androidx.core.app.ActivityCompat$1) self).val$permissionsArray;
                    i3 = java.lang.reflect.Array.getLength(o3);
                    i4 = 0;
                    o4 = null;
                case 1:
                    if (i4 >= i3) { block = 3; continue; }
                case 2:
                    o5 = ((api.androidx.core.app.ActivityCompat$1) self).val$permissionsArray;
                    o5 = ((Object[]) o5)[i4];
                    i5 = ((api.android.content.pm.PackageManager) o1).checkPermission(o5, o2);
                    ((int[]) o0)[i4] = i5;
                    i4 = i4 + 1;
                    block = 1; continue;
                case 3:
                    o1 = ((api.androidx.core.app.ActivityCompat$1) self).val$activity;
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.app.ActivityCompat$OnRequestPermissionsResultCallback.class);
                    i2 = ((api.androidx.core.app.ActivityCompat$1) self).val$requestCode;
                    o3 = ((api.androidx.core.app.ActivityCompat$1) self).val$permissionsArray;
                    ((api.androidx.core.app.ActivityCompat$OnRequestPermissionsResultCallback) o1).onRequestPermissionsResult(i2, o3, o0);
                    return;
            }
        }
    }
}
