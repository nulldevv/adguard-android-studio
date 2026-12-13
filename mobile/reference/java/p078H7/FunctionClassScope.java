package p078H7;

import java.util.List;
import p098J7.ClassDescriptor;
import p098J7.FunctionDescriptor;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p489t8.GivenFunctionsMemberScope;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H7.d, reason: use source file name */
/* JADX INFO: compiled from: FunctionClassScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class FunctionClassScope extends GivenFunctionsMemberScope {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionClassScope(StorageManager storageManager, FunctionClassDescriptor containingClass) {
        super(storageManager, containingClass);
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(containingClass, "containingClass");
    }

    @Override // p489t8.GivenFunctionsMemberScope
    /* JADX INFO: renamed from: i */
    public List<FunctionDescriptor> mo2049i() {
        ClassDescriptor classDescriptorM38215l = m38215l();
        Intrinsics3.m34265e(classDescriptorM38215l, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        FunctionTypeKind functionTypeKindM4431R0 = ((FunctionClassDescriptor) classDescriptorM38215l).m4431R0();
        if (Intrinsics3.m34262b(functionTypeKindM4431R0, FunctionTypeKind.a.f3269e)) {
            return CollectionsJVM.m28616e(FunctionInvokeDescriptor.f3264L.m4449a((FunctionClassDescriptor) m38215l(), false));
        }
        return Intrinsics3.m34262b(functionTypeKindM4431R0, FunctionTypeKind.d.f3272e) ? CollectionsJVM.m28616e(FunctionInvokeDescriptor.f3264L.m4449a((FunctionClassDescriptor) m38215l(), true)) : Collections4.m28624m();
    }
}
