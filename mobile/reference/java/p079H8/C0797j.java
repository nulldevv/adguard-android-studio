package p079H8;

import p009A8.KotlinType2;
import p059F8.TypeUtils2;
import p068G7.ReflectionTypes;
import p098J7.FunctionDescriptor;
import p098J7.ValueParameterDescriptor;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H8.j */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0797j implements InterfaceC0793f {

    /* JADX INFO: renamed from: a */
    public static final C0797j f3299a = new C0797j();

    /* JADX INFO: renamed from: b */
    public static final String f3300b = "second parameter must be of type KProperty<*> or its supertype";

    @Override // p079H8.InterfaceC0793f
    /* JADX INFO: renamed from: a */
    public String mo4473a(FunctionDescriptor functionDescriptor) {
        return InterfaceC0793f.a.m4475a(this, functionDescriptor);
    }

    @Override // p079H8.InterfaceC0793f
    /* JADX INFO: renamed from: b */
    public boolean mo4474b(FunctionDescriptor functionDescriptor) {
        Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
        ValueParameterDescriptor valueParameterDescriptor = functionDescriptor.mo1444i().get(1);
        ReflectionTypes.b bVar = ReflectionTypes.f2708k;
        Intrinsics3.m34264d(valueParameterDescriptor);
        KotlinType2 kotlinType2M4015a = bVar.m4015a(DescriptorUtils2.m37643p(valueParameterDescriptor));
        if (kotlinType2M4015a == null) {
            return false;
        }
        KotlinType2 type = valueParameterDescriptor.getType();
        Intrinsics3.m34266f(type, "getType(...)");
        return TypeUtils2.m3311r(kotlinType2M4015a, TypeUtils2.m3315v(type));
    }

    @Override // p079H8.InterfaceC0793f
    public String getDescription() {
        return f3300b;
    }
}
