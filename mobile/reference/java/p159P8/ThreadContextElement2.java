package p159P8;

import ch.qos.logback.core.CoreConstants;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: P8.G0, reason: use source file name */
/* JADX INFO: compiled from: ThreadContextElement.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LP8/G0;", "S", "Lj7/g$b;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "p", "(Lj7/g;)Ljava/lang/Object;", "oldState", "Le7/E;", "s0", "(Lj7/g;Ljava/lang/Object;)V", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public interface ThreadContextElement2<S> extends CoroutineContext4.b {

    /* JADX INFO: renamed from: P8.G0$a */
    /* JADX INFO: compiled from: ThreadContextElement.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static <S, R> R m9843a(ThreadContextElement2<S> threadContextElement2, R r10, Function2<? super R, ? super CoroutineContext4.b, ? extends R> function2) {
            return (R) CoroutineContext4.b.a.m33166a(threadContextElement2, r10, function2);
        }

        /* JADX INFO: renamed from: b */
        public static <S> CoroutineContext4 m9844b(ThreadContextElement2<S> threadContextElement2, CoroutineContext4 coroutineContext4) {
            return CoroutineContext4.b.a.m33169d(threadContextElement2, coroutineContext4);
        }
    }

    /* JADX INFO: renamed from: p */
    S mo9841p(CoroutineContext4 context);

    /* JADX INFO: renamed from: s0 */
    void mo9842s0(CoroutineContext4 context, S oldState);
}
