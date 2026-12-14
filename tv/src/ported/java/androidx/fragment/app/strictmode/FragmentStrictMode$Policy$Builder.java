package androidx.fragment.app.strictmode;

/** FragmentStrictMode.kt */
public final class FragmentStrictMode$Policy$Builder {
    private final java.util.Set flags;
    private androidx.fragment.app.strictmode.FragmentStrictMode$OnViolationListener listener;
    private final java.util.Map mAllowedViolations;

    public FragmentStrictMode$Policy$Builder() {
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        this.flags = linkedHashSet;
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        this.mAllowedViolations = linkedHashMap;
    }

    public final androidx.fragment.app.strictmode.FragmentStrictMode$Policy$Builder allowViolation(Class fragmentClass, Class violationClass) {
        kotlin.jvm.internal.p.f((Object) fragmentClass, "fragmentClass");
        kotlin.jvm.internal.p.f((Object) violationClass, "violationClass");
        String text = fragmentClass.getName();
        kotlin.jvm.internal.p.e((Object) text, "fragmentClassString");
        return this.allowViolation(text, violationClass);
    }

    public final androidx.fragment.app.strictmode.FragmentStrictMode$Policy$Builder allowViolation(String fragmentClass, Class violationClass) {
        kotlin.jvm.internal.p.f((Object) fragmentClass, "fragmentClass");
        kotlin.jvm.internal.p.f((Object) violationClass, "violationClass");
        java.util.Map map = this.mAllowedViolations;
        Object object = map.get((Object) fragmentClass);
        java.util.Set set = (java.util.Set) object;
        if (set != null) {
            set.add((Object) violationClass);
            java.util.Map map2 = this.mAllowedViolations;
            map2.put((Object) fragmentClass, (Object) set);
            return this;
        }
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        ((java.util.Set) linkedHashSet).add((Object) violationClass);
        java.util.Map map3 = this.mAllowedViolations;
        map3.put((Object) fragmentClass, (Object) linkedHashSet);
        return this;
    }

    public final androidx.fragment.app.strictmode.FragmentStrictMode$Policy build() {
        androidx.fragment.app.strictmode.FragmentStrictMode$OnViolationListener onViolationListener = this.listener;
        if (onViolationListener != null) {
            java.util.Set set = this.flags;
            androidx.fragment.app.strictmode.FragmentStrictMode$OnViolationListener onViolationListener2 = this.listener;
            java.util.Map map = this.mAllowedViolations;
            return new androidx.fragment.app.strictmode.FragmentStrictMode$Policy(set, onViolationListener2, map);
        }
        java.util.Set set2 = this.flags;
        androidx.fragment.app.strictmode.FragmentStrictMode$Flag flag = androidx.fragment.app.strictmode.FragmentStrictMode$Flag.PENALTY_DEATH;
        boolean flag2 = set2.contains((Object) flag);
        if (flag2) {
            java.util.Set set3 = this.flags;
            androidx.fragment.app.strictmode.FragmentStrictMode$OnViolationListener onViolationListener3 = this.listener;
            java.util.Map map2 = this.mAllowedViolations;
            return new androidx.fragment.app.strictmode.FragmentStrictMode$Policy(set3, onViolationListener3, map2);
        }
        this.penaltyLog();
        java.util.Set set4 = this.flags;
        androidx.fragment.app.strictmode.FragmentStrictMode$OnViolationListener onViolationListener4 = this.listener;
        java.util.Map map3 = this.mAllowedViolations;
        return new androidx.fragment.app.strictmode.FragmentStrictMode$Policy(set4, onViolationListener4, map3);
    }

    public final androidx.fragment.app.strictmode.FragmentStrictMode$Policy$Builder detectFragmentReuse() {
        java.util.Set set = this.flags;
        androidx.fragment.app.strictmode.FragmentStrictMode$Flag flag = androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_FRAGMENT_REUSE;
        set.add((Object) flag);
        return this;
    }

    public final androidx.fragment.app.strictmode.FragmentStrictMode$Policy$Builder detectFragmentTagUsage() {
        java.util.Set set = this.flags;
        androidx.fragment.app.strictmode.FragmentStrictMode$Flag flag = androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_FRAGMENT_TAG_USAGE;
        set.add((Object) flag);
        return this;
    }

    public final androidx.fragment.app.strictmode.FragmentStrictMode$Policy$Builder detectRetainInstanceUsage() {
        java.util.Set set = this.flags;
        androidx.fragment.app.strictmode.FragmentStrictMode$Flag flag = androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_RETAIN_INSTANCE_USAGE;
        set.add((Object) flag);
        return this;
    }

    public final androidx.fragment.app.strictmode.FragmentStrictMode$Policy$Builder detectSetUserVisibleHint() {
        java.util.Set set = this.flags;
        androidx.fragment.app.strictmode.FragmentStrictMode$Flag flag = androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_SET_USER_VISIBLE_HINT;
        set.add((Object) flag);
        return this;
    }

    public final androidx.fragment.app.strictmode.FragmentStrictMode$Policy$Builder detectTargetFragmentUsage() {
        java.util.Set set = this.flags;
        androidx.fragment.app.strictmode.FragmentStrictMode$Flag flag = androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_TARGET_FRAGMENT_USAGE;
        set.add((Object) flag);
        return this;
    }

    public final androidx.fragment.app.strictmode.FragmentStrictMode$Policy$Builder detectWrongFragmentContainer() {
        java.util.Set set = this.flags;
        androidx.fragment.app.strictmode.FragmentStrictMode$Flag flag = androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_WRONG_FRAGMENT_CONTAINER;
        set.add((Object) flag);
        return this;
    }

    public final androidx.fragment.app.strictmode.FragmentStrictMode$Policy$Builder detectWrongNestedHierarchy() {
        java.util.Set set = this.flags;
        androidx.fragment.app.strictmode.FragmentStrictMode$Flag flag = androidx.fragment.app.strictmode.FragmentStrictMode$Flag.DETECT_WRONG_NESTED_HIERARCHY;
        set.add((Object) flag);
        return this;
    }

    public final androidx.fragment.app.strictmode.FragmentStrictMode$Policy$Builder penaltyDeath() {
        java.util.Set set = this.flags;
        androidx.fragment.app.strictmode.FragmentStrictMode$Flag flag = androidx.fragment.app.strictmode.FragmentStrictMode$Flag.PENALTY_DEATH;
        set.add((Object) flag);
        return this;
    }

    public final androidx.fragment.app.strictmode.FragmentStrictMode$Policy$Builder penaltyListener(androidx.fragment.app.strictmode.FragmentStrictMode$OnViolationListener listener) {
        kotlin.jvm.internal.p.f((Object) listener, "listener");
        this.listener = listener;
        return this;
    }

    public final androidx.fragment.app.strictmode.FragmentStrictMode$Policy$Builder penaltyLog() {
        java.util.Set set = this.flags;
        androidx.fragment.app.strictmode.FragmentStrictMode$Flag flag = androidx.fragment.app.strictmode.FragmentStrictMode$Flag.PENALTY_LOG;
        set.add((Object) flag);
        return this;
    }
}
