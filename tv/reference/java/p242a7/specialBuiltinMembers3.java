package p242a7;

import p007A6.JvmPlatformAnnotations;
import p160R6.CallableMemberDescriptor;
import p160R6.FunctionDescriptor;
import p347j7.methodSignatureMapping4;
import p386n6._Collections;
import p417q7.Name2;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a7.f, reason: use source file name */
/* JADX INFO: compiled from: specialBuiltinMembers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class specialBuiltinMembers3 extends SpecialGenericSignatures {

    /* JADX INFO: renamed from: o */
    public static final specialBuiltinMembers3 f7055o = new specialBuiltinMembers3();

    /* JADX INFO: renamed from: a7.f$a */
    /* JADX INFO: compiled from: specialBuiltinMembers.kt */
    public static final class a extends Lambda implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f7056e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CallableMemberDescriptor it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(specialBuiltinMembers3.f7055o.m8825j(it));
        }
    }

    /* JADX INFO: renamed from: a7.f$b */
    /* JADX INFO: compiled from: specialBuiltinMembers.kt */
    public static final class b extends Lambda implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f7057e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CallableMemberDescriptor it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf((it instanceof FunctionDescriptor) && specialBuiltinMembers3.f7055o.m8825j(it));
        }
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: k */
    public static final FunctionDescriptor m8823k(FunctionDescriptor functionDescriptor) {
        Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
        specialBuiltinMembers3 specialbuiltinmembers3 = f7055o;
        Name2 name = functionDescriptor.getName();
        Intrinsics.m19858e(name, "getName(...)");
        if (specialbuiltinmembers3.m8826l(name)) {
            return (FunctionDescriptor) DescriptorUtils2.m26258f(functionDescriptor, false, a.f7056e, 1, null);
        }
        return null;
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: m */
    public static final SpecialGenericSignatures.b m8824m(CallableMemberDescriptor callableMemberDescriptor) {
        CallableMemberDescriptor callableMemberDescriptorM26258f;
        String strM19028d;
        Intrinsics.m19859f(callableMemberDescriptor, "<this>");
        SpecialGenericSignatures.a aVar = SpecialGenericSignatures.f7021a;
        if (!aVar.m8767d().contains(callableMemberDescriptor.getName()) || (callableMemberDescriptorM26258f = DescriptorUtils2.m26258f(callableMemberDescriptor, false, b.f7057e, 1, null)) == null || (strM19028d = methodSignatureMapping4.m19028d(callableMemberDescriptorM26258f)) == null) {
            return null;
        }
        return aVar.m8775l(strM19028d);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m8825j(CallableMemberDescriptor callableMemberDescriptor) {
        return _Collections.m21905b0(SpecialGenericSignatures.f7021a.m8768e(), methodSignatureMapping4.m19028d(callableMemberDescriptor));
    }

    /* JADX INFO: renamed from: l */
    public final boolean m8826l(Name2 name2) {
        Intrinsics.m19859f(name2, "<this>");
        return SpecialGenericSignatures.f7021a.m8767d().contains(name2);
    }
}
