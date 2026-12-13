package p188S7;

import p098J7.CallableMemberDescriptor;
import p098J7.FunctionDescriptor;
import p284b8.methodSignatureMapping4;
import p334f7._Collections;
import p368i8.Name2;
import p456q8.DescriptorUtils2;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S7.f, reason: use source file name */
/* JADX INFO: compiled from: specialBuiltinMembers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class specialBuiltinMembers3 extends SpecialGenericSignatures {

    /* JADX INFO: renamed from: o */
    public static final specialBuiltinMembers3 f9491o = new specialBuiltinMembers3();

    /* JADX INFO: renamed from: S7.f$a */
    /* JADX INFO: compiled from: specialBuiltinMembers.kt */
    public static final class a extends Lambda implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f9492e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CallableMemberDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(specialBuiltinMembers3.f9491o.m10954j(it));
        }
    }

    /* JADX INFO: renamed from: S7.f$b */
    /* JADX INFO: compiled from: specialBuiltinMembers.kt */
    public static final class b extends Lambda implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f9493e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CallableMemberDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf((it instanceof FunctionDescriptor) && specialBuiltinMembers3.f9491o.m10954j(it));
        }
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: k */
    public static final FunctionDescriptor m10952k(FunctionDescriptor functionDescriptor) {
        Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
        specialBuiltinMembers3 specialbuiltinmembers3 = f9491o;
        Name2 name = functionDescriptor.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        if (specialbuiltinmembers3.m10955l(name)) {
            return (FunctionDescriptor) DescriptorUtils2.m37633f(functionDescriptor, false, a.f9492e, 1, null);
        }
        return null;
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: m */
    public static final SpecialGenericSignatures.b m10953m(CallableMemberDescriptor callableMemberDescriptor) {
        CallableMemberDescriptor callableMemberDescriptorM37633f;
        String strM15871d;
        Intrinsics3.m34267g(callableMemberDescriptor, "<this>");
        SpecialGenericSignatures.a aVar = SpecialGenericSignatures.f9457a;
        if (!aVar.m10896d().contains(callableMemberDescriptor.getName()) || (callableMemberDescriptorM37633f = DescriptorUtils2.m37633f(callableMemberDescriptor, false, b.f9493e, 1, null)) == null || (strM15871d = methodSignatureMapping4.m15871d(callableMemberDescriptorM37633f)) == null) {
            return null;
        }
        return aVar.m10904l(strM15871d);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m10954j(CallableMemberDescriptor callableMemberDescriptor) {
        return _Collections.m28197b0(SpecialGenericSignatures.f9457a.m10897e(), methodSignatureMapping4.m15871d(callableMemberDescriptor));
    }

    /* JADX INFO: renamed from: l */
    public final boolean m10955l(Name2 name2) {
        Intrinsics3.m34267g(name2, "<this>");
        return SpecialGenericSignatures.f9457a.m10896d().contains(name2);
    }
}
