package p334f7;

import java.util.Iterator;
import p488t7.InterfaceC10177a;
import p499u7.KMarkers;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f7.G, reason: use source file name */
/* JADX INFO: compiled from: Iterables.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\b\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0005H\u0096\u0002¢\u0006\u0004\b\t\u0010\nR \u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Lf7/G;", "T", "", "Lf7/F;", "Lkotlin/Function0;", "", "iteratorFactory", "<init>", "(Lt7/a;)V", "iterator", "()Ljava/util/Iterator;", "e", "Lt7/a;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Iterables<T> implements Iterable<IndexedValue<? extends T>>, KMarkers {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC10177a<Iterator<T>> iteratorFactory;

    /* JADX WARN: Multi-variable type inference failed */
    public Iterables(InterfaceC10177a<? extends Iterator<? extends T>> iteratorFactory) {
        Intrinsics3.m34267g(iteratorFactory, "iteratorFactory");
        this.iteratorFactory = iteratorFactory;
    }

    @Override // java.lang.Iterable
    public Iterator<IndexedValue<T>> iterator() {
        return new Iterators(this.iteratorFactory.invoke());
    }
}
