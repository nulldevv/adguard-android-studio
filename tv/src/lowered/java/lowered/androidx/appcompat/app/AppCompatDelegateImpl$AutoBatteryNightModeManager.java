package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.AppCompatDelegateImpl$AutoBatteryNightModeManager */
public final class AppCompatDelegateImpl$AutoBatteryNightModeManager {
    /** Landroid/os/PowerManager; */
    public Object mPowerManager;
    /** Landroidx/appcompat/app/AppCompatDelegateImpl; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/app/AppCompatDelegateImpl;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoBatteryNightModeManager) self).this$0 = arg1;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) self).$init(arg1);
        arg1 = ((api.android.content.Context) arg2).getApplicationContext();
        arg2 = "power";
        arg1 = ((api.android.content.Context) arg1).getSystemService(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.android.os.PowerManager.class);
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoBatteryNightModeManager) self).mPowerManager = arg1;
        return;
    }

    /** createIntentFilterForBroadcastReceiver()Landroid/content/IntentFilter; */
    public static Object createIntentFilterForBroadcastReceiver(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.IntentFilter.$allocate();
        ((api.android.content.IntentFilter) o0).$init();
        o1 = "android.os.action.POWER_SAVE_MODE_CHANGED";
        ((api.android.content.IntentFilter) o0).addAction(o1);
        return o0;
    }

    /** getApplyableNightMode()I */
    public static int getApplyableNightMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoBatteryNightModeManager) self).mPowerManager;
                    i0 = api.androidx.appcompat.app.AppCompatDelegateImpl$Api21Impl.isPowerSaveMode(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** onChange()V */
    public static void onChange(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoBatteryNightModeManager) self).this$0;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) o0).applyDayNight();
        return;
    }
}
