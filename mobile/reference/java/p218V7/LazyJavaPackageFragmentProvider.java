package p218V7;

import java.util.Collection;
import java.util.List;
import p098J7.PackageFragmentDescriptor;
import p098J7.PackageFragmentProvider3;
import p109K8.collections;
import p188S7.C1998o;
import p228W7.LazyJavaPackageFragment;
import p258Z7.InterfaceC2695u;
import p323e7.Lazy6;
import p334f7.Collections4;
import p368i8.FqName;
import p368i8.Name2;
import p488t7.InterfaceC10177a;
import p553z8.storage;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: V7.f, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaPackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaPackageFragmentProvider implements PackageFragmentProvider3 {

    /* JADX INFO: renamed from: a */
    public final context4 f11283a;

    /* JADX INFO: renamed from: b */
    public final storage<FqName, LazyJavaPackageFragment> f11284b;

    /* JADX INFO: renamed from: V7.f$a */
    /* JADX INFO: compiled from: LazyJavaPackageFragmentProvider.kt */
    public static final class a extends Lambda implements InterfaceC10177a<LazyJavaPackageFragment> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC2695u f11286i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC2695u interfaceC2695u) {
            super(0);
            this.f11286i = interfaceC2695u;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LazyJavaPackageFragment invoke() {
            return new LazyJavaPackageFragment(LazyJavaPackageFragmentProvider.this.f11283a, this.f11286i);
        }
    }

    public LazyJavaPackageFragmentProvider(context2 components) {
        Intrinsics3.m34267g(components, "components");
        context4 context4Var = new context4(components, resolvers2.a.f11299a, Lazy6.m27663c(null));
        this.f11283a = context4Var;
        this.f11284b = context4Var.m12756e().mo40847d();
    }

    @Override // p098J7.PackageFragmentProvider
    /* JADX INFO: renamed from: a */
    public List<LazyJavaPackageFragment> mo6880a(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        return Collections4.m28628q(m12749e(fqName));
    }

    @Override // p098J7.PackageFragmentProvider3
    /* JADX INFO: renamed from: b */
    public void mo6882b(FqName fqName, Collection<PackageFragmentDescriptor> packageFragments) {
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(packageFragments, "packageFragments");
        collections.m7228a(packageFragments, m12749e(fqName));
    }

    @Override // p098J7.PackageFragmentProvider3
    /* JADX INFO: renamed from: c */
    public boolean mo6883c(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        return C1998o.m10982a(this.f11283a.m12752a().m12719d(), fqName, false, 2, null) == null;
    }

    /* JADX INFO: renamed from: e */
    public final LazyJavaPackageFragment m12749e(FqName fqName) {
        InterfaceC2695u interfaceC2695uM10982a = C1998o.m10982a(this.f11283a.m12752a().m12719d(), fqName, false, 2, null);
        if (interfaceC2695uM10982a == null) {
            return null;
        }
        return this.f11284b.mo40835a(fqName, new a(interfaceC2695uM10982a));
    }

    @Override // p098J7.PackageFragmentProvider
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public List<FqName> mo6881l(FqName fqName, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        LazyJavaPackageFragment lazyJavaPackageFragmentM12749e = m12749e(fqName);
        List<FqName> listM13252M0 = lazyJavaPackageFragmentM12749e != null ? lazyJavaPackageFragmentM12749e.m13252M0() : null;
        return listM13252M0 == null ? Collections4.m28624m() : listM13252M0;
    }

    public String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f11283a.m12752a().m12728m();
    }
}
