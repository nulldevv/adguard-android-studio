package p242a7;

import java.util.Collection;
import p133O6.KotlinBuiltIns;
import p160R6.CallableMemberDescriptor;
import p386n6._Collections;
import p417q7.Name2;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a7.i, reason: use source file name */
/* JADX INFO: compiled from: ClassicBuiltinSpecialProperties.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ClassicBuiltinSpecialProperties {

    /* JADX INFO: renamed from: a */
    public static final ClassicBuiltinSpecialProperties f7064a = new ClassicBuiltinSpecialProperties();

    /* JADX INFO: renamed from: a7.i$a */
    /* JADX INFO: compiled from: ClassicBuiltinSpecialProperties.kt */
    public static final class a extends Lambda implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f7065e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CallableMemberDescriptor it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(ClassicBuiltinSpecialProperties.f7064a.m8838b(it));
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m8837a(CallableMemberDescriptor callableMemberDescriptor) {
        Name2 name2;
        Intrinsics.m19859f(callableMemberDescriptor, "<this>");
        KotlinBuiltIns.m4880g0(callableMemberDescriptor);
        CallableMemberDescriptor callableMemberDescriptorM26258f = DescriptorUtils2.m26258f(DescriptorUtils2.m26272t(callableMemberDescriptor), false, a.f7065e, 1, null);
        if (callableMemberDescriptorM26258f == null || (name2 = BuiltinSpecialProperties.f7058a.m8829a().get(DescriptorUtils2.m26264l(callableMemberDescriptorM26258f))) == null) {
            return null;
        }
        return name2.m23597e();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8838b(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.m19859f(callableMemberDescriptor, "callableMemberDescriptor");
        if (BuiltinSpecialProperties.f7058a.m8832d().contains(callableMemberDescriptor.getName())) {
            return m8839c(callableMemberDescriptor);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m8839c(CallableMemberDescriptor callableMemberDescriptor) {
        if (_Collections.m21905b0(BuiltinSpecialProperties.f7058a.m8831c(), DescriptorUtils2.m26260h(callableMemberDescriptor)) && callableMemberDescriptor.mo3437i().isEmpty()) {
            return true;
        }
        if (!KotlinBuiltIns.m4880g0(callableMemberDescriptor)) {
            return false;
        }
        Collection<? extends CallableMemberDescriptor> collectionMo3434e = callableMemberDescriptor.mo3434e();
        Intrinsics.m19858e(collectionMo3434e, "getOverriddenDescriptors(...)");
        if (!collectionMo3434e.isEmpty()) {
            for (CallableMemberDescriptor callableMemberDescriptor2 : collectionMo3434e) {
                ClassicBuiltinSpecialProperties classicBuiltinSpecialProperties = f7064a;
                Intrinsics.m19856c(callableMemberDescriptor2);
                if (classicBuiltinSpecialProperties.m8838b(callableMemberDescriptor2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
