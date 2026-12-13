package p129M8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p323e7.Result2;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p378j7.CoroutineContextImpl4;
import p389k7.Intrinsics2;
import p400l7.DebugProbes2;
import p499u7.KMarkers;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M8.i, reason: use source file name */
/* JADX INFO: compiled from: SequenceBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0011\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\u00060\u001bj\u0002`\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010 R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R*\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b%\u0010)R\u0014\u0010.\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, m34209d2 = {"LM8/i;", "T", "LM8/j;", "", "Lj7/d;", "Le7/E;", "<init>", "()V", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "value", "a", "(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object;", "iterator", "c", "(Ljava/util/Iterator;Lj7/d;)Ljava/lang/Object;", "Le7/o;", "result", "resumeWith", "(Ljava/lang/Object;)V", IntegerTokenConverter.CONVERTER_KEY, "", "g", "()Ljava/lang/Throwable;", "", "Lkotlin/sequences/State;", "e", "I", "state", "Ljava/lang/Object;", "nextValue", "j", "Ljava/util/Iterator;", "nextIterator", "k", "Lj7/d;", "getNextStep", "()Lj7/d;", "(Lj7/d;)V", "nextStep", "Lj7/g;", "getContext", "()Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SequenceBuilder<T> extends SequenceBuilder2<T> implements Iterator<T>, Continuation<Unit>, KMarkers {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int state;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public T nextValue;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Iterator<? extends T> nextIterator;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Continuation<? super Unit> nextStep;

    @Override // p129M8.SequenceBuilder2
    /* JADX INFO: renamed from: a */
    public Object mo8173a(T t10, Continuation<? super Unit> continuation) {
        this.nextValue = t10;
        this.state = 3;
        this.nextStep = continuation;
        Object objM33856d = Intrinsics2.m33856d();
        if (objM33856d == Intrinsics2.m33856d()) {
            DebugProbes2.m34396c(continuation);
        }
        return objM33856d == Intrinsics2.m33856d() ? objM33856d : Unit.f31232a;
    }

    @Override // p129M8.SequenceBuilder2
    /* JADX INFO: renamed from: c */
    public Object mo8174c(Iterator<? extends T> it, Continuation<? super Unit> continuation) {
        if (!it.hasNext()) {
            return Unit.f31232a;
        }
        this.nextIterator = it;
        this.state = 2;
        this.nextStep = continuation;
        Object objM33856d = Intrinsics2.m33856d();
        if (objM33856d == Intrinsics2.m33856d()) {
            DebugProbes2.m34396c(continuation);
        }
        return objM33856d == Intrinsics2.m33856d() ? objM33856d : Unit.f31232a;
    }

    /* JADX INFO: renamed from: g */
    public final Throwable m8175g() {
        int i10 = this.state;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.state);
    }

    @Override // p378j7.Continuation
    public CoroutineContext4 getContext() {
        return CoroutineContextImpl4.f36107e;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i10 = this.state;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw m8175g();
                }
                Iterator<? extends T> it = this.nextIterator;
                Intrinsics3.m34264d(it);
                if (it.hasNext()) {
                    this.state = 2;
                    return true;
                }
                this.nextIterator = null;
            }
            this.state = 5;
            Continuation<? super Unit> continuation = this.nextStep;
            Intrinsics3.m34264d(continuation);
            this.nextStep = null;
            Result2.Companion companion = Result2.INSTANCE;
            continuation.resumeWith(Result2.m27668a(Unit.f31232a));
        }
    }

    /* JADX INFO: renamed from: i */
    public final T m8176i() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: k */
    public final void m8177k(Continuation<? super Unit> continuation) {
        this.nextStep = continuation;
    }

    @Override // java.util.Iterator
    public T next() throws Throwable {
        int i10 = this.state;
        if (i10 == 0 || i10 == 1) {
            return m8176i();
        }
        if (i10 == 2) {
            this.state = 1;
            Iterator<? extends T> it = this.nextIterator;
            Intrinsics3.m34264d(it);
            return it.next();
        }
        if (i10 != 3) {
            throw m8175g();
        }
        this.state = 0;
        T t10 = this.nextValue;
        this.nextValue = null;
        return t10;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // p378j7.Continuation
    public void resumeWith(Object result) throws Throwable {
        Result3.m27673b(result);
        this.state = 4;
    }
}
