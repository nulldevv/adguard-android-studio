package p457u7;

import p160R6.CallableDescriptor;
import p160R6.ClassDescriptor;

/* JADX INFO: renamed from: u7.g, reason: use source file name */
/* JADX INFO: compiled from: ExternalOverridabilityCondition.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ExternalOverridabilityCondition {

    /* JADX INFO: renamed from: u7.g$a */
    /* JADX INFO: compiled from: ExternalOverridabilityCondition.java */
    public enum a {
        CONFLICTS_ONLY,
        SUCCESS_ONLY,
        BOTH
    }

    /* JADX INFO: renamed from: u7.g$b */
    /* JADX INFO: compiled from: ExternalOverridabilityCondition.java */
    public enum b {
        OVERRIDABLE,
        CONFLICT,
        INCOMPATIBLE,
        UNKNOWN
    }

    /* JADX INFO: renamed from: a */
    b mo8847a(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: b */
    a mo8848b();
}
