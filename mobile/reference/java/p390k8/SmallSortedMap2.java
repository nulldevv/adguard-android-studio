package p390k8;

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

/* JADX INFO: renamed from: k8.v, reason: use source file name */
/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes3.dex */
public class SmallSortedMap2<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: e */
    public final int f36670e;

    /* JADX INFO: renamed from: i */
    public List<SmallSortedMap2<K, V>.c> f36671i;

    /* JADX INFO: renamed from: j */
    public Map<K, V> f36672j;

    /* JADX INFO: renamed from: k */
    public boolean f36673k;

    /* JADX INFO: renamed from: l */
    public volatile SmallSortedMap2<K, V>.e f36674l;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: renamed from: k8.v$a */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public static class a<FieldDescriptorType> extends SmallSortedMap2<FieldDescriptorType, Object> {
        public a(int i10) {
            super(i10, null);
        }

        @Override // p390k8.SmallSortedMap2
        /* JADX INFO: renamed from: m */
        public void mo34153m() {
            if (!m34152l()) {
                for (int i10 = 0; i10 < m34149i(); i10++) {
                    Map.Entry<FieldDescriptorType, Object> entryM34148h = m34148h(i10);
                    if (((FieldSet2.b) entryM34148h.getKey()).isRepeated()) {
                        entryM34148h.setValue(Collections.unmodifiableList((List) entryM34148h.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : m34150j()) {
                    if (((FieldSet2.b) entry.getKey()).isRepeated()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.mo34153m();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.m34154o((FieldSet2.b) obj, obj2);
        }
    }

    /* JADX INFO: renamed from: k8.v$b */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final Iterator<Object> f36675a = new a();

        /* JADX INFO: renamed from: b */
        public static final Iterable<Object> f36676b = new C11605b();

        /* JADX INFO: renamed from: k8.v$b$a */
        /* JADX INFO: compiled from: SmallSortedMap.java */
        public static class a implements Iterator<Object> {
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

        /* JADX INFO: renamed from: k8.v$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SmallSortedMap.java */
        public static class C11605b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return b.f36675a;
            }
        }

        /* JADX INFO: renamed from: b */
        public static <T> Iterable<T> m34157b() {
            return (Iterable<T>) f36676b;
        }
    }

    /* JADX INFO: renamed from: k8.v$c */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class c implements Comparable<SmallSortedMap2<K, V>.c>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: e */
        public final K f36677e;

        /* JADX INFO: renamed from: i */
        public V f36678i;

        public c(SmallSortedMap2 smallSortedMap2, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(SmallSortedMap2<K, V>.c cVar) {
            return getKey().compareTo(cVar.getKey());
        }

        /* JADX INFO: renamed from: d */
        public final boolean m34159d(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f36677e;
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
            return m34159d(this.f36677e, entry.getKey()) && m34159d(this.f36678i, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f36678i;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.f36677e;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f36678i;
            return iHashCode ^ (v10 != null ? v10.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            SmallSortedMap2.this.m34146f();
            V v11 = this.f36678i;
            this.f36678i = v10;
            return v11;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f36677e);
            String strValueOf2 = String.valueOf(this.f36678i);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
            sb.append(strValueOf);
            sb.append("=");
            sb.append(strValueOf2);
            return sb.toString();
        }

        public c(K k10, V v10) {
            this.f36677e = k10;
            this.f36678i = v10;
        }
    }

    /* JADX INFO: renamed from: k8.v$e */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class e extends AbstractSet<Map.Entry<K, V>> {
        public e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            SmallSortedMap2.this.m34154o(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            SmallSortedMap2.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = SmallSortedMap2.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d(SmallSortedMap2.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            SmallSortedMap2.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return SmallSortedMap2.this.size();
        }

        public /* synthetic */ e(SmallSortedMap2 smallSortedMap2, a aVar) {
            this();
        }
    }

    public /* synthetic */ SmallSortedMap2(int i10, a aVar) {
        this(i10);
    }

    /* JADX INFO: renamed from: n */
    public static <FieldDescriptorType extends FieldSet2.b<FieldDescriptorType>> SmallSortedMap2<FieldDescriptorType, Object> m34144n(int i10) {
        return new a(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m34146f();
        if (!this.f36671i.isEmpty()) {
            this.f36671i.clear();
        }
        if (this.f36672j.isEmpty()) {
            return;
        }
        this.f36672j.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m34145e(comparable) >= 0 || this.f36672j.containsKey(comparable);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public final int m34145e(K k10) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f36671i.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f36671i.get(i12).getKey());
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
            int iCompareTo2 = k10.compareTo(this.f36671i.get(i13).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f36671i.get(i12).getKey());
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

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f36674l == null) {
            this.f36674l = new e(this, null);
        }
        return this.f36674l;
    }

    /* JADX INFO: renamed from: f */
    public final void m34146f() {
        if (this.f36673k) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m34147g() {
        m34146f();
        if (!this.f36671i.isEmpty() || (this.f36671i instanceof ArrayList)) {
            return;
        }
        this.f36671i = new ArrayList(this.f36670e);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM34145e = m34145e(comparable);
        return iM34145e >= 0 ? this.f36671i.get(iM34145e).getValue() : this.f36672j.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public Map.Entry<K, V> m34148h(int i10) {
        return this.f36671i.get(i10);
    }

    /* JADX INFO: renamed from: i */
    public int m34149i() {
        return this.f36671i.size();
    }

    /* JADX INFO: renamed from: j */
    public Iterable<Map.Entry<K, V>> m34150j() {
        return this.f36672j.isEmpty() ? b.m34157b() : this.f36672j.entrySet();
    }

    /* JADX INFO: renamed from: k */
    public final SortedMap<K, V> m34151k() {
        m34146f();
        if (this.f36672j.isEmpty() && !(this.f36672j instanceof TreeMap)) {
            this.f36672j = new TreeMap();
        }
        return (SortedMap) this.f36672j;
    }

    /* JADX INFO: renamed from: l */
    public boolean m34152l() {
        return this.f36673k;
    }

    /* JADX INFO: renamed from: m */
    public void mo34153m() {
        if (this.f36673k) {
            return;
        }
        this.f36672j = this.f36672j.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f36672j);
        this.f36673k = true;
    }

    /* JADX INFO: renamed from: o */
    public V m34154o(K k10, V v10) {
        m34146f();
        int iM34145e = m34145e(k10);
        if (iM34145e >= 0) {
            return this.f36671i.get(iM34145e).setValue(v10);
        }
        m34147g();
        int i10 = -(iM34145e + 1);
        if (i10 >= this.f36670e) {
            return m34151k().put(k10, v10);
        }
        int size = this.f36671i.size();
        int i11 = this.f36670e;
        if (size == i11) {
            SmallSortedMap2<K, V>.c cVarRemove = this.f36671i.remove(i11 - 1);
            m34151k().put(cVarRemove.getKey(), cVarRemove.getValue());
        }
        this.f36671i.add(i10, new c(k10, v10));
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final V m34155p(int i10) {
        m34146f();
        V value = this.f36671i.remove(i10).getValue();
        if (!this.f36672j.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m34151k().entrySet().iterator();
            this.f36671i.add(new c(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m34146f();
        Comparable comparable = (Comparable) obj;
        int iM34145e = m34145e(comparable);
        if (iM34145e >= 0) {
            return m34155p(iM34145e);
        }
        if (this.f36672j.isEmpty()) {
            return null;
        }
        return this.f36672j.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f36671i.size() + this.f36672j.size();
    }

    /* JADX INFO: renamed from: k8.v$d */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class d implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: e */
        public int f36680e;

        /* JADX INFO: renamed from: i */
        public boolean f36681i;

        /* JADX INFO: renamed from: j */
        public Iterator<Map.Entry<K, V>> f36682j;

        public d() {
            this.f36680e = -1;
        }

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, V>> m34161a() {
            if (this.f36682j == null) {
                this.f36682j = SmallSortedMap2.this.f36672j.entrySet().iterator();
            }
            return this.f36682j;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f36681i = true;
            int i10 = this.f36680e + 1;
            this.f36680e = i10;
            return i10 < SmallSortedMap2.this.f36671i.size() ? (Map.Entry) SmallSortedMap2.this.f36671i.get(this.f36680e) : m34161a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f36680e + 1 < SmallSortedMap2.this.f36671i.size() || m34161a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f36681i) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f36681i = false;
            SmallSortedMap2.this.m34146f();
            if (this.f36680e >= SmallSortedMap2.this.f36671i.size()) {
                m34161a().remove();
                return;
            }
            SmallSortedMap2 smallSortedMap2 = SmallSortedMap2.this;
            int i10 = this.f36680e;
            this.f36680e = i10 - 1;
            smallSortedMap2.m34155p(i10);
        }

        public /* synthetic */ d(SmallSortedMap2 smallSortedMap2, a aVar) {
            this();
        }
    }

    public SmallSortedMap2(int i10) {
        this.f36670e = i10;
        this.f36671i = Collections.emptyList();
        this.f36672j = Collections.emptyMap();
    }
}
