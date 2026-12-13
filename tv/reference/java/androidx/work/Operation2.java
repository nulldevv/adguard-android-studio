package androidx.work;

import ch.qos.logback.core.net.SyslogConstants;
import java.util.concurrent.ExecutionException;
import p203W4.ListenableFuture;
import p215X7.CancellableContinuationImpl5;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p436s6.IntrinsicsJvm;
import p446t6.ContinuationImpl3;
import p446t6.DebugMetadata;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.InlineMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.work.OperationKt, reason: use source file name */
/* JADX INFO: compiled from: Operation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0004"}, m19802d2 = {"Landroidx/work/Operation;", "Landroidx/work/Operation$State$SUCCESS;", "await", "(Landroidx/work/Operation;Lr6/d;)Ljava/lang/Object;", "work-runtime_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Operation2 {

    /* JADX INFO: renamed from: androidx.work.OperationKt$await$1 */
    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    @DebugMetadata(m24784c = "androidx.work.OperationKt", m24785f = "Operation.kt", m24786l = {39}, m24787m = "await")
    public static final class C32501 extends ContinuationImpl3 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C32501(Continuation<? super C32501> continuation) {
            super(continuation);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Operation2.await(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object await(Operation operation, Continuation<? super Operation.State.SUCCESS> continuation) throws Throwable {
        C32501 c32501;
        Object obj;
        if (continuation instanceof C32501) {
            c32501 = (C32501) continuation;
            int i9 = c32501.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c32501.label = i9 - Integer.MIN_VALUE;
            } else {
                c32501 = new C32501(continuation);
            }
        } else {
            c32501 = new C32501(continuation);
        }
        Object objM7981w = c32501.result;
        Object objM23916d = Intrinsics3.m23916d();
        int i10 = c32501.label;
        if (i10 == 0) {
            Result3.m21617b(objM7981w);
            ListenableFuture<Operation.State.SUCCESS> result = operation.getResult();
            Intrinsics.m19858e(result, "result");
            if (result.isDone()) {
                try {
                    obj = result.get();
                } catch (ExecutionException e9) {
                    Throwable cause = e9.getCause();
                    if (cause == null) {
                        throw e9;
                    }
                    throw cause;
                }
            } else {
                c32501.L$0 = result;
                c32501.label = 1;
                CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m23915c(c32501), 1);
                cancellableContinuationImpl5.m7984z();
                result.addListener(new ListenableFuture4(cancellableContinuationImpl5, result), DirectExecutor.INSTANCE);
                cancellableContinuationImpl5.mo7950b(new ListenableFuture5(result));
                objM7981w = cancellableContinuationImpl5.m7981w();
                if (objM7981w == Intrinsics3.m23916d()) {
                    DebugProbes2.m24795c(c32501);
                }
                if (objM7981w == objM23916d) {
                    return objM23916d;
                }
            }
            Intrinsics.m19858e(obj, "result.await()");
            return obj;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Result3.m21617b(objM7981w);
        obj = objM7981w;
        Intrinsics.m19858e(obj, "result.await()");
        return obj;
    }

    private static final Object await$$forInline(Operation operation, Continuation<? super Operation.State.SUCCESS> continuation) throws Throwable {
        Object objM7981w;
        ListenableFuture<Operation.State.SUCCESS> result = operation.getResult();
        Intrinsics.m19858e(result, "result");
        if (result.isDone()) {
            try {
                objM7981w = result.get();
            } catch (ExecutionException e9) {
                Throwable cause = e9.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw e9;
            }
        } else {
            InlineMarker.m19853c(0);
            CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m23915c(continuation), 1);
            cancellableContinuationImpl5.m7984z();
            result.addListener(new ListenableFuture4(cancellableContinuationImpl5, result), DirectExecutor.INSTANCE);
            cancellableContinuationImpl5.mo7950b(new ListenableFuture5(result));
            Unit unit = Unit.f18551a;
            objM7981w = cancellableContinuationImpl5.m7981w();
            if (objM7981w == Intrinsics3.m23916d()) {
                DebugProbes2.m24795c(continuation);
            }
            InlineMarker.m19853c(1);
        }
        Intrinsics.m19858e(objM7981w, "result.await()");
        return objM7981w;
    }
}
