package p044E7;

import java.util.Collection;
import java.util.List;
import p071H7.StorageManager;
import p071H7.storage4;
import p160R6.ModuleDescriptor;
import p160R6.PackageFragmentDescriptor;
import p160R6.PackageFragmentProvider3;
import p170S7.collections;
import p386n6.Collections5;
import p386n6.Sets2;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E7.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractDeserializedPackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDeserializedPackageFragmentProvider implements PackageFragmentProvider3 {

    /* JADX INFO: renamed from: a */
    public final StorageManager f1032a;

    /* JADX INFO: renamed from: b */
    public final KotlinMetadataFinder f1033b;

    /* JADX INFO: renamed from: c */
    public final ModuleDescriptor f1034c;

    /* JADX INFO: renamed from: d */
    public context f1035d;

    /* JADX INFO: renamed from: e */
    public final storage4<FqName, PackageFragmentDescriptor> f1036e;

    /* JADX INFO: renamed from: E7.a$a */
    /* JADX INFO: compiled from: AbstractDeserializedPackageFragmentProvider.kt */
    public static final class a extends Lambda implements Function1<FqName, PackageFragmentDescriptor> {
        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PackageFragmentDescriptor invoke(FqName fqName) {
            Intrinsics.m19859f(fqName, "fqName");
            DeserializedPackageFragment deserializedPackageFragmentMo1238d = AbstractDeserializedPackageFragmentProvider.this.mo1238d(fqName);
            if (deserializedPackageFragmentMo1238d == null) {
                return null;
            }
            deserializedPackageFragmentMo1238d.mo1324I0(AbstractDeserializedPackageFragmentProvider.this.m1239e());
            return deserializedPackageFragmentMo1238d;
        }
    }

    public AbstractDeserializedPackageFragmentProvider(StorageManager storageManager, KotlinMetadataFinder finder, ModuleDescriptor moduleDescriptor) {
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(finder, "finder");
        Intrinsics.m19859f(moduleDescriptor, "moduleDescriptor");
        this.f1032a = storageManager;
        this.f1033b = finder;
        this.f1034c = moduleDescriptor;
        this.f1036e = storageManager.mo2310i(new a());
    }

    @Override // p160R6.PackageFragmentProvider3
    /* JADX INFO: renamed from: a */
    public void mo1235a(FqName fqName, Collection<PackageFragmentDescriptor> packageFragments) {
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(packageFragments, "packageFragments");
        collections.m6154a(packageFragments, this.f1036e.invoke(fqName));
    }

    @Override // p160R6.PackageFragmentProvider
    /* JADX INFO: renamed from: b */
    public List<PackageFragmentDescriptor> mo1236b(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        return Collections5.m22329q(this.f1036e.invoke(fqName));
    }

    @Override // p160R6.PackageFragmentProvider3
    /* JADX INFO: renamed from: c */
    public boolean mo1237c(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        return (this.f1036e.mo2336m(fqName) ? (PackageFragmentDescriptor) this.f1036e.invoke(fqName) : mo1238d(fqName)) == null;
    }

    /* JADX INFO: renamed from: d */
    public abstract DeserializedPackageFragment mo1238d(FqName fqName);

    /* JADX INFO: renamed from: e */
    public final context m1239e() {
        context contextVar = this.f1035d;
        if (contextVar != null) {
            return contextVar;
        }
        Intrinsics.m19876w("components");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final KotlinMetadataFinder m1240f() {
        return this.f1033b;
    }

    /* JADX INFO: renamed from: g */
    public final ModuleDescriptor m1241g() {
        return this.f1034c;
    }

    /* JADX INFO: renamed from: h */
    public final StorageManager m1242h() {
        return this.f1032a;
    }

    /* JADX INFO: renamed from: i */
    public final void m1243i(context contextVar) {
        Intrinsics.m19859f(contextVar, "<set-?>");
        this.f1035d = contextVar;
    }

    @Override // p160R6.PackageFragmentProvider
    /* JADX INFO: renamed from: q */
    public Collection<FqName> mo1244q(FqName fqName, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        return Sets2.m22029d();
    }
}
