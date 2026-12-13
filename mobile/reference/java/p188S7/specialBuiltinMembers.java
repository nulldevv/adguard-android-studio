package p188S7;

import p009A8.KotlinType4;
import p019B8.TypeCheckingProcedure;
import p068G7.KotlinBuiltIns;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.PropertyAccessorDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p208U7.JavaClassDescriptor;
import p368i8.Name2;
import p412m8.DescriptorUtils;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S7.H, reason: use source file name */
/* JADX INFO: compiled from: specialBuiltinMembers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class specialBuiltinMembers {

    /* JADX INFO: renamed from: S7.H$a */
    /* JADX INFO: compiled from: specialBuiltinMembers.kt */
    public static final class a extends Lambda implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f9454e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CallableMemberDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(ClassicBuiltinSpecialProperties.f9500a.m10967b(DescriptorUtils2.m37647t(it)));
        }
    }

    /* JADX INFO: renamed from: S7.H$b */
    /* JADX INFO: compiled from: specialBuiltinMembers.kt */
    public static final class b extends Lambda implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f9455e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CallableMemberDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(specialBuiltinMembers2.f9489o.m10948j((SimpleFunctionDescriptor) it));
        }
    }

    /* JADX INFO: renamed from: S7.H$c */
    /* JADX INFO: compiled from: specialBuiltinMembers.kt */
    public static final class c extends Lambda implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f9456e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CallableMemberDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(KotlinBuiltIns.m3939g0(it) && specialBuiltinMembers3.m10953m(it) != null);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m10874a(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics3.m34267g(callableMemberDescriptor, "<this>");
        return m10877d(callableMemberDescriptor) != null;
    }

    /* JADX INFO: renamed from: b */
    public static final String m10875b(CallableMemberDescriptor callableMemberDescriptor) {
        CallableMemberDescriptor callableMemberDescriptorM37647t;
        Name2 name2M10947i;
        Intrinsics3.m34267g(callableMemberDescriptor, "callableMemberDescriptor");
        CallableMemberDescriptor callableMemberDescriptorM10876c = m10876c(callableMemberDescriptor);
        if (callableMemberDescriptorM10876c == null || (callableMemberDescriptorM37647t = DescriptorUtils2.m37647t(callableMemberDescriptorM10876c)) == null) {
            return null;
        }
        if (callableMemberDescriptorM37647t instanceof PropertyDescriptor2) {
            return ClassicBuiltinSpecialProperties.f9500a.m10966a(callableMemberDescriptorM37647t);
        }
        if (!(callableMemberDescriptorM37647t instanceof SimpleFunctionDescriptor) || (name2M10947i = specialBuiltinMembers2.f9489o.m10947i((SimpleFunctionDescriptor) callableMemberDescriptorM37647t)) == null) {
            return null;
        }
        return name2M10947i.m29900d();
    }

    /* JADX INFO: renamed from: c */
    public static final CallableMemberDescriptor m10876c(CallableMemberDescriptor callableMemberDescriptor) {
        if (KotlinBuiltIns.m3939g0(callableMemberDescriptor)) {
            return m10877d(callableMemberDescriptor);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final <T extends CallableMemberDescriptor> T m10877d(T t10) {
        Intrinsics3.m34267g(t10, "<this>");
        if (!SpecialGenericSignatures.f9457a.m10899g().contains(t10.getName()) && !BuiltinSpecialProperties.f9494a.m10961d().contains(DescriptorUtils2.m37647t(t10).getName())) {
            return null;
        }
        if ((t10 instanceof PropertyDescriptor2) || (t10 instanceof PropertyAccessorDescriptor)) {
            return (T) DescriptorUtils2.m37633f(t10, false, a.f9454e, 1, null);
        }
        if (t10 instanceof SimpleFunctionDescriptor) {
            return (T) DescriptorUtils2.m37633f(t10, false, b.f9455e, 1, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final <T extends CallableMemberDescriptor> T m10878e(T t10) {
        Intrinsics3.m34267g(t10, "<this>");
        T t11 = (T) m10877d(t10);
        if (t11 != null) {
            return t11;
        }
        specialBuiltinMembers3 specialbuiltinmembers3 = specialBuiltinMembers3.f9491o;
        Name2 name = t10.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        if (specialbuiltinmembers3.m10955l(name)) {
            return (T) DescriptorUtils2.m37633f(t10, false, c.f9456e, 1, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m10879f(ClassDescriptor classDescriptor, CallableDescriptor specialCallableDescriptor) {
        Intrinsics3.m34267g(classDescriptor, "<this>");
        Intrinsics3.m34267g(specialCallableDescriptor, "specialCallableDescriptor");
        DeclarationDescriptor declarationDescriptorMo1427b = specialCallableDescriptor.mo1427b();
        Intrinsics3.m34265e(declarationDescriptorMo1427b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        KotlinType4 kotlinType4Mo6912r = ((ClassDescriptor) declarationDescriptorMo1427b).mo6912r();
        Intrinsics3.m34266f(kotlinType4Mo6912r, "getDefaultType(...)");
        for (ClassDescriptor classDescriptorM35197s = DescriptorUtils.m35197s(classDescriptor); classDescriptorM35197s != null; classDescriptorM35197s = DescriptorUtils.m35197s(classDescriptorM35197s)) {
            if (!(classDescriptorM35197s instanceof JavaClassDescriptor) && TypeCheckingProcedure.m972b(classDescriptorM35197s.mo6912r(), kotlinType4Mo6912r) != null) {
                return !KotlinBuiltIns.m3939g0(classDescriptorM35197s);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m10880g(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics3.m34267g(callableMemberDescriptor, "<this>");
        return DescriptorUtils2.m37647t(callableMemberDescriptor).mo1427b() instanceof JavaClassDescriptor;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m10881h(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics3.m34267g(callableMemberDescriptor, "<this>");
        return m10880g(callableMemberDescriptor) || KotlinBuiltIns.m3939g0(callableMemberDescriptor);
    }
}
