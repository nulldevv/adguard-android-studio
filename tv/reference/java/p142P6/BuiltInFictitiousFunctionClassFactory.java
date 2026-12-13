package p142P6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p071H7.StorageManager;
import p133O6.BuiltInsPackageFragment;
import p133O6.FunctionInterfacePackageFragment;
import p160R6.ClassDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.PackageFragmentDescriptor;
import p178T6.ClassDescriptorFactory;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p386n6.Sets2;
import p386n6._Collections;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P6.a, reason: use source file name */
/* JADX INFO: compiled from: BuiltInFictitiousFunctionClassFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BuiltInFictitiousFunctionClassFactory implements ClassDescriptorFactory {

    /* JADX INFO: renamed from: a */
    public final StorageManager f4448a;

    /* JADX INFO: renamed from: b */
    public final ModuleDescriptor f4449b;

    public BuiltInFictitiousFunctionClassFactory(StorageManager storageManager, ModuleDescriptor module) {
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(module, "module");
        this.f4448a = storageManager;
        this.f4449b = module;
    }

    @Override // p178T6.ClassDescriptorFactory
    /* JADX INFO: renamed from: a */
    public boolean mo5224a(FqName packageFqName, Name2 name) {
        Intrinsics.m19859f(packageFqName, "packageFqName");
        Intrinsics.m19859f(name, "name");
        String strM23597e = name.m23597e();
        Intrinsics.m19858e(strM23597e, "asString(...)");
        return (StringsJVM.m7134K(strM23597e, "Function", false, 2, null) || StringsJVM.m7134K(strM23597e, "KFunction", false, 2, null) || StringsJVM.m7134K(strM23597e, "SuspendFunction", false, 2, null) || StringsJVM.m7134K(strM23597e, "KSuspendFunction", false, 2, null)) && FunctionTypeKindExtractor.f4471c.m5255a().m5253c(packageFqName, strM23597e) != null;
    }

    @Override // p178T6.ClassDescriptorFactory
    /* JADX INFO: renamed from: b */
    public Collection<ClassDescriptor> mo5225b(FqName packageFqName) {
        Intrinsics.m19859f(packageFqName, "packageFqName");
        return Sets2.m22029d();
    }

    @Override // p178T6.ClassDescriptorFactory
    /* JADX INFO: renamed from: c */
    public ClassDescriptor mo5226c(ClassId classId) {
        Intrinsics.m19859f(classId, "classId");
        if (classId.m23558k() || classId.m23559l()) {
            return null;
        }
        String strM23562b = classId.m23556i().m23562b();
        Intrinsics.m19858e(strM23562b, "asString(...)");
        if (!Strings2.m7164P(strM23562b, "Function", false, 2, null)) {
            return null;
        }
        FqName fqNameM23555h = classId.m23555h();
        Intrinsics.m19858e(fqNameM23555h, "getPackageFqName(...)");
        FunctionTypeKindExtractor.b bVarM5253c = FunctionTypeKindExtractor.f4471c.m5255a().m5253c(fqNameM23555h, strM23562b);
        if (bVarM5253c == null) {
            return null;
        }
        FunctionTypeKind functionTypeKindM5256a = bVarM5253c.m5256a();
        int iM5257b = bVarM5253c.m5257b();
        List<PackageFragmentDescriptor> listMo5773F = this.f4449b.mo3427r0(fqNameM23555h).mo5773F();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo5773F) {
            if (obj instanceof BuiltInsPackageFragment) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof FunctionInterfacePackageFragment) {
                arrayList2.add(obj2);
            }
        }
        PackageFragmentDescriptor packageFragmentDescriptor = (FunctionInterfacePackageFragment) _Collections.m21925o0(arrayList2);
        if (packageFragmentDescriptor == null) {
            packageFragmentDescriptor = (BuiltInsPackageFragment) _Collections.m21923m0(arrayList);
        }
        return new FunctionClassDescriptor(this.f4448a, packageFragmentDescriptor, functionTypeKindM5256a, iM5257b);
    }
}
