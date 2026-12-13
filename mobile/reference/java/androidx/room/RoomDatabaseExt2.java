package androidx.room;

import p159P8.Job3;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$1, reason: use source file name */
/* JADX INFO: compiled from: RoomDatabaseExt.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 7, 1})
public final class RoomDatabaseExt2 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ Job3 $controlJob;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomDatabaseExt2(Job3 job3) {
        super(1);
        this.$controlJob = job3;
    }

    @Override // p568kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke2(th);
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th) {
        Job3.a.m10002a(this.$controlJob, null, 1, null);
    }
}
