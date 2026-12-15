package lowered.io.sentry.android.fragment;

/** FragmentLifecycleState.kt (io.sentry.android.fragment.a) */
public final class FragmentLifecycleState {
    /** [Lio/sentry/android/fragment/a; */
    public static Object[] $VALUES;
    /** Lio/sentry/android/fragment/a; */
    public static Object ATTACHED;
    /** Lio/sentry/android/fragment/a; */
    public static Object CREATED;
    /** Lio/sentry/android/fragment/a$a; */
    public static Object Companion;
    /** Lio/sentry/android/fragment/a; */
    public static Object DESTROYED;
    /** Lio/sentry/android/fragment/a; */
    public static Object DETACHED;
    /** Lio/sentry/android/fragment/a; */
    public static Object PAUSED;
    /** Lio/sentry/android/fragment/a; */
    public static Object RESUMED;
    /** Lio/sentry/android/fragment/a; */
    public static Object SAVE_INSTANCE_STATE;
    /** Lio/sentry/android/fragment/a; */
    public static Object STARTED;
    /** Lio/sentry/android/fragment/a; */
    public static Object STOPPED;
    /** Lio/sentry/android/fragment/a; */
    public static Object VIEW_CREATED;
    /** Lio/sentry/android/fragment/a; */
    public static Object VIEW_DESTROYED;
    /** Ljava/util/HashSet; */
    public static Object states;
    public String breadcrumbName;

