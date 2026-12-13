package androidx.core.os;

import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.os.HandlerKt$postDelayed$runnable$1, reason: use source file name */
/* JADX INFO: compiled from: Handler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "run", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
public final class Handler3 implements Runnable {
    final /* synthetic */ InterfaceC10177a<Unit> $action;

    public Handler3(InterfaceC10177a<Unit> interfaceC10177a) {
        this.$action = interfaceC10177a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.$action.invoke();
    }
}
