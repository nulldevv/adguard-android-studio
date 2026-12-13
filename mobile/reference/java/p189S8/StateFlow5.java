package p189S8;

import androidx.concurrent.futures.C3056a;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p159P8.CancellableContinuationImpl5;
import p323e7.Result2;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p389k7.IntrinsicsJvm;
import p400l7.DebugProbes2;
import p559T8.AbstractSharedFlow2;
import p559T8.AbstractSharedFlow3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S8.z, reason: use source file name */
/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u0004J\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u000bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138\u0002X\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m34209d2 = {"LS8/z;", "LT8/c;", "LS8/x;", "<init>", "()V", "flow", "", DateTokenConverter.CONVERTER_KEY, "(LS8/x;)Z", "", "Lj7/d;", "Le7/E;", "f", "(LS8/x;)[Lj7/d;", "g", "h", "()Z", "e", "(Lj7/d;)Ljava/lang/Object;", "Lkotlinx/atomicfu/AtomicRef;", "", "_state", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class StateFlow5 extends AbstractSharedFlow3<StateFlow3<?>> {

    /* JADX INFO: renamed from: a */
    public static final AtomicReferenceFieldUpdater f9623a = AtomicReferenceFieldUpdater.newUpdater(StateFlow5.class, Object.class, "_state");
    private volatile Object _state;

    @Override // p559T8.AbstractSharedFlow3
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo11105a(StateFlow3<?> flow) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9623a;
        if (atomicReferenceFieldUpdater.get(this) != null) {
            return false;
        }
        atomicReferenceFieldUpdater.set(this, StateFlow4.f9621a);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final Object m11118e(Continuation<? super Unit> continuation) {
        CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m33855c(continuation), 1);
        cancellableContinuationImpl5.m9995z();
        if (!C3056a.m14866a(f9623a, this, StateFlow4.f9621a, cancellableContinuationImpl5)) {
            Result2.Companion companion = Result2.INSTANCE;
            cancellableContinuationImpl5.resumeWith(Result2.m27668a(Unit.f31232a));
        }
        Object objM9992w = cancellableContinuationImpl5.m9992w();
        if (objM9992w == Intrinsics2.m33856d()) {
            DebugProbes2.m34396c(continuation);
        }
        return objM9992w == Intrinsics2.m33856d() ? objM9992w : Unit.f31232a;
    }

    @Override // p559T8.AbstractSharedFlow3
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Continuation<Unit>[] mo11106b(StateFlow3<?> flow) {
        f9623a.set(this, null);
        return AbstractSharedFlow2.f10161a;
    }

    /* JADX INFO: renamed from: g */
    public final void m11120g() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9623a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null || obj == StateFlow4.f9622b) {
                return;
            }
            if (obj == StateFlow4.f9621a) {
                if (C3056a.m14866a(f9623a, this, obj, StateFlow4.f9622b)) {
                    return;
                }
            } else if (C3056a.m14866a(f9623a, this, obj, StateFlow4.f9621a)) {
                Result2.Companion companion = Result2.INSTANCE;
                ((CancellableContinuationImpl5) obj).resumeWith(Result2.m27668a(Unit.f31232a));
                return;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m11121h() {
        Object andSet = f9623a.getAndSet(this, StateFlow4.f9621a);
        Intrinsics3.m34264d(andSet);
        return andSet == StateFlow4.f9622b;
    }
}
