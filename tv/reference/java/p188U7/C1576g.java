package p188U7;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p016B6.InterfaceC0107a;
import p025C6.KMarkers;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U7.g */
/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0007\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B-\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"LU7/g;", "", "T", "LU7/h;", "Lkotlin/Function0;", "getInitialValue", "Lkotlin/Function1;", "getNextValue", "<init>", "(LB6/a;Lkotlin/jvm/functions/Function1;)V", "", "iterator", "()Ljava/util/Iterator;", "a", "LB6/a;", "b", "Lkotlin/jvm/functions/Function1;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C1576g<T> implements Sequence2<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC0107a<T> getInitialValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<T, T> getNextValue;

    /* JADX INFO: renamed from: U7.g$a */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m19801d1 = {"\u0000!\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR$\u0010\u000f\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\u0006\"\u0004\b\r\u0010\u000eR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m19802d2 = {"U7/g$a", "", "Lm6/E;", "a", "()V", "next", "()Ljava/lang/Object;", "", "hasNext", "()Z", "e", "Ljava/lang/Object;", "getNextItem", "setNextItem", "(Ljava/lang/Object;)V", "nextItem", "", IntegerTokenConverter.CONVERTER_KEY, "I", "getNextState", "()I", "setNextState", "(I)V", "nextState", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a implements Iterator<T>, KMarkers {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public T nextItem;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public int nextState = -2;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C1576g<T> f5885j;

        public a(C1576g<T> c1576g) {
            this.f5885j = c1576g;
        }

        /* JADX INFO: renamed from: a */
        private final void m6862a() {
            T t9;
            if (this.nextState == -2) {
                t9 = (T) this.f5885j.getInitialValue.invoke();
            } else {
                Function1 function1 = this.f5885j.getNextValue;
                T t10 = this.nextItem;
                Intrinsics.m19856c(t10);
                t9 = (T) function1.invoke(t10);
            }
            this.nextItem = t9;
            this.nextState = t9 == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextState < 0) {
                m6862a();
            }
            return this.nextState == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.nextState < 0) {
                m6862a();
            }
            if (this.nextState == 0) {
                throw new NoSuchElementException();
            }
            T t9 = this.nextItem;
            Intrinsics.m19857d(t9, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.nextState = -1;
            return t9;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1576g(InterfaceC0107a<? extends T> getInitialValue, Function1<? super T, ? extends T> getNextValue) {
        Intrinsics.m19859f(getInitialValue, "getInitialValue");
        Intrinsics.m19859f(getNextValue, "getNextValue");
        this.getInitialValue = getInitialValue;
        this.getNextValue = getNextValue;
    }

    @Override // p188U7.Sequence2
    public Iterator<T> iterator() {
        return new a(this);
    }
}
