package p187U6;

import java.util.List;
import java.util.Set;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U6.w, reason: use source file name */
/* JADX INFO: compiled from: ModuleDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ModuleDescriptorImpl2 implements ModuleDescriptorImpl {

    /* JADX INFO: renamed from: a */
    public final List<ModuleDescriptorImpl3> f5836a;

    /* JADX INFO: renamed from: b */
    public final Set<ModuleDescriptorImpl3> f5837b;

    /* JADX INFO: renamed from: c */
    public final List<ModuleDescriptorImpl3> f5838c;

    /* JADX INFO: renamed from: d */
    public final Set<ModuleDescriptorImpl3> f5839d;

    public ModuleDescriptorImpl2(List<ModuleDescriptorImpl3> allDependencies, Set<ModuleDescriptorImpl3> modulesWhoseInternalsAreVisible, List<ModuleDescriptorImpl3> directExpectedByDependencies, Set<ModuleDescriptorImpl3> allExpectedByDependencies) {
        Intrinsics.m19859f(allDependencies, "allDependencies");
        Intrinsics.m19859f(modulesWhoseInternalsAreVisible, "modulesWhoseInternalsAreVisible");
        Intrinsics.m19859f(directExpectedByDependencies, "directExpectedByDependencies");
        Intrinsics.m19859f(allExpectedByDependencies, "allExpectedByDependencies");
        this.f5836a = allDependencies;
        this.f5837b = modulesWhoseInternalsAreVisible;
        this.f5838c = directExpectedByDependencies;
        this.f5839d = allExpectedByDependencies;
    }

    @Override // p187U6.ModuleDescriptorImpl
    /* JADX INFO: renamed from: a */
    public List<ModuleDescriptorImpl3> mo6819a() {
        return this.f5836a;
    }

    @Override // p187U6.ModuleDescriptorImpl
    /* JADX INFO: renamed from: b */
    public Set<ModuleDescriptorImpl3> mo6820b() {
        return this.f5837b;
    }

    @Override // p187U6.ModuleDescriptorImpl
    /* JADX INFO: renamed from: c */
    public List<ModuleDescriptorImpl3> mo6821c() {
        return this.f5838c;
    }
}
