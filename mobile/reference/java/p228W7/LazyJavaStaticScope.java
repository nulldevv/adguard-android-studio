package p228W7;

import java.util.Collection;
import java.util.List;
import p009A8.KotlinType2;
import p098J7.PropertyDescriptor2;
import p098J7.ReceiverParameterDescriptor;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p218V7.context4;
import p258Z7.InterfaceC2692r;
import p334f7.Collections4;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W7.m, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaStaticScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class LazyJavaStaticScope extends LazyJavaScope {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LazyJavaStaticScope(context4 c10) {
        super(c10, null, 2, 0 == true ? 1 : 0);
        Intrinsics3.m34267g(c10, "c");
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: H */
    public LazyJavaScope.a mo13192H(InterfaceC2692r method, List<? extends TypeParameterDescriptor> methodTypeParameters, KotlinType2 returnType, List<? extends ValueParameterDescriptor> valueParameters) {
        Intrinsics3.m34267g(method, "method");
        Intrinsics3.m34267g(methodTypeParameters, "methodTypeParameters");
        Intrinsics3.m34267g(returnType, "returnType");
        Intrinsics3.m34267g(valueParameters, "valueParameters");
        return new LazyJavaScope.a(returnType, null, valueParameters, methodTypeParameters, false, Collections4.m28624m());
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: s */
    public void mo13225s(Name2 name, Collection<PropertyDescriptor2> result) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(result, "result");
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: z */
    public ReceiverParameterDescriptor mo13234z() {
        return null;
    }
}
