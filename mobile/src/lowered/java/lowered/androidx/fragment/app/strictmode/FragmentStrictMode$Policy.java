package lowered.androidx.fragment.app.strictmode;

/** FragmentStrictMode.kt (androidx.fragment.app.strictmode.FragmentStrictMode$Policy) */
public final class FragmentStrictMode$Policy {
    /** Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy$Companion; */
    public static Object Companion;
    /** Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy; */
    public static Object LAX;
    /** Ljava/util/Set; */
    public Object flags;
    /** Landroidx/fragment/app/strictmode/FragmentStrictMode$OnViolationListener; */
    public Object listener;
    /** Ljava/util/Map; */
    public Object mAllowedViolations;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy$Companion) o0).$init(o1);
        api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy.Companion = o0;
        o0 = api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy.$allocate();
        o2 = api.f7.V.d();
        o3 = api.f7.L.h();
        ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) o0).$init(o2, o1, o3);
        api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy.LAX = o0;
        return;
    }

    /** <init>(Ljava/util/Set;Landroidx/fragment/app/strictmode/FragmentStrictMode$OnViolationListener;Ljava/util/Map;)V */
    public static void initialize(Object self, Object flags, Object listener, Object allowedViolations) throws Throwable {
        Object o0 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "flags";
                    api.kotlin.jvm.internal.Intrinsics.g(flags, o0);
                    o0 = "allowedViolations";
                    api.kotlin.jvm.internal.Intrinsics.g(allowedViolations, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) self).flags = flags;
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) self).listener = listener;
                    flags = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) flags).$init();
                    listener = ((api.java.util.Map) allowedViolations).entrySet();
                    listener = ((api.java.util.Set) listener).iterator();
                case 1:
                    iA3 = ((api.java.util.Iterator) listener).hasNext();
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    allowedViolations = ((api.java.util.Iterator) listener).next();
                    allowedViolations = bridge.Runtime.cast(allowedViolations, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) allowedViolations).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    allowedViolations = ((api.java.util.Map$Entry) allowedViolations).getValue();
                    allowedViolations = bridge.Runtime.cast(allowedViolations, api.java.util.Set.class);
                    ((api.java.util.Map) flags).put(o0, allowedViolations);
                    block = 1; continue;
                case 3:
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) self).mAllowedViolations = flags;
                    return;
            }
        }
    }

    /** getFlags$fragment_release()Ljava/util/Set; */
    public static Object getFlags(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) self).flags;
        return o0;
    }

    /** getListener$fragment_release()Landroidx/fragment/app/strictmode/FragmentStrictMode$OnViolationListener; */
    public static Object getListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) self).listener;
        return o0;
    }

    /** getMAllowedViolations$fragment_release()Ljava/util/Map; */
    public static Object getMAllowedViolations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) self).mAllowedViolations;
        return o0;
    }
}
