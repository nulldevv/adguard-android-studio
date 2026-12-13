package p412m8;

import java.util.Collection;
import p098J7.CallableMemberDescriptor;
import p098J7.DescriptorVisibilities;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m8.t, reason: use source file name */
/* JADX INFO: compiled from: VisibilityUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class VisibilityUtil {
    /* JADX INFO: renamed from: a */
    public static final CallableMemberDescriptor m35278a(Collection<? extends CallableMemberDescriptor> descriptors) {
        Integer numM6966d;
        Intrinsics3.m34267g(descriptors, "descriptors");
        descriptors.isEmpty();
        CallableMemberDescriptor callableMemberDescriptor = null;
        for (CallableMemberDescriptor callableMemberDescriptor2 : descriptors) {
            if (callableMemberDescriptor == null || ((numM6966d = DescriptorVisibilities.m6966d(callableMemberDescriptor.getVisibility(), callableMemberDescriptor2.getVisibility())) != null && numM6966d.intValue() < 0)) {
                callableMemberDescriptor = callableMemberDescriptor2;
            }
        }
        Intrinsics3.m34264d(callableMemberDescriptor);
        return callableMemberDescriptor;
    }
}
