package p522w8;

import p098J7.ModuleDescriptor;
import p128M7.PackageFragmentDescriptorImpl;
import p368i8.FqName;
import p368i8.Name2;
import p489t8.MemberScope3;
import p543y8.DeserializedMemberScope;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.o, reason: use source file name */
/* JADX INFO: compiled from: DeserializedPackageFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DeserializedPackageFragment extends PackageFragmentDescriptorImpl {

    /* JADX INFO: renamed from: n */
    public final StorageManager f41632n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedPackageFragment(FqName fqName, StorageManager storageManager, ModuleDescriptor module) {
        super(module, fqName);
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(module, "module");
        this.f41632n = storageManager;
    }

    /* JADX INFO: renamed from: G0 */
    public abstract ClassDataFinder mo39686G0();

    /* JADX INFO: renamed from: H0 */
    public boolean m39687H0(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        MemberScope3 memberScope3Mo6451p = mo6451p();
        return (memberScope3Mo6451p instanceof DeserializedMemberScope) && ((DeserializedMemberScope) memberScope3Mo6451p).m40518q().contains(name);
    }

    /* JADX INFO: renamed from: I0 */
    public abstract void mo39688I0(context5 context5Var);
}
