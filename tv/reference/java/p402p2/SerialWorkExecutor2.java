package p402p2;

import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p2.L, reason: use source file name */
/* JADX INFO: compiled from: SerialWorkExecutor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Lp2/K;", "Lkotlin/Function0;", "Lm6/E;", "block", "a", "(Lp2/K;LB6/a;)V", "concurrency_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class SerialWorkExecutor2 {
    /* JADX INFO: renamed from: a */
    public static final void m22971a(SerialWorkExecutor serialWorkExecutor, InterfaceC0107a<Unit> block) {
        Intrinsics.m19859f(serialWorkExecutor, "<this>");
        Intrinsics.m19859f(block, "block");
        if (serialWorkExecutor.mo22969c()) {
            block.invoke();
        } else {
            serialWorkExecutor.mo22949a(block);
        }
    }
}
