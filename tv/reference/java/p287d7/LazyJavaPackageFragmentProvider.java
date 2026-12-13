package p287d7;

import java.util.Collection;
import java.util.List;
import p016B6.InterfaceC0107a;
import p071H7.storage;
import p160R6.PackageFragmentDescriptor;
import p160R6.PackageFragmentProvider3;
import p170S7.collections;
import p242a7.C2037o;
import p297e7.LazyJavaPackageFragment;
import p327h7.InterfaceC5544u;
import p376m6.Lazy6;
import p386n6.Collections5;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: d7.f, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaPackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaPackageFragmentProvider implements PackageFragmentProvider3 {

    /* JADX INFO: renamed from: a */
    public final context6 f12173a;

    /* JADX INFO: renamed from: b */
    public final storage<FqName, LazyJavaPackageFragment> f12174b;

    /* JADX INFO: renamed from: d7.f$a */
    /* JADX INFO: compiled from: LazyJavaPackageFragmentProvider.kt */
    public static final class a extends Lambda implements InterfaceC0107a<LazyJavaPackageFragment> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC5544u f12176i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC5544u interfaceC5544u) {
            super(0);
            this.f12176i = interfaceC5544u;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LazyJavaPackageFragment invoke() {
            return new LazyJavaPackageFragment(LazyJavaPackageFragmentProvider.this.f12173a, this.f12176i);
        }
    }

    public LazyJavaPackageFragmentProvider(context4 components) {
        Intrinsics.m19859f(components, "components");
        context6 context6Var = new context6(components, resolvers2.a.f12189a, Lazy6.m21607c(null));
        this.f12173a = context6Var;
        this.f12174b = context6Var.m14416e().mo2304c();
    }

    @Override // p160R6.PackageFragmentProvider3
    /* JADX INFO: renamed from: a */
    public void mo1235a(FqName fqName, Collection<PackageFragmentDescriptor> packageFragments) {
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(packageFragments, "packageFragments");
        collections.m6154a(packageFragments, m14409e(fqName));
    }

    @Override // p160R6.PackageFragmentProvider
    /* JADX INFO: renamed from: b */
    public List<LazyJavaPackageFragment> mo1236b(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        return Collections5.m22329q(m14409e(fqName));
    }

    @Override // p160R6.PackageFragmentProvider3
    /* JADX INFO: renamed from: c */
    public boolean mo1237c(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        return C2037o.m8853a(this.f12173a.m14412a().m14379d(), fqName, false, 2, null) == null;
    }

    /* JADX INFO: renamed from: e */
    public final LazyJavaPackageFragment m14409e(FqName fqName) {
        InterfaceC5544u interfaceC5544uM8853a = C2037o.m8853a(this.f12173a.m14412a().m14379d(), fqName, false, 2, null);
        if (interfaceC5544uM8853a == null) {
            return null;
        }
        return this.f12174b.mo2293a(fqName, new a(interfaceC5544uM8853a));
    }

    @Override // p160R6.PackageFragmentProvider
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public List<FqName> mo1244q(FqName fqName, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        LazyJavaPackageFragment lazyJavaPackageFragmentM14409e = m14409e(fqName);
        List<FqName> listM14660M0 = lazyJavaPackageFragmentM14409e != null ? lazyJavaPackageFragmentM14409e.m14660M0() : null;
        return listM14660M0 == null ? Collections5.m22325m() : listM14660M0;
    }

    public String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f12173a.m14412a().m14388m();
    }
}
