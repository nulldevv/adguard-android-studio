package h;

/** AppsProvider.kt */
public final class d$g {
    public final java.util.List a;
    public final java.util.Map b;

    public d$g(java.util.List managedAppsList, java.util.Map managedAppGroups) {
        kotlin.jvm.internal.p.f((Object) managedAppsList, "managedAppsList");
        kotlin.jvm.internal.p.f((Object) managedAppGroups, "managedAppGroups");
        this.a = managedAppsList;
        this.b = managedAppGroups;
    }

    public final java.util.Map a() {
        return this.b;
    }

    public final java.util.List b() {
        return this.a;
    }
}
