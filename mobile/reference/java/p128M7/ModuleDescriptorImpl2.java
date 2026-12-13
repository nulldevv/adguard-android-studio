package p128M7;

import java.util.List;
import java.util.Set;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M7.w, reason: use source file name */
/* JADX INFO: compiled from: ModuleDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ModuleDescriptorImpl2 implements ModuleDescriptorImpl {

    /* JADX INFO: renamed from: a */
    public final List<ModuleDescriptorImpl3> f7033a;

    /* JADX INFO: renamed from: b */
    public final Set<ModuleDescriptorImpl3> f7034b;

    /* JADX INFO: renamed from: c */
    public final List<ModuleDescriptorImpl3> f7035c;

    /* JADX INFO: renamed from: d */
    public final Set<ModuleDescriptorImpl3> f7036d;

    public ModuleDescriptorImpl2(List<ModuleDescriptorImpl3> allDependencies, Set<ModuleDescriptorImpl3> modulesWhoseInternalsAreVisible, List<ModuleDescriptorImpl3> directExpectedByDependencies, Set<ModuleDescriptorImpl3> allExpectedByDependencies) {
        Intrinsics3.m34267g(allDependencies, "allDependencies");
        Intrinsics3.m34267g(modulesWhoseInternalsAreVisible, "modulesWhoseInternalsAreVisible");
        Intrinsics3.m34267g(directExpectedByDependencies, "directExpectedByDependencies");
        Intrinsics3.m34267g(allExpectedByDependencies, "allExpectedByDependencies");
        this.f7033a = allDependencies;
        this.f7034b = modulesWhoseInternalsAreVisible;
        this.f7035c = directExpectedByDependencies;
        this.f7036d = allExpectedByDependencies;
    }

    @Override // p128M7.ModuleDescriptorImpl
    /* JADX INFO: renamed from: a */
    public List<ModuleDescriptorImpl3> mo8127a() {
        return this.f7033a;
    }

    @Override // p128M7.ModuleDescriptorImpl
    /* JADX INFO: renamed from: b */
    public Set<ModuleDescriptorImpl3> mo8128b() {
        return this.f7034b;
    }

    @Override // p128M7.ModuleDescriptorImpl
    /* JADX INFO: renamed from: c */
    public List<ModuleDescriptorImpl3> mo8129c() {
        return this.f7035c;
    }
}
