package p386n6;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import p025C6.KMarkers;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n6.H, reason: use source file name */
/* JADX INFO: compiled from: Iterators.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m19802d2 = {"Ln6/H;", "T", "", "Ln6/F;", "iterator", "<init>", "(Ljava/util/Iterator;)V", "", "hasNext", "()Z", "a", "()Ln6/F;", "e", "Ljava/util/Iterator;", "", IntegerTokenConverter.CONVERTER_KEY, "I", "index", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Iterators<T> implements Iterator<IndexedValue<? extends T>>, KMarkers {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Iterator<T> iterator;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int index;

    /* JADX WARN: Multi-variable type inference failed */
    public Iterators(Iterator<? extends T> iterator) {
        Intrinsics.m19859f(iterator, "iterator");
        this.iterator = iterator;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final IndexedValue<T> next() {
        int i9 = this.index;
        this.index = i9 + 1;
        if (i9 < 0) {
            Collections5.m22335w();
        }
        return new IndexedValue<>(i9, this.iterator.next());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.iterator.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
