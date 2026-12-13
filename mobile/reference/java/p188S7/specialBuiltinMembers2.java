package p188S7;

import java.util.Map;
import p068G7.KotlinBuiltIns;
import p098J7.CallableMemberDescriptor;
import p098J7.SimpleFunctionDescriptor;
import p284b8.methodSignatureMapping4;
import p368i8.Name2;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S7.e, reason: use source file name */
/* JADX INFO: compiled from: specialBuiltinMembers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class specialBuiltinMembers2 extends SpecialGenericSignatures {

    /* JADX INFO: renamed from: o */
    public static final specialBuiltinMembers2 f9489o = new specialBuiltinMembers2();

    /* JADX INFO: renamed from: S7.e$a */
    /* JADX INFO: compiled from: specialBuiltinMembers.kt */
    public static final class a extends Lambda implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SimpleFunctionDescriptor f9490e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SimpleFunctionDescriptor simpleFunctionDescriptor) {
            super(1);
            this.f9490e = simpleFunctionDescriptor;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CallableMemberDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(SpecialGenericSignatures.f9457a.m10902j().containsKey(methodSignatureMapping4.m15871d(this.f9490e)));
        }
    }

    /* JADX INFO: renamed from: i */
    public final Name2 m10947i(SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
        Map<String, Name2> mapM10902j = SpecialGenericSignatures.f9457a.m10902j();
        String strM15871d = methodSignatureMapping4.m15871d(functionDescriptor);
        if (strM15871d == null) {
            return null;
        }
        return mapM10902j.get(strM15871d);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m10948j(SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
        return KotlinBuiltIns.m3939g0(functionDescriptor) && DescriptorUtils2.m37633f(functionDescriptor, false, new a(functionDescriptor), 1, null) != null;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m10949k(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        Intrinsics3.m34267g(simpleFunctionDescriptor, "<this>");
        return Intrinsics3.m34262b(simpleFunctionDescriptor.getName().m29900d(), "removeAt") && Intrinsics3.m34262b(methodSignatureMapping4.m15871d(simpleFunctionDescriptor), SpecialGenericSignatures.f9457a.m10900h().m10909d());
    }
}
