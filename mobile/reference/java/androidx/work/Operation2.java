package androidx.work;

import ch.qos.logback.core.net.SyslogConstants;
import java.util.concurrent.ExecutionException;
import p159P8.CancellableContinuationImpl5;
import p267a6.ListenableFuture;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p389k7.IntrinsicsJvm;
import p400l7.ContinuationImpl3;
import p400l7.DebugMetadata;
import p400l7.DebugProbes2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.InlineMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.work.OperationKt, reason: use source file name */
/* JADX INFO: compiled from: Operation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0004"}, m34209d2 = {"Landroidx/work/Operation;", "Landroidx/work/Operation$State$SUCCESS;", "await", "(Landroidx/work/Operation;Lj7/d;)Ljava/lang/Object;", "work-runtime_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Operation2 {

    /* JADX INFO: renamed from: androidx.work.OperationKt$await$1 */
    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    @DebugMetadata(m34385c = "androidx.work.OperationKt", m34386f = "Operation.kt", m34387l = {39}, m34388m = "await")
    public static final class C39711 extends ContinuationImpl3 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C39711(Continuation<? super C39711> continuation) {
            super(continuation);
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Operation2.await(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object await(Operation operation, Continuation<? super Operation.State.SUCCESS> continuation) throws Throwable {
        C39711 c39711;
        Object obj;
        if (continuation instanceof C39711) {
            c39711 = (C39711) continuation;
            int i10 = c39711.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c39711.label = i10 - Integer.MIN_VALUE;
            } else {
                c39711 = new C39711(continuation);
            }
        } else {
            c39711 = new C39711(continuation);
        }
        Object objM9992w = c39711.result;
        Object objM33856d = Intrinsics2.m33856d();
        int i11 = c39711.label;
        if (i11 == 0) {
            Result3.m27673b(objM9992w);
            ListenableFuture<Operation.State.SUCCESS> result = operation.getResult();
            Intrinsics3.m34266f(result, "result");
            if (result.isDone()) {
                try {
                    obj = result.get();
                } catch (ExecutionException e10) {
                    Throwable cause = e10.getCause();
                    if (cause == null) {
                        throw e10;
                    }
                    throw cause;
                }
            } else {
                c39711.L$0 = result;
                c39711.label = 1;
                CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m33855c(c39711), 1);
                cancellableContinuationImpl5.m9995z();
                result.addListener(new ListenableFuture4(cancellableContinuationImpl5, result), DirectExecutor.INSTANCE);
                cancellableContinuationImpl5.mo9961d(new ListenableFuture5(result));
                objM9992w = cancellableContinuationImpl5.m9992w();
                if (objM9992w == Intrinsics2.m33856d()) {
                    DebugProbes2.m34396c(c39711);
                }
                if (objM9992w == objM33856d) {
                    return objM33856d;
                }
            }
            Intrinsics3.m34266f(obj, "result.await()");
            return obj;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Result3.m27673b(objM9992w);
        obj = objM9992w;
        Intrinsics3.m34266f(obj, "result.await()");
        return obj;
    }

    private static final Object await$$forInline(Operation operation, Continuation<? super Operation.State.SUCCESS> continuation) throws Throwable {
        Object objM9992w;
        ListenableFuture<Operation.State.SUCCESS> result = operation.getResult();
        Intrinsics3.m34266f(result, "result");
        if (result.isDone()) {
            try {
                objM9992w = result.get();
            } catch (ExecutionException e10) {
                Throwable cause = e10.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw e10;
            }
        } else {
            InlineMarker.m34260c(0);
            CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m33855c(continuation), 1);
            cancellableContinuationImpl5.m9995z();
            result.addListener(new ListenableFuture4(cancellableContinuationImpl5, result), DirectExecutor.INSTANCE);
            cancellableContinuationImpl5.mo9961d(new ListenableFuture5(result));
            Unit unit = Unit.f31232a;
            objM9992w = cancellableContinuationImpl5.m9992w();
            if (objM9992w == Intrinsics2.m33856d()) {
                DebugProbes2.m34396c(continuation);
            }
            InlineMarker.m34260c(1);
        }
        Intrinsics3.m34266f(objM9992w, "result.await()");
        return objM9992w;
    }
}
