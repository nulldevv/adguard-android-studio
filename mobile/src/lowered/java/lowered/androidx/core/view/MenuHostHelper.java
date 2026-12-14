package lowered.androidx.core.view;

/** androidx.core.view.MenuHostHelper */
public final class MenuHostHelper {
    /** Ljava/util/concurrent/CopyOnWriteArrayList; */
    public Object mMenuProviders;
    /** Ljava/lang/Runnable; */
    public Object mOnInvalidateMenuCallback;
    /** Ljava/util/Map; */
    public Object mProviderToLifecycleContainers;

    /** <init>(Ljava/lang/Runnable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
        ((api.androidx.core.view.MenuHostHelper) self).mMenuProviders = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.core.view.MenuHostHelper) self).mProviderToLifecycleContainers = o0;
        ((api.androidx.core.view.MenuHostHelper) self).mOnInvalidateMenuCallback = arg1;
        return;
    }

    /** a(Landroidx/core/view/MenuHostHelper;Landroidx/lifecycle/Lifecycle$State;Landroidx/core/view/MenuProvider;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.androidx.core.view.MenuHostHelper) arg1).lambda$addMenuProvider$1(arg2, arg3, arg4, arg5);
        return;
    }

    /** b(Landroidx/core/view/MenuHostHelper;Landroidx/core/view/MenuProvider;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.androidx.core.view.MenuHostHelper) arg1).lambda$addMenuProvider$0(arg2, arg3, arg4);
        return;
    }

    /** lambda$addMenuProvider$0(Landroidx/core/view/MenuProvider;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void lambda$addMenuProvider$0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
                    if (arg3 != arg2) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.view.MenuHostHelper) self).removeMenuProvider(arg1);
                case 2:
                    return;
            }
        }
    }

    /** lambda$addMenuProvider$1(Landroidx/lifecycle/Lifecycle$State;Landroidx/core/view/MenuProvider;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void lambda$addMenuProvider$1(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = api.androidx.lifecycle.Lifecycle$Event.upTo(arg1);
                    if (arg4 != arg3) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.view.MenuHostHelper) self).addMenuProvider(arg2);
                    block = 6; continue;
                case 2:
                    arg3 = api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
                    if (arg4 != arg3) { block = 4; continue; }
                case 3:
                    ((api.androidx.core.view.MenuHostHelper) self).removeMenuProvider(arg2);
                    block = 6; continue;
                case 4:
                    arg1 = api.androidx.lifecycle.Lifecycle$Event.downFrom(arg1);
                    if (arg4 != arg1) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.core.view.MenuHostHelper) self).mMenuProviders;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) arg1).remove(arg2);
                    arg1 = ((api.androidx.core.view.MenuHostHelper) self).mOnInvalidateMenuCallback;
                    ((api.java.lang.Runnable) arg1).run();
                case 6:
                    return;
            }
        }
    }

    /** addMenuProvider(Landroidx/core/view/MenuProvider;)V */
    public static void addMenuProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.MenuHostHelper) self).mMenuProviders;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).add(arg1);
        arg1 = ((api.androidx.core.view.MenuHostHelper) self).mOnInvalidateMenuCallback;
        ((api.java.lang.Runnable) arg1).run();
        return;
    }

    /** addMenuProvider(Landroidx/core/view/MenuProvider;Landroidx/lifecycle/LifecycleOwner;)V */
    public static void addMenuProvider$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.view.MenuHostHelper) self).addMenuProvider(arg1);
                    arg2 = ((api.androidx.lifecycle.LifecycleOwner) arg2).getLifecycle();
                    o0 = ((api.androidx.core.view.MenuHostHelper) self).mProviderToLifecycleContainers;
                    o0 = ((api.java.util.Map) o0).remove(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.view.MenuHostHelper$LifecycleContainer.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.view.MenuHostHelper$LifecycleContainer) o0).clearObservers();
                case 2:
                    o0 = api.androidx.core.view.v.$allocate();
                    ((api.androidx.core.view.v) o0).$init(self, arg1);
                    o1 = ((api.androidx.core.view.MenuHostHelper) self).mProviderToLifecycleContainers;
                    o2 = api.androidx.core.view.MenuHostHelper$LifecycleContainer.$allocate();
                    ((api.androidx.core.view.MenuHostHelper$LifecycleContainer) o2).$init(arg2, o0);
                    ((api.java.util.Map) o1).put(arg1, o2);
                    return;
            }
        }
    }

    /** addMenuProvider(Landroidx/core/view/MenuProvider;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;)V */
    public static void addMenuProvider$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.lifecycle.LifecycleOwner) arg2).getLifecycle();
                    o0 = ((api.androidx.core.view.MenuHostHelper) self).mProviderToLifecycleContainers;
                    o0 = ((api.java.util.Map) o0).remove(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.view.MenuHostHelper$LifecycleContainer.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.view.MenuHostHelper$LifecycleContainer) o0).clearObservers();
                case 2:
                    o0 = api.androidx.core.view.u.$allocate();
                    ((api.androidx.core.view.u) o0).$init(self, arg3, arg1);
                    arg3 = ((api.androidx.core.view.MenuHostHelper) self).mProviderToLifecycleContainers;
                    o1 = api.androidx.core.view.MenuHostHelper$LifecycleContainer.$allocate();
                    ((api.androidx.core.view.MenuHostHelper$LifecycleContainer) o1).$init(arg2, o0);
                    ((api.java.util.Map) arg3).put(arg1, o1);
                    return;
            }
        }
    }

    /** onCreateMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V */
    public static void onCreateMenu(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.MenuHostHelper) self).mMenuProviders;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.MenuProvider.class);
                    ((api.androidx.core.view.MenuProvider) o1).onCreateMenu(arg1, arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onMenuClosed(Landroid/view/Menu;)V */
    public static void onMenuClosed(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.MenuHostHelper) self).mMenuProviders;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.MenuProvider.class);
                    ((api.androidx.core.view.MenuProvider) o1).onMenuClosed(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onMenuItemSelected(Landroid/view/MenuItem;)Z */
    public static int onMenuItemSelected(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.MenuHostHelper) self).mMenuProviders;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.MenuProvider.class);
                    i1 = ((api.androidx.core.view.MenuProvider) o1).onMenuItemSelected(arg1);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** onPrepareMenu(Landroid/view/Menu;)V */
    public static void onPrepareMenu(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.MenuHostHelper) self).mMenuProviders;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.MenuProvider.class);
                    ((api.androidx.core.view.MenuProvider) o1).onPrepareMenu(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** removeMenuProvider(Landroidx/core/view/MenuProvider;)V */
    public static void removeMenuProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.MenuHostHelper) self).mMenuProviders;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).remove(arg1);
                    o0 = ((api.androidx.core.view.MenuHostHelper) self).mProviderToLifecycleContainers;
                    arg1 = ((api.java.util.Map) o0).remove(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.MenuHostHelper$LifecycleContainer.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.view.MenuHostHelper$LifecycleContainer) arg1).clearObservers();
                case 2:
                    arg1 = ((api.androidx.core.view.MenuHostHelper) self).mOnInvalidateMenuCallback;
                    ((api.java.lang.Runnable) arg1).run();
                    return;
            }
        }
    }
}
