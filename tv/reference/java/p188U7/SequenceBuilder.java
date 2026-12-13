package p188U7;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p025C6.KMarkers;
import p376m6.Result2;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl4;
import p436s6.Intrinsics3;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U7.i, reason: use source file name */
/* JADX INFO: compiled from: SequenceBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0011\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\u00060\u001bj\u0002`\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R*\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b$\u0010(R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, m19802d2 = {"LU7/i;", "T", "LU7/j;", "", "Lr6/d;", "Lm6/E;", "<init>", "()V", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "value", "a", "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "iterator", "e", "(Ljava/util/Iterator;Lr6/d;)Ljava/lang/Object;", "Lm6/o;", "result", "resumeWith", "(Ljava/lang/Object;)V", IntegerTokenConverter.CONVERTER_KEY, "", "g", "()Ljava/lang/Throwable;", "", "Lkotlin/sequences/State;", "I", "state", "Ljava/lang/Object;", "nextValue", "j", "Ljava/util/Iterator;", "nextIterator", "k", "Lr6/d;", "getNextStep", "()Lr6/d;", "(Lr6/d;)V", "nextStep", "Lr6/g;", "getContext", "()Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SequenceBuilder<T> extends SequenceBuilder2<T> implements Iterator<T>, Continuation<Unit>, KMarkers {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int state;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public T nextValue;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Iterator<? extends T> nextIterator;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Continuation<? super Unit> nextStep;

    @Override // p188U7.SequenceBuilder2
    /* JADX INFO: renamed from: a */
    public Object mo6863a(T t9, Continuation<? super Unit> continuation) {
        this.nextValue = t9;
        this.state = 3;
        this.nextStep = continuation;
        Object objM23916d = Intrinsics3.m23916d();
        if (objM23916d == Intrinsics3.m23916d()) {
            DebugProbes2.m24795c(continuation);
        }
        return objM23916d == Intrinsics3.m23916d() ? objM23916d : Unit.f18551a;
    }

    @Override // p188U7.SequenceBuilder2
    /* JADX INFO: renamed from: e */
    public Object mo6864e(Iterator<? extends T> it, Continuation<? super Unit> continuation) {
        if (!it.hasNext()) {
            return Unit.f18551a;
        }
        this.nextIterator = it;
        this.state = 2;
        this.nextStep = continuation;
        Object objM23916d = Intrinsics3.m23916d();
        if (objM23916d == Intrinsics3.m23916d()) {
            DebugProbes2.m24795c(continuation);
        }
        return objM23916d == Intrinsics3.m23916d() ? objM23916d : Unit.f18551a;
    }

    /* JADX INFO: renamed from: g */
    public final Throwable m6865g() {
        int i9 = this.state;
        if (i9 == 4) {
            return new NoSuchElementException();
        }
        if (i9 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.state);
    }

    @Override // p426r6.Continuation
    public CoroutineContext4 getContext() {
        return CoroutineContextImpl4.f20125e;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i9 = this.state;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 == 2 || i9 == 3) {
                        return true;
                    }
                    if (i9 == 4) {
                        return false;
                    }
                    throw m6865g();
                }
                Iterator<? extends T> it = this.nextIterator;
                Intrinsics.m19856c(it);
                if (it.hasNext()) {
                    this.state = 2;
                    return true;
                }
                this.nextIterator = null;
            }
            this.state = 5;
            Continuation<? super Unit> continuation = this.nextStep;
            Intrinsics.m19856c(continuation);
            this.nextStep = null;
            Result2.Companion companion = Result2.INSTANCE;
            continuation.resumeWith(Result2.m21612a(Unit.f18551a));
        }
    }

    /* JADX INFO: renamed from: i */
    public final T m6866i() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: k */
    public final void m6867k(Continuation<? super Unit> continuation) {
        this.nextStep = continuation;
    }

    @Override // java.util.Iterator
    public T next() throws Throwable {
        int i9 = this.state;
        if (i9 == 0 || i9 == 1) {
            return m6866i();
        }
        if (i9 == 2) {
            this.state = 1;
            Iterator<? extends T> it = this.nextIterator;
            Intrinsics.m19856c(it);
            return it.next();
        }
        if (i9 != 3) {
            throw m6865g();
        }
        this.state = 0;
        T t9 = this.nextValue;
        this.nextValue = null;
        return t9;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // p426r6.Continuation
    public void resumeWith(Object result) throws Throwable {
        Result3.m21617b(result);
        this.state = 4;
    }
}
