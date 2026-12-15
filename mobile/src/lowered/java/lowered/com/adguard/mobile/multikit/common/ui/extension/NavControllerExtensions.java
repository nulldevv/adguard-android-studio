package lowered.com.adguard.mobile.multikit.common.ui.extension;

/** NavControllerExtensions.kt (com.adguard.mobile.multikit.common.ui.extension.k) */
public final class NavControllerExtensions {
    /** LC3/a; */
    public static Object LOG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = "extension.NavControllerExtensions";
        o1 = ((api.C3.LoggerFactory) o1).a(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.extension.NavControllerExtensions.LOG = o0;
        return;
    }

    /** a(Landroidx/navigation/NavController;)Landroidx/navigation/NavGraph; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                case 1:
                    try {
                        arg1 = ((api.androidx.navigation.NavController) arg1).getGraph();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.NavControllerExtensions.LOG;
                    o1 = "Error while trying to get graph";
                    ((api.C3.AsyncLoggerDecorator) o0).error(o1, arg1);
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** b(Landroidx/navigation/NavController;Ljava/lang/Integer;Landroid/view/ViewGroup;)Ljava/lang/Integer; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "wrapper";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    arg3 = api.androidx.core.view.ViewGroupKt.getChildren(arg3);
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.NavControllerExtensions$a.e;
                    arg3 = api.M8.k.y(arg3, o0);
                    i0 = api.M8.k.l(arg3, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    try {
                        arg1 = ((api.androidx.navigation.NavController) arg1).getCurrentBackStack();
                        arg1 = ((api.S8.StateFlow$w) arg1).getValue();
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                        o0 = api.java.util.ArrayList.$allocate();
                        i1 = 10;
                        i1 = api.f7.q.x(arg1, i1);
                        ((api.java.util.ArrayList) o0).$init(i1);
                        arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 3:
                    try {
                        i1 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.java.util.Iterator) arg1).next();
                        o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                        o1 = ((api.androidx.navigation.NavBackStackEntry) o1).getDestination();
                        i1 = ((api.androidx.navigation.NavDestination) o1).getId();
                        o1 = api.java.lang.Integer.valueOf(i1);
                        ((api.java.util.Collection) o0).add(o1);
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    try {
                        arg1 = api.f7.q.K0(o0);
                        arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        i0 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i0 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.java.util.Iterator) arg1).next();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                        i0 = ((api.java.lang.Number) o0).intValue();
                        o1 = api.java.lang.Integer.valueOf(i0);
                        i1 = api.M8.k.l(arg3, o1);
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        arg1 = api.java.lang.Integer.valueOf(i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    return arg1;
                case 10:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 11:
                    return arg2;
            }
        }
    }
}
