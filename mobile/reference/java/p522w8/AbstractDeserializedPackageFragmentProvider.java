package p522w8;

import java.util.Collection;
import java.util.List;
import p098J7.ModuleDescriptor;
import p098J7.PackageFragmentDescriptor;
import p098J7.PackageFragmentProvider3;
import p109K8.collections;
import p334f7.Collections4;
import p334f7.Sets2;
import p368i8.FqName;
import p368i8.Name2;
import p553z8.StorageManager;
import p553z8.storage4;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: w8.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractDeserializedPackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDeserializedPackageFragmentProvider implements PackageFragmentProvider3 {

    /* JADX INFO: renamed from: a */
    public final StorageManager f41574a;

    /* JADX INFO: renamed from: b */
    public final KotlinMetadataFinder f41575b;

    /* JADX INFO: renamed from: c */
    public final ModuleDescriptor f41576c;

    /* JADX INFO: renamed from: d */
    public context5 f41577d;

    /* JADX INFO: renamed from: e */
    public final storage4<FqName, PackageFragmentDescriptor> f41578e;

    /* JADX INFO: renamed from: w8.a$a */
    /* JADX INFO: compiled from: AbstractDeserializedPackageFragmentProvider.kt */
    public static final class a extends Lambda implements Function1<FqName, PackageFragmentDescriptor> {
        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PackageFragmentDescriptor invoke(FqName fqName) {
            Intrinsics3.m34267g(fqName, "fqName");
            DeserializedPackageFragment deserializedPackageFragmentMo6464d = AbstractDeserializedPackageFragmentProvider.this.mo6464d(fqName);
            if (deserializedPackageFragmentMo6464d == null) {
                return null;
            }
            deserializedPackageFragmentMo6464d.mo39688I0(AbstractDeserializedPackageFragmentProvider.this.m39616e());
            return deserializedPackageFragmentMo6464d;
        }
    }

    public AbstractDeserializedPackageFragmentProvider(StorageManager storageManager, KotlinMetadataFinder finder, ModuleDescriptor moduleDescriptor) {
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(finder, "finder");
        Intrinsics3.m34267g(moduleDescriptor, "moduleDescriptor");
        this.f41574a = storageManager;
        this.f41575b = finder;
        this.f41576c = moduleDescriptor;
        this.f41578e = storageManager.mo40852i(new a());
    }

    @Override // p098J7.PackageFragmentProvider
    /* JADX INFO: renamed from: a */
    public List<PackageFragmentDescriptor> mo6880a(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        return Collections4.m28628q(this.f41578e.invoke(fqName));
    }

    @Override // p098J7.PackageFragmentProvider3
    /* JADX INFO: renamed from: b */
    public void mo6882b(FqName fqName, Collection<PackageFragmentDescriptor> packageFragments) {
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(packageFragments, "packageFragments");
        collections.m7228a(packageFragments, this.f41578e.invoke(fqName));
    }

    @Override // p098J7.PackageFragmentProvider3
    /* JADX INFO: renamed from: c */
    public boolean mo6883c(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        return (this.f41578e.mo40878n(fqName) ? (PackageFragmentDescriptor) this.f41578e.invoke(fqName) : mo6464d(fqName)) == null;
    }

    /* JADX INFO: renamed from: d */
    public abstract DeserializedPackageFragment mo6464d(FqName fqName);

    /* JADX INFO: renamed from: e */
    public final context5 m39616e() {
        context5 context5Var = this.f41577d;
        if (context5Var != null) {
            return context5Var;
        }
        Intrinsics3.m34284x("components");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final KotlinMetadataFinder m39617f() {
        return this.f41575b;
    }

    /* JADX INFO: renamed from: g */
    public final ModuleDescriptor m39618g() {
        return this.f41576c;
    }

    /* JADX INFO: renamed from: h */
    public final StorageManager m39619h() {
        return this.f41574a;
    }

    /* JADX INFO: renamed from: i */
    public final void m39620i(context5 context5Var) {
        Intrinsics3.m34267g(context5Var, "<set-?>");
        this.f41577d = context5Var;
    }

    @Override // p098J7.PackageFragmentProvider
    /* JADX INFO: renamed from: l */
    public Collection<FqName> mo6881l(FqName fqName, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        return Sets2.m28321d();
    }
}
