package p129M8;

import java.util.Iterator;
import p499u7.KMarkers;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M8.t */
/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\n\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\"\u0004\b\u0002\u0010\f2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\t0\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"LM8/t;", "T", "R", "LM8/h;", "sequence", "Lkotlin/Function1;", "transformer", "<init>", "(LM8/h;Lkotlin/jvm/functions/Function1;)V", "", "iterator", "()Ljava/util/Iterator;", "E", "e", "(Lkotlin/jvm/functions/Function1;)LM8/h;", "a", "LM8/h;", "b", "Lkotlin/jvm/functions/Function1;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C1293t<T, R> implements Sequence2<R> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Sequence2<T> sequence;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<T, R> transformer;

    /* JADX INFO: renamed from: M8.t$a */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m34208d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0002\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m34209d2 = {"M8/t$a", "", "next", "()Ljava/lang/Object;", "", "hasNext", "()Z", "e", "Ljava/util/Iterator;", "getIterator", "()Ljava/util/Iterator;", "iterator", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a implements Iterator<R>, KMarkers {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Iterator<T> iterator;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C1293t<T, R> f7115i;

        public a(C1293t<T, R> c1293t) {
            this.f7115i = c1293t;
            this.iterator = c1293t.sequence.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) this.f7115i.transformer.invoke(this.iterator.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1293t(Sequence2<? extends T> sequence, Function1<? super T, ? extends R> transformer) {
        Intrinsics3.m34267g(sequence, "sequence");
        Intrinsics3.m34267g(transformer, "transformer");
        this.sequence = sequence;
        this.transformer = transformer;
    }

    /* JADX INFO: renamed from: e */
    public final <E> Sequence2<E> m8255e(Function1<? super R, ? extends Iterator<? extends E>> iterator) {
        Intrinsics3.m34267g(iterator, "iterator");
        return new C1279f(this.sequence, this.transformer, iterator);
    }

    @Override // p129M8.Sequence2
    public Iterator<R> iterator() {
        return new a(this);
    }
}
