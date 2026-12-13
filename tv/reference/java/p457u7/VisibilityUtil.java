package p457u7;

import java.util.Collection;
import p160R6.CallableMemberDescriptor;
import p160R6.DescriptorVisibilities;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u7.t, reason: use source file name */
/* JADX INFO: compiled from: VisibilityUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class VisibilityUtil {
    /* JADX INFO: renamed from: a */
    public static final CallableMemberDescriptor m25405a(Collection<? extends CallableMemberDescriptor> descriptors) {
        Integer numM5845d;
        Intrinsics.m19859f(descriptors, "descriptors");
        descriptors.isEmpty();
        CallableMemberDescriptor callableMemberDescriptor = null;
        for (CallableMemberDescriptor callableMemberDescriptor2 : descriptors) {
            if (callableMemberDescriptor == null || ((numM5845d = DescriptorVisibilities.m5845d(callableMemberDescriptor.getVisibility(), callableMemberDescriptor2.getVisibility())) != null && numM5845d.intValue() < 0)) {
                callableMemberDescriptor = callableMemberDescriptor2;
            }
        }
        Intrinsics.m19856c(callableMemberDescriptor);
        return callableMemberDescriptor;
    }
}
