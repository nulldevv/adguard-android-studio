package lowered.androidx.savedstate;

/** androidx.savedstate.Recreator */
public final class Recreator {
    public static final String CLASSES_KEY = "classes_to_restore";
    public static final String COMPONENT_KEY = "androidx.savedstate.Restarter";
    /** Landroidx/savedstate/Recreator$Companion; */
    public static Object Companion;
    /** Landroidx/savedstate/SavedStateRegistryOwner; */
    public Object owner;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.savedstate.Recreator$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.savedstate.Recreator$Companion) o0).$init(o1);
        api.androidx.savedstate.Recreator.Companion = o0;
        return;
    }

    /** <init>(Landroidx/savedstate/SavedStateRegistryOwner;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "owner";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.savedstate.Recreator) self).owner = arg1;
        return;
    }

    /** reflectiveNew(Ljava/lang/String;)V */
    public static void reflectiveNew(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Class ";
                case 1:
                    try {
                        o1 = api.androidx.savedstate.Recreator.class;
                        o1 = ((api.java.lang.Class) o1).getClassLoader();
                        i2 = 0;
                        o2 = null;
                        o1 = api.java.lang.Class.forName(arg1, i2, o1);
                        o2 = api.androidx.savedstate.SavedStateRegistry$AutoRecreated.class;
                        o1 = ((api.java.lang.Class) o1).asSubclass(o2);
                        o2 = "{\n                Class.\u2026class.java)\n            }";
                        api.kotlin.jvm.internal.p.f(o1, o2);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    try {
                        o0 = ((api.java.lang.Class) o1).getDeclaredConstructor(o2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    i1 = 1;
                    ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                case 5:
                    try {
                        o0 = ((api.java.lang.reflect.Constructor) o0).newInstance(o2);
                        o1 = "{\n                constr\u2026wInstance()\n            }";
                        api.kotlin.jvm.internal.p.f(o0, o1);
                        o0 = bridge.Runtime.cast(o0, api.androidx.savedstate.SavedStateRegistry$AutoRecreated.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    arg1 = ((api.androidx.savedstate.Recreator) self).owner;
                    ((api.androidx.savedstate.SavedStateRegistry$AutoRecreated) o0).onRecreated(arg1);
                    return;
                case 7:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to instantiate ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(arg1, o0);
                    throw (Throwable) o1;
                case 8:
                    arg1 = caughtError;
                    o2 = api.java.lang.IllegalStateException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.Class) o1).getSimpleName();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = " must have default constructor in order to be automatically recreated";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.IllegalStateException) o2).$init(o0, arg1);
                    throw (Throwable) o2;
                case 9:
                    o1 = caughtError;
                    o2 = api.java.lang.RuntimeException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = " wasn\'t found";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.RuntimeException) o2).$init(arg1, o1);
                    throw (Throwable) o2;
            }
        }
    }

    /** onStateChanged(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void onStateChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.androidx.lifecycle.Lifecycle$Event.ON_CREATE;
                    if (arg2 != o0) { block = 9; continue; }
                case 1:
                    arg1 = ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
                    ((api.androidx.lifecycle.Lifecycle) arg1).removeObserver(self);
                    arg1 = ((api.androidx.savedstate.Recreator) self).owner;
                    arg1 = ((api.androidx.savedstate.SavedStateRegistryOwner) arg1).getSavedStateRegistry();
                    arg2 = "androidx.savedstate.Restarter";
                    arg1 = ((api.androidx.savedstate.SavedStateRegistry) arg1).consumeRestoredStateForKey(arg2);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg2 = "classes_to_restore";
                    arg1 = ((api.android.os.Bundle) arg1).getStringArrayList(arg2);
                    if (arg1 == null) { block = 8; continue; }
                case 4:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 5:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    ((api.androidx.savedstate.Recreator) self).reflectiveNew(arg2);
                    block = 5; continue;
                case 7:
                    return;
                case 8:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.java.lang.AssertionError.$allocate();
                    arg2 = "Next event must be ON_CREATE";
                    ((api.java.lang.AssertionError) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
