package U6;

/** ModuleDescriptorImpl.kt */
public final class w implements U6.v {
    public final java.util.List a;
    public final java.util.Set b;
    public final java.util.List c;
    public final java.util.Set d;

    public w(java.util.List allDependencies, java.util.Set modulesWhoseInternalsAreVisible, java.util.List directExpectedByDependencies, java.util.Set allExpectedByDependencies) {
        kotlin.jvm.internal.p.f((Object) allDependencies, "allDependencies");
        kotlin.jvm.internal.p.f((Object) modulesWhoseInternalsAreVisible, "modulesWhoseInternalsAreVisible");
        kotlin.jvm.internal.p.f((Object) directExpectedByDependencies, "directExpectedByDependencies");
        kotlin.jvm.internal.p.f((Object) allExpectedByDependencies, "allExpectedByDependencies");
        this.a = allDependencies;
        this.b = modulesWhoseInternalsAreVisible;
        this.c = directExpectedByDependencies;
        this.d = allExpectedByDependencies;
    }

    public java.util.List a() {
        return this.a;
    }

    public java.util.Set b() {
        return this.b;
    }

    public java.util.List c() {
        return this.c;
    }
}
