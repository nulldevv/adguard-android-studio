package p571o3;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o3.b, reason: use source file name */
/* JADX INFO: compiled from: FlowMessages.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Lo3/b;", "Lo3/g;", "Lo3/e;", "flow", "<init>", "(Lo3/e;)V", "b", "Lo3/e;", "()Lo3/e;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FlowMessages extends FlowMessages3 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Flow4 flow;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowMessages(Flow4 flow) {
        super("Cancel all and enqueue flow", null);
        Intrinsics3.m34267g(flow, "flow");
        this.flow = flow;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Flow4 getFlow() {
        return this.flow;
    }
}
