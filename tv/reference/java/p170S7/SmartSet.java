package p170S7;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import p007A6.JvmPlatformAnnotations;
import p025C6.KMarkers;
import p386n6.Sets2;
import p386n6._Arrays;
import p522kotlin.jvm.internal.ArrayIterator3;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: S7.g, reason: use source file name */
/* JADX INFO: compiled from: SmartSet.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SmartSet<T> extends AbstractSet<T> {

    /* JADX INFO: renamed from: j */
    public static final b f5378j = new b(null);

    /* JADX INFO: renamed from: e */
    public Object f5379e;

    /* JADX INFO: renamed from: i */
    public int f5380i;

    /* JADX INFO: renamed from: S7.g$a */
    /* JADX INFO: compiled from: SmartSet.kt */
    public static final class a<T> implements Iterator<T>, KMarkers {

        /* JADX INFO: renamed from: e */
        public final Iterator<T> f5381e;

        public a(T[] array) {
            Intrinsics.m19859f(array, "array");
            this.f5381e = ArrayIterator3.m19842a(array);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f5381e.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.f5381e.next();
        }
    }

    /* JADX INFO: renamed from: S7.g$b */
    /* JADX INFO: compiled from: SmartSet.kt */
    public static final class b {
        public b() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final <T> SmartSet<T> m6191a() {
            return new SmartSet<>(null);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: b */
        public final <T> SmartSet<T> m6192b(Collection<? extends T> set) {
            Intrinsics.m19859f(set, "set");
            SmartSet<T> smartSet = new SmartSet<>(null);
            smartSet.addAll(set);
            return smartSet;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: S7.g$c */
    /* JADX INFO: compiled from: SmartSet.kt */
    public static final class c<T> implements Iterator<T>, KMarkers {

        /* JADX INFO: renamed from: e */
        public final T f5382e;

        /* JADX INFO: renamed from: i */
        public boolean f5383i = true;

        public c(T t9) {
            this.f5382e = t9;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f5383i;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f5383i) {
                throw new NoSuchElementException();
            }
            this.f5383i = false;
            return this.f5382e;
        }
    }

    public /* synthetic */ SmartSet(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: a */
    public static final <T> SmartSet<T> m6187a() {
        return f5378j.m6191a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(T t9) {
        Object obj;
        if (size() == 0) {
            this.f5379e = t9;
        } else if (size() == 1) {
            if (Intrinsics.m19854a(this.f5379e, t9)) {
                return false;
            }
            this.f5379e = new Object[]{this.f5379e, t9};
        } else if (size() < 5) {
            Object obj2 = this.f5379e;
            Intrinsics.m19857d(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj2;
            if (_Arrays.m22164D(objArr, t9)) {
                return false;
            }
            if (size() == 4) {
                LinkedHashSet linkedHashSetM22031f = Sets2.m22031f(Arrays.copyOf(objArr, objArr.length));
                linkedHashSetM22031f.add(t9);
                obj = linkedHashSetM22031f;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size() + 1);
                Intrinsics.m19858e(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = t9;
                obj = objArrCopyOf;
            }
            this.f5379e = obj;
        } else {
            Object obj3 = this.f5379e;
            Intrinsics.m19857d(obj3, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!TypeIntrinsics.m19826e(obj3).add(t9)) {
                return false;
            }
        }
        m6189c(size() + 1);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public int m6188b() {
        return this.f5380i;
    }

    /* JADX INFO: renamed from: c */
    public void m6189c(int i9) {
        this.f5380i = i9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f5379e = null;
        m6189c(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (size() == 0) {
            return false;
        }
        if (size() == 1) {
            return Intrinsics.m19854a(this.f5379e, obj);
        }
        if (size() < 5) {
            Object obj2 = this.f5379e;
            Intrinsics.m19857d(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return _Arrays.m22164D((Object[]) obj2, obj);
        }
        Object obj3 = this.f5379e;
        Intrinsics.m19857d(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<T> iterator() {
        if (size() == 0) {
            return Collections.emptySet().iterator();
        }
        if (size() == 1) {
            return new c(this.f5379e);
        }
        if (size() < 5) {
            Object obj = this.f5379e;
            Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new a((Object[]) obj);
        }
        Object obj2 = this.f5379e;
        Intrinsics.m19857d(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return TypeIntrinsics.m19826e(obj2).iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return m6188b();
    }

    public SmartSet() {
    }
}
