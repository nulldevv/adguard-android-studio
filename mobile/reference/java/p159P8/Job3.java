package p159P8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.CancellationException;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: P8.n0, reason: use source file name */
/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\bf\u0018\u0000 &2\u00020\u0001:\u0001'J\u0013\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\t\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\nH¦@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0019\u001a\u00020\u00182\u0018\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\u0014j\u0002`\u0016H&¢\u0006\u0004\b\u0019\u0010\u001aJ=\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00062\u0018\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\u0014j\u0002`\u0016H'¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010#\u001a\u0004\u0018\u00010\u00008&X§\u0004¢\u0006\f\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006("}, m34209d2 = {"LP8/n0;", "Lj7/g$b;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "D", "()Ljava/util/concurrent/CancellationException;", "", "start", "()Z", "cause", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/concurrent/CancellationException;)V", "LP8/t;", "child", "LP8/r;", "l0", "(LP8/t;)LP8/r;", "p0", "(Lj7/d;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/CompletionHandler;", "handler", "LP8/U;", "X", "(Lkotlin/jvm/functions/Function1;)LP8/U;", "onCancelling", "invokeImmediately", "v", "(ZZLkotlin/jvm/functions/Function1;)LP8/U;", "getParent", "()LP8/n0;", "getParent$annotations", "()V", "parent", "f", "isActive", DateTokenConverter.CONVERTER_KEY, "b", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public interface Job3 extends CoroutineContext4.b {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f8523e;

    /* JADX INFO: renamed from: P8.n0$a */
    /* JADX INFO: compiled from: Job.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m10002a(Job3 job3, CancellationException cancellationException, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                cancellationException = null;
            }
            job3.mo9998i(cancellationException);
        }

        /* JADX INFO: renamed from: b */
        public static <R> R m10003b(Job3 job3, R r10, Function2<? super R, ? super CoroutineContext4.b, ? extends R> function2) {
            return (R) CoroutineContext4.b.a.m33166a(job3, r10, function2);
        }

        /* JADX INFO: renamed from: c */
        public static <E extends CoroutineContext4.b> E m10004c(Job3 job3, CoroutineContext4.c<E> cVar) {
            return (E) CoroutineContext4.b.a.m33167b(job3, cVar);
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ Job2 m10005d(Job3 job3, boolean z9, boolean z10, Function1 function1, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i10 & 1) != 0) {
                z9 = false;
            }
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            return job3.mo10001v(z9, z10, function1);
        }

        /* JADX INFO: renamed from: e */
        public static CoroutineContext4 m10006e(Job3 job3, CoroutineContext4.c<?> cVar) {
            return CoroutineContext4.b.a.m33168c(job3, cVar);
        }

        /* JADX INFO: renamed from: f */
        public static CoroutineContext4 m10007f(Job3 job3, CoroutineContext4 coroutineContext4) {
            return CoroutineContext4.b.a.m33169d(job3, coroutineContext4);
        }
    }

    /* JADX INFO: renamed from: P8.n0$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Job.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"LP8/n0$b;", "Lj7/g$c;", "LP8/n0;", "<init>", "()V", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class Companion implements CoroutineContext4.c<Job3> {

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ Companion f8523e = new Companion();
    }

    /* JADX INFO: renamed from: D */
    CancellationException mo9996D();

    /* JADX INFO: renamed from: X */
    Job2 mo9997X(Function1<? super Throwable, Unit> handler);

    /* JADX INFO: renamed from: f */
    boolean mo9929f();

    Job3 getParent();

    /* JADX INFO: renamed from: i */
    void mo9998i(CancellationException cause);

    /* JADX INFO: renamed from: l0 */
    Job4 mo9999l0(Job6 child);

    /* JADX INFO: renamed from: p0 */
    Object mo10000p0(Continuation<? super Unit> continuation);

    boolean start();

    /* JADX INFO: renamed from: v */
    Job2 mo10001v(boolean onCancelling, boolean invokeImmediately, Function1<? super Throwable, Unit> handler);
}
