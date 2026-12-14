package M7;

/** ModuleDescriptorImpl.kt */
public final class w implements M7.v {
    public final java.util.List a;
    public final java.util.Set b;
    public final java.util.List c;
    public final java.util.Set d;

    public w(java.util.List allDependencies, java.util.Set modulesWhoseInternalsAreVisible, java.util.List directExpectedByDependencies, java.util.Set allExpectedByDependencies) {
        kotlin.jvm.internal.p.g((Object) allDependencies, "allDependencies");
        kotlin.jvm.internal.p.g((Object) modulesWhoseInternalsAreVisible, "modulesWhoseInternalsAreVisible");
        kotlin.jvm.internal.p.g((Object) directExpectedByDependencies, "directExpectedByDependencies");
        kotlin.jvm.internal.p.g((Object) allExpectedByDependencies, "allExpectedByDependencies");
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
