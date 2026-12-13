package p159P8;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.CancellationException;
import p209U8.DispatchedContinuation;
import p209U8.ThreadContext;
import p229W8.Tasks4;
import p229W8.Tasks5;
import p323e7.C8050b;
import p323e7.Result2;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P8.P, reason: use source file name */
/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH ¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e8 X \u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m34209d2 = {"LP8/P;", "T", "LW8/h;", "Lkotlinx/coroutines/SchedulerTask;", "", "resumeMode", "<init>", "(I)V", "", "k", "()Ljava/lang/Object;", "takenState", "", "cause", "Le7/E;", "a", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "state", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "f", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "run", "()V", "exception", "finallyException", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "j", "I", "Lj7/d;", "c", "()Lj7/d;", "delegate", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class DispatchedTask<T> extends Tasks4 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int resumeMode;

    public DispatchedTask(int i10) {
        this.resumeMode = i10;
    }

    /* JADX INFO: renamed from: c */
    public abstract Continuation<T> mo9876c();

    /* JADX INFO: renamed from: f */
    public Throwable mo9877f(Object state) {
        CompletionState3 completionState3 = state instanceof CompletionState3 ? (CompletionState3) state : null;
        if (completionState3 != null) {
            return completionState3.cause;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final void m9879i(Throwable exception, Throwable finallyException) {
        if (exception == null && finallyException == null) {
            return;
        }
        if (exception != null && finallyException != null) {
            C8050b.m27653a(exception, finallyException);
        }
        if (exception == null) {
            exception = finallyException;
        }
        Intrinsics3.m34264d(exception);
        CoroutineExceptionHandler2.m9837a(mo9876c().getContext(), new C1714J("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", exception));
    }

    /* JADX INFO: renamed from: k */
    public abstract Object mo9880k();

    @Override // java.lang.Runnable
    public final void run() {
        Object objM27668a;
        Object objM27668a2;
        Tasks5 tasks5 = this.taskContext;
        try {
            Continuation<T> continuationMo9876c = mo9876c();
            Intrinsics3.m34265e(continuationMo9876c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuationMo9876c;
            Continuation<T> continuation = dispatchedContinuation.continuation;
            Object obj = dispatchedContinuation.countOrElement;
            CoroutineContext4 context = continuation.getContext();
            Object objM11914c = ThreadContext.m11914c(context, obj);
            CoroutineContext2<?> coroutineContext2M9828g = objM11914c != ThreadContext.f10488a ? CoroutineContext.m9828g(continuation, context, objM11914c) : null;
            try {
                CoroutineContext4 context2 = continuation.getContext();
                Object objMo9880k = mo9880k();
                Throwable thMo9877f = mo9877f(objMo9880k);
                Job3 job3 = (thMo9877f == null && DispatchedTask2.m9882b(this.resumeMode)) ? (Job3) context2.get(Job3.INSTANCE) : null;
                if (job3 != null && !job3.mo9929f()) {
                    CancellationException cancellationExceptionMo9996D = job3.mo9996D();
                    mo9875a(objMo9880k, cancellationExceptionMo9996D);
                    Result2.Companion companion = Result2.INSTANCE;
                    continuation.resumeWith(Result2.m27668a(Result3.m27672a(cancellationExceptionMo9996D)));
                } else if (thMo9877f != null) {
                    Result2.Companion companion2 = Result2.INSTANCE;
                    continuation.resumeWith(Result2.m27668a(Result3.m27672a(thMo9877f)));
                } else {
                    Result2.Companion companion3 = Result2.INSTANCE;
                    continuation.resumeWith(Result2.m27668a(mo9878g(objMo9880k)));
                }
                Unit unit = Unit.f31232a;
                if (coroutineContext2M9828g == null || coroutineContext2M9828g.m9856J0()) {
                    ThreadContext.m11912a(context, objM11914c);
                }
                try {
                    tasks5.mo13366a();
                    objM27668a2 = Result2.m27668a(Unit.f31232a);
                } catch (Throwable th) {
                    Result2.Companion companion4 = Result2.INSTANCE;
                    objM27668a2 = Result2.m27668a(Result3.m27672a(th));
                }
                m9879i(null, Result2.m27669b(objM27668a2));
            } catch (Throwable th2) {
                if (coroutineContext2M9828g == null || coroutineContext2M9828g.m9856J0()) {
                    ThreadContext.m11912a(context, objM11914c);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                Result2.Companion companion5 = Result2.INSTANCE;
                tasks5.mo13366a();
                objM27668a = Result2.m27668a(Unit.f31232a);
            } catch (Throwable th4) {
                Result2.Companion companion6 = Result2.INSTANCE;
                objM27668a = Result2.m27668a(Result3.m27672a(th4));
            }
            m9879i(th3, Result2.m27669b(objM27668a));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public <T> T mo9878g(Object state) {
        return state;
    }

    /* JADX INFO: renamed from: a */
    public void mo9875a(Object takenState, Throwable cause) {
    }
}
