package lowered.com.adguard.mobile.multikit.common.navigation;

/** com.adguard.mobile.multikit.common.navigation.FragmentTechnology$coveredStackOf$3 */
public final class FragmentTechnology$coveredStackOf$3 {
    /** Lcom/adguard/mobile/multikit/common/navigation/a; */
    public Object e;

    /** a(Landroidx/lifecycle/LifecycleOwner;Z)V */
    public static void a(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
                    ((api.androidx.lifecycle.Lifecycle) arg1).removeObserver(self);
                    arg1 = ((api.com.adguard.mobile.multikit.common.navigation.FragmentTechnology$coveredStackOf$3) self).e;
                    api.com.adguard.mobile.multikit.common.navigation.a.a(arg1);
                    arg1 = ((api.com.adguard.mobile.multikit.common.navigation.FragmentTechnology$coveredStackOf$3) self).e;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.navigation.a.b(arg1, o0);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    throw (Throwable) o0;
            }
        }
    }

    /** onDestroy(Landroidx/lifecycle/LifecycleOwner;)V */
    public static void onDestroy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "owner";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.navigation.FragmentTechnology$coveredStackOf$3) self).a(arg1, i0);
        return;
    }

    /** onResume(Landroidx/lifecycle/LifecycleOwner;)V */
    public static void onResume(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "owner";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = 1;
        ((api.com.adguard.mobile.multikit.common.navigation.FragmentTechnology$coveredStackOf$3) self).a(arg1, i0);
        return;
    }
}
