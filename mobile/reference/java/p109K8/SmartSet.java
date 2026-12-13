package p109K8;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import p334f7.Sets2;
import p334f7._Arrays;
import p477s7.JvmPlatformAnnotations;
import p499u7.KMarkers;
import p568kotlin.jvm.internal.ArrayIterator3;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: K8.g, reason: use source file name */
/* JADX INFO: compiled from: SmartSet.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SmartSet<T> extends AbstractSet<T> {

    /* JADX INFO: renamed from: j */
    public static final b f6169j = new b(null);

    /* JADX INFO: renamed from: e */
    public Object f6170e;

    /* JADX INFO: renamed from: i */
    public int f6171i;

    /* JADX INFO: renamed from: K8.g$a */
    /* JADX INFO: compiled from: SmartSet.kt */
    public static final class a<T> implements Iterator<T>, KMarkers {

        /* JADX INFO: renamed from: e */
        public final Iterator<T> f6172e;

        public a(T[] array) {
            Intrinsics3.m34267g(array, "array");
            this.f6172e = ArrayIterator3.m34249a(array);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6172e.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.f6172e.next();
        }
    }

    /* JADX INFO: renamed from: K8.g$b */
    /* JADX INFO: compiled from: SmartSet.kt */
    public static final class b {
        public b() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final <T> SmartSet<T> m7265a() {
            return new SmartSet<>(null);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: b */
        public final <T> SmartSet<T> m7266b(Collection<? extends T> set) {
            Intrinsics3.m34267g(set, "set");
            SmartSet<T> smartSet = new SmartSet<>(null);
            smartSet.addAll(set);
            return smartSet;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: K8.g$c */
    /* JADX INFO: compiled from: SmartSet.kt */
    public static final class c<T> implements Iterator<T>, KMarkers {

        /* JADX INFO: renamed from: e */
        public final T f6173e;

        /* JADX INFO: renamed from: i */
        public boolean f6174i = true;

        public c(T t10) {
            this.f6173e = t10;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6174i;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f6174i) {
                throw new NoSuchElementException();
            }
            this.f6174i = false;
            return this.f6173e;
        }
    }

    public /* synthetic */ SmartSet(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: a */
    public static final <T> SmartSet<T> m7261a() {
        return f6169j.m7265a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(T t10) {
        Object obj;
        if (size() == 0) {
            this.f6170e = t10;
        } else if (size() == 1) {
            if (Intrinsics3.m34262b(this.f6170e, t10)) {
                return false;
            }
            this.f6170e = new Object[]{this.f6170e, t10};
        } else if (size() < 5) {
            Object obj2 = this.f6170e;
            Intrinsics3.m34265e(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj2;
            if (_Arrays.m28458D(objArr, t10)) {
                return false;
            }
            if (size() == 4) {
                LinkedHashSet linkedHashSetM28323f = Sets2.m28323f(Arrays.copyOf(objArr, objArr.length));
                linkedHashSetM28323f.add(t10);
                obj = linkedHashSetM28323f;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size() + 1);
                Intrinsics3.m34266f(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = t10;
                obj = objArrCopyOf;
            }
            this.f6170e = obj;
        } else {
            Object obj3 = this.f6170e;
            Intrinsics3.m34265e(obj3, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!TypeIntrinsics.m34233e(obj3).add(t10)) {
                return false;
            }
        }
        m7263c(size() + 1);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public int m7262b() {
        return this.f6171i;
    }

    /* JADX INFO: renamed from: c */
    public void m7263c(int i10) {
        this.f6171i = i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f6170e = null;
        m7263c(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (size() == 0) {
            return false;
        }
        if (size() == 1) {
            return Intrinsics3.m34262b(this.f6170e, obj);
        }
        if (size() < 5) {
            Object obj2 = this.f6170e;
            Intrinsics3.m34265e(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return _Arrays.m28458D((Object[]) obj2, obj);
        }
        Object obj3 = this.f6170e;
        Intrinsics3.m34265e(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<T> iterator() {
        if (size() == 0) {
            return Collections.emptySet().iterator();
        }
        if (size() == 1) {
            return new c(this.f6170e);
        }
        if (size() < 5) {
            Object obj = this.f6170e;
            Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new a((Object[]) obj);
        }
        Object obj2 = this.f6170e;
        Intrinsics3.m34265e(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return TypeIntrinsics.m34233e(obj2).iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return m7262b();
    }

    public SmartSet() {
    }
}
