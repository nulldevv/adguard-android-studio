package p524r2;

import androidx.core.app.NotificationCompat;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: r2.l, reason: use source file name */
/* JADX INFO: compiled from: FlowOperations.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"Lr2/l;", "Lr2/h;", "Lm6/E;", "Lkotlin/Function1;", "Lr2/i;", "block", "<init>", "(Lkotlin/jvm/functions/Function1;)V", NotificationCompat.CATEGORY_STATUS, "b", "(Lr2/i;)V", "a", "Lkotlin/jvm/functions/Function1;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FlowOperations5 implements FlowOperations3<Unit> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function1<FlowOperationStatus, Unit> block;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowOperations5(Function1<? super FlowOperationStatus, Unit> block) {
        Intrinsics.m19859f(block, "block");
        this.block = block;
    }

    @Override // p524r2.FlowOperations3
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo23681a(FlowOperationStatus flowOperationStatus) {
        m23718b(flowOperationStatus);
        return Unit.f18551a;
    }

    /* JADX INFO: renamed from: b */
    public void m23718b(FlowOperationStatus status) {
        Intrinsics.m19859f(status, "status");
        this.block.invoke(status);
    }
}
