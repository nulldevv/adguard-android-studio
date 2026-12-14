package androidx.savedstate;

/** Recreator.kt */
public final class Recreator$SavedStateProvider implements androidx.savedstate.SavedStateRegistry$SavedStateProvider {
    private final java.util.Set classes;

    public Recreator$SavedStateProvider(androidx.savedstate.SavedStateRegistry registry) {
        kotlin.jvm.internal.p.f((Object) registry, "registry");
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        this.classes = linkedHashSet;
        registry.registerSavedStateProvider("androidx.savedstate.Restarter", (androidx.savedstate.SavedStateRegistry$SavedStateProvider) this);
    }

    public final void add(String className) {
        kotlin.jvm.internal.p.f((Object) className, "className");
        java.util.Set set = this.classes;
        set.add((Object) className);
    }

    public android.os.Bundle saveState() {
        android.os.Bundle bundle = new android.os.Bundle();
        java.util.Set set = this.classes;
        java.util.ArrayList arrayList = new java.util.ArrayList((java.util.Collection) set);
        bundle.putStringArrayList("classes_to_restore", arrayList);
        return bundle;
    }
}
