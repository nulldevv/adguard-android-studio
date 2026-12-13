package p188S7;

import java.util.Collection;
import p068G7.KotlinBuiltIns;
import p098J7.CallableMemberDescriptor;
import p334f7._Collections;
import p368i8.Name2;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S7.i, reason: use source file name */
/* JADX INFO: compiled from: ClassicBuiltinSpecialProperties.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ClassicBuiltinSpecialProperties {

    /* JADX INFO: renamed from: a */
    public static final ClassicBuiltinSpecialProperties f9500a = new ClassicBuiltinSpecialProperties();

    /* JADX INFO: renamed from: S7.i$a */
    /* JADX INFO: compiled from: ClassicBuiltinSpecialProperties.kt */
    public static final class a extends Lambda implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f9501e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CallableMemberDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(ClassicBuiltinSpecialProperties.f9500a.m10967b(it));
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m10966a(CallableMemberDescriptor callableMemberDescriptor) {
        Name2 name2;
        Intrinsics3.m34267g(callableMemberDescriptor, "<this>");
        KotlinBuiltIns.m3939g0(callableMemberDescriptor);
        CallableMemberDescriptor callableMemberDescriptorM37633f = DescriptorUtils2.m37633f(DescriptorUtils2.m37647t(callableMemberDescriptor), false, a.f9501e, 1, null);
        if (callableMemberDescriptorM37633f == null || (name2 = BuiltinSpecialProperties.f9494a.m10958a().get(DescriptorUtils2.m37639l(callableMemberDescriptorM37633f))) == null) {
            return null;
        }
        return name2.m29900d();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m10967b(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics3.m34267g(callableMemberDescriptor, "callableMemberDescriptor");
        if (BuiltinSpecialProperties.f9494a.m10961d().contains(callableMemberDescriptor.getName())) {
            return m10968c(callableMemberDescriptor);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m10968c(CallableMemberDescriptor callableMemberDescriptor) {
        if (_Collections.m28197b0(BuiltinSpecialProperties.f9494a.m10960c(), DescriptorUtils2.m37635h(callableMemberDescriptor)) && callableMemberDescriptor.mo1444i().isEmpty()) {
            return true;
        }
        if (!KotlinBuiltIns.m3939g0(callableMemberDescriptor)) {
            return false;
        }
        Collection<? extends CallableMemberDescriptor> collectionMo1441e = callableMemberDescriptor.mo1441e();
        Intrinsics3.m34266f(collectionMo1441e, "getOverriddenDescriptors(...)");
        if (!collectionMo1441e.isEmpty()) {
            for (CallableMemberDescriptor callableMemberDescriptor2 : collectionMo1441e) {
                ClassicBuiltinSpecialProperties classicBuiltinSpecialProperties = f9500a;
                Intrinsics3.m34264d(callableMemberDescriptor2);
                if (classicBuiltinSpecialProperties.m10967b(callableMemberDescriptor2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
