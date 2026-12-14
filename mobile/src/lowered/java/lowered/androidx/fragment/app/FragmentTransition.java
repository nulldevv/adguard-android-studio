package lowered.androidx.fragment.app;

/** androidx.fragment.app.FragmentTransition */
public final class FragmentTransition {
    /** Landroidx/fragment/app/FragmentTransition; */
    public static Object INSTANCE;
    /** Landroidx/fragment/app/FragmentTransitionImpl; */
    public static Object PLATFORM_IMPL;
    /** Landroidx/fragment/app/FragmentTransitionImpl; */
    public static Object SUPPORT_IMPL;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.fragment.app.FragmentTransition.$allocate();
        ((api.androidx.fragment.app.FragmentTransition) o0).$init();
        api.androidx.fragment.app.FragmentTransition.INSTANCE = o0;
        o1 = api.androidx.fragment.app.FragmentTransitionCompat21.$allocate();
        ((api.androidx.fragment.app.FragmentTransitionCompat21) o1).$init();
        api.androidx.fragment.app.FragmentTransition.PLATFORM_IMPL = o1;
        o0 = ((api.androidx.fragment.app.FragmentTransition) o0).resolveSupportImpl();
        api.androidx.fragment.app.FragmentTransition.SUPPORT_IMPL = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** callSharedElementStartEnd(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;ZLandroidx/collection/ArrayMap;Z)V */
    public static void callSharedElementStartEnd(Object arg1, Object arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "inFragment";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "outFragment";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "sharedElements";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.Fragment) arg2).getEnterTransitionCallback();
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getEnterTransitionCallback();
                case 3:
                    if (arg1 == null) { block = 13; continue; }
                case 4:
                    arg2 = api.java.util.ArrayList.$allocate();
                    arg3 = ((api.java.util.Map) arg4).size();
                    ((api.java.util.ArrayList) arg2).$init(arg3);
                    oA2 = ((api.java.util.Map) arg4).entrySet();
                    oA2 = ((api.java.util.Set) oA2).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) oA2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    ((api.java.util.Collection) arg2).add(o0);
                    block = 5; continue;
                case 7:
                    oA2 = api.java.util.ArrayList.$allocate();
                    i0 = ((api.java.util.Map) arg4).size();
                    ((api.java.util.ArrayList) oA2).$init(i0);
                    arg4 = ((api.java.util.Map) arg4).entrySet();
                    arg4 = ((api.java.util.Set) arg4).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) arg4).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) arg4).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.java.util.Collection) oA2).add(o0);
                    block = 8; continue;
                case 10:
                    iA3 = 0;
                    arg4 = null;
                    if (arg5 == 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.core.app.SharedElementCallback) arg1).onSharedElementStart(oA2, arg2, arg4);
                    block = 13; continue;
                case 12:
                    ((api.androidx.core.app.SharedElementCallback) arg1).onSharedElementEnd(oA2, arg2, arg4);
                case 13:
                    return;
            }
        }
    }

    /** findKeyForValue(Landroidx/collection/ArrayMap;Ljava/lang/String;)Ljava/lang/String; */
    public static Object findKeyForValue(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getValue();
                    i2 = api.kotlin.jvm.internal.p.b(o2, arg2);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.java.util.Map) o0).put(o2, o1);
                    block = 1; continue;
                case 4:
                    arg1 = api.java.util.ArrayList.$allocate();
                    iA1 = ((api.java.util.Map) o0).size();
                    ((api.java.util.ArrayList) arg1).$init(iA1);
                    arg2 = ((api.java.util.Map) o0).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.java.util.Collection) arg1).add(o0);
                    block = 5; continue;
                case 7:
                    arg1 = api.f7.q.n0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    return arg1;
            }
        }
    }

    /** resolveSupportImpl()Landroidx/fragment/app/FragmentTransitionImpl; */
    public static Object resolveSupportImpl(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.androidx.transition.FragmentTransitionSupport.class;
                        o2 = "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>";
                        api.kotlin.jvm.internal.p.e(o1, o2);
                        o1 = ((api.java.lang.Class) o1).getDeclaredConstructor(o0);
                        o1 = ((api.java.lang.reflect.Constructor) o1).newInstance(o0);
                        o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentTransitionImpl.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = o1;
                case 3:
                    return o0;
            }
        }
    }

    /** retainValues(Landroidx/collection/ArrayMap;Landroidx/collection/ArrayMap;)V */
    public static void retainValues(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "namedViews";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = ((api.androidx.collection.SimpleArrayMap) arg1).size();
                    i0 = i0 + -1;
                case 1:
                    i1 = -1;
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.collection.SimpleArrayMap) arg1).valueAt(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i1 = ((api.androidx.collection.SimpleArrayMap) arg2).containsKey(o1);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.collection.SimpleArrayMap) arg1).removeAt(i0);
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** setViewVisibility(Ljava/util/List;I)V */
    public static void setViewVisibility(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "views";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    ((api.android.view.View) o0).setVisibility(arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** supportsTransition()Z */
    public static int supportsTransition() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.fragment.app.FragmentTransition.PLATFORM_IMPL;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = api.androidx.fragment.app.FragmentTransition.SUPPORT_IMPL;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }
}
