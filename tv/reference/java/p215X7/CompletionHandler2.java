package p215X7;

import p267c8.LockFreeLinkedList3;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X7.y, reason: use source file name */
/* JADX INFO: compiled from: CompletionHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00020\u00012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0003H¦\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LX7/y;", "Lc8/q;", "Lkotlin/Function1;", "", "Lm6/E;", "Lkotlinx/coroutines/CompletionHandler;", "<init>", "()V", "cause", "t", "(Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class CompletionHandler2 extends LockFreeLinkedList3 implements Function1<Throwable, Unit> {
    /* JADX INFO: renamed from: t */
    public abstract void mo7821t(Throwable cause);
}
