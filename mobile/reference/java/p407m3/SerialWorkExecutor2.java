package p407m3;

import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m3.M, reason: use source file name */
/* JADX INFO: compiled from: SerialWorkExecutor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lm3/L;", "Lkotlin/Function0;", "Le7/E;", "block", "a", "(Lm3/L;Lt7/a;)V", "concurrency_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class SerialWorkExecutor2 {
    /* JADX INFO: renamed from: a */
    public static final void m34952a(SerialWorkExecutor serialWorkExecutor, InterfaceC10177a<Unit> block) {
        Intrinsics3.m34267g(serialWorkExecutor, "<this>");
        Intrinsics3.m34267g(block, "block");
        if (serialWorkExecutor.mo34950c()) {
            block.invoke();
        } else {
            serialWorkExecutor.mo34931d(block);
        }
    }
}
