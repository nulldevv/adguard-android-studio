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
/* JADX INFO: loaded from: classes3.dex */
public class SmallSortedMap<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: e */
    public final int f26253e;

    /* JADX INFO: renamed from: i */
    public List<SmallSortedMap<K, V>.e> f26254i;

    /* JADX INFO: renamed from: j */
    public Map<K, V> f26255j;

    /* JADX INFO: renamed from: k */
    public boolean f26256k;

    /* JADX INFO: renamed from: l */
    public volatile SmallSortedMap<K, V>.g f26257l;

    /* JADX INFO: renamed from: m */
    public Map<K, V> f26258m;

    /* JADX INFO: renamed from: n */
    public volatile SmallSortedMap<K, V>.c f26259n;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0$a */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class a<FieldDescriptorType> extends SmallSortedMap<FieldDescriptorType, Object> {
        public a(int i10) {
            super(i10, null);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.SmallSortedMap
        /* JADX INFO: renamed from: p */
        public void mo25572p() {
            if (!m25571o()) {
                for (int i10 = 0; i10 < m25567k(); i10++) {
                    Map.Entry<FieldDescriptorType, Object> entryM25566j = m25566j(i10);
                    if (((FieldSet.b) entryM25566j.getKey()).isRepeated()) {
                        entryM25566j.setValue(Collections.unmodifiableList((List) entryM25566j.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : m25569m()) {
                    if (((FieldSet.b) entry.getKey()).isRepeated()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.mo25572p();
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
        public static final Iterator<Object> f26264a = new a();

        /* JADX INFO: renamed from: b */
        public static final Iterable<Object> f26265b = new b();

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
                return d.f26264a;
            }
        }

        /* JADX INFO: renamed from: b */
        public static <T> Iterable<T> m25578b() {
            return (Iterable<T>) f26265b;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0$e */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class e implements Map.Entry<K, V>, Comparable<SmallSortedMap<K, V>.e> {

        /* JADX INFO: renamed from: e */
        public final K f26266e;

        /* JADX INFO: renamed from: i */
        public V f26267i;

        public e(SmallSortedMap smallSortedMap, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(SmallSortedMap<K, V>.e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        /* JADX INFO: renamed from: d */
        public final boolean m25580d(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f26266e;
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
            return m25580d(this.f26266e, entry.getKey()) && m25580d(this.f26267i, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f26267i;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.f26266e;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f26267i;
            return iHashCode ^ (v10 != null ? v10.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            SmallSortedMap.this.m25563g();
            V v11 = this.f26267i;
            this.f26267i = v10;
            return v11;
        }

        public String toString() {
            return this.f26266e + "=" + this.f26267i;
        }

        public e(K k10, V v10) {
            this.f26266e = k10;
            this.f26267i = v10;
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

    public /* synthetic */ SmallSortedMap(int i10, a aVar) {
        this(i10);
    }

    /* JADX INFO: renamed from: q */
    public static <FieldDescriptorType extends FieldSet.b<FieldDescriptorType>> SmallSortedMap<FieldDescriptorType, Object> m25561q(int i10) {
        return new a(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m25563g();
        if (!this.f26254i.isEmpty()) {
            this.f26254i.clear();
        }
        if (this.f26255j.isEmpty()) {
            return;
        }
        this.f26255j.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m25562f(comparable) >= 0 || this.f26255j.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f26257l == null) {
            this.f26257l = new g(this, null);
        }
        return this.f26257l;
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
        int iM25567k = m25567k();
        if (iM25567k != smallSortedMap.m25567k()) {
            return entrySet().equals(smallSortedMap.entrySet());
        }
        for (int i10 = 0; i10 < iM25567k; i10++) {
            if (!m25566j(i10).equals(smallSortedMap.m25566j(i10))) {
                return false;
            }
        }
        if (iM25567k != size) {
            return this.f26255j.equals(smallSortedMap.f26255j);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public final int m25562f(K k10) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f26254i.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f26254i.get(i12).getKey());
                if (iCompareTo < 0) {
                    i13 = i12 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i12;
                    }
                    i10 = i12 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = k10.compareTo(this.f26254i.get(i13).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f26254i.get(i12).getKey());
                    if (iCompareTo < 0) {
                        i13 = i12 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i12;
                        }
                        i10 = i12 + 1;
                    }
                }
                i11 = i10 + 1;
            }
        }
        return -i11;
    }

    /* JADX INFO: renamed from: g */
    public final void m25563g() {
        if (this.f26256k) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM25562f = m25562f(comparable);
        return iM25562f >= 0 ? this.f26254i.get(iM25562f).getValue() : this.f26255j.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public Set<Map.Entry<K, V>> m25564h() {
        if (this.f26259n == null) {
            this.f26259n = new c(this, null);
        }
        return this.f26259n;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iM25567k = m25567k();
        int iHashCode = 0;
        for (int i10 = 0; i10 < iM25567k; i10++) {
            iHashCode += this.f26254i.get(i10).hashCode();
        }
        return m25568l() > 0 ? iHashCode + this.f26255j.hashCode() : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m25565i() {
        m25563g();
        if (!this.f26254i.isEmpty() || (this.f26254i instanceof ArrayList)) {
            return;
        }
        this.f26254i = new ArrayList(this.f26253e);
    }

    /* JADX INFO: renamed from: j */
    public Map.Entry<K, V> m25566j(int i10) {
        return this.f26254i.get(i10);
    }

    /* JADX INFO: renamed from: k */
    public int m25567k() {
        return this.f26254i.size();
    }

    /* JADX INFO: renamed from: l */
    public int m25568l() {
        return this.f26255j.size();
    }

    /* JADX INFO: renamed from: m */
    public Iterable<Map.Entry<K, V>> m25569m() {
        return this.f26255j.isEmpty() ? d.m25578b() : this.f26255j.entrySet();
    }

    /* JADX INFO: renamed from: n */
    public final SortedMap<K, V> m25570n() {
        m25563g();
        if (this.f26255j.isEmpty() && !(this.f26255j instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f26255j = treeMap;
            this.f26258m = treeMap.descendingMap();
        }
        return (SortedMap) this.f26255j;
    }

    /* JADX INFO: renamed from: o */
    public boolean m25571o() {
        return this.f26256k;
    }

    /* JADX INFO: renamed from: p */
    public void mo25572p() {
        if (this.f26256k) {
            return;
        }
        this.f26255j = this.f26255j.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f26255j);
        this.f26258m = this.f26258m.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f26258m);
        this.f26256k = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public V put(K k10, V v10) {
        m25563g();
        int iM25562f = m25562f(k10);
        if (iM25562f >= 0) {
            return this.f26254i.get(iM25562f).setValue(v10);
        }
        m25565i();
        int i10 = -(iM25562f + 1);
        if (i10 >= this.f26253e) {
            return m25570n().put(k10, v10);
        }
        int size = this.f26254i.size();
        int i11 = this.f26253e;
        if (size == i11) {
            SmallSortedMap<K, V>.e eVarRemove = this.f26254i.remove(i11 - 1);
            m25570n().put(eVarRemove.getKey(), eVarRemove.getValue());
        }
        this.f26254i.add(i10, new e(k10, v10));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m25563g();
        Comparable comparable = (Comparable) obj;
        int iM25562f = m25562f(comparable);
        if (iM25562f >= 0) {
            return m25574s(iM25562f);
        }
        if (this.f26255j.isEmpty()) {
            return null;
        }
        return this.f26255j.remove(comparable);
    }

    /* JADX INFO: renamed from: s */
    public final V m25574s(int i10) {
        m25563g();
        V value = this.f26254i.remove(i10).getValue();
        if (!this.f26255j.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m25570n().entrySet().iterator();
            this.f26254i.add(new e(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f26254i.size() + this.f26255j.size();
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0$b */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class b implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: e */
        public int f26260e;

        /* JADX INFO: renamed from: i */
        public Iterator<Map.Entry<K, V>> f26261i;

        public b() {
            this.f26260e = SmallSortedMap.this.f26254i.size();
        }

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, V>> m25575a() {
            if (this.f26261i == null) {
                this.f26261i = SmallSortedMap.this.f26258m.entrySet().iterator();
            }
            return this.f26261i;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (m25575a().hasNext()) {
                return m25575a().next();
            }
            List list = SmallSortedMap.this.f26254i;
            int i10 = this.f26260e - 1;
            this.f26260e = i10;
            return (Map.Entry) list.get(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f26260e;
            return (i10 > 0 && i10 <= SmallSortedMap.this.f26254i.size()) || m25575a().hasNext();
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
        public int f26269e;

        /* JADX INFO: renamed from: i */
        public boolean f26270i;

        /* JADX INFO: renamed from: j */
        public Iterator<Map.Entry<K, V>> f26271j;

        public f() {
            this.f26269e = -1;
        }

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, V>> m25582a() {
            if (this.f26271j == null) {
                this.f26271j = SmallSortedMap.this.f26255j.entrySet().iterator();
            }
            return this.f26271j;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f26270i = true;
            int i10 = this.f26269e + 1;
            this.f26269e = i10;
            return i10 < SmallSortedMap.this.f26254i.size() ? (Map.Entry) SmallSortedMap.this.f26254i.get(this.f26269e) : m25582a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f26269e + 1 >= SmallSortedMap.this.f26254i.size()) {
                return !SmallSortedMap.this.f26255j.isEmpty() && m25582a().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f26270i) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f26270i = false;
            SmallSortedMap.this.m25563g();
            if (this.f26269e >= SmallSortedMap.this.f26254i.size()) {
                m25582a().remove();
                return;
            }
            SmallSortedMap smallSortedMap = SmallSortedMap.this;
            int i10 = this.f26269e;
            this.f26269e = i10 - 1;
            smallSortedMap.m25574s(i10);
        }

        public /* synthetic */ f(SmallSortedMap smallSortedMap, a aVar) {
            this();
        }
    }

    public SmallSortedMap(int i10) {
        this.f26253e = i10;
        this.f26254i = Collections.emptyList();
        this.f26255j = Collections.emptyMap();
        this.f26258m = Collections.emptyMap();
    }
}
