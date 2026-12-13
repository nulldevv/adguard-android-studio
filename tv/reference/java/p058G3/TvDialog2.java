package p058G3;

import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p503z3.DialogInterface;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: G3.c, reason: use source file name */
/* JADX INFO: compiled from: TvDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004R*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, m19802d2 = {"LG3/c;", "Lz3/c;", "LG3/a;", "<init>", "()V", "Lm6/E;", "dismiss", "Lkotlin/Function0;", "e", "LB6/a;", "getProcessDismiss", "()LB6/a;", "c", "(LB6/a;)V", "processDismiss", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialog2 implements DialogInterface<TvDialog> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public InterfaceC0107a<Unit> processDismiss;

    /* JADX INFO: renamed from: c */
    public final void m1728c(InterfaceC0107a<Unit> interfaceC0107a) {
        this.processDismiss = interfaceC0107a;
    }

    @Override // p503z3.DialogInterface
    public void dismiss() {
        InterfaceC0107a<Unit> interfaceC0107a = this.processDismiss;
        if (interfaceC0107a != null) {
            interfaceC0107a.invoke();
        }
        this.processDismiss = null;
    }
}
