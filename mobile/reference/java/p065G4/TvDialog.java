package p065G4;

import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p539y4.DialogInterface;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: G4.a, reason: use source file name */
/* JADX INFO: compiled from: TvDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004R*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, m34209d2 = {"LG4/a;", "Ly4/d;", "", "<init>", "()V", "Le7/E;", "dismiss", "Lkotlin/Function0;", "e", "Lt7/a;", "getProcessDismiss", "()Lt7/a;", "setProcessDismiss", "(Lt7/a;)V", "processDismiss", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TvDialog implements DialogInterface<Object> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public InterfaceC10177a<Unit> processDismiss;

    @Override // p539y4.DialogInterface
    public void dismiss() {
        InterfaceC10177a<Unit> interfaceC10177a = this.processDismiss;
        if (interfaceC10177a != null) {
            interfaceC10177a.invoke();
        }
        this.processDismiss = null;
    }
}
