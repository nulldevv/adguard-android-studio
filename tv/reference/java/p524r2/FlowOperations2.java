package p524r2;

import androidx.core.app.NotificationCompat;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: r2.c, reason: use source file name */
/* JADX INFO: compiled from: FlowOperations.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e¨\u0006\u0010"}, m19802d2 = {"Lr2/c;", "Lr2/h;", "Lm6/E;", "Lr2/i;", NotificationCompat.CATEGORY_STATUS, "c", "(Lr2/i;)V", "Lkotlin/Function0;", "a", "LB6/a;", "b", "()LB6/a;", "onCancel", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "block", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FlowOperations2 implements FlowOperations3<Unit> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC0107a<Unit> onCancel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<FlowOperationStatus, Unit> block;

    @Override // p524r2.FlowOperations3
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo23681a(FlowOperationStatus flowOperationStatus) {
        m23685c(flowOperationStatus);
        return Unit.f18551a;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC0107a<Unit> m23684b() {
        return this.onCancel;
    }

    /* JADX INFO: renamed from: c */
    public void m23685c(FlowOperationStatus status) {
        Intrinsics.m19859f(status, "status");
        this.block.invoke(status);
    }
}
