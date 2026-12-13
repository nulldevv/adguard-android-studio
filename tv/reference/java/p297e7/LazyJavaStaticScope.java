package p297e7;

import java.util.Collection;
import java.util.List;
import p080I7.KotlinType2;
import p160R6.PropertyDescriptor2;
import p160R6.ReceiverParameterDescriptor;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p287d7.context6;
import p327h7.InterfaceC5541r;
import p386n6.Collections5;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e7.m, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaStaticScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class LazyJavaStaticScope extends LazyJavaScope {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LazyJavaStaticScope(context6 c9) {
        super(c9, null, 2, 0 == true ? 1 : 0);
        Intrinsics.m19859f(c9, "c");
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: H */
    public LazyJavaScope.a mo14600H(InterfaceC5541r method, List<? extends TypeParameterDescriptor> methodTypeParameters, KotlinType2 returnType, List<? extends ValueParameterDescriptor> valueParameters) {
        Intrinsics.m19859f(method, "method");
        Intrinsics.m19859f(methodTypeParameters, "methodTypeParameters");
        Intrinsics.m19859f(returnType, "returnType");
        Intrinsics.m19859f(valueParameters, "valueParameters");
        return new LazyJavaScope.a(returnType, null, valueParameters, methodTypeParameters, false, Collections5.m22325m());
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: s */
    public void mo14633s(Name2 name, Collection<PropertyDescriptor2> result) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(result, "result");
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: z */
    public ReceiverParameterDescriptor mo14642z() {
        return null;
    }
}
