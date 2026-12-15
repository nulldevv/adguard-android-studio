package lowered.androidx.activity;

/** ComponentActivity.java (androidx.activity.ComponentActivity$1) */
public final class ComponentActivity$1 {
    /** Landroidx/activity/ComponentActivity; */
    public Object this$0;

    /** <init>(Landroidx/activity/ComponentActivity;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.activity.ComponentActivity$1) self).this$0 = arg1;
        ((api.androidx.activity.result.ActivityResultRegistry) self).$init();
        return;
    }

    /** onLaunch(ILandroidx/activity/result/contract/ActivityResultContract;Ljava/lang/Object;Landroidx/core/app/ActivityOptionsCompat;)V */
    public static void onLaunch(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.ComponentActivity$1) self).this$0;
                    o1 = ((api.androidx.activity.result.contract.ActivityResultContract) arg2).getSynchronousResult(o0, arg3);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.android.os.Handler.$allocate();
                    arg3 = api.android.os.Looper.getMainLooper();
                    ((api.android.os.Handler) arg2).$init(arg3);
                    arg3 = api.androidx.activity.ComponentActivity$1$1.$allocate();
                    ((api.androidx.activity.ComponentActivity$1$1) arg3).$init(self, arg1, o1);
                    ((api.android.os.Handler) arg2).post(arg3);
                    return;
                case 2:
                    arg2 = ((api.androidx.activity.result.contract.ActivityResultContract) arg2).createIntent(o0, arg3);
                    arg3 = ((api.android.content.Intent) arg2).getExtras();
                    if (arg3 == null) { block = 5; continue; }
                case 3:
                    arg3 = ((api.android.content.Intent) arg2).getExtras();
                    arg3 = ((api.android.os.Bundle) arg3).getClassLoader();
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    arg3 = ((api.android.content.Context) o0).getClassLoader();
                    ((api.android.content.Intent) arg2).setExtrasClassLoader(arg3);
                case 5:
                    arg3 = "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE";
                    i1 = ((api.android.content.Intent) arg2).hasExtra(arg3);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    arg4 = ((api.android.content.Intent) arg2).getBundleExtra(arg3);
                    ((api.android.content.Intent) arg2).removeExtra(arg3);
                    o7 = arg4;
                    block = 11; continue;
                case 7:
                    if (arg4 == null) { block = 10; continue; }
                case 8:
                    arg3 = ((api.androidx.core.app.ActivityOptionsCompat) arg4).toBundle();
                case 9:
                    o7 = arg3;
                    block = 11; continue;
                case 10:
                    iA3 = 0;
                    arg3 = null;
                    block = 9; continue;
                case 11:
                    arg3 = "androidx.activity.result.contract.action.REQUEST_PERMISSIONS";
                    arg4 = ((api.android.content.Intent) arg2).getAction();
                    iA3 = ((api.java.lang.String) arg3).$equals(arg4);
                    if (iA3 == 0) { block = 15; continue; }
                case 12:
                    arg3 = "androidx.activity.result.contract.extra.PERMISSIONS";
                    arg2 = ((api.android.content.Intent) arg2).getStringArrayExtra(arg3);
                    if (arg2 != null) { block = 14; continue; }
                case 13:
                    iA2 = 0;
                    arg2 = null;
                    arg2 = new api.java.lang.String[iA2];
                case 14:
                    api.androidx.core.app.ActivityCompat.requestPermissions(o0, arg2, arg1);
                    block = 21; continue;
                case 15:
                    arg3 = "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST";
                    arg4 = ((api.android.content.Intent) arg2).getAction();
                    iA3 = ((api.java.lang.String) arg3).$equals(arg4);
                    if (iA3 == 0) { block = 20; continue; }
                case 16:
                    arg3 = "androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST";
                    arg2 = ((api.android.content.Intent) arg2).getParcelableExtra(arg3);
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.activity.result.IntentSenderRequest.class);
                case 17:
                    try {
                        o1 = ((api.androidx.activity.result.IntentSenderRequest) arg2).getIntentSender();
                        o3 = ((api.androidx.activity.result.IntentSenderRequest) arg2).getFillInIntent();
                        i4 = ((api.androidx.activity.result.IntentSenderRequest) arg2).getFlagsMask();
                        i5 = ((api.androidx.activity.result.IntentSenderRequest) arg2).getFlagsValues();
                        i6 = 0;
                        o6 = null;
                        i2 = arg1;
                        api.androidx.core.app.ActivityCompat.startIntentSenderForResult(o0, o1, i2, o3, i4, i5, i6, o7);
                    } catch (caught.api.android.content.IntentSender$SendIntentException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    block = 21; continue;
                case 19:
                    arg2 = caughtError;
                    arg3 = api.android.os.Handler.$allocate();
                    arg4 = api.android.os.Looper.getMainLooper();
                    ((api.android.os.Handler) arg3).$init(arg4);
                    arg4 = api.androidx.activity.ComponentActivity$1$2.$allocate();
                    ((api.androidx.activity.ComponentActivity$1$2) arg4).$init(self, arg1, arg2);
                    ((api.android.os.Handler) arg3).post(arg4);
                    block = 21; continue;
                case 20:
                    api.androidx.core.app.ActivityCompat.startActivityForResult(o0, arg2, arg1, o7);
                case 21:
                    return;
            }
        }
    }
}
