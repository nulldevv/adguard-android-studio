package p242a7;

import p080I7.KotlinType4;
import p089J7.TypeCheckingProcedure;
import p133O6.KotlinBuiltIns;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.PropertyAccessorDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p266c7.JavaClassDescriptor;
import p417q7.Name2;
import p457u7.DescriptorUtils;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a7.H, reason: use source file name */
/* JADX INFO: compiled from: specialBuiltinMembers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class specialBuiltinMembers {

    /* JADX INFO: renamed from: a7.H$a */
    /* JADX INFO: compiled from: specialBuiltinMembers.kt */
    public static final class a extends Lambda implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f7018e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CallableMemberDescriptor it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(ClassicBuiltinSpecialProperties.f7064a.m8838b(DescriptorUtils2.m26272t(it)));
        }
    }

    /* JADX INFO: renamed from: a7.H$b */
    /* JADX INFO: compiled from: specialBuiltinMembers.kt */
    public static final class b extends Lambda implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f7019e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CallableMemberDescriptor it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(specialBuiltinMembers2.f7053o.m8819j((SimpleFunctionDescriptor) it));
        }
    }

    /* JADX INFO: renamed from: a7.H$c */
    /* JADX INFO: compiled from: specialBuiltinMembers.kt */
    public static final class c extends Lambda implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f7020e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CallableMemberDescriptor it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(KotlinBuiltIns.m4880g0(it) && specialBuiltinMembers3.m8824m(it) != null);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m8745a(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.m19859f(callableMemberDescriptor, "<this>");
        return m8748d(callableMemberDescriptor) != null;
    }

    /* JADX INFO: renamed from: b */
    public static final String m8746b(CallableMemberDescriptor callableMemberDescriptor) {
        CallableMemberDescriptor callableMemberDescriptorM26272t;
        Name2 name2M8818i;
        Intrinsics.m19859f(callableMemberDescriptor, "callableMemberDescriptor");
        CallableMemberDescriptor callableMemberDescriptorM8747c = m8747c(callableMemberDescriptor);
        if (callableMemberDescriptorM8747c == null || (callableMemberDescriptorM26272t = DescriptorUtils2.m26272t(callableMemberDescriptorM8747c)) == null) {
            return null;
        }
        if (callableMemberDescriptorM26272t instanceof PropertyDescriptor2) {
            return ClassicBuiltinSpecialProperties.f7064a.m8837a(callableMemberDescriptorM26272t);
        }
        if (!(callableMemberDescriptorM26272t instanceof SimpleFunctionDescriptor) || (name2M8818i = specialBuiltinMembers2.f7053o.m8818i((SimpleFunctionDescriptor) callableMemberDescriptorM26272t)) == null) {
            return null;
        }
        return name2M8818i.m23597e();
    }

    /* JADX INFO: renamed from: c */
    public static final CallableMemberDescriptor m8747c(CallableMemberDescriptor callableMemberDescriptor) {
        if (KotlinBuiltIns.m4880g0(callableMemberDescriptor)) {
            return m8748d(callableMemberDescriptor);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final <T extends CallableMemberDescriptor> T m8748d(T t9) {
        Intrinsics.m19859f(t9, "<this>");
        if (!SpecialGenericSignatures.f7021a.m8770g().contains(t9.getName()) && !BuiltinSpecialProperties.f7058a.m8832d().contains(DescriptorUtils2.m26272t(t9).getName())) {
            return null;
        }
        if ((t9 instanceof PropertyDescriptor2) || (t9 instanceof PropertyAccessorDescriptor)) {
            return (T) DescriptorUtils2.m26258f(t9, false, a.f7018e, 1, null);
        }
        if (t9 instanceof SimpleFunctionDescriptor) {
            return (T) DescriptorUtils2.m26258f(t9, false, b.f7019e, 1, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final <T extends CallableMemberDescriptor> T m8749e(T t9) {
        Intrinsics.m19859f(t9, "<this>");
        T t10 = (T) m8748d(t9);
        if (t10 != null) {
            return t10;
        }
        specialBuiltinMembers3 specialbuiltinmembers3 = specialBuiltinMembers3.f7055o;
        Name2 name = t9.getName();
        Intrinsics.m19858e(name, "getName(...)");
        if (specialbuiltinmembers3.m8826l(name)) {
            return (T) DescriptorUtils2.m26258f(t9, false, c.f7020e, 1, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m8750f(ClassDescriptor classDescriptor, CallableDescriptor specialCallableDescriptor) {
        Intrinsics.m19859f(classDescriptor, "<this>");
        Intrinsics.m19859f(specialCallableDescriptor, "specialCallableDescriptor");
        DeclarationDescriptor declarationDescriptorMo1806b = specialCallableDescriptor.mo1806b();
        Intrinsics.m19857d(declarationDescriptorMo1806b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        KotlinType4 kotlinType4Mo1936r = ((ClassDescriptor) declarationDescriptorMo1806b).mo1936r();
        Intrinsics.m19858e(kotlinType4Mo1936r, "getDefaultType(...)");
        for (ClassDescriptor classDescriptorM25324s = DescriptorUtils.m25324s(classDescriptor); classDescriptorM25324s != null; classDescriptorM25324s = DescriptorUtils.m25324s(classDescriptorM25324s)) {
            if (!(classDescriptorM25324s instanceof JavaClassDescriptor) && TypeCheckingProcedure.m3158b(classDescriptorM25324s.mo1936r(), kotlinType4Mo1936r) != null) {
                return !KotlinBuiltIns.m4880g0(classDescriptorM25324s);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m8751g(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.m19859f(callableMemberDescriptor, "<this>");
        return DescriptorUtils2.m26272t(callableMemberDescriptor).mo1806b() instanceof JavaClassDescriptor;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m8752h(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.m19859f(callableMemberDescriptor, "<this>");
        return m8751g(callableMemberDescriptor) || KotlinBuiltIns.m4880g0(callableMemberDescriptor);
    }
}
