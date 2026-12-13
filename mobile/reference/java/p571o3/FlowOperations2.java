package p571o3;

import androidx.core.app.NotificationCompat;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o3.c, reason: use source file name */
/* JADX INFO: compiled from: FlowOperations.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"Lo3/c;", "Lo3/h;", "Le7/E;", "Lo3/i;", NotificationCompat.CATEGORY_STATUS, "c", "(Lo3/i;)V", "Lkotlin/Function0;", "a", "Lt7/a;", "b", "()Lt7/a;", "onCancel", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "block", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FlowOperations2 implements FlowOperations3<Unit> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC10177a<Unit> onCancel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<FlowOperationStatus, Unit> block;

    @Override // p571o3.FlowOperations3
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo36259a(FlowOperationStatus flowOperationStatus) {
        m36263c(flowOperationStatus);
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC10177a<Unit> m36262b() {
        return this.onCancel;
    }

    /* JADX INFO: renamed from: c */
    public void m36263c(FlowOperationStatus status) {
        Intrinsics3.m34267g(status, "status");
        this.block.invoke(status);
    }
}
