package lowered.androidx.lifecycle;

/** Lifecycle.kt (androidx.lifecycle.Lifecycle$Event) */
public final class Lifecycle$Event {
    /** [Landroidx/lifecycle/Lifecycle$Event; */
    public static Object[] $VALUES;
    /** Landroidx/lifecycle/Lifecycle$Event$Companion; */
    public static Object Companion;
    /** Landroidx/lifecycle/Lifecycle$Event; */
    public static Object ON_ANY;
    /** Landroidx/lifecycle/Lifecycle$Event; */
    public static Object ON_CREATE;
    /** Landroidx/lifecycle/Lifecycle$Event; */
    public static Object ON_DESTROY;
    /** Landroidx/lifecycle/Lifecycle$Event; */
    public static Object ON_PAUSE;
    /** Landroidx/lifecycle/Lifecycle$Event; */
    public static Object ON_RESUME;
    /** Landroidx/lifecycle/Lifecycle$Event; */
    public static Object ON_START;
    /** Landroidx/lifecycle/Lifecycle$Event; */
    public static Object ON_STOP;

    /** $values()[Landroidx/lifecycle/Lifecycle$Event; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_CREATE;
        o1 = api.androidx.lifecycle.Lifecycle$Event.ON_START;
        o2 = api.androidx.lifecycle.Lifecycle$Event.ON_RESUME;
        o3 = api.androidx.lifecycle.Lifecycle$Event.ON_PAUSE;
        o4 = api.androidx.lifecycle.Lifecycle$Event.ON_STOP;
        o5 = api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
        o6 = api.androidx.lifecycle.Lifecycle$Event.ON_ANY;
        o0 = new api.androidx.lifecycle.Lifecycle$Event[] {(api.androidx.lifecycle.Lifecycle$Event) o0, (api.androidx.lifecycle.Lifecycle$Event) o1, (api.androidx.lifecycle.Lifecycle$Event) o2, (api.androidx.lifecycle.Lifecycle$Event) o3, (api.androidx.lifecycle.Lifecycle$Event) o4, (api.androidx.lifecycle.Lifecycle$Event) o5, (api.androidx.lifecycle.Lifecycle$Event) o6};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.androidx.lifecycle.Lifecycle$Event.$allocate();
        o1 = "ON_CREATE";
        i2 = 0;
        o2 = null;
        ((api.androidx.lifecycle.Lifecycle$Event) o0).$init(o1, i2);
        api.androidx.lifecycle.Lifecycle$Event.ON_CREATE = o0;
        o0 = api.androidx.lifecycle.Lifecycle$Event.$allocate();
        o1 = "ON_START";
        i2 = 1;
        ((api.androidx.lifecycle.Lifecycle$Event) o0).$init(o1, i2);
        api.androidx.lifecycle.Lifecycle$Event.ON_START = o0;
        o0 = api.androidx.lifecycle.Lifecycle$Event.$allocate();
        o1 = "ON_RESUME";
        i2 = 2;
        ((api.androidx.lifecycle.Lifecycle$Event) o0).$init(o1, i2);
        api.androidx.lifecycle.Lifecycle$Event.ON_RESUME = o0;
        o0 = api.androidx.lifecycle.Lifecycle$Event.$allocate();
        o1 = "ON_PAUSE";
        i2 = 3;
        ((api.androidx.lifecycle.Lifecycle$Event) o0).$init(o1, i2);
        api.androidx.lifecycle.Lifecycle$Event.ON_PAUSE = o0;
        o0 = api.androidx.lifecycle.Lifecycle$Event.$allocate();
        o1 = "ON_STOP";
        i2 = 4;
        ((api.androidx.lifecycle.Lifecycle$Event) o0).$init(o1, i2);
        api.androidx.lifecycle.Lifecycle$Event.ON_STOP = o0;
        o0 = api.androidx.lifecycle.Lifecycle$Event.$allocate();
        o1 = "ON_DESTROY";
        i2 = 5;
        ((api.androidx.lifecycle.Lifecycle$Event) o0).$init(o1, i2);
        api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY = o0;
        o0 = api.androidx.lifecycle.Lifecycle$Event.$allocate();
        o1 = "ON_ANY";
        i2 = 6;
        ((api.androidx.lifecycle.Lifecycle$Event) o0).$init(o1, i2);
        api.androidx.lifecycle.Lifecycle$Event.ON_ANY = o0;
        o0 = api.androidx.lifecycle.Lifecycle$Event.$values();
        api.androidx.lifecycle.Lifecycle$Event.$VALUES = o0;
        o0 = api.androidx.lifecycle.Lifecycle$Event$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.lifecycle.Lifecycle$Event$Companion) o0).$init(o1);
        api.androidx.lifecycle.Lifecycle$Event.Companion = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** downFrom(Landroidx/lifecycle/Lifecycle$State;)Landroidx/lifecycle/Lifecycle$Event; */
    public static Object downFrom(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.Lifecycle$Event.Companion;
        arg1 = ((api.androidx.lifecycle.Lifecycle$Event$Companion) o0).downFrom(arg1);
        return arg1;
    }

    /** downTo(Landroidx/lifecycle/Lifecycle$State;)Landroidx/lifecycle/Lifecycle$Event; */
    public static Object downTo(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.Lifecycle$Event.Companion;
        arg1 = ((api.androidx.lifecycle.Lifecycle$Event$Companion) o0).downTo(arg1);
        return arg1;
    }

    /** upFrom(Landroidx/lifecycle/Lifecycle$State;)Landroidx/lifecycle/Lifecycle$Event; */
    public static Object upFrom(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.Lifecycle$Event.Companion;
        arg1 = ((api.androidx.lifecycle.Lifecycle$Event$Companion) o0).upFrom(arg1);
        return arg1;
    }

    /** upTo(Landroidx/lifecycle/Lifecycle$State;)Landroidx/lifecycle/Lifecycle$Event; */
    public static Object upTo(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.Lifecycle$Event.Companion;
        arg1 = ((api.androidx.lifecycle.Lifecycle$Event$Companion) o0).upTo(arg1);
        return arg1;
    }

    /** valueOf(Ljava/lang/String;)Landroidx/lifecycle/Lifecycle$Event; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.Lifecycle$Event.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.Lifecycle$Event.class);
        return arg1;
    }

    /** values()[Landroidx/lifecycle/Lifecycle$Event; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.Lifecycle$Event.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.Lifecycle$Event[].class);
        return o0;
    }

    /** getTargetState()Landroidx/lifecycle/Lifecycle$State; */
    public static Object getTargetState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.lifecycle.Lifecycle$Event$WhenMappings.$EnumSwitchMapping$0;
                    i1 = ((api.java.lang.Enum) self).ordinal();
                    i0 = ((int[]) o0)[i1];
                    switch (i0) {
                        case 1: block = 5; continue;
                        case 2: block = 5; continue;
                        case 3: block = 4; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " has no target state";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 2:
                    o0 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    return o0;
                case 3:
                    o0 = api.androidx.lifecycle.Lifecycle$State.RESUMED;
                    return o0;
                case 4:
                    o0 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    return o0;
                case 5:
                    o0 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    return o0;
            }
        }
    }
}
