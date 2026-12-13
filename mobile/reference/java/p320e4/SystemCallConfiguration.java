package p320e4;

import java.util.ArrayList;
import java.util.List;
import p323e7.Unit;
import p334f7._Collections;
import p407m3.C9581a;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e4.f, reason: use source file name */
/* JADX INFO: compiled from: SystemCallConfiguration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\t¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"Le4/f;", "", "<init>", "()V", "Lkotlin/Function0;", "Le7/E;", "listener", "a", "(Lt7/a;)V", "", "b", "()Ljava/util/List;", "Lm3/a;", "Lm3/a;", "c", "()Lm3/a;", "useSystemCalls", "", "Ljava/util/List;", "finishOperationListeners", "Ljava/lang/Object;", "sync", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SystemCallConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C9581a useSystemCalls = new C9581a(true);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<InterfaceC10177a<Unit>> finishOperationListeners = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Object sync = new Object();

    /* JADX INFO: renamed from: a */
    public final void m27614a(InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        synchronized (this.sync) {
            this.finishOperationListeners.add(listener);
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC10177a<Unit>> m27615b() {
        List<InterfaceC10177a<Unit>> listM28194Z0;
        synchronized (this.sync) {
            listM28194Z0 = _Collections.m28194Z0(this.finishOperationListeners);
        }
        return listM28194Z0;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final C9581a getUseSystemCalls() {
        return this.useSystemCalls;
    }
}
