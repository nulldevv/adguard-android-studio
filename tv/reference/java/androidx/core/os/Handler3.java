package androidx.core.os;

import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.os.HandlerKt$postDelayed$runnable$1, reason: use source file name */
/* JADX INFO: compiled from: Handler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "run", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
public final class Handler3 implements Runnable {
    final /* synthetic */ InterfaceC0107a<Unit> $action;

    public Handler3(InterfaceC0107a<Unit> interfaceC0107a) {
        this.$action = interfaceC0107a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.$action.invoke();
    }
}
