package p143P7;

import p080I7.KotlinType2;
import p125N7.TypeUtils2;
import p133O6.ReflectionTypes;
import p160R6.FunctionDescriptor;
import p160R6.ValueParameterDescriptor;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P7.j */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1186j implements InterfaceC1182f {

    /* JADX INFO: renamed from: a */
    public static final C1186j f4497a = new C1186j();

    /* JADX INFO: renamed from: b */
    public static final String f4498b = "second parameter must be of type KProperty<*> or its supertype";

    @Override // p143P7.InterfaceC1182f
    /* JADX INFO: renamed from: a */
    public boolean mo5270a(FunctionDescriptor functionDescriptor) {
        Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
        ValueParameterDescriptor valueParameterDescriptor = functionDescriptor.mo3437i().get(1);
        ReflectionTypes.b bVar = ReflectionTypes.f4042k;
        Intrinsics.m19856c(valueParameterDescriptor);
        KotlinType2 kotlinType2M4956a = bVar.m4956a(DescriptorUtils2.m26268p(valueParameterDescriptor));
        if (kotlinType2M4956a == null) {
            return false;
        }
        KotlinType2 type = valueParameterDescriptor.getType();
        Intrinsics.m19858e(type, "getType(...)");
        return TypeUtils2.m4682r(kotlinType2M4956a, TypeUtils2.m4686v(type));
    }

    @Override // p143P7.InterfaceC1182f
    /* JADX INFO: renamed from: b */
    public String mo5271b(FunctionDescriptor functionDescriptor) {
        return InterfaceC1182f.a.m5272a(this, functionDescriptor);
    }

    @Override // p143P7.InterfaceC1182f
    public String getDescription() {
        return f4498b;
    }
}
