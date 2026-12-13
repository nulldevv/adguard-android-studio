package p412m8;

import p098J7.CallableDescriptor;
import p098J7.ClassDescriptor;

/* JADX INFO: renamed from: m8.g, reason: use source file name */
/* JADX INFO: compiled from: ExternalOverridabilityCondition.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ExternalOverridabilityCondition {

    /* JADX INFO: renamed from: m8.g$a */
    /* JADX INFO: compiled from: ExternalOverridabilityCondition.java */
    public enum a {
        CONFLICTS_ONLY,
        SUCCESS_ONLY,
        BOTH
    }

    /* JADX INFO: renamed from: m8.g$b */
    /* JADX INFO: compiled from: ExternalOverridabilityCondition.java */
    public enum b {
        OVERRIDABLE,
        CONFLICT,
        INCOMPATIBLE,
        UNKNOWN
    }

    /* JADX INFO: renamed from: a */
    a mo10976a();

    /* JADX INFO: renamed from: b */
    b mo10977b(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor);
}
