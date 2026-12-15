package lowered.androidx.preference;

/** PreferenceGroup.java (androidx.preference.PreferenceGroup$1) */
public final class PreferenceGroup$1 {
    /** Landroidx/preference/PreferenceGroup; */
    public Object this$0;

    /** <init>(Landroidx/preference/PreferenceGroup;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.PreferenceGroup$1) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.preference.PreferenceGroup$1) self).this$0;
                        o0 = ((api.androidx.preference.PreferenceGroup) o0).mIdRecycleCache;
                        ((api.androidx.collection.SimpleArrayMap) o0).clear();
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o0;
            }
        }
    }
}
