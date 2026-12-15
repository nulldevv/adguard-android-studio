package lowered.androidx.appcompat.app;

/** AppCompatDelegateImpl.java (androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) */
public abstract class AppCompatDelegateImpl$AutoNightModeManager {
    /** Landroid/content/BroadcastReceiver; */
    public Object mReceiver;
    /** Landroidx/appcompat/app/AppCompatDelegateImpl; */
    public Object this$0;

    /** createIntentFilterForBroadcastReceiver()Landroid/content/IntentFilter; */
    public abstract Object createIntentFilterForBroadcastReceiver();

    /** getApplyableNightMode()I */
    public abstract int getApplyableNightMode();

    /** onChange()V */
    public abstract void onChange();

    /** <init>(Landroidx/appcompat/app/AppCompatDelegateImpl;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** cleanup()V */
    public static void cleanup(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) self).mReceiver;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    try {
                        o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) self).this$0;
                        o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) o1).mContext;
                        ((api.android.content.Context) o1).unregisterReceiver(o0);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) self).mReceiver = o0;
                case 3:
                    return;
            }
        }
    }

    /** isListening()Z */
    public static int isListening(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) self).mReceiver;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** setup()V */
    public static void setup(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) self).cleanup();
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) self).createIntentFilterForBroadcastReceiver();
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.android.content.IntentFilter) o0).countActions();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) self).mReceiver;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o1 = api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager$1.$allocate();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager$1) o1).$init(self);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) self).mReceiver = o1;
                case 5:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) self).this$0;
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) o1).mContext;
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) self).mReceiver;
                    ((api.android.content.Context) o1).registerReceiver(o2, o0);
                case 6:
                    return;
            }
        }
    }
}
