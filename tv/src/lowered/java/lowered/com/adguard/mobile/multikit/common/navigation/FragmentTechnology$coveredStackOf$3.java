package lowered.com.adguard.mobile.multikit.common.navigation;

/** FragmentTechnology.kt (com.adguard.mobile.multikit.common.navigation.FragmentTechnology$coveredStackOf$3) */
public final class FragmentTechnology$coveredStackOf$3 {
    /** Lcom/adguard/mobile/multikit/common/navigation/a; */
    public Object e;

    /** a(Landroidx/lifecycle/LifecycleOwner;Z)V */
    public static void a(Object self, Object owner, int bringBack) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    owner = ((api.androidx.lifecycle.LifecycleOwner) owner).getLifecycle();
                    ((api.androidx.lifecycle.Lifecycle) owner).removeObserver(self);
                    owner = ((api.com.adguard.mobile.multikit.common.navigation.FragmentTechnology$coveredStackOf$3) self).e;
                    api.com.adguard.mobile.multikit.common.navigation.FragmentTechnology.a(owner);
                    owner = ((api.com.adguard.mobile.multikit.common.navigation.FragmentTechnology$coveredStackOf$3) self).e;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.navigation.FragmentTechnology.b(owner, o0);
                    if (bringBack != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    throw (Throwable) o0;
            }
        }
    }

    /** onDestroy(Landroidx/lifecycle/LifecycleOwner;)V */
    public static void onDestroy(Object self, Object owner) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "owner";
        api.kotlin.jvm.internal.Intrinsics.f(owner, o0);
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.navigation.FragmentTechnology$coveredStackOf$3) self).a(owner, i0);
        return;
    }

    /** onResume(Landroidx/lifecycle/LifecycleOwner;)V */
    public static void onResume(Object self, Object owner) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "owner";
        api.kotlin.jvm.internal.Intrinsics.f(owner, o0);
        i0 = 1;
        ((api.com.adguard.mobile.multikit.common.navigation.FragmentTechnology$coveredStackOf$3) self).a(owner, i0);
        return;
    }
}
