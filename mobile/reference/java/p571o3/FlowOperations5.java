package p571o3;

import androidx.core.app.NotificationCompat;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o3.l, reason: use source file name */
/* JADX INFO: compiled from: FlowOperations.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Lo3/l;", "Lo3/h;", "Le7/E;", "Lkotlin/Function1;", "Lo3/i;", "block", "<init>", "(Lkotlin/jvm/functions/Function1;)V", NotificationCompat.CATEGORY_STATUS, "b", "(Lo3/i;)V", "a", "Lkotlin/jvm/functions/Function1;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FlowOperations5 implements FlowOperations3<Unit> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function1<FlowOperationStatus, Unit> block;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowOperations5(Function1<? super FlowOperationStatus, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        this.block = block;
    }

    @Override // p571o3.FlowOperations3
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo36259a(FlowOperationStatus flowOperationStatus) {
        m36296b(flowOperationStatus);
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: b */
    public void m36296b(FlowOperationStatus status) {
        Intrinsics3.m34267g(status, "status");
        this.block.invoke(status);
    }
}
