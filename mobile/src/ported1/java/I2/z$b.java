package I2;

/** FiltersGroupViewModel.kt */
public abstract class z$b {
    public final java.util.List a;
    public final com.adguard.android.model.filter.FilterGroup b;

    public z$b(java.util.List list, com.adguard.android.model.filter.FilterGroup filterGroup) {
        this.a = list;
        this.b = filterGroup;
    }

    public z$b(java.util.List list, com.adguard.android.model.filter.FilterGroup filterGroup, kotlin.jvm.internal.h item) {
        this(list, filterGroup);
    }

    public final java.util.List a() {
        return this.a;
    }
}
