package p571o3;

import androidx.core.app.NotificationCompat;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o3.a, reason: use source file name */
/* JADX INFO: compiled from: FlowOperations.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Lo3/a;", "Lo3/h;", "", "Lkotlin/Function1;", "Lo3/i;", "block", "<init>", "(Lkotlin/jvm/functions/Function1;)V", NotificationCompat.CATEGORY_STATUS, "b", "(Lo3/i;)Ljava/lang/Boolean;", "a", "Lkotlin/jvm/functions/Function1;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FlowOperations implements FlowOperations3<Boolean> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Function1<? super FlowOperationStatus, Boolean> block;

    public FlowOperations(Function1<? super FlowOperationStatus, Boolean> block) {
        Intrinsics3.m34267g(block, "block");
        this.block = block;
    }

    @Override // p571o3.FlowOperations3
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean mo36259a(FlowOperationStatus status) {
        Intrinsics3.m34267g(status, "status");
        return this.block.invoke(status);
    }
}
