package p188U7;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p025C6.KMarkers;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U7.e */
/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"LU7/e;", "T", "LU7/h;", "sequence", "", "sendWhen", "Lkotlin/Function1;", "predicate", "<init>", "(LU7/h;ZLkotlin/jvm/functions/Function1;)V", "", "iterator", "()Ljava/util/Iterator;", "a", "LU7/h;", "b", "Z", "c", "Lkotlin/jvm/functions/Function1;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C1574e<T> implements Sequence2<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Sequence2<T> sequence;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean sendWhen;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<T, Boolean> predicate;

    /* JADX INFO: renamed from: U7.e$a */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m19801d1 = {"\u0000%\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0002\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00018\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001c\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0003\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m19802d2 = {"U7/e$a", "", "next", "()Ljava/lang/Object;", "", "hasNext", "()Z", "Lm6/E;", "a", "()V", "e", "Ljava/util/Iterator;", "getIterator", "()Ljava/util/Iterator;", "iterator", "", IntegerTokenConverter.CONVERTER_KEY, "I", "getNextState", "()I", "setNextState", "(I)V", "nextState", "j", "Ljava/lang/Object;", "getNextItem", "setNextItem", "(Ljava/lang/Object;)V", "nextItem", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a implements Iterator<T>, KMarkers {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Iterator<T> iterator;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public int nextState = -1;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public T nextItem;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C1574e<T> f5874k;

        public a(C1574e<T> c1574e) {
            this.f5874k = c1574e;
            this.iterator = c1574e.sequence.iterator();
        }

        /* JADX INFO: renamed from: a */
        public final void m6855a() {
            while (this.iterator.hasNext()) {
                T next = this.iterator.next();
                if (((Boolean) this.f5874k.predicate.invoke(next)).booleanValue() == this.f5874k.sendWhen) {
                    this.nextItem = next;
                    this.nextState = 1;
                    return;
                }
            }
            this.nextState = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextState == -1) {
                m6855a();
            }
            return this.nextState == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.nextState == -1) {
                m6855a();
            }
            if (this.nextState == 0) {
                throw new NoSuchElementException();
            }
            T t9 = this.nextItem;
            this.nextItem = null;
            this.nextState = -1;
            return t9;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1574e(Sequence2<? extends T> sequence, boolean z9, Function1<? super T, Boolean> predicate) {
        Intrinsics.m19859f(sequence, "sequence");
        Intrinsics.m19859f(predicate, "predicate");
        this.sequence = sequence;
        this.sendWhen = z9;
        this.predicate = predicate;
    }

    @Override // p188U7.Sequence2
    public Iterator<T> iterator() {
        return new a(this);
    }
}
