package p188S7;

import p098J7.CallableDescriptor;
import p098J7.ClassDescriptor;
import p098J7.PropertyDescriptor2;
import p228W7.JavaDescriptorUtil;
import p412m8.ExternalOverridabilityCondition;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.n, reason: use source file name */
/* JADX INFO: compiled from: FieldOverridabilityCondition.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class FieldOverridabilityCondition implements ExternalOverridabilityCondition {
    @Override // p412m8.ExternalOverridabilityCondition
    /* JADX INFO: renamed from: a */
    public ExternalOverridabilityCondition.a mo10976a() {
        return ExternalOverridabilityCondition.a.BOTH;
    }

    @Override // p412m8.ExternalOverridabilityCondition
    /* JADX INFO: renamed from: b */
    public ExternalOverridabilityCondition.b mo10977b(CallableDescriptor superDescriptor, CallableDescriptor subDescriptor, ClassDescriptor classDescriptor) {
        Intrinsics3.m34267g(superDescriptor, "superDescriptor");
        Intrinsics3.m34267g(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof PropertyDescriptor2) || !(superDescriptor instanceof PropertyDescriptor2)) {
            return ExternalOverridabilityCondition.b.UNKNOWN;
        }
        PropertyDescriptor2 propertyDescriptor2 = (PropertyDescriptor2) subDescriptor;
        PropertyDescriptor2 propertyDescriptor3 = (PropertyDescriptor2) superDescriptor;
        if (!Intrinsics3.m34262b(propertyDescriptor2.getName(), propertyDescriptor3.getName())) {
            return ExternalOverridabilityCondition.b.UNKNOWN;
        }
        if (JavaDescriptorUtil.m13138a(propertyDescriptor2) && JavaDescriptorUtil.m13138a(propertyDescriptor3)) {
            return ExternalOverridabilityCondition.b.OVERRIDABLE;
        }
        return (JavaDescriptorUtil.m13138a(propertyDescriptor2) || JavaDescriptorUtil.m13138a(propertyDescriptor3)) ? ExternalOverridabilityCondition.b.INCOMPATIBLE : ExternalOverridabilityCondition.b.UNKNOWN;
    }
}
