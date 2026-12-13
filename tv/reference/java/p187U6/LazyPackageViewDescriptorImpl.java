package p187U6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p017B7.ChainedMemberScope;
import p017B7.LazyScopeAdapter;
import p017B7.MemberScope3;
import p071H7.StorageManager;
import p071H7.storage5;
import p071H7.storage7;
import p079I6.KProperty4;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.PackageFragmentDescriptor;
import p160R6.PackageFragmentProvider2;
import p160R6.PackageViewDescriptor;
import p169S6.Annotations3;
import p386n6.Iterables2;
import p386n6._Collections;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: U6.r, reason: use source file name */
/* JADX INFO: compiled from: LazyPackageViewDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public class LazyPackageViewDescriptorImpl extends DeclarationDescriptorImpl implements PackageViewDescriptor {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ KProperty4<Object>[] f5818o = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(LazyPackageViewDescriptorImpl.class), "fragments", "getFragments()Ljava/util/List;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(LazyPackageViewDescriptorImpl.class), "empty", "getEmpty()Z"))};

    /* JADX INFO: renamed from: j */
    public final ModuleDescriptorImpl3 f5819j;

    /* JADX INFO: renamed from: k */
    public final FqName f5820k;

    /* JADX INFO: renamed from: l */
    public final storage5 f5821l;

    /* JADX INFO: renamed from: m */
    public final storage5 f5822m;

    /* JADX INFO: renamed from: n */
    public final MemberScope3 f5823n;

    /* JADX INFO: renamed from: U6.r$a */
    /* JADX INFO: compiled from: LazyPackageViewDescriptorImpl.kt */
    public static final class a extends Lambda implements InterfaceC0107a<Boolean> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(PackageFragmentProvider2.m5771b(LazyPackageViewDescriptorImpl.this.mo5776s0().m6831N0(), LazyPackageViewDescriptorImpl.this.mo5774d()));
        }
    }

    /* JADX INFO: renamed from: U6.r$b */
    /* JADX INFO: compiled from: LazyPackageViewDescriptorImpl.kt */
    public static final class b extends Lambda implements InterfaceC0107a<List<? extends PackageFragmentDescriptor>> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends PackageFragmentDescriptor> invoke() {
            return PackageFragmentProvider2.m5772c(LazyPackageViewDescriptorImpl.this.mo5776s0().m6831N0(), LazyPackageViewDescriptorImpl.this.mo5774d());
        }
    }

    /* JADX INFO: renamed from: U6.r$c */
    /* JADX INFO: compiled from: LazyPackageViewDescriptorImpl.kt */
    public static final class c extends Lambda implements InterfaceC0107a<MemberScope3> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MemberScope3 invoke() {
            if (LazyPackageViewDescriptorImpl.this.isEmpty()) {
                return MemberScope3.b.f336b;
            }
            List<PackageFragmentDescriptor> listMo5773F = LazyPackageViewDescriptorImpl.this.mo5773F();
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo5773F, 10));
            Iterator<T> it = listMo5773F.iterator();
            while (it.hasNext()) {
                arrayList.add(((PackageFragmentDescriptor) it.next()).mo1327o());
            }
            List listM21883I0 = _Collections.m21883I0(arrayList, new SubpackagesScope(LazyPackageViewDescriptorImpl.this.mo5776s0(), LazyPackageViewDescriptorImpl.this.mo5774d()));
            return ChainedMemberScope.f289d.m392a("package view scope for " + LazyPackageViewDescriptorImpl.this.mo5774d() + " in " + LazyPackageViewDescriptorImpl.this.mo5776s0().getName(), listM21883I0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyPackageViewDescriptorImpl(ModuleDescriptorImpl3 module, FqName fqName, StorageManager storageManager) {
        super(Annotations3.f5341b.m6144b(), fqName.m23568h());
        Intrinsics.m19859f(module, "module");
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(storageManager, "storageManager");
        this.f5819j = module;
        this.f5820k = fqName;
        this.f5821l = storageManager.mo2302a(new b());
        this.f5822m = storageManager.mo2302a(new a());
        this.f5823n = new LazyScopeAdapter(storageManager, new c());
    }

    @Override // p160R6.PackageViewDescriptor
    /* JADX INFO: renamed from: F */
    public List<PackageFragmentDescriptor> mo5773F() {
        return (List) storage7.m2346a(this.f5821l, this, f5818o[0]);
    }

    /* JADX INFO: renamed from: G0 */
    public final boolean m6804G0() {
        return ((Boolean) storage7.m2346a(this.f5822m, this, f5818o[1])).booleanValue();
    }

    @Override // p160R6.PackageViewDescriptor
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public ModuleDescriptorImpl3 mo5776s0() {
        return this.f5819j;
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> visitor, D d9) {
        Intrinsics.m19859f(visitor, "visitor");
        return visitor.mo5823c(this, d9);
    }

    @Override // p160R6.PackageViewDescriptor
    /* JADX INFO: renamed from: d */
    public FqName mo5774d() {
        return this.f5820k;
    }

    public boolean equals(Object obj) {
        PackageViewDescriptor packageViewDescriptor = obj instanceof PackageViewDescriptor ? (PackageViewDescriptor) obj : null;
        return packageViewDescriptor != null && Intrinsics.m19854a(mo5774d(), packageViewDescriptor.mo5774d()) && Intrinsics.m19854a(mo5776s0(), packageViewDescriptor.mo5776s0());
    }

    public int hashCode() {
        return (mo5776s0().hashCode() * 31) + mo5774d().hashCode();
    }

    @Override // p160R6.PackageViewDescriptor
    public boolean isEmpty() {
        return m6804G0();
    }

    @Override // p160R6.PackageViewDescriptor
    /* JADX INFO: renamed from: o */
    public MemberScope3 mo5775o() {
        return this.f5823n;
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public PackageViewDescriptor mo1806b() {
        if (mo5774d().m23564d()) {
            return null;
        }
        ModuleDescriptorImpl3 moduleDescriptorImpl3Mo5776s0 = mo5776s0();
        FqName fqNameM23565e = mo5774d().m23565e();
        Intrinsics.m19858e(fqNameM23565e, "parent(...)");
        return moduleDescriptorImpl3Mo5776s0.mo3427r0(fqNameM23565e);
    }
}
