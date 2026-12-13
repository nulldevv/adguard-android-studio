package p242a7;

import p160R6.CallableDescriptor;
import p160R6.ClassDescriptor;
import p160R6.PropertyDescriptor2;
import p297e7.JavaDescriptorUtil;
import p457u7.ExternalOverridabilityCondition;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.n, reason: use source file name */
/* JADX INFO: compiled from: FieldOverridabilityCondition.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class FieldOverridabilityCondition implements ExternalOverridabilityCondition {
    @Override // p457u7.ExternalOverridabilityCondition
    /* JADX INFO: renamed from: a */
    public ExternalOverridabilityCondition.b mo8847a(CallableDescriptor superDescriptor, CallableDescriptor subDescriptor, ClassDescriptor classDescriptor) {
        Intrinsics.m19859f(superDescriptor, "superDescriptor");
        Intrinsics.m19859f(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof PropertyDescriptor2) || !(superDescriptor instanceof PropertyDescriptor2)) {
            return ExternalOverridabilityCondition.b.UNKNOWN;
        }
        PropertyDescriptor2 propertyDescriptor2 = (PropertyDescriptor2) subDescriptor;
        PropertyDescriptor2 propertyDescriptor3 = (PropertyDescriptor2) superDescriptor;
        if (!Intrinsics.m19854a(propertyDescriptor2.getName(), propertyDescriptor3.getName())) {
            return ExternalOverridabilityCondition.b.UNKNOWN;
        }
        if (JavaDescriptorUtil.m14546a(propertyDescriptor2) && JavaDescriptorUtil.m14546a(propertyDescriptor3)) {
            return ExternalOverridabilityCondition.b.OVERRIDABLE;
        }
        return (JavaDescriptorUtil.m14546a(propertyDescriptor2) || JavaDescriptorUtil.m14546a(propertyDescriptor3)) ? ExternalOverridabilityCondition.b.INCOMPATIBLE : ExternalOverridabilityCondition.b.UNKNOWN;
    }

    @Override // p457u7.ExternalOverridabilityCondition
    /* JADX INFO: renamed from: b */
    public ExternalOverridabilityCondition.a mo8848b() {
        return ExternalOverridabilityCondition.a.BOTH;
    }
}
