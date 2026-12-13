package p215X7;

import ch.qos.logback.core.CoreConstants;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: X7.G0, reason: use source file name */
/* JADX INFO: compiled from: ThreadContextElement.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0001\u0010\u0005J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"LX7/G0;", "S", "Lr6/g$b;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "(Lr6/g;)Ljava/lang/Object;", "oldState", "Lm6/E;", "v0", "(Lr6/g;Ljava/lang/Object;)V", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public interface ThreadContextElement2<S> extends CoroutineContext4.b {

    /* JADX INFO: renamed from: X7.G0$a */
    /* JADX INFO: compiled from: ThreadContextElement.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static <S, R> R m7832a(ThreadContextElement2<S> threadContextElement2, R r9, Function2<? super R, ? super CoroutineContext4.b, ? extends R> function2) {
            return (R) CoroutineContext4.b.a.m23785a(threadContextElement2, r9, function2);
        }

        /* JADX INFO: renamed from: b */
        public static <S> CoroutineContext4 m7833b(ThreadContextElement2<S> threadContextElement2, CoroutineContext4 coroutineContext4) {
            return CoroutineContext4.b.a.m23788d(threadContextElement2, coroutineContext4);
        }
    }

    /* JADX INFO: renamed from: S */
    S mo7830S(CoroutineContext4 context);

    /* JADX INFO: renamed from: v0 */
    void mo7831v0(CoroutineContext4 context, S oldState);
}
