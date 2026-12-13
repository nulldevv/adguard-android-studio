package p242a7;

import java.util.Map;
import p133O6.KotlinBuiltIns;
import p160R6.CallableMemberDescriptor;
import p160R6.SimpleFunctionDescriptor;
import p347j7.methodSignatureMapping4;
import p417q7.Name2;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a7.e, reason: use source file name */
/* JADX INFO: compiled from: specialBuiltinMembers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class specialBuiltinMembers2 extends SpecialGenericSignatures {

    /* JADX INFO: renamed from: o */
    public static final specialBuiltinMembers2 f7053o = new specialBuiltinMembers2();

    /* JADX INFO: renamed from: a7.e$a */
    /* JADX INFO: compiled from: specialBuiltinMembers.kt */
    public static final class a extends Lambda implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SimpleFunctionDescriptor f7054e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SimpleFunctionDescriptor simpleFunctionDescriptor) {
            super(1);
            this.f7054e = simpleFunctionDescriptor;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CallableMemberDescriptor it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(SpecialGenericSignatures.f7021a.m8773j().containsKey(methodSignatureMapping4.m19028d(this.f7054e)));
        }
    }

    /* JADX INFO: renamed from: i */
    public final Name2 m8818i(SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
        Map<String, Name2> mapM8773j = SpecialGenericSignatures.f7021a.m8773j();
        String strM19028d = methodSignatureMapping4.m19028d(functionDescriptor);
        if (strM19028d == null) {
            return null;
        }
        return mapM8773j.get(strM19028d);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m8819j(SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
        return KotlinBuiltIns.m4880g0(functionDescriptor) && DescriptorUtils2.m26258f(functionDescriptor, false, new a(functionDescriptor), 1, null) != null;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m8820k(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        Intrinsics.m19859f(simpleFunctionDescriptor, "<this>");
        return Intrinsics.m19854a(simpleFunctionDescriptor.getName().m23597e(), "removeAt") && Intrinsics.m19854a(methodSignatureMapping4.m19028d(simpleFunctionDescriptor), SpecialGenericSignatures.f7021a.m8771h().m8780d());
    }
}
