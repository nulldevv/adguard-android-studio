package p323h3;

import java.util.ArrayList;
import java.util.List;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p402p2.C6860a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h3.f, reason: use source file name */
/* JADX INFO: compiled from: SystemCallConfiguration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\fR \u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m19802d2 = {"Lh3/f;", "", "<init>", "()V", "Lkotlin/Function0;", "Lm6/E;", "listener", "a", "(LB6/a;)V", "Lp2/a;", "Lp2/a;", "b", "()Lp2/a;", "useSystemCalls", "", "Ljava/util/List;", "finishOperationListeners", "c", "Ljava/lang/Object;", "sync", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SystemCallConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C6860a useSystemCalls = new C6860a(true);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<InterfaceC0107a<Unit>> finishOperationListeners = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Object sync = new Object();

    /* JADX INFO: renamed from: a */
    public final void m15361a(InterfaceC0107a<Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        synchronized (this.sync) {
            this.finishOperationListeners.add(listener);
            Unit unit = Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final C6860a getUseSystemCalls() {
        return this.useSystemCalls;
    }
}
