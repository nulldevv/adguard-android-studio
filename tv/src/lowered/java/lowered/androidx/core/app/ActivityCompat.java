package lowered.androidx.core.app;

/** ActivityCompat.java (androidx.core.app.ActivityCompat) */
public final class ActivityCompat {
    /** Landroidx/core/app/ActivityCompat$PermissionCompatDelegate; */
    public static Object sDelegate;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.core.content.ContextCompat) self).$init();
        return;
    }

    /** finishAffinity(Landroid/app/Activity;)V */
    public static void finishAffinity(Object arg1) throws Throwable {
        ((api.android.app.Activity) arg1).finishAffinity();
        return;
    }

    /** finishAfterTransition(Landroid/app/Activity;)V */
    public static void finishAfterTransition(Object arg1) throws Throwable {
        api.androidx.core.app.ActivityCompat$Api21Impl.finishAfterTransition(arg1);
        return;
    }

    /** getPermissionCompatDelegate()Landroidx/core/app/ActivityCompat$PermissionCompatDelegate; */
    public static Object getPermissionCompatDelegate() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.app.ActivityCompat.sDelegate;
        return o0;
    }

    /** getReferrer(Landroid/app/Activity;)Landroid/net/Uri; */
    public static Object getReferrer(Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.ActivityCompat$Api22Impl.getReferrer(arg1);
        return arg1;
    }

    /** invalidateOptionsMenu(Landroid/app/Activity;)Z */
    public static int invalidateOptionsMenu(Object arg1) throws Throwable {
        int iA0 = 0;
        ((api.android.app.Activity) arg1).invalidateOptionsMenu();
        iA0 = 1;
        return iA0;
    }

    /** isLaunchedFromBubble(Landroid/app/Activity;)Z */
    public static int isLaunchedFromBubble(Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.app.ActivityCompat$Api31Impl.isLaunchedFromBubble(arg1);
                    return iA0;
                case 2:
                    i1 = 30;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i0 != i1) { block = 8; continue; }
                case 3:
                    o0 = api.androidx.core.app.ActivityCompat$Api30Impl.getDisplay(arg1);
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    arg1 = api.androidx.core.app.ActivityCompat$Api30Impl.getDisplay(arg1);
                    iA0 = ((api.android.view.Display) arg1).getDisplayId();
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i2 = i3;
                case 7:
                    return i2;
                case 8:
                    i1 = 29;
                    if (i0 != i1) { block = 14; continue; }
                case 9:
                    o0 = ((api.android.app.Activity) arg1).getWindowManager();
                    o0 = ((api.android.view.WindowManager) o0).getDefaultDisplay();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    arg1 = ((api.android.app.Activity) arg1).getWindowManager();
                    arg1 = ((api.android.view.WindowManager) arg1).getDefaultDisplay();
                    iA0 = ((api.android.view.Display) arg1).getDisplayId();
                    if (iA0 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i2 = i3;
                case 13:
                    return i2;
                case 14:
                    return i3;
            }
        }
    }

    /** lambda$recreate$0(Landroid/app/Activity;)V */
    public static void lambda$recreate$0(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.app.Activity) arg1).isFinishing();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = api.androidx.core.app.ActivityRecreator.recreate(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.android.app.Activity) arg1).recreate();
                case 3:
                    return;
            }
        }
    }

    /** postponeEnterTransition(Landroid/app/Activity;)V */
    public static void postponeEnterTransition(Object arg1) throws Throwable {
        api.androidx.core.app.ActivityCompat$Api21Impl.postponeEnterTransition(arg1);
        return;
    }

    /** recreate(Landroid/app/Activity;)V */
    public static void recreate(Object arg1) throws Throwable {
        ((api.android.app.Activity) arg1).recreate();
        return;
    }

    /** requestDragAndDropPermissions(Landroid/app/Activity;Landroid/view/DragEvent;)Landroidx/core/view/DragAndDropPermissionsCompat; */
    public static Object requestDragAndDropPermissions(Object arg1, Object arg2) throws Throwable {
        arg1 = api.androidx.core.view.DragAndDropPermissionsCompat.request(arg1, arg2);
        return arg1;
    }

    /** requestPermissions(Landroid/app/Activity;[Ljava/lang/String;I)V */
    public static void requestPermissions(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.ActivityCompat.sDelegate;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.core.app.ActivityCompat$PermissionCompatDelegate) o0).requestPermissions(arg1, arg2, arg3);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 4:
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    if (i2 >= i3) { block = 11; continue; }
                case 5:
                    o3 = ((Object[]) arg2)[i2];
                    i3 = api.android.text.TextUtils.isEmpty(o3);
                    if (i3 != 0) { block = 10; continue; }
                case 6:
                    i3 = api.android.os.Build$VERSION.SDK_INT;
                    i4 = 33;
                    if (i3 >= i4) { block = 9; continue; }
                case 7:
                    o3 = ((Object[]) arg2)[i2];
                    o4 = "android.permission.POST_NOTIFICATIONS";
                    i3 = api.android.text.TextUtils.$equals(o3, o4);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o3 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Set) o0).add(o3);
                case 9:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 10:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "Permission request for permissions ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    arg2 = api.java.util.Arrays.$toString$2(arg2);
                    ((api.java.lang.StringBuilder) oA2).append(arg2);
                    arg2 = " must not contain null or empty values";
                    ((api.java.lang.StringBuilder) oA2).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 11:
                    i2 = ((api.java.util.Set) o0).size();
                    if (i2 <= 0) { block = 13; continue; }
                case 12:
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    i3 = i3 - i2;
                    o3 = new api.java.lang.String[i3];
                    block = 14; continue;
                case 13:
                    o3 = arg2;
                case 14:
                    if (i2 <= 0) { block = 22; continue; }
                case 15:
                    i4 = java.lang.reflect.Array.getLength(arg2);
                    if (i2 != i4) { block = 17; continue; }
                case 16:
                    return;
                case 17:
                    i2 = i1;
                case 18:
                    i4 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 >= i4) { block = 22; continue; }
                case 19:
                    o4 = api.java.lang.Integer.valueOf(i1);
                    i4 = ((api.java.util.Set) o0).contains(o4);
                    if (i4 != 0) { block = 21; continue; }
                case 20:
                    i4 = i2 + 1;
                    o5 = ((Object[]) arg2)[i1];
                    ((Object[]) o3)[i2] = o5;
                    i2 = i4;
                case 21:
                    i1 = i1 + 1;
                    block = 18; continue;
                case 22:
                    i0 = (arg1 instanceof api.androidx.core.app.ActivityCompat$RequestPermissionsRequestCodeValidator ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.app.ActivityCompat$RequestPermissionsRequestCodeValidator.class);
                    ((api.androidx.core.app.ActivityCompat$RequestPermissionsRequestCodeValidator) o0).validateRequestPermissionsRequestCode(arg3);
                case 24:
                    api.androidx.core.app.ActivityCompat$Api23Impl.requestPermissions(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** requireViewById(Landroid/app/Activity;I)Landroid/view/View; */
    public static Object requireViewById(Object arg1, int arg2) throws Throwable {
        arg1 = api.androidx.core.app.ActivityCompat$Api28Impl.requireViewById(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
        return arg1;
    }

    /** setEnterSharedElementCallback(Landroid/app/Activity;Landroidx/core/app/SharedElementCallback;)V */
    public static void setEnterSharedElementCallback(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.app.ActivityCompat$SharedElementCallback21Impl.$allocate();
                    ((api.androidx.core.app.ActivityCompat$SharedElementCallback21Impl) o0).$init(arg2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.androidx.core.app.ActivityCompat$Api21Impl.setEnterSharedElementCallback(arg1, o0);
                    return;
            }
        }
    }

    /** setExitSharedElementCallback(Landroid/app/Activity;Landroidx/core/app/SharedElementCallback;)V */
    public static void setExitSharedElementCallback(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.app.ActivityCompat$SharedElementCallback21Impl.$allocate();
                    ((api.androidx.core.app.ActivityCompat$SharedElementCallback21Impl) o0).$init(arg2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.androidx.core.app.ActivityCompat$Api21Impl.setExitSharedElementCallback(arg1, o0);
                    return;
            }
        }
    }

    /** setLocusContext(Landroid/app/Activity;Landroidx/core/content/LocusIdCompat;Landroid/os/Bundle;)V */
    public static void setLocusContext(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.app.ActivityCompat$Api30Impl.setLocusContext(arg1, arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** setPermissionCompatDelegate(Landroidx/core/app/ActivityCompat$PermissionCompatDelegate;)V */
    public static void setPermissionCompatDelegate(Object arg1) throws Throwable {
        api.androidx.core.app.ActivityCompat.sDelegate = arg1;
        return;
    }

    /** shouldShowRequestPermissionRationale(Landroid/app/Activity;Ljava/lang/String;)Z */
    public static int shouldShowRequestPermissionRationale(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 >= i1) { block = 3; continue; }
                case 1:
                    o1 = "android.permission.POST_NOTIFICATIONS";
                    i1 = api.android.text.TextUtils.$equals(o1, arg2);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 3:
                    i1 = 32;
                    if (i0 < i1) { block = 5; continue; }
                case 4:
                    iA0 = api.androidx.core.app.ActivityCompat$Api32Impl.shouldShowRequestPermissionRationale(arg1, arg2);
                    return iA0;
                case 5:
                    i1 = 31;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    iA0 = api.androidx.core.app.ActivityCompat$Api31Impl.shouldShowRequestPermissionRationale(arg1, arg2);
                    return iA0;
                case 7:
                    iA0 = api.androidx.core.app.ActivityCompat$Api23Impl.shouldShowRequestPermissionRationale(arg1, arg2);
                    return iA0;
            }
        }
    }

    /** startActivityForResult(Landroid/app/Activity;Landroid/content/Intent;ILandroid/os/Bundle;)V */
    public static void startActivityForResult(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.android.app.Activity) arg1).startActivityForResult(arg2, arg3, arg4);
        return;
    }

    /** startIntentSenderForResult(Landroid/app/Activity;Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V */
    public static void startIntentSenderForResult(Object arg1, Object arg2, int arg3, Object arg4, int arg5, int arg6, int arg7, Object arg8) throws Throwable {
        ((api.android.app.Activity) arg1).startIntentSenderForResult(arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return;
    }

    /** startPostponedEnterTransition(Landroid/app/Activity;)V */
    public static void startPostponedEnterTransition(Object arg1) throws Throwable {
        api.androidx.core.app.ActivityCompat$Api21Impl.startPostponedEnterTransition(arg1);
        return;
    }
}
