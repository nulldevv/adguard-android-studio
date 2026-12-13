package p128M7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p008A7.KProperty4;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.PackageFragmentDescriptor;
import p098J7.PackageFragmentProvider2;
import p098J7.PackageViewDescriptor;
import p108K7.Annotations3;
import p334f7.Iterables2;
import p334f7._Collections;
import p368i8.FqName;
import p488t7.InterfaceC10177a;
import p489t8.ChainedMemberScope;
import p489t8.LazyScopeAdapter;
import p489t8.MemberScope3;
import p553z8.StorageManager;
import p553z8.storage5;
import p553z8.storage7;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: M7.r, reason: use source file name */
/* JADX INFO: compiled from: LazyPackageViewDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public class LazyPackageViewDescriptorImpl extends DeclarationDescriptorImpl implements PackageViewDescriptor {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ KProperty4<Object>[] f7015o = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(LazyPackageViewDescriptorImpl.class), "fragments", "getFragments()Ljava/util/List;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(LazyPackageViewDescriptorImpl.class), "empty", "getEmpty()Z"))};

    /* JADX INFO: renamed from: j */
    public final ModuleDescriptorImpl3 f7016j;

    /* JADX INFO: renamed from: k */
    public final FqName f7017k;

    /* JADX INFO: renamed from: l */
    public final storage5 f7018l;

    /* JADX INFO: renamed from: m */
    public final storage5 f7019m;

    /* JADX INFO: renamed from: n */
    public final MemberScope3 f7020n;

    /* JADX INFO: renamed from: M7.r$a */
    /* JADX INFO: compiled from: LazyPackageViewDescriptorImpl.kt */
    public static final class a extends Lambda implements InterfaceC10177a<Boolean> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(PackageFragmentProvider2.m6887b(LazyPackageViewDescriptorImpl.this.mo6891o0().m8139N0(), LazyPackageViewDescriptorImpl.this.mo6890d()));
        }
    }

    /* JADX INFO: renamed from: M7.r$b */
    /* JADX INFO: compiled from: LazyPackageViewDescriptorImpl.kt */
    public static final class b extends Lambda implements InterfaceC10177a<List<? extends PackageFragmentDescriptor>> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends PackageFragmentDescriptor> invoke() {
            return PackageFragmentProvider2.m6888c(LazyPackageViewDescriptorImpl.this.mo6891o0().m8139N0(), LazyPackageViewDescriptorImpl.this.mo6890d());
        }
    }

    /* JADX INFO: renamed from: M7.r$c */
    /* JADX INFO: compiled from: LazyPackageViewDescriptorImpl.kt */
    public static final class c extends Lambda implements InterfaceC10177a<MemberScope3> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MemberScope3 invoke() {
            if (LazyPackageViewDescriptorImpl.this.isEmpty()) {
                return MemberScope3.b.f40053b;
            }
            List<PackageFragmentDescriptor> listMo6889H = LazyPackageViewDescriptorImpl.this.mo6889H();
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo6889H, 10));
            Iterator<T> it = listMo6889H.iterator();
            while (it.hasNext()) {
                arrayList.add(((PackageFragmentDescriptor) it.next()).mo6451p());
            }
            List listM28175I0 = _Collections.m28175I0(arrayList, new SubpackagesScope(LazyPackageViewDescriptorImpl.this.mo6891o0(), LazyPackageViewDescriptorImpl.this.mo6890d()));
            return ChainedMemberScope.f40006d.m38183a("package view scope for " + LazyPackageViewDescriptorImpl.this.mo6890d() + " in " + LazyPackageViewDescriptorImpl.this.mo6891o0().getName(), listM28175I0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyPackageViewDescriptorImpl(ModuleDescriptorImpl3 module, FqName fqName, StorageManager storageManager) {
        super(Annotations3.f6132a.m7218b(), fqName.m29871h());
        Intrinsics3.m34267g(module, "module");
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(storageManager, "storageManager");
        this.f7016j = module;
        this.f7017k = fqName;
        this.f7018l = storageManager.mo40849f(new b());
        this.f7019m = storageManager.mo40849f(new a());
        this.f7020n = new LazyScopeAdapter(storageManager, new c());
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public PackageViewDescriptor mo1427b() {
        if (mo6890d().m29867d()) {
            return null;
        }
        ModuleDescriptorImpl3 moduleDescriptorImpl3Mo6891o0 = mo6891o0();
        FqName fqNameM29868e = mo6890d().m29868e();
        Intrinsics3.m34266f(fqNameM29868e, "parent(...)");
        return moduleDescriptorImpl3Mo6891o0.mo1430n0(fqNameM29868e);
    }

    /* JADX INFO: renamed from: G0 */
    public final boolean m8113G0() {
        return ((Boolean) storage7.m40888a(this.f7019m, this, f7015o[1])).booleanValue();
    }

    @Override // p098J7.PackageViewDescriptor
    /* JADX INFO: renamed from: H */
    public List<PackageFragmentDescriptor> mo6889H() {
        return (List) storage7.m40888a(this.f7018l, this, f7015o[0]);
    }

    @Override // p098J7.PackageViewDescriptor
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public ModuleDescriptorImpl3 mo6891o0() {
        return this.f7016j;
    }

    @Override // p098J7.PackageViewDescriptor
    /* JADX INFO: renamed from: d */
    public FqName mo6890d() {
        return this.f7017k;
    }

    public boolean equals(Object obj) {
        PackageViewDescriptor packageViewDescriptor = obj instanceof PackageViewDescriptor ? (PackageViewDescriptor) obj : null;
        return packageViewDescriptor != null && Intrinsics3.m34262b(mo6890d(), packageViewDescriptor.mo6890d()) && Intrinsics3.m34262b(mo6891o0(), packageViewDescriptor.mo6891o0());
    }

    public int hashCode() {
        return (mo6891o0().hashCode() * 31) + mo6890d().hashCode();
    }

    @Override // p098J7.PackageViewDescriptor
    public boolean isEmpty() {
        return m8113G0();
    }

    @Override // p098J7.PackageViewDescriptor
    /* JADX INFO: renamed from: p */
    public MemberScope3 mo6892p() {
        return this.f7020n;
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> visitor, D d10) {
        Intrinsics3.m34267g(visitor, "visitor");
        return visitor.mo6948g(this, d10);
    }
}
