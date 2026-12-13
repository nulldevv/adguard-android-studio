package com.google.crypto.tink.shaded.protobuf;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0, reason: use source file name */
/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes2.dex */
public class SmallSortedMap<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: e */
    public final int f11866e;

    /* JADX INFO: renamed from: i */
    public List<SmallSortedMap<K, V>.e> f11867i;

    /* JADX INFO: renamed from: j */
    public Map<K, V> f11868j;

    /* JADX INFO: renamed from: k */
    public boolean f11869k;

    /* JADX INFO: renamed from: l */
    public volatile SmallSortedMap<K, V>.g f11870l;

    /* JADX INFO: renamed from: m */
    public Map<K, V> f11871m;

    /* JADX INFO: renamed from: n */
    public volatile SmallSortedMap<K, V>.c f11872n;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0$a */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class a<FieldDescriptorType> extends SmallSortedMap<FieldDescriptorType, Object> {
        public a(int i9) {
            super(i9, null);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.SmallSortedMap
        /* JADX INFO: renamed from: p */
        public void mo13593p() {
            if (!m13592o()) {
                for (int i9 = 0; i9 < m13588k(); i9++) {
                    Map.Entry<FieldDescriptorType, Object> entryM13587j = m13587j(i9);
                    if (((FieldSet.b) entryM13587j.getKey()).isRepeated()) {
                        entryM13587j.setValue(Collections.unmodifiableList((List) entryM13587j.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : m13590m()) {
                    if (((FieldSet.b) entry.getKey()).isRepeated()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.mo13593p();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.SmallSortedMap, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.put((Comparable) obj, obj2);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0$c */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class c extends SmallSortedMap<K, V>.g {
        public c() {
            super(SmallSortedMap.this, null);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.SmallSortedMap.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(SmallSortedMap.this, null);
        }

        public /* synthetic */ c(SmallSortedMap smallSortedMap, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0$d */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public static class d {

        /* JADX INFO: renamed from: a */
        public static final Iterator<Object> f11877a = new a();

        /* JADX INFO: renamed from: b */
        public static final Iterable<Object> f11878b = new b();

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0$d$a */
        /* JADX INFO: compiled from: SmallSortedMap.java */
        public class a implements Iterator<Object> {
            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0$d$b */
        /* JADX INFO: compiled from: SmallSortedMap.java */
        public class b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return d.f11877a;
            }
        }

        /* JADX INFO: renamed from: b */
        public static <T> Iterable<T> m13599b() {
            return (Iterable<T>) f11878b;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0$e */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class e implements Map.Entry<K, V>, Comparable<SmallSortedMap<K, V>.e> {

        /* JADX INFO: renamed from: e */
        public final K f11879e;

        /* JADX INFO: renamed from: i */
        public V f11880i;

        public e(SmallSortedMap smallSortedMap, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(SmallSortedMap<K, V>.e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        /* JADX INFO: renamed from: e */
        public final boolean m13601e(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return m13601e(this.f11879e, entry.getKey()) && m13601e(this.f11880i, entry.getValue());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f11879e;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f11880i;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k9 = this.f11879e;
            int iHashCode = k9 == null ? 0 : k9.hashCode();
            V v9 = this.f11880i;
            return iHashCode ^ (v9 != null ? v9.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v9) {
            SmallSortedMap.this.m13584g();
            V v10 = this.f11880i;
            this.f11880i = v9;
            return v10;
        }

        public String toString() {
            return this.f11879e + "=" + this.f11880i;
        }

        public e(K k9, V v9) {
            this.f11879e = k9;
            this.f11880i = v9;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0$g */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class g extends AbstractSet<Map.Entry<K, V>> {
        public g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            SmallSortedMap.this.put(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            SmallSortedMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = SmallSortedMap.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(SmallSortedMap.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            SmallSortedMap.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return SmallSortedMap.this.size();
        }

        public /* synthetic */ g(SmallSortedMap smallSortedMap, a aVar) {
            this();
        }
    }

    public /* synthetic */ SmallSortedMap(int i9, a aVar) {
        this(i9);
    }

    /* JADX INFO: renamed from: q */
    public static <FieldDescriptorType extends FieldSet.b<FieldDescriptorType>> SmallSortedMap<FieldDescriptorType, Object> m13582q(int i9) {
        return new a(i9);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m13584g();
        if (!this.f11867i.isEmpty()) {
            this.f11867i.clear();
        }
        if (this.f11868j.isEmpty()) {
            return;
        }
        this.f11868j.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m13583f(comparable) >= 0 || this.f11868j.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f11870l == null) {
            this.f11870l = new g(this, null);
        }
        return this.f11870l;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmallSortedMap)) {
            return super.equals(obj);
        }
        SmallSortedMap smallSortedMap = (SmallSortedMap) obj;
        int size = size();
        if (size != smallSortedMap.size()) {
            return false;
        }
        int iM13588k = m13588k();
        if (iM13588k != smallSortedMap.m13588k()) {
            return entrySet().equals(smallSortedMap.entrySet());
        }
        for (int i9 = 0; i9 < iM13588k; i9++) {
            if (!m13587j(i9).equals(smallSortedMap.m13587j(i9))) {
                return false;
            }
        }
        if (iM13588k != size) {
            return this.f11868j.equals(smallSortedMap.f11868j);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public final int m13583f(K k9) {
        int i9;
        int i10;
        int i11;
        int iCompareTo;
        int size = this.f11867i.size();
        int i12 = size - 1;
        if (i12 < 0) {
            i9 = 0;
            while (i9 <= i12) {
                i11 = (i9 + i12) / 2;
                iCompareTo = k9.compareTo(this.f11867i.get(i11).getKey());
                if (iCompareTo < 0) {
                    i12 = i11 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i11;
                    }
                    i9 = i11 + 1;
                }
            }
            i10 = i9 + 1;
        } else {
            int iCompareTo2 = k9.compareTo(this.f11867i.get(i12).getKey());
            if (iCompareTo2 > 0) {
                i10 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i12;
                }
                i9 = 0;
                while (i9 <= i12) {
                    i11 = (i9 + i12) / 2;
                    iCompareTo = k9.compareTo(this.f11867i.get(i11).getKey());
                    if (iCompareTo < 0) {
                        i12 = i11 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i11;
                        }
                        i9 = i11 + 1;
                    }
                }
                i10 = i9 + 1;
            }
        }
        return -i10;
    }

    /* JADX INFO: renamed from: g */
    public final void m13584g() {
        if (this.f11869k) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM13583f = m13583f(comparable);
        return iM13583f >= 0 ? this.f11867i.get(iM13583f).getValue() : this.f11868j.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public Set<Map.Entry<K, V>> m13585h() {
        if (this.f11872n == null) {
            this.f11872n = new c(this, null);
        }
        return this.f11872n;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iM13588k = m13588k();
        int iHashCode = 0;
        for (int i9 = 0; i9 < iM13588k; i9++) {
            iHashCode += this.f11867i.get(i9).hashCode();
        }
        return m13589l() > 0 ? iHashCode + this.f11868j.hashCode() : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m13586i() {
        m13584g();
        if (!this.f11867i.isEmpty() || (this.f11867i instanceof ArrayList)) {
            return;
        }
        this.f11867i = new ArrayList(this.f11866e);
    }

    /* JADX INFO: renamed from: j */
    public Map.Entry<K, V> m13587j(int i9) {
        return this.f11867i.get(i9);
    }

    /* JADX INFO: renamed from: k */
    public int m13588k() {
        return this.f11867i.size();
    }

    /* JADX INFO: renamed from: l */
    public int m13589l() {
        return this.f11868j.size();
    }

    /* JADX INFO: renamed from: m */
    public Iterable<Map.Entry<K, V>> m13590m() {
        return this.f11868j.isEmpty() ? d.m13599b() : this.f11868j.entrySet();
    }

    /* JADX INFO: renamed from: n */
    public final SortedMap<K, V> m13591n() {
        m13584g();
        if (this.f11868j.isEmpty() && !(this.f11868j instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f11868j = treeMap;
            this.f11871m = treeMap.descendingMap();
        }
        return (SortedMap) this.f11868j;
    }

    /* JADX INFO: renamed from: o */
    public boolean m13592o() {
        return this.f11869k;
    }

    /* JADX INFO: renamed from: p */
    public void mo13593p() {
        if (this.f11869k) {
            return;
        }
        this.f11868j = this.f11868j.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f11868j);
        this.f11871m = this.f11871m.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f11871m);
        this.f11869k = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public V put(K k9, V v9) {
        m13584g();
        int iM13583f = m13583f(k9);
        if (iM13583f >= 0) {
            return this.f11867i.get(iM13583f).setValue(v9);
        }
        m13586i();
        int i9 = -(iM13583f + 1);
        if (i9 >= this.f11866e) {
            return m13591n().put(k9, v9);
        }
        int size = this.f11867i.size();
        int i10 = this.f11866e;
        if (size == i10) {
            SmallSortedMap<K, V>.e eVarRemove = this.f11867i.remove(i10 - 1);
            m13591n().put(eVarRemove.getKey(), eVarRemove.getValue());
        }
        this.f11867i.add(i9, new e(k9, v9));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m13584g();
        Comparable comparable = (Comparable) obj;
        int iM13583f = m13583f(comparable);
        if (iM13583f >= 0) {
            return m13595s(iM13583f);
        }
        if (this.f11868j.isEmpty()) {
            return null;
        }
        return this.f11868j.remove(comparable);
    }

    /* JADX INFO: renamed from: s */
    public final V m13595s(int i9) {
        m13584g();
        V value = this.f11867i.remove(i9).getValue();
        if (!this.f11868j.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m13591n().entrySet().iterator();
            this.f11867i.add(new e(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f11867i.size() + this.f11868j.size();
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0$b */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class b implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: e */
        public int f11873e;

        /* JADX INFO: renamed from: i */
        public Iterator<Map.Entry<K, V>> f11874i;

        public b() {
            this.f11873e = SmallSortedMap.this.f11867i.size();
        }

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, V>> m13596a() {
            if (this.f11874i == null) {
                this.f11874i = SmallSortedMap.this.f11871m.entrySet().iterator();
            }
            return this.f11874i;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (m13596a().hasNext()) {
                return m13596a().next();
            }
            List list = SmallSortedMap.this.f11867i;
            int i9 = this.f11873e - 1;
            this.f11873e = i9;
            return (Map.Entry) list.get(i9);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i9 = this.f11873e;
            return (i9 > 0 && i9 <= SmallSortedMap.this.f11867i.size()) || m13596a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public /* synthetic */ b(SmallSortedMap smallSortedMap, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0$f */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class f implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: e */
        public int f11882e;

        /* JADX INFO: renamed from: i */
        public boolean f11883i;

        /* JADX INFO: renamed from: j */
        public Iterator<Map.Entry<K, V>> f11884j;

        public f() {
            this.f11882e = -1;
        }

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, V>> m13603a() {
            if (this.f11884j == null) {
                this.f11884j = SmallSortedMap.this.f11868j.entrySet().iterator();
            }
            return this.f11884j;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f11883i = true;
            int i9 = this.f11882e + 1;
            this.f11882e = i9;
            return i9 < SmallSortedMap.this.f11867i.size() ? (Map.Entry) SmallSortedMap.this.f11867i.get(this.f11882e) : m13603a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f11882e + 1 >= SmallSortedMap.this.f11867i.size()) {
                return !SmallSortedMap.this.f11868j.isEmpty() && m13603a().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f11883i) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f11883i = false;
            SmallSortedMap.this.m13584g();
            if (this.f11882e >= SmallSortedMap.this.f11867i.size()) {
                m13603a().remove();
                return;
            }
            SmallSortedMap smallSortedMap = SmallSortedMap.this;
            int i9 = this.f11882e;
            this.f11882e = i9 - 1;
            smallSortedMap.m13595s(i9);
        }

        public /* synthetic */ f(SmallSortedMap smallSortedMap, a aVar) {
            this();
        }
    }

    public SmallSortedMap(int i9) {
        this.f11866e = i9;
        this.f11867i = Collections.emptyList();
        this.f11868j = Collections.emptyMap();
        this.f11871m = Collections.emptyMap();
    }
}
