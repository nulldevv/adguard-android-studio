package p078H7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p068G7.BuiltInsPackageFragment;
import p068G7.FunctionInterfacePackageFragment;
import p098J7.ClassDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.PackageFragmentDescriptor;
import p118L7.ClassDescriptorFactory;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p334f7.Sets2;
import p334f7._Collections;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H7.a, reason: use source file name */
/* JADX INFO: compiled from: BuiltInFictitiousFunctionClassFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BuiltInFictitiousFunctionClassFactory implements ClassDescriptorFactory {

    /* JADX INFO: renamed from: a */
    public final StorageManager f3250a;

    /* JADX INFO: renamed from: b */
    public final ModuleDescriptor f3251b;

    public BuiltInFictitiousFunctionClassFactory(StorageManager storageManager, ModuleDescriptor module) {
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(module, "module");
        this.f3250a = storageManager;
        this.f3251b = module;
    }

    @Override // p118L7.ClassDescriptorFactory
    /* JADX INFO: renamed from: a */
    public Collection<ClassDescriptor> mo4411a(FqName packageFqName) {
        Intrinsics3.m34267g(packageFqName, "packageFqName");
        return Sets2.m28321d();
    }

    @Override // p118L7.ClassDescriptorFactory
    /* JADX INFO: renamed from: b */
    public boolean mo4412b(FqName packageFqName, Name2 name) {
        Intrinsics3.m34267g(packageFqName, "packageFqName");
        Intrinsics3.m34267g(name, "name");
        String strM29900d = name.m29900d();
        Intrinsics3.m34266f(strM29900d, "asString(...)");
        return (StringsJVM.m8988K(strM29900d, "Function", false, 2, null) || StringsJVM.m8988K(strM29900d, "KFunction", false, 2, null) || StringsJVM.m8988K(strM29900d, "SuspendFunction", false, 2, null) || StringsJVM.m8988K(strM29900d, "KSuspendFunction", false, 2, null)) && FunctionTypeKindExtractor.f3273c.m4458a().m4456c(packageFqName, strM29900d) != null;
    }

    @Override // p118L7.ClassDescriptorFactory
    /* JADX INFO: renamed from: c */
    public ClassDescriptor mo4413c(ClassId classId) {
        Intrinsics3.m34267g(classId, "classId");
        if (classId.m29861k() || classId.m29862l()) {
            return null;
        }
        String strM29865b = classId.m29859i().m29865b();
        Intrinsics3.m34266f(strM29865b, "asString(...)");
        if (!Strings2.m9018P(strM29865b, "Function", false, 2, null)) {
            return null;
        }
        FqName fqNameM29858h = classId.m29858h();
        Intrinsics3.m34266f(fqNameM29858h, "getPackageFqName(...)");
        FunctionTypeKindExtractor.b bVarM4456c = FunctionTypeKindExtractor.f3273c.m4458a().m4456c(fqNameM29858h, strM29865b);
        if (bVarM4456c == null) {
            return null;
        }
        FunctionTypeKind functionTypeKindM4459a = bVarM4456c.m4459a();
        int iM4460b = bVarM4456c.m4460b();
        List<PackageFragmentDescriptor> listMo6889H = this.f3251b.mo1430n0(fqNameM29858h).mo6889H();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo6889H) {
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
        PackageFragmentDescriptor packageFragmentDescriptor = (FunctionInterfacePackageFragment) _Collections.m28216n0(arrayList2);
        if (packageFragmentDescriptor == null) {
            packageFragmentDescriptor = (BuiltInsPackageFragment) _Collections.m28214l0(arrayList);
        }
        return new FunctionClassDescriptor(this.f3250a, packageFragmentDescriptor, functionTypeKindM4459a, iM4460b);
    }
}
