package androidx.window.embedding;

/** ActivityRule.kt */
public final class ActivityRule extends androidx.window.embedding.EmbeddingRule {
    private final boolean alwaysExpand;
    private final java.util.Set filters;

    public ActivityRule(java.util.Set filters, boolean flag) {
        super();
        kotlin.jvm.internal.p.f((Object) filters, "filters");
        this.alwaysExpand = flag;
        java.util.Set set = n6.q.d1((Iterable) filters);
        this.filters = set;
    }

    public ActivityRule(java.util.Set set, boolean flag, int value, kotlin.jvm.internal.h item) {
        this(set, ((value & 2) != 0 ? false : flag));
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.window.embedding.ActivityRule;
            if (flag) {
                java.util.Set set = this.filters;
                androidx.window.embedding.ActivityRule activityRule = (androidx.window.embedding.ActivityRule) object;
                java.util.Set set2 = activityRule.filters;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) set, (Object) set2);
                if (flag2) {
                    boolean flag3 = this.alwaysExpand;
                    boolean flag4 = activityRule.alwaysExpand;
                    if (flag3 == flag4) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final boolean getAlwaysExpand() {
        return this.alwaysExpand;
    }

    public final java.util.Set getFilters() {
        return this.filters;
    }

    public int hashCode() {
        java.util.Set set = this.filters;
        int value = set.hashCode();
        int value2 = (value * 31);
        boolean flag = this.alwaysExpand;
        int value3 = Boolean.hashCode(flag);
        return (value2 + value3);
    }

    public final androidx.window.embedding.ActivityRule plus$window_release(androidx.window.embedding.ActivityFilter filter) {
        kotlin.jvm.internal.p.f((Object) filter, "filter");
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        java.util.Set set = this.filters;
        ((java.util.Set) linkedHashSet).addAll((java.util.Collection) set);
        ((java.util.Set) linkedHashSet).add((Object) filter);
        java.util.Set set2 = n6.q.d1((Iterable) linkedHashSet);
        boolean flag = this.alwaysExpand;
        return new androidx.window.embedding.ActivityRule(set2, flag);
    }
}
