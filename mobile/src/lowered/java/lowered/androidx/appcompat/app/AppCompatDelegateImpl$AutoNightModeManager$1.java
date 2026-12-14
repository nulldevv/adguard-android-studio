package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager$1 */
public final class AppCompatDelegateImpl$AutoNightModeManager$1 {
    /** Landroidx/appcompat/app/AppCompatDelegateImpl$AutoNightModeManager; */
    public Object this$1;

    /** <init>(Landroidx/appcompat/app/AppCompatDelegateImpl$AutoNightModeManager;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager$1) self).this$1 = arg1;
        ((api.android.content.BroadcastReceiver) self).$init();
        return;
    }

    /** onReceive(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void onReceive(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager$1) self).this$1;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) arg1).onChange();
        return;
    }
}
