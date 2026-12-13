package p129M8;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p499u7.KMarkers;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M8.f */
/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\n\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004BC\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R&\u0010\t\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"LM8/f;", "T", "R", "E", "LM8/h;", "sequence", "Lkotlin/Function1;", "transformer", "", "iterator", "<init>", "(LM8/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "()Ljava/util/Iterator;", "a", "LM8/h;", "b", "Lkotlin/jvm/functions/Function1;", "c", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C1279f<T, R, E> implements Sequence2<E> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Sequence2<T> sequence;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<T, R> transformer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<R, Iterator<E>> iterator;

    /* JADX INFO: renamed from: M8.f$a */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m34208d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0002\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00018\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"M8/f$a", "", "next", "()Ljava/lang/Object;", "", "hasNext", "()Z", "a", "e", "Ljava/util/Iterator;", "getIterator", "()Ljava/util/Iterator;", "iterator", IntegerTokenConverter.CONVERTER_KEY, "getItemIterator", "setItemIterator", "(Ljava/util/Iterator;)V", "itemIterator", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a implements Iterator<E>, KMarkers {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Iterator<T> iterator;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public Iterator<? extends E> itemIterator;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C1279f<T, R, E> f7077j;

        public a(C1279f<T, R, E> c1279f) {
            this.f7077j = c1279f;
            this.iterator = c1279f.sequence.iterator();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m8169a() {
            Iterator<? extends E> it = this.itemIterator;
            if (it != null && !it.hasNext()) {
                this.itemIterator = null;
            }
            while (this.itemIterator == null) {
                if (!this.iterator.hasNext()) {
                    return false;
                }
                Iterator<? extends E> it2 = (Iterator) this.f7077j.iterator.invoke(this.f7077j.transformer.invoke(this.iterator.next()));
                if (it2.hasNext()) {
                    this.itemIterator = it2;
                    break;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return m8169a();
        }

        @Override // java.util.Iterator
        public E next() {
            if (!m8169a()) {
                throw new NoSuchElementException();
            }
            Iterator<? extends E> it = this.itemIterator;
            Intrinsics3.m34264d(it);
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1279f(Sequence2<? extends T> sequence, Function1<? super T, ? extends R> transformer, Function1<? super R, ? extends Iterator<? extends E>> iterator) {
        Intrinsics3.m34267g(sequence, "sequence");
        Intrinsics3.m34267g(transformer, "transformer");
        Intrinsics3.m34267g(iterator, "iterator");
        this.sequence = sequence;
        this.transformer = transformer;
        this.iterator = iterator;
    }

    @Override // p129M8.Sequence2
    public Iterator<E> iterator() {
        return new a(this);
    }
}
