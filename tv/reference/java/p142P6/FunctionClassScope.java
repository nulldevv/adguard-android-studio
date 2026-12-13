package p142P6;

import java.util.List;
import p017B7.GivenFunctionsMemberScope;
import p071H7.StorageManager;
import p160R6.ClassDescriptor;
import p160R6.FunctionDescriptor;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P6.d, reason: use source file name */
/* JADX INFO: compiled from: FunctionClassScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class FunctionClassScope extends GivenFunctionsMemberScope {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionClassScope(StorageManager storageManager, FunctionClassDescriptor containingClass) {
        super(storageManager, containingClass);
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(containingClass, "containingClass");
    }

    @Override // p017B7.GivenFunctionsMemberScope
    /* JADX INFO: renamed from: i */
    public List<FunctionDescriptor> mo422i() {
        ClassDescriptor classDescriptorM425l = m425l();
        Intrinsics.m19857d(classDescriptorM425l, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        FunctionTypeKind functionTypeKindM5237R0 = ((FunctionClassDescriptor) classDescriptorM425l).m5237R0();
        if (Intrinsics.m19854a(functionTypeKindM5237R0, FunctionTypeKind.a.f4467e)) {
            return CollectionsJVM.m22317e(FunctionInvokeDescriptor.f4462L.m5246a((FunctionClassDescriptor) m425l(), false));
        }
        return Intrinsics.m19854a(functionTypeKindM5237R0, FunctionTypeKind.d.f4470e) ? CollectionsJVM.m22317e(FunctionInvokeDescriptor.f4462L.m5246a((FunctionClassDescriptor) m425l(), true)) : Collections5.m22325m();
    }
}
