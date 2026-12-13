package p243a8;

import androidx.concurrent.futures.C2335a;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p215X7.CancellableContinuationImpl5;
import p376m6.Result2;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p436s6.IntrinsicsJvm;
import p446t6.DebugProbes2;
import p520b8.AbstractSharedFlow2;
import p520b8.AbstractSharedFlow3;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a8.z, reason: use source file name */
/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u0004J\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u000bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138\u0002X\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m19802d2 = {"La8/z;", "Lb8/c;", "La8/x;", "<init>", "()V", "flow", "", DateTokenConverter.CONVERTER_KEY, "(La8/x;)Z", "", "Lr6/d;", "Lm6/E;", "f", "(La8/x;)[Lr6/d;", "g", "h", "()Z", "e", "(Lr6/d;)Ljava/lang/Object;", "Lkotlinx/atomicfu/AtomicRef;", "", "_state", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class StateFlow5 extends AbstractSharedFlow3<StateFlow3<?>> {

    /* JADX INFO: renamed from: a */
    public static final AtomicReferenceFieldUpdater f7187a = AtomicReferenceFieldUpdater.newUpdater(StateFlow5.class, Object.class, "_state");
    private volatile Object _state;

    @Override // p520b8.AbstractSharedFlow3
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo8976a(StateFlow3<?> flow) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7187a;
        if (atomicReferenceFieldUpdater.get(this) != null) {
            return false;
        }
        atomicReferenceFieldUpdater.set(this, StateFlow4.f7185a);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final Object m8989e(Continuation<? super Unit> continuation) {
        CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m23915c(continuation), 1);
        cancellableContinuationImpl5.m7984z();
        if (!C2335a.m9216a(f7187a, this, StateFlow4.f7185a, cancellableContinuationImpl5)) {
            Result2.Companion companion = Result2.INSTANCE;
            cancellableContinuationImpl5.resumeWith(Result2.m21612a(Unit.f18551a));
        }
        Object objM7981w = cancellableContinuationImpl5.m7981w();
        if (objM7981w == Intrinsics3.m23916d()) {
            DebugProbes2.m24795c(continuation);
        }
        return objM7981w == Intrinsics3.m23916d() ? objM7981w : Unit.f18551a;
    }

    @Override // p520b8.AbstractSharedFlow3
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Continuation<Unit>[] mo8977b(StateFlow3<?> flow) {
        f7187a.set(this, null);
        return AbstractSharedFlow2.f8350a;
    }

    /* JADX INFO: renamed from: g */
    public final void m8991g() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7187a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null || obj == StateFlow4.f7186b) {
                return;
            }
            if (obj == StateFlow4.f7185a) {
                if (C2335a.m9216a(f7187a, this, obj, StateFlow4.f7186b)) {
                    return;
                }
            } else if (C2335a.m9216a(f7187a, this, obj, StateFlow4.f7185a)) {
                Result2.Companion companion = Result2.INSTANCE;
                ((CancellableContinuationImpl5) obj).resumeWith(Result2.m21612a(Unit.f18551a));
                return;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m8992h() {
        Object andSet = f7187a.getAndSet(this, StateFlow4.f7185a);
        Intrinsics.m19856c(andSet);
        return andSet == StateFlow4.f7186b;
    }
}
