package p396o6;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import p025C6.KMarkers;
import p025C6.KMarkers4;
import p386n6.AbstractMutableList;
import p386n6.CollectionsJVM;
import p386n6._ArraysJvm;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o6.b, reason: use source file name */
/* JADX INFO: compiled from: ListBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b#\b\u0000\u0018\u0000 M*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\u00060\u0006j\u0002`\u0007:\u0002f5BO\b\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000¢\u0006\u0004\b\u0011\u0010\u0012B\t\b\u0016¢\u0006\u0004\b\u0011\u0010\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0015J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010\u001f\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b#\u0010\"J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$H\u0096\u0002¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000'H\u0016¢\u0006\u0004\b(\u0010)J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000'2\u0006\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010*J\u0017\u0010+\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010+\u001a\u00020-2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b+\u0010.J\u001d\u00101\u001a\u00020\r2\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/H\u0016¢\u0006\u0004\b1\u00102J%\u00101\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\n2\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/H\u0016¢\u0006\u0004\b1\u00103J\u000f\u00104\u001a\u00020-H\u0016¢\u0006\u0004\b4\u0010\u0013J\u0017\u00105\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u0010\u001dJ\u0017\u00106\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b6\u0010,J\u001d\u00107\u001a\u00020\r2\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/H\u0016¢\u0006\u0004\b7\u00102J\u001d\u00108\u001a\u00020\r2\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/H\u0016¢\u0006\u0004\b8\u00102J%\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u00109\u001a\u00020\n2\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\b;\u0010<J)\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00010\b\"\u0004\b\u0001\u0010=2\f\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010A0\bH\u0016¢\u0006\u0004\b?\u0010BJ\u001a\u0010D\u001a\u00020\r2\b\u0010C\u001a\u0004\u0018\u00010AH\u0096\u0002¢\u0006\u0004\bD\u0010,J\u000f\u0010E\u001a\u00020\nH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020-H\u0002¢\u0006\u0004\bJ\u0010\u0013J\u000f\u0010K\u001a\u00020-H\u0002¢\u0006\u0004\bK\u0010\u0013J\u000f\u0010L\u001a\u00020-H\u0002¢\u0006\u0004\bL\u0010\u0013J\u0017\u0010N\u001a\u00020-2\u0006\u0010M\u001a\u00020\nH\u0002¢\u0006\u0004\bN\u0010\u0015J\u0017\u0010P\u001a\u00020-2\u0006\u0010O\u001a\u00020\nH\u0002¢\u0006\u0004\bP\u0010\u0015J\u001b\u0010Q\u001a\u00020\r2\n\u0010C\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002¢\u0006\u0004\bQ\u0010RJ\u001f\u0010T\u001a\u00020-2\u0006\u0010S\u001a\u00020\n2\u0006\u0010M\u001a\u00020\nH\u0002¢\u0006\u0004\bT\u0010UJ\u001f\u0010V\u001a\u00020-2\u0006\u0010S\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00028\u0000H\u0002¢\u0006\u0004\bV\u0010.J-\u0010W\u001a\u00020-2\u0006\u0010S\u001a\u00020\n2\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/2\u0006\u0010M\u001a\u00020\nH\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00028\u00002\u0006\u0010S\u001a\u00020\nH\u0002¢\u0006\u0004\bY\u0010\u001dJ\u001f\u0010\\\u001a\u00020-2\u0006\u0010Z\u001a\u00020\n2\u0006\u0010[\u001a\u00020\nH\u0002¢\u0006\u0004\b\\\u0010UJ5\u0010^\u001a\u00020\n2\u0006\u0010Z\u001a\u00020\n2\u0006\u0010[\u001a\u00020\n2\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/2\u0006\u0010]\u001a\u00020\rH\u0002¢\u0006\u0004\b^\u0010_R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010bR\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010bR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010cR\u001c\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010dR\u001c\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010dR\u0014\u0010g\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bf\u0010FR\u0014\u0010i\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010\u001a¨\u0006j"}, m19802d2 = {"Lo6/b;", "E", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Ln6/e;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "array", "", TypedValues.Cycle.S_WAVE_OFFSET, "length", "", "isReadOnly", "backing", "root", "<init>", "([Ljava/lang/Object;IIZLo6/b;Lo6/b;)V", "()V", "initialCapacity", "(I)V", "", "k", "()Ljava/util/List;", "isEmpty", "()Z", "index", "get", "(I)Ljava/lang/Object;", "element", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "", "iterator", "()Ljava/util/Iterator;", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "add", "(Ljava/lang/Object;)Z", "Lm6/E;", "(ILjava/lang/Object;)V", "", "elements", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "clear", "b", "remove", "removeAll", "retainAll", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "T", "destination", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "", "()[Ljava/lang/Object;", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "w", "l", "p", "n", "s", "minCapacity", "r", "q", "(Ljava/util/List;)Z", IntegerTokenConverter.CONVERTER_KEY, "t", "(II)V", "j", "h", "(ILjava/util/Collection;I)V", "x", "rangeOffset", "rangeLength", "y", "retain", "z", "(IILjava/util/Collection;Z)I", "e", "[Ljava/lang/Object;", "I", "Z", "Lo6/b;", "m", "a", "size", "v", "isEffectivelyReadOnly", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ListBuilder<E> extends AbstractMutableList<E> implements List<E>, RandomAccess, Serializable, KMarkers4 {

    /* JADX INFO: renamed from: o */
    public static final ListBuilder f19136o;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public E[] array;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int offset;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int length;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean isReadOnly;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final ListBuilder<E> backing;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ListBuilder<E> root;

    /* JADX INFO: renamed from: o6.b$b */
    /* JADX INFO: compiled from: ListBuilder.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u001f\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0019R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001e¨\u0006#"}, m19802d2 = {"Lo6/b$b;", "E", "", "Lo6/b;", "list", "", "index", "<init>", "(Lo6/b;I)V", "", "hasPrevious", "()Z", "hasNext", "previousIndex", "()I", "nextIndex", "previous", "()Ljava/lang/Object;", "next", "element", "Lm6/E;", "set", "(Ljava/lang/Object;)V", "add", "remove", "()V", "a", "e", "Lo6/b;", IntegerTokenConverter.CONVERTER_KEY, "I", "j", "lastIndex", "k", "expectedModCount", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b<E> implements ListIterator<E>, KMarkers {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final ListBuilder<E> list;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public int index;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public int lastIndex;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public int expectedModCount;

        public b(ListBuilder<E> list, int i9) {
            Intrinsics.m19859f(list, "list");
            this.list = list;
            this.index = i9;
            this.lastIndex = -1;
            this.expectedModCount = ((AbstractList) list).modCount;
        }

        /* JADX INFO: renamed from: a */
        public final void m22664a() {
            if (((AbstractList) this.list).modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(E element) {
            m22664a();
            ListBuilder<E> listBuilder = this.list;
            int i9 = this.index;
            this.index = i9 + 1;
            listBuilder.add(i9, element);
            this.lastIndex = -1;
            this.expectedModCount = ((AbstractList) this.list).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.index < this.list.length;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.index > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public E next() {
            m22664a();
            if (this.index >= this.list.length) {
                throw new NoSuchElementException();
            }
            int i9 = this.index;
            this.index = i9 + 1;
            this.lastIndex = i9;
            return (E) this.list.array[this.list.offset + this.lastIndex];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.index;
        }

        @Override // java.util.ListIterator
        public E previous() {
            m22664a();
            int i9 = this.index;
            if (i9 <= 0) {
                throw new NoSuchElementException();
            }
            int i10 = i9 - 1;
            this.index = i10;
            this.lastIndex = i10;
            return (E) this.list.array[this.list.offset + this.lastIndex];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.index - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            m22664a();
            int i9 = this.lastIndex;
            if (i9 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
            }
            this.list.remove(i9);
            this.index = this.lastIndex;
            this.lastIndex = -1;
            this.expectedModCount = ((AbstractList) this.list).modCount;
        }

        @Override // java.util.ListIterator
        public void set(E element) {
            m22664a();
            int i9 = this.lastIndex;
            if (i9 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
            }
            this.list.set(i9, element);
        }
    }

    static {
        ListBuilder listBuilder = new ListBuilder(0);
        listBuilder.isReadOnly = true;
        f19136o = listBuilder;
    }

    public ListBuilder(E[] eArr, int i9, int i10, boolean z9, ListBuilder<E> listBuilder, ListBuilder<E> listBuilder2) {
        this.array = eArr;
        this.offset = i9;
        this.length = i10;
        this.isReadOnly = z9;
        this.backing = listBuilder;
        this.root = listBuilder2;
        if (listBuilder != null) {
            ((AbstractList) this).modCount = ((AbstractList) listBuilder).modCount;
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m22650l() {
        ListBuilder<E> listBuilder = this.root;
        if (listBuilder != null && ((AbstractList) listBuilder).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // p386n6.AbstractMutableList
    /* JADX INFO: renamed from: a */
    public int getSize() {
        m22650l();
        return this.length;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E element) {
        m22654p();
        m22650l();
        m22652j(this.offset + this.length, element);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> elements) {
        Intrinsics.m19859f(elements, "elements");
        m22654p();
        m22650l();
        int size = elements.size();
        m22651h(this.offset + this.length, elements, size);
        return size > 0;
    }

    @Override // p386n6.AbstractMutableList
    /* JADX INFO: renamed from: b */
    public E mo4176b(int index) {
        m22654p();
        m22650l();
        p386n6.AbstractList.INSTANCE.m22047b(index, this.length);
        return m22661x(this.offset + index);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        m22654p();
        m22650l();
        m22662y(this.offset, this.length);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object other) {
        m22650l();
        return other == this || ((other instanceof List) && m22655q((List) other));
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int index) {
        m22650l();
        p386n6.AbstractList.INSTANCE.m22047b(index, this.length);
        return this.array[this.offset + index];
    }

    /* JADX INFO: renamed from: h */
    public final void m22651h(int i9, Collection<? extends E> elements, int n9) {
        m22660w();
        ListBuilder<E> listBuilder = this.backing;
        if (listBuilder != null) {
            listBuilder.m22651h(i9, elements, n9);
            this.array = this.backing.array;
            this.length += n9;
        } else {
            m22658t(i9, n9);
            Iterator<? extends E> it = elements.iterator();
            for (int i10 = 0; i10 < n9; i10++) {
                this.array[i9 + i10] = it.next();
            }
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        m22650l();
        return ListBuilder2.m22673i(this.array, this.offset, this.length);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        m22650l();
        for (int i9 = 0; i9 < this.length; i9++) {
            if (Intrinsics.m19854a(this.array[this.offset + i9], element)) {
                return i9;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        m22650l();
        return this.length == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: j */
    public final void m22652j(int i9, E element) {
        m22660w();
        ListBuilder<E> listBuilder = this.backing;
        if (listBuilder == null) {
            m22658t(i9, 1);
            this.array[i9] = element;
        } else {
            listBuilder.m22652j(i9, element);
            this.array = this.backing.array;
            this.length++;
        }
    }

    /* JADX INFO: renamed from: k */
    public final List<E> m22653k() {
        if (this.backing != null) {
            throw new IllegalStateException();
        }
        m22654p();
        this.isReadOnly = true;
        return this.length > 0 ? this : f19136o;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object element) {
        m22650l();
        for (int i9 = this.length - 1; i9 >= 0; i9--) {
            if (Intrinsics.m19854a(this.array[this.offset + i9], element)) {
                return i9;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: p */
    public final void m22654p() {
        if (m22659v()) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m22655q(List<?> other) {
        return ListBuilder2.m22672h(this.array, this.offset, this.length, other);
    }

    /* JADX INFO: renamed from: r */
    public final void m22656r(int minCapacity) {
        if (minCapacity < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.array;
        if (minCapacity > eArr.length) {
            this.array = (E[]) ListBuilder2.m22669e(this.array, p386n6.AbstractList.INSTANCE.m22050e(eArr.length, minCapacity));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object element) {
        m22654p();
        m22650l();
        int iIndexOf = indexOf(element);
        if (iIndexOf >= 0) {
            remove(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<? extends Object> elements) {
        Intrinsics.m19859f(elements, "elements");
        m22654p();
        m22650l();
        return m22663z(this.offset, this.length, elements, false) > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<? extends Object> elements) {
        Intrinsics.m19859f(elements, "elements");
        m22654p();
        m22650l();
        return m22663z(this.offset, this.length, elements, true) > 0;
    }

    /* JADX INFO: renamed from: s */
    public final void m22657s(int n9) {
        m22656r(this.length + n9);
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int index, E element) {
        m22654p();
        m22650l();
        p386n6.AbstractList.INSTANCE.m22047b(index, this.length);
        E[] eArr = this.array;
        int i9 = this.offset;
        E e9 = eArr[i9 + index];
        eArr[i9 + index] = element;
        return e9;
    }

    @Override // java.util.AbstractList, java.util.List
    public List<E> subList(int fromIndex, int toIndex) {
        p386n6.AbstractList.INSTANCE.m22049d(fromIndex, toIndex, this.length);
        E[] eArr = this.array;
        int i9 = this.offset + fromIndex;
        int i10 = toIndex - fromIndex;
        boolean z9 = this.isReadOnly;
        ListBuilder<E> listBuilder = this.root;
        return new ListBuilder(eArr, i9, i10, z9, this, listBuilder == null ? this : listBuilder);
    }

    /* JADX INFO: renamed from: t */
    public final void m22658t(int i9, int n9) {
        m22657s(n9);
        E[] eArr = this.array;
        _ArraysJvm.m22138h(eArr, eArr, i9 + n9, i9, this.offset + this.length);
        this.length += n9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] destination) {
        Intrinsics.m19859f(destination, "destination");
        m22650l();
        int length = destination.length;
        int i9 = this.length;
        if (length >= i9) {
            E[] eArr = this.array;
            int i10 = this.offset;
            _ArraysJvm.m22138h(eArr, destination, 0, i10, i9 + i10);
            return (T[]) CollectionsJVM.m22319g(this.length, destination);
        }
        E[] eArr2 = this.array;
        int i11 = this.offset;
        T[] tArr = (T[]) Arrays.copyOfRange(eArr2, i11, i9 + i11, destination.getClass());
        Intrinsics.m19858e(tArr, "copyOfRange(...)");
        return tArr;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        m22650l();
        return ListBuilder2.m22674j(this.array, this.offset, this.length, this);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m22659v() {
        ListBuilder<E> listBuilder;
        return this.isReadOnly || ((listBuilder = this.root) != null && listBuilder.isReadOnly);
    }

    /* JADX INFO: renamed from: w */
    public final void m22660w() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: x */
    public final E m22661x(int i9) {
        m22660w();
        ListBuilder<E> listBuilder = this.backing;
        if (listBuilder != null) {
            E eM22661x = listBuilder.m22661x(i9);
            this.length--;
            return eM22661x;
        }
        E[] eArr = this.array;
        E e9 = eArr[i9];
        _ArraysJvm.m22138h(eArr, eArr, i9, i9 + 1, this.offset + this.length);
        ListBuilder2.m22670f(this.array, (this.offset + this.length) - 1);
        this.length--;
        return e9;
    }

    /* JADX INFO: renamed from: y */
    public final void m22662y(int rangeOffset, int rangeLength) {
        if (rangeLength > 0) {
            m22660w();
        }
        ListBuilder<E> listBuilder = this.backing;
        if (listBuilder != null) {
            listBuilder.m22662y(rangeOffset, rangeLength);
        } else {
            E[] eArr = this.array;
            _ArraysJvm.m22138h(eArr, eArr, rangeOffset, rangeOffset + rangeLength, this.length);
            E[] eArr2 = this.array;
            int i9 = this.length;
            ListBuilder2.m22671g(eArr2, i9 - rangeLength, i9);
        }
        this.length -= rangeLength;
    }

    /* JADX INFO: renamed from: z */
    public final int m22663z(int rangeOffset, int rangeLength, Collection<? extends E> elements, boolean retain) {
        int iM22663z;
        ListBuilder<E> listBuilder = this.backing;
        if (listBuilder != null) {
            iM22663z = listBuilder.m22663z(rangeOffset, rangeLength, elements, retain);
        } else {
            int i9 = 0;
            int i10 = 0;
            while (i9 < rangeLength) {
                int i11 = rangeOffset + i9;
                if (elements.contains(this.array[i11]) == retain) {
                    E[] eArr = this.array;
                    i9++;
                    eArr[i10 + rangeOffset] = eArr[i11];
                    i10++;
                } else {
                    i9++;
                }
            }
            int i12 = rangeLength - i10;
            E[] eArr2 = this.array;
            _ArraysJvm.m22138h(eArr2, eArr2, rangeOffset + i10, rangeLength + rangeOffset, this.length);
            E[] eArr3 = this.array;
            int i13 = this.length;
            ListBuilder2.m22671g(eArr3, i13 - i12, i13);
            iM22663z = i12;
        }
        if (iM22663z > 0) {
            m22660w();
        }
        this.length -= iM22663z;
        return iM22663z;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int index) {
        m22650l();
        p386n6.AbstractList.INSTANCE.m22048c(index, this.length);
        return new b(this, index);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int index, E element) {
        m22654p();
        m22650l();
        p386n6.AbstractList.INSTANCE.m22048c(index, this.length);
        m22652j(this.offset + index, element);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection<? extends E> elements) {
        Intrinsics.m19859f(elements, "elements");
        m22654p();
        m22650l();
        p386n6.AbstractList.INSTANCE.m22048c(index, this.length);
        int size = elements.size();
        m22651h(this.offset + index, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        m22650l();
        E[] eArr = this.array;
        int i9 = this.offset;
        return _ArraysJvm.m22142l(eArr, i9, this.length + i9);
    }

    public ListBuilder() {
        this(10);
    }

    public ListBuilder(int i9) {
        this(ListBuilder2.m22668d(i9), 0, 0, false, null, null);
    }
}
