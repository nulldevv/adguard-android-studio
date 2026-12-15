package lowered.androidx.navigation;

/** NavController.kt (androidx.navigation.NavController$handleDeepLink$2) */
public final class NavController$handleDeepLink$2 {
    /** Landroidx/navigation/NavDestination; */
    public Object $node;
    /** Landroidx/navigation/NavController; */
    public Object this$0;

    /** <init>(Landroidx/navigation/NavDestination;Landroidx/navigation/NavController;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.navigation.NavController$handleDeepLink$2) self).$node = arg1;
        ((api.androidx.navigation.NavController$handleDeepLink$2) self).this$0 = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.androidx.navigation.NavOptionsBuilder.class);
        ((api.androidx.navigation.NavController$handleDeepLink$2) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Landroidx/navigation/NavOptionsBuilder;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$navOptions";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.androidx.navigation.NavController$handleDeepLink$2$1.INSTANCE;
                    ((api.androidx.navigation.NavOptionsBuilder) arg1).anim(o0);
                    o0 = ((api.androidx.navigation.NavController$handleDeepLink$2) self).$node;
                    i1 = (o0 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 1:
                    o1 = api.androidx.navigation.NavDestination.Companion;
                    o0 = ((api.androidx.navigation.NavDestination$Companion) o1).getHierarchy(o0);
                    o1 = ((api.androidx.navigation.NavController$handleDeepLink$2) self).this$0;
                    o0 = ((api.U7.Sequence) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavDestination.class);
                    o3 = ((api.androidx.navigation.NavController) o1).getCurrentDestination();
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o3 = ((api.androidx.navigation.NavDestination) o3).getParent();
                    block = 6; continue;
                case 5:
                    i3 = 0;
                    o3 = null;
                case 6:
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i2 == 0) { block = 2; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    i0 = api.androidx.navigation.NavController.access$getDeepLinkSaveState$cp();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.androidx.navigation.NavGraph.Companion;
                    o1 = ((api.androidx.navigation.NavController$handleDeepLink$2) self).this$0;
                    o1 = ((api.androidx.navigation.NavController) o1).getGraph();
                    o0 = ((api.androidx.navigation.NavGraph$Companion) o0).findStartDestination(o1);
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    o1 = api.androidx.navigation.NavController$handleDeepLink$2$2.INSTANCE;
                    ((api.androidx.navigation.NavOptionsBuilder) arg1).popUpTo(i0, o1);
                case 10:
                    return;
            }
        }
    }
}
