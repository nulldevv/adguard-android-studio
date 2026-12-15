package lowered.androidx.lifecycle;

/** Lifecycle.kt (androidx.lifecycle.Lifecycle$State) */
public final class Lifecycle$State {
    /** [Landroidx/lifecycle/Lifecycle$State; */
    public static Object[] $VALUES;
    /** Landroidx/lifecycle/Lifecycle$State; */
    public static Object CREATED;
    /** Landroidx/lifecycle/Lifecycle$State; */
    public static Object DESTROYED;
    /** Landroidx/lifecycle/Lifecycle$State; */
    public static Object INITIALIZED;
    /** Landroidx/lifecycle/Lifecycle$State; */
    public static Object RESUMED;
    /** Landroidx/lifecycle/Lifecycle$State; */
    public static Object STARTED;

    /** $values()[Landroidx/lifecycle/Lifecycle$State; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
        o1 = api.androidx.lifecycle.Lifecycle$State.INITIALIZED;
        o2 = api.androidx.lifecycle.Lifecycle$State.CREATED;
        o3 = api.androidx.lifecycle.Lifecycle$State.STARTED;
        o4 = api.androidx.lifecycle.Lifecycle$State.RESUMED;
        o0 = new api.androidx.lifecycle.Lifecycle$State[] {(api.androidx.lifecycle.Lifecycle$State) o0, (api.androidx.lifecycle.Lifecycle$State) o1, (api.androidx.lifecycle.Lifecycle$State) o2, (api.androidx.lifecycle.Lifecycle$State) o3, (api.androidx.lifecycle.Lifecycle$State) o4};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.androidx.lifecycle.Lifecycle$State.$allocate();
        o1 = "DESTROYED";
        i2 = 0;
        o2 = null;
        ((api.androidx.lifecycle.Lifecycle$State) o0).$init(o1, i2);
        api.androidx.lifecycle.Lifecycle$State.DESTROYED = o0;
        o0 = api.androidx.lifecycle.Lifecycle$State.$allocate();
        o1 = "INITIALIZED";
        i2 = 1;
        ((api.androidx.lifecycle.Lifecycle$State) o0).$init(o1, i2);
        api.androidx.lifecycle.Lifecycle$State.INITIALIZED = o0;
        o0 = api.androidx.lifecycle.Lifecycle$State.$allocate();
        o1 = "CREATED";
        i2 = 2;
        ((api.androidx.lifecycle.Lifecycle$State) o0).$init(o1, i2);
        api.androidx.lifecycle.Lifecycle$State.CREATED = o0;
        o0 = api.androidx.lifecycle.Lifecycle$State.$allocate();
        o1 = "STARTED";
        i2 = 3;
        ((api.androidx.lifecycle.Lifecycle$State) o0).$init(o1, i2);
        api.androidx.lifecycle.Lifecycle$State.STARTED = o0;
        o0 = api.androidx.lifecycle.Lifecycle$State.$allocate();
        o1 = "RESUMED";
        i2 = 4;
        ((api.androidx.lifecycle.Lifecycle$State) o0).$init(o1, i2);
        api.androidx.lifecycle.Lifecycle$State.RESUMED = o0;
        o0 = api.androidx.lifecycle.Lifecycle$State.$values();
        api.androidx.lifecycle.Lifecycle$State.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Landroidx/lifecycle/Lifecycle$State; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.Lifecycle$State.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.Lifecycle$State.class);
        return arg1;
    }

    /** values()[Landroidx/lifecycle/Lifecycle$State; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.Lifecycle$State.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.Lifecycle$State[].class);
        return o0;
    }

    /** isAtLeast(Landroidx/lifecycle/Lifecycle$State;)Z */
    public static int isAtLeast(Object self, Object state) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.g(state, o0);
                    iA1 = ((api.java.lang.Enum) self).compareTo(state);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    state = null;
                case 3:
                    return iA1;
            }
        }
    }
}
