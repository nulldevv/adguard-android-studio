package p067H3;

import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: H3.b, reason: use source file name */
/* JADX INFO: compiled from: TvDialogCreatedEvent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\u0018\u0000 \u00112\u00020\u0001:\u0001\tB\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\t\u0010\u0010¨\u0006\u0012"}, m19802d2 = {"LH3/b;", "", "Lkotlin/Function0;", "Lm6/E;", "processDismiss", "", "confirmationCode", "<init>", "(LB6/a;J)V", "a", "LB6/a;", "b", "()LB6/a;", "setProcessDismiss", "(LB6/a;)V", "J", "()J", "c", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogCreatedEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public InterfaceC0107a<Unit> processDismiss;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long confirmationCode;

    public TvDialogCreatedEvent(InterfaceC0107a<Unit> interfaceC0107a, long j9) {
        this.processDismiss = interfaceC0107a;
        this.confirmationCode = j9;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getConfirmationCode() {
        return this.confirmationCode;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC0107a<Unit> m2196b() {
        return this.processDismiss;
    }
}
