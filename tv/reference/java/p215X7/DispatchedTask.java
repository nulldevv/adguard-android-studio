package p215X7;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.CancellationException;
import p267c8.DispatchedContinuation;
import p267c8.ThreadContext;
import p298e8.Tasks4;
import p298e8.Tasks5;
import p376m6.C6618b;
import p376m6.Result2;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X7.P, reason: use source file name */
/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH ¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e8 X \u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m19802d2 = {"LX7/P;", "T", "Le8/h;", "Lkotlinx/coroutines/SchedulerTask;", "", "resumeMode", "<init>", "(I)V", "", "k", "()Ljava/lang/Object;", "takenState", "", "cause", "Lm6/E;", "a", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "state", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "f", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "run", "()V", "exception", "finallyException", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "j", "I", "Lr6/d;", "e", "()Lr6/d;", "delegate", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class DispatchedTask<T> extends Tasks4 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int resumeMode;

    public DispatchedTask(int i9) {
        this.resumeMode = i9;
    }

    /* JADX INFO: renamed from: e */
    public abstract Continuation<T> mo7865e();

    /* JADX INFO: renamed from: f */
    public Throwable mo7866f(Object state) {
        CompletionState3 completionState3 = state instanceof CompletionState3 ? (CompletionState3) state : null;
        if (completionState3 != null) {
            return completionState3.cause;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final void m7868i(Throwable exception, Throwable finallyException) {
        if (exception == null && finallyException == null) {
            return;
        }
        if (exception != null && finallyException != null) {
            C6618b.m21597a(exception, finallyException);
        }
        if (exception == null) {
            exception = finallyException;
        }
        Intrinsics.m19856c(exception);
        CoroutineExceptionHandler2.m7826a(mo7865e().getContext(), new C1789J("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", exception));
    }

    /* JADX INFO: renamed from: k */
    public abstract Object mo7869k();

    @Override // java.lang.Runnable
    public final void run() {
        Object objM21612a;
        Object objM21612a2;
        Tasks5 tasks5 = this.taskContext;
        try {
            Continuation<T> continuationMo7865e = mo7865e();
            Intrinsics.m19857d(continuationMo7865e, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuationMo7865e;
            Continuation<T> continuation = dispatchedContinuation.continuation;
            Object obj = dispatchedContinuation.countOrElement;
            CoroutineContext4 context = continuation.getContext();
            Object objM10336c = ThreadContext.m10336c(context, obj);
            CoroutineContext2<?> coroutineContext2M7817g = objM10336c != ThreadContext.f8565a ? CoroutineContext.m7817g(continuation, context, objM10336c) : null;
            try {
                CoroutineContext4 context2 = continuation.getContext();
                Object objMo7869k = mo7869k();
                Throwable thMo7866f = mo7866f(objMo7869k);
                Job3 job3 = (thMo7866f == null && DispatchedTask2.m7871b(this.resumeMode)) ? (Job3) context2.get(Job3.INSTANCE) : null;
                if (job3 != null && !job3.mo7918f()) {
                    CancellationException cancellationExceptionMo7985B = job3.mo7985B();
                    mo7864a(objMo7869k, cancellationExceptionMo7985B);
                    Result2.Companion companion = Result2.INSTANCE;
                    continuation.resumeWith(Result2.m21612a(Result3.m21616a(cancellationExceptionMo7985B)));
                } else if (thMo7866f != null) {
                    Result2.Companion companion2 = Result2.INSTANCE;
                    continuation.resumeWith(Result2.m21612a(Result3.m21616a(thMo7866f)));
                } else {
                    Result2.Companion companion3 = Result2.INSTANCE;
                    continuation.resumeWith(Result2.m21612a(mo7867g(objMo7869k)));
                }
                Unit unit = Unit.f18551a;
                if (coroutineContext2M7817g == null || coroutineContext2M7817g.m7845J0()) {
                    ThreadContext.m10334a(context, objM10336c);
                }
                try {
                    tasks5.mo14774a();
                    objM21612a2 = Result2.m21612a(Unit.f18551a);
                } catch (Throwable th) {
                    Result2.Companion companion4 = Result2.INSTANCE;
                    objM21612a2 = Result2.m21612a(Result3.m21616a(th));
                }
                m7868i(null, Result2.m21613b(objM21612a2));
            } catch (Throwable th2) {
                if (coroutineContext2M7817g == null || coroutineContext2M7817g.m7845J0()) {
                    ThreadContext.m10334a(context, objM10336c);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                Result2.Companion companion5 = Result2.INSTANCE;
                tasks5.mo14774a();
                objM21612a = Result2.m21612a(Unit.f18551a);
            } catch (Throwable th4) {
                Result2.Companion companion6 = Result2.INSTANCE;
                objM21612a = Result2.m21612a(Result3.m21616a(th4));
            }
            m7868i(th3, Result2.m21613b(objM21612a));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public <T> T mo7867g(Object state) {
        return state;
    }

    /* JADX INFO: renamed from: a */
    public void mo7864a(Object takenState, Throwable cause) {
    }
}
