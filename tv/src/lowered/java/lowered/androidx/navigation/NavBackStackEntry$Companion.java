package lowered.androidx.navigation;

/** androidx.navigation.NavBackStackEntry$Companion */
public final class NavBackStackEntry$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavBackStackEntry$Companion) self).$init();
        return;
    }

    /** create$default(Landroidx/navigation/NavBackStackEntry$Companion;Landroid/content/Context;Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/lifecycle/Lifecycle$State;Landroidx/navigation/NavViewModelStoreProvider;Ljava/lang/String;Landroid/os/Bundle;ILjava/lang/Object;)Landroidx/navigation/NavBackStackEntry; */
    public static Object create$default(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, int arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg9 & 4;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o5 = o1;
                    block = 3; continue;
                case 2:
                    o5 = arg4;
                case 3:
                    i0 = arg9 & 8;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    o6 = o0;
                    block = 6; continue;
                case 5:
                    o6 = arg5;
                case 6:
                    i0 = arg9 & 16;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o7 = o1;
                    block = 9; continue;
                case 8:
                    o7 = arg6;
                case 9:
                    i0 = arg9 & 32;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = api.java.util.UUID.randomUUID();
                    o0 = ((api.java.util.UUID) o0).$toString();
                    o2 = "randomUUID().toString()";
                    api.kotlin.jvm.internal.p.e(o0, o2);
                    o8 = o0;
                    block = 12; continue;
                case 11:
                    o8 = arg7;
                case 12:
                    i0 = arg9 & 64;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o9 = o1;
                    block = 15; continue;
                case 14:
                    o9 = arg8;
                case 15:
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    o0 = ((api.androidx.navigation.NavBackStackEntry$Companion) o2).create(o3, o4, o5, o6, o7, o8, o9);
                    return o0;
            }
        }
    }

    /** create(Landroid/content/Context;Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/lifecycle/Lifecycle$State;Landroidx/navigation/NavViewModelStoreProvider;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/NavBackStackEntry; */
    public static Object create(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i9 = 0;
        o0 = "destination";
        o3 = arg2;
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "hostLifecycleState";
        o5 = arg4;
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "id";
        o7 = arg6;
        api.kotlin.jvm.internal.p.f(o7, o0);
        o0 = api.androidx.navigation.NavBackStackEntry.$allocate();
        i9 = 0;
        o9 = null;
        o1 = o0;
        o2 = arg1;
        o4 = arg3;
        o6 = arg5;
        o8 = arg7;
        ((api.androidx.navigation.NavBackStackEntry) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9);
        return o0;
    }
}
