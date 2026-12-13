package p044E7;

import p017B7.MemberScope3;
import p062G7.DeserializedMemberScope;
import p071H7.StorageManager;
import p160R6.ModuleDescriptor;
import p187U6.PackageFragmentDescriptorImpl;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.o, reason: use source file name */
/* JADX INFO: compiled from: DeserializedPackageFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DeserializedPackageFragment extends PackageFragmentDescriptorImpl {

    /* JADX INFO: renamed from: n */
    public final StorageManager f1090n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedPackageFragment(FqName fqName, StorageManager storageManager, ModuleDescriptor module) {
        super(module, fqName);
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(module, "module");
        this.f1090n = storageManager;
    }

    /* JADX INFO: renamed from: G0 */
    public abstract ClassDataFinder mo1322G0();

    /* JADX INFO: renamed from: H0 */
    public boolean m1323H0(Name2 name) {
        Intrinsics.m19859f(name, "name");
        MemberScope3 memberScope3Mo1327o = mo1327o();
        return (memberScope3Mo1327o instanceof DeserializedMemberScope) && ((DeserializedMemberScope) memberScope3Mo1327o).m1863q().contains(name);
    }

    /* JADX INFO: renamed from: I0 */
    public abstract void mo1324I0(context contextVar);
}