    /** $values()[Lio/sentry/android/fragment/a; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        o0 = api.io.sentry.android.fragment.FragmentLifecycleState.ATTACHED;
        o1 = api.io.sentry.android.fragment.FragmentLifecycleState.SAVE_INSTANCE_STATE;
        o2 = api.io.sentry.android.fragment.FragmentLifecycleState.CREATED;
        o3 = api.io.sentry.android.fragment.FragmentLifecycleState.VIEW_CREATED;
        o4 = api.io.sentry.android.fragment.FragmentLifecycleState.STARTED;
        o5 = api.io.sentry.android.fragment.FragmentLifecycleState.RESUMED;
        o6 = api.io.sentry.android.fragment.FragmentLifecycleState.PAUSED;
        o7 = api.io.sentry.android.fragment.FragmentLifecycleState.STOPPED;
        o8 = api.io.sentry.android.fragment.FragmentLifecycleState.VIEW_DESTROYED;
        o9 = api.io.sentry.android.fragment.FragmentLifecycleState.DESTROYED;
        o10 = api.io.sentry.android.fragment.FragmentLifecycleState.DETACHED;
        o0 = new api.io.sentry.android.fragment.FragmentLifecycleState[] {(api.io.sentry.android.fragment.FragmentLifecycleState) o0, (api.io.sentry.android.fragment.FragmentLifecycleState) o1, (api.io.sentry.android.fragment.FragmentLifecycleState) o2, (api.io.sentry.android.fragment.FragmentLifecycleState) o3, (api.io.sentry.android.fragment.FragmentLifecycleState) o4, (api.io.sentry.android.fragment.FragmentLifecycleState) o5, (api.io.sentry.android.fragment.FragmentLifecycleState) o6, (api.io.sentry.android.fragment.FragmentLifecycleState) o7, (api.io.sentry.android.fragment.FragmentLifecycleState) o8, (api.io.sentry.android.fragment.FragmentLifecycleState) o9, (api.io.sentry.android.fragment.FragmentLifecycleState) o10};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        o0 = api.io.sentry.android.fragment.FragmentLifecycleState.$allocate();
        i1 = 0;
        o1 = null;
        o2 = "attached";
        o3 = "ATTACHED";
        ((api.io.sentry.android.fragment.FragmentLifecycleState) o0).$init(o3, i1, o2);
        api.io.sentry.android.fragment.FragmentLifecycleState.ATTACHED = o0;
        o1 = api.io.sentry.android.fragment.FragmentLifecycleState.$allocate();
        i2 = 1;
        o3 = "save instance state";
        o4 = "SAVE_INSTANCE_STATE";
        ((api.io.sentry.android.fragment.FragmentLifecycleState) o1).$init(o4, i2, o3);
        api.io.sentry.android.fragment.FragmentLifecycleState.SAVE_INSTANCE_STATE = o1;
        o2 = api.io.sentry.android.fragment.FragmentLifecycleState.$allocate();
        i3 = 2;
        o4 = "created";
        o5 = "CREATED";
        ((api.io.sentry.android.fragment.FragmentLifecycleState) o2).$init(o5, i3, o4);
        api.io.sentry.android.fragment.FragmentLifecycleState.CREATED = o2;
        o3 = api.io.sentry.android.fragment.FragmentLifecycleState.$allocate();
        i4 = 3;
        o5 = "view created";
        o6 = "VIEW_CREATED";
        ((api.io.sentry.android.fragment.FragmentLifecycleState) o3).$init(o6, i4, o5);
        api.io.sentry.android.fragment.FragmentLifecycleState.VIEW_CREATED = o3;
        o4 = api.io.sentry.android.fragment.FragmentLifecycleState.$allocate();
        i5 = 4;
        o6 = "started";
        o7 = "STARTED";
        ((api.io.sentry.android.fragment.FragmentLifecycleState) o4).$init(o7, i5, o6);
        api.io.sentry.android.fragment.FragmentLifecycleState.STARTED = o4;
        o5 = api.io.sentry.android.fragment.FragmentLifecycleState.$allocate();
        i6 = 5;
        o7 = "resumed";
        o8 = "RESUMED";
        ((api.io.sentry.android.fragment.FragmentLifecycleState) o5).$init(o8, i6, o7);
        api.io.sentry.android.fragment.FragmentLifecycleState.RESUMED = o5;
        o6 = api.io.sentry.android.fragment.FragmentLifecycleState.$allocate();
        i7 = 6;
        o8 = "paused";
        o9 = "PAUSED";
        ((api.io.sentry.android.fragment.FragmentLifecycleState) o6).$init(o9, i7, o8);
        api.io.sentry.android.fragment.FragmentLifecycleState.PAUSED = o6;
        o7 = api.io.sentry.android.fragment.FragmentLifecycleState.$allocate();
        i8 = 7;
        o9 = "stopped";
        o10 = "STOPPED";
        ((api.io.sentry.android.fragment.FragmentLifecycleState) o7).$init(o10, i8, o9);
        api.io.sentry.android.fragment.FragmentLifecycleState.STOPPED = o7;
        o8 = api.io.sentry.android.fragment.FragmentLifecycleState.$allocate();
        i9 = 8;
        o10 = "view destroyed";
        o11 = "VIEW_DESTROYED";
        ((api.io.sentry.android.fragment.FragmentLifecycleState) o8).$init(o11, i9, o10);
        api.io.sentry.android.fragment.FragmentLifecycleState.VIEW_DESTROYED = o8;
        o9 = api.io.sentry.android.fragment.FragmentLifecycleState.$allocate();
        i10 = 9;
        o11 = "destroyed";
        o12 = "DESTROYED";
        ((api.io.sentry.android.fragment.FragmentLifecycleState) o9).$init(o12, i10, o11);
        api.io.sentry.android.fragment.FragmentLifecycleState.DESTROYED = o9;
        o10 = api.io.sentry.android.fragment.FragmentLifecycleState.$allocate();
        i11 = 10;
        o12 = "detached";
        o13 = "DETACHED";
        ((api.io.sentry.android.fragment.FragmentLifecycleState) o10).$init(o13, i11, o12);
        api.io.sentry.android.fragment.FragmentLifecycleState.DETACHED = o10;
        o11 = api.io.sentry.android.fragment.FragmentLifecycleState.$values();
        api.io.sentry.android.fragment.FragmentLifecycleState.$VALUES = o11;
        o11 = api.io.sentry.android.fragment.FragmentLifecycleState$a.$allocate();
        i12 = 0;
        o12 = null;
        ((api.io.sentry.android.fragment.FragmentLifecycleState$a) o11).$init(o12);
        api.io.sentry.android.fragment.FragmentLifecycleState.Companion = o11;
        o11 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o11).$init();
        ((api.java.util.HashSet) o11).add(o0);
        ((api.java.util.HashSet) o11).add(o1);
        ((api.java.util.HashSet) o11).add(o2);
        ((api.java.util.HashSet) o11).add(o3);
        ((api.java.util.HashSet) o11).add(o4);
        ((api.java.util.HashSet) o11).add(o5);
        ((api.java.util.HashSet) o11).add(o6);
        ((api.java.util.HashSet) o11).add(o7);
        ((api.java.util.HashSet) o11).add(o8);
        ((api.java.util.HashSet) o11).add(o9);
        ((api.java.util.HashSet) o11).add(o10);
        api.io.sentry.android.fragment.FragmentLifecycleState.states = o11;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.io.sentry.android.fragment.FragmentLifecycleState) self).breadcrumbName = arg3;
        return;
    }

    /** access$getStates$cp()Ljava/util/HashSet; */
    public static Object access$getStates$cp() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.fragment.FragmentLifecycleState.states;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lio/sentry/android/fragment/a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.fragment.FragmentLifecycleState.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.fragment.FragmentLifecycleState.class);
        return arg1;
    }

    /** values()[Lio/sentry/android/fragment/a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.fragment.FragmentLifecycleState.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.android.fragment.FragmentLifecycleState[].class);
        return o0;
    }

    /** getBreadcrumbName$sentry_android_fragment_release()Ljava/lang/String; */
    public static Object getBreadcrumbName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.fragment.FragmentLifecycleState) self).breadcrumbName;
        return o0;
    }
}
