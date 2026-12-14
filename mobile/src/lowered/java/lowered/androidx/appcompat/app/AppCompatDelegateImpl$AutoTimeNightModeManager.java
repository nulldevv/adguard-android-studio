package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.AppCompatDelegateImpl$AutoTimeNightModeManager */
public final class AppCompatDelegateImpl$AutoTimeNightModeManager {
    /** Landroidx/appcompat/app/TwilightManager; */
    public Object mTwilightManager;
    /** Landroidx/appcompat/app/AppCompatDelegateImpl; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/app/AppCompatDelegateImpl;Landroidx/appcompat/app/TwilightManager;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoTimeNightModeManager) self).this$0 = arg1;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) self).$init(arg1);
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoTimeNightModeManager) self).mTwilightManager = arg2;
        return;
    }

    /** createIntentFilterForBroadcastReceiver()Landroid/content/IntentFilter; */
    public static Object createIntentFilterForBroadcastReceiver(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.IntentFilter.$allocate();
        ((api.android.content.IntentFilter) o0).$init();
        o1 = "android.intent.action.TIME_SET";
        ((api.android.content.IntentFilter) o0).addAction(o1);
        o1 = "android.intent.action.TIMEZONE_CHANGED";
        ((api.android.content.IntentFilter) o0).addAction(o1);
        o1 = "android.intent.action.TIME_TICK";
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
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoTimeNightModeManager) self).mTwilightManager;
                    i0 = ((api.androidx.appcompat.app.TwilightManager) o0).isNight();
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
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoTimeNightModeManager) self).this$0;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) o0).applyDayNight();
        return;
    }
}
