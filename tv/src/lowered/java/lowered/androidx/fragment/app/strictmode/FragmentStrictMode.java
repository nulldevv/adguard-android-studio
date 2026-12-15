package lowered.androidx.fragment.app.strictmode;

/** FragmentStrictMode.kt (androidx.fragment.app.strictmode.FragmentStrictMode) */
public final class FragmentStrictMode {
    /** Landroidx/fragment/app/strictmode/FragmentStrictMode; */
    public static Object INSTANCE;
    public static final String TAG = "FragmentStrictMode";
    /** Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy; */
    public static Object defaultPolicy;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.fragment.app.strictmode.FragmentStrictMode.$allocate();
        ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o0).$init();
        api.androidx.fragment.app.strictmode.FragmentStrictMode.INSTANCE = o0;
        o0 = api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy.LAX;
        api.androidx.fragment.app.strictmode.FragmentStrictMode.defaultPolicy = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;Landroidx/fragment/app/strictmode/Violation;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.androidx.fragment.app.strictmode.FragmentStrictMode.handlePolicyViolation$lambda$1(arg1, arg2);
        return;
    }

    /** b(Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;Landroidx/fragment/app/strictmode/Violation;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.androidx.fragment.app.strictmode.FragmentStrictMode.handlePolicyViolation$lambda$0(arg1, arg2);
        return;
    }

    /** getNearestPolicy(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy; */
    public static Object getNearestPolicy(Object self, Object fragment) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (fragment == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.Fragment) fragment).isAdded();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) fragment).getParentFragmentManager();
                    o1 = "declaringFragment.parentFragmentManager";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = ((api.androidx.fragment.app.FragmentManager) o0).getStrictModePolicy();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    fragment = ((api.androidx.fragment.app.FragmentManager) o0).getStrictModePolicy();
                    api.kotlin.jvm.internal.Intrinsics.c(fragment);
                    return fragment;
                case 4:
                    fragment = ((api.androidx.fragment.app.Fragment) fragment).getParentFragment();
                    block = 0; continue;
                case 5:
                    fragment = api.androidx.fragment.app.strictmode.FragmentStrictMode.defaultPolicy;
                    return fragment;
            }
        }
    }

    /** handlePolicyViolation(Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;Landroidx/fragment/app/strictmode/Violation;)V */
    public static void handlePolicyViolation(Object self, Object policy, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.strictmode.Violation) arg2).getFragment();
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    o2 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) policy).getFlags();
                    o3 = api.androidx.fragment.app.strictmode.FragmentStrictMode$Flag.PENALTY_LOG;
                    i2 = ((api.java.util.Set) o2).contains(o3);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Policy violation in ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    o3 = "FragmentStrictMode";
                    api.android.util.Log.d(o3, o2, arg2);
                case 2:
                    o2 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) policy).getListener();
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o2 = api.c.a.$allocate();
                    ((api.c.a) o2).$init(policy, arg2);
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) self).runOnHostThread(o0, o2);
                case 4:
                    policy = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) policy).getFlags();
                    o2 = api.androidx.fragment.app.strictmode.FragmentStrictMode$Flag.PENALTY_DEATH;
                    iA1 = ((api.java.util.Set) policy).contains(o2);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    policy = api.c.b.$allocate();
                    ((api.c.b) policy).$init(o1, arg2);
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) self).runOnHostThread(o0, policy);
                case 6:
                    return;
            }
        }
    }

    /** handlePolicyViolation$lambda$0(Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;Landroidx/fragment/app/strictmode/Violation;)V */
    public static void handlePolicyViolation$lambda$0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$policy";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "$violation";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg1 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) arg1).getListener();
        ((api.androidx.fragment.app.strictmode.FragmentStrictMode$OnViolationListener) arg1).onViolation(arg2);
        return;
    }

    /** handlePolicyViolation$lambda$1(Ljava/lang/String;Landroidx/fragment/app/strictmode/Violation;)V */
    public static void handlePolicyViolation$lambda$1(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "$violation";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Policy violation with PENALTY_DEATH in ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = "FragmentStrictMode";
        api.io.sentry.android.core.SentryLogcatAdapter.e(o0, arg1, arg2);
        throw (Throwable) arg2;
    }

    /** logIfDebuggingEnabled(Landroidx/fragment/app/strictmode/Violation;)V */
    public static void logIfDebuggingEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "StrictMode violation in ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.strictmode.Violation) arg1).getFragment();
                    o1 = ((api.java.lang.Object) o1).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.d(o1, o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** onFragmentReuse(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V */
    public static void onFragmentReuse(Object fragment, Object previousFragmentId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.f(fragment, o0);
                    o0 = "previousFragmentId";
                    api.kotlin.jvm.internal.Intrinsics.f(previousFragmentId, o0);
                    o0 = api.androidx.fragment.app.strictmode.FragmentReuseViolation.$allocate();
                    ((api.androidx.fragment.app.strictmode.FragmentReuseViolation) o0).$init(fragment, previousFragmentId);
                    previousFragmentId = api.androidx.fragment.app.strictmode.FragmentStrictMode.INSTANCE;
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) previousFragmentId).logIfDebuggingEnabled(o0);
                    o1 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) previousFragmentId).getNearestPolicy(fragment);
                    o2 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) o1).getFlags();
                    o3 = api.androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_FRAGMENT_REUSE;
                    i2 = ((api.java.util.Set) o2).contains(o3);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    fragment = ((api.java.lang.Object) fragment).$getClass();
                    o2 = ((api.java.lang.Object) o0).$getClass();
                    iA0 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) previousFragmentId).shouldHandlePolicyViolation(o1, fragment, o2);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) previousFragmentId).handlePolicyViolation(o1, o0);
                case 3:
                    return;
            }
        }
    }

    /** onFragmentTagUsage(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;)V */
    public static void onFragmentTagUsage(Object fragment, Object container) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.f(fragment, o0);
                    o0 = api.androidx.fragment.app.strictmode.FragmentTagUsageViolation.$allocate();
                    ((api.androidx.fragment.app.strictmode.FragmentTagUsageViolation) o0).$init(fragment, container);
                    container = api.androidx.fragment.app.strictmode.FragmentStrictMode.INSTANCE;
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) container).logIfDebuggingEnabled(o0);
                    o1 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) container).getNearestPolicy(fragment);
                    o2 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) o1).getFlags();
                    o3 = api.androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_FRAGMENT_TAG_USAGE;
                    i2 = ((api.java.util.Set) o2).contains(o3);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    fragment = ((api.java.lang.Object) fragment).$getClass();
                    o2 = ((api.java.lang.Object) o0).$getClass();
                    iA0 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) container).shouldHandlePolicyViolation(o1, fragment, o2);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) container).handlePolicyViolation(o1, o0);
                case 3:
                    return;
            }
        }
    }

    /** onGetRetainInstanceUsage(Landroidx/fragment/app/Fragment;)V */
    public static void onGetRetainInstanceUsage(Object fragment) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.f(fragment, o0);
                    o0 = api.androidx.fragment.app.strictmode.GetRetainInstanceUsageViolation.$allocate();
                    ((api.androidx.fragment.app.strictmode.GetRetainInstanceUsageViolation) o0).$init(fragment);
                    o1 = api.androidx.fragment.app.strictmode.FragmentStrictMode.INSTANCE;
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o1).logIfDebuggingEnabled(o0);
                    o2 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o1).getNearestPolicy(fragment);
                    o3 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) o2).getFlags();
                    o4 = api.androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_RETAIN_INSTANCE_USAGE;
                    i3 = ((api.java.util.Set) o3).contains(o4);
                    if (i3 == 0) { block = 3; continue; }
                case 1:
                    fragment = ((api.java.lang.Object) fragment).$getClass();
                    o3 = ((api.java.lang.Object) o0).$getClass();
                    iA0 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o1).shouldHandlePolicyViolation(o2, fragment, o3);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o1).handlePolicyViolation(o2, o0);
                case 3:
                    return;
            }
        }
    }

    /** onGetTargetFragmentRequestCodeUsage(Landroidx/fragment/app/Fragment;)V */
    public static void onGetTargetFragmentRequestCodeUsage(Object fragment) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.f(fragment, o0);
                    o0 = api.androidx.fragment.app.strictmode.GetTargetFragmentRequestCodeUsageViolation.$allocate();
                    ((api.androidx.fragment.app.strictmode.GetTargetFragmentRequestCodeUsageViolation) o0).$init(fragment);
                    o1 = api.androidx.fragment.app.strictmode.FragmentStrictMode.INSTANCE;
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o1).logIfDebuggingEnabled(o0);
                    o2 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o1).getNearestPolicy(fragment);
                    o3 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) o2).getFlags();
                    o4 = api.androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_TARGET_FRAGMENT_USAGE;
                    i3 = ((api.java.util.Set) o3).contains(o4);
                    if (i3 == 0) { block = 3; continue; }
                case 1:
                    fragment = ((api.java.lang.Object) fragment).$getClass();
                    o3 = ((api.java.lang.Object) o0).$getClass();
                    iA0 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o1).shouldHandlePolicyViolation(o2, fragment, o3);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o1).handlePolicyViolation(o2, o0);
                case 3:
                    return;
            }
        }
    }

    /** onGetTargetFragmentUsage(Landroidx/fragment/app/Fragment;)V */
    public static void onGetTargetFragmentUsage(Object fragment) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.f(fragment, o0);
                    o0 = api.androidx.fragment.app.strictmode.GetTargetFragmentUsageViolation.$allocate();
                    ((api.androidx.fragment.app.strictmode.GetTargetFragmentUsageViolation) o0).$init(fragment);
                    o1 = api.androidx.fragment.app.strictmode.FragmentStrictMode.INSTANCE;
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o1).logIfDebuggingEnabled(o0);
                    o2 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o1).getNearestPolicy(fragment);
                    o3 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) o2).getFlags();
                    o4 = api.androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_TARGET_FRAGMENT_USAGE;
                    i3 = ((api.java.util.Set) o3).contains(o4);
                    if (i3 == 0) { block = 3; continue; }
                case 1:
                    fragment = ((api.java.lang.Object) fragment).$getClass();
                    o3 = ((api.java.lang.Object) o0).$getClass();
                    iA0 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o1).shouldHandlePolicyViolation(o2, fragment, o3);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o1).handlePolicyViolation(o2, o0);
                case 3:
                    return;
            }
        }
    }

    /** onSetRetainInstanceUsage(Landroidx/fragment/app/Fragment;)V */
    public static void onSetRetainInstanceUsage(Object fragment) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.f(fragment, o0);
                    o0 = api.androidx.fragment.app.strictmode.SetRetainInstanceUsageViolation.$allocate();
                    ((api.androidx.fragment.app.strictmode.SetRetainInstanceUsageViolation) o0).$init(fragment);
                    o1 = api.androidx.fragment.app.strictmode.FragmentStrictMode.INSTANCE;
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o1).logIfDebuggingEnabled(o0);
                    o2 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o1).getNearestPolicy(fragment);
                    o3 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) o2).getFlags();
                    o4 = api.androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_RETAIN_INSTANCE_USAGE;
                    i3 = ((api.java.util.Set) o3).contains(o4);
                    if (i3 == 0) { block = 3; continue; }
                case 1:
                    fragment = ((api.java.lang.Object) fragment).$getClass();
                    o3 = ((api.java.lang.Object) o0).$getClass();
                    iA0 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o1).shouldHandlePolicyViolation(o2, fragment, o3);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) o1).handlePolicyViolation(o2, o0);
                case 3:
                    return;
            }
        }
    }

    /** onSetTargetFragmentUsage(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;I)V */
    public static void onSetTargetFragmentUsage(Object violatingFragment, Object targetFragment, int requestCode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "violatingFragment";
                    api.kotlin.jvm.internal.Intrinsics.f(violatingFragment, o0);
                    o0 = "targetFragment";
                    api.kotlin.jvm.internal.Intrinsics.f(targetFragment, o0);
                    o0 = api.androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation.$allocate();
                    ((api.androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation) o0).$init(violatingFragment, targetFragment, requestCode);
                    targetFragment = api.androidx.fragment.app.strictmode.FragmentStrictMode.INSTANCE;
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) targetFragment).logIfDebuggingEnabled(o0);
                    oA2 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) targetFragment).getNearestPolicy(violatingFragment);
                    o1 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) oA2).getFlags();
                    o2 = api.androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_TARGET_FRAGMENT_USAGE;
                    i1 = ((api.java.util.Set) o1).contains(o2);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    violatingFragment = ((api.java.lang.Object) violatingFragment).$getClass();
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    iA0 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) targetFragment).shouldHandlePolicyViolation(oA2, violatingFragment, o1);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) targetFragment).handlePolicyViolation(oA2, o0);
                case 3:
                    return;
            }
        }
    }

    /** onSetUserVisibleHint(Landroidx/fragment/app/Fragment;Z)V */
    public static void onSetUserVisibleHint(Object fragment, int isVisibleToUser) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.f(fragment, o0);
                    o0 = api.androidx.fragment.app.strictmode.SetUserVisibleHintViolation.$allocate();
                    ((api.androidx.fragment.app.strictmode.SetUserVisibleHintViolation) o0).$init(fragment, isVisibleToUser);
                    oA1 = api.androidx.fragment.app.strictmode.FragmentStrictMode.INSTANCE;
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) oA1).logIfDebuggingEnabled(o0);
                    o1 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) oA1).getNearestPolicy(fragment);
                    o2 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) o1).getFlags();
                    o3 = api.androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_SET_USER_VISIBLE_HINT;
                    i2 = ((api.java.util.Set) o2).contains(o3);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    fragment = ((api.java.lang.Object) fragment).$getClass();
                    o2 = ((api.java.lang.Object) o0).$getClass();
                    iA0 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) oA1).shouldHandlePolicyViolation(o1, fragment, o2);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) oA1).handlePolicyViolation(o1, o0);
                case 3:
                    return;
            }
        }
    }

    /** onWrongFragmentContainer(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;)V */
    public static void onWrongFragmentContainer(Object fragment, Object container) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.f(fragment, o0);
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.f(container, o0);
                    o0 = api.androidx.fragment.app.strictmode.WrongFragmentContainerViolation.$allocate();
                    ((api.androidx.fragment.app.strictmode.WrongFragmentContainerViolation) o0).$init(fragment, container);
                    container = api.androidx.fragment.app.strictmode.FragmentStrictMode.INSTANCE;
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) container).logIfDebuggingEnabled(o0);
                    o1 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) container).getNearestPolicy(fragment);
                    o2 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) o1).getFlags();
                    o3 = api.androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_WRONG_FRAGMENT_CONTAINER;
                    i2 = ((api.java.util.Set) o2).contains(o3);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    fragment = ((api.java.lang.Object) fragment).$getClass();
                    o2 = ((api.java.lang.Object) o0).$getClass();
                    iA0 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) container).shouldHandlePolicyViolation(o1, fragment, o2);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) container).handlePolicyViolation(o1, o0);
                case 3:
                    return;
            }
        }
    }

    /** onWrongNestedHierarchy(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;I)V */
    public static void onWrongNestedHierarchy(Object fragment, Object expectedParentFragment, int containerId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.f(fragment, o0);
                    o0 = "expectedParentFragment";
                    api.kotlin.jvm.internal.Intrinsics.f(expectedParentFragment, o0);
                    o0 = api.androidx.fragment.app.strictmode.WrongNestedHierarchyViolation.$allocate();
                    ((api.androidx.fragment.app.strictmode.WrongNestedHierarchyViolation) o0).$init(fragment, expectedParentFragment, containerId);
                    expectedParentFragment = api.androidx.fragment.app.strictmode.FragmentStrictMode.INSTANCE;
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) expectedParentFragment).logIfDebuggingEnabled(o0);
                    oA2 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) expectedParentFragment).getNearestPolicy(fragment);
                    o1 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) oA2).getFlags();
                    o2 = api.androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_WRONG_NESTED_HIERARCHY;
                    i1 = ((api.java.util.Set) o1).contains(o2);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    fragment = ((api.java.lang.Object) fragment).$getClass();
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    iA0 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) expectedParentFragment).shouldHandlePolicyViolation(oA2, fragment, o1);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) expectedParentFragment).handlePolicyViolation(oA2, o0);
                case 3:
                    return;
            }
        }
    }

    /** runOnHostThread(Landroidx/fragment/app/Fragment;Ljava/lang/Runnable;)V */
    public static void runOnHostThread(Object self, Object arg1, Object runnable) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) arg1).isAdded();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getParentFragmentManager();
                    arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).getHost();
                    arg1 = ((api.androidx.fragment.app.FragmentHostCallback) arg1).getHandler();
                    o0 = "fragment.parentFragmentManager.host.handler";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    o0 = ((api.android.os.Handler) arg1).getLooper();
                    o1 = api.android.os.Looper.myLooper();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.java.lang.Runnable) runnable).run();
                    block = 5; continue;
                case 3:
                    ((api.android.os.Handler) arg1).post(runnable);
                    block = 5; continue;
                case 4:
                    ((api.java.lang.Runnable) runnable).run();
                case 5:
                    return;
            }
        }
    }

    /** shouldHandlePolicyViolation(Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;Ljava/lang/Class;Ljava/lang/Class;)Z */
    public static int shouldHandlePolicyViolation(Object self, Object policy, Object fragmentClass, Object violationClass) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    fragmentClass = ((api.java.lang.Class) fragmentClass).getName();
                    policy = ((api.androidx.fragment.app.strictmode.FragmentStrictMode$Policy) policy).getMAllowedViolations();
                    policy = ((api.java.util.Map) policy).get(fragmentClass);
                    policy = bridge.Runtime.cast(policy, api.java.util.Set.class);
                    iA2 = 1;
                    if (policy != null) { block = 2; continue; }
                case 1:
                    return iA2;
                case 2:
                    o0 = ((api.java.lang.Class) violationClass).getSuperclass();
                    o1 = api.androidx.fragment.app.strictmode.Violation.class;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.java.lang.Class) violationClass).getSuperclass();
                    i0 = api.n6.q.b0(policy, o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    policy = null;
                    return iA1;
                case 5:
                    iA1 = ((api.java.util.Set) policy).contains(violationClass);
                    iA1 = iA1 ^ iA2;
                    return iA1;
            }
        }
    }

    /** getDefaultPolicy()Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy; */
    public static Object getDefaultPolicy(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.fragment.app.strictmode.FragmentStrictMode.defaultPolicy;
        return o0;
    }

    /** onPolicyViolation(Landroidx/fragment/app/strictmode/Violation;)V */
    public static void onPolicyViolation(Object self, Object violation) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "violation";
                    api.kotlin.jvm.internal.Intrinsics.f(violation, o0);
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) self).logIfDebuggingEnabled(violation);
                    o0 = ((api.androidx.fragment.app.strictmode.Violation) violation).getFragment();
                    o1 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) self).getNearestPolicy(o0);
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    o2 = ((api.java.lang.Object) violation).$getClass();
                    i0 = ((api.androidx.fragment.app.strictmode.FragmentStrictMode) self).shouldHandlePolicyViolation(o1, o0, o2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.fragment.app.strictmode.FragmentStrictMode) self).handlePolicyViolation(o1, violation);
                case 2:
                    return;
            }
        }
    }

    /** setDefaultPolicy(Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;)V */
    public static void setDefaultPolicy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        api.androidx.fragment.app.strictmode.FragmentStrictMode.defaultPolicy = arg1;
        return;
    }
}
