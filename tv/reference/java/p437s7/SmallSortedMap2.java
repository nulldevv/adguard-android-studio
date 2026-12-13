package p437s7;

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

/* JADX INFO: renamed from: s7.v, reason: use source file name */
/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes3.dex */
public class SmallSortedMap2<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: e */
    public final int f20349e;

    /* JADX INFO: renamed from: i */
    public List<SmallSortedMap2<K, V>.c> f20350i;

    /* JADX INFO: renamed from: j */
    public Map<K, V> f20351j;

    /* JADX INFO: renamed from: k */
    public boolean f20352k;

    /* JADX INFO: renamed from: l */
    public volatile SmallSortedMap2<K, V>.e f20353l;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: renamed from: s7.v$a */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public static class a<FieldDescriptorType> extends SmallSortedMap2<FieldDescriptorType, Object> {
        public a(int i9) {
            super(i9, null);
        }

        @Override // p437s7.SmallSortedMap2
        /* JADX INFO: renamed from: m */
        public void mo24213m() {
            if (!m24212l()) {
                for (int i9 = 0; i9 < m24209i(); i9++) {
                    Map.Entry<FieldDescriptorType, Object> entryM24208h = m24208h(i9);
                    if (((FieldSet2.b) entryM24208h.getKey()).isRepeated()) {
                        entryM24208h.setValue(Collections.unmodifiableList((List) entryM24208h.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : m24210j()) {
                    if (((FieldSet2.b) entry.getKey()).isRepeated()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.mo24213m();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.m24214o((FieldSet2.b) obj, obj2);
        }
    }

    /* JADX INFO: renamed from: s7.v$b */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final Iterator<Object> f20354a = new a();

        /* JADX INFO: renamed from: b */
        public static final Iterable<Object> f20355b = new C7876b();

        /* JADX INFO: renamed from: s7.v$b$a */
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

        /* JADX INFO: renamed from: s7.v$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SmallSortedMap.java */
        public static class C7876b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return b.f20354a;
            }
        }

        /* JADX INFO: renamed from: b */
        public static <T> Iterable<T> m24217b() {
            return (Iterable<T>) f20355b;
        }
    }

    /* JADX INFO: renamed from: s7.v$c */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class c implements Comparable<SmallSortedMap2<K, V>.c>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: e */
        public final K f20356e;

        /* JADX INFO: renamed from: i */
        public V f20357i;

        public c(SmallSortedMap2 smallSortedMap2, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(SmallSortedMap2<K, V>.c cVar) {
            return getKey().compareTo(cVar.getKey());
        }

        /* JADX INFO: renamed from: e */
        public final boolean m24219e(Object obj, Object obj2) {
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
            return m24219e(this.f20356e, entry.getKey()) && m24219e(this.f20357i, entry.getValue());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f20356e;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f20357i;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k9 = this.f20356e;
            int iHashCode = k9 == null ? 0 : k9.hashCode();
            V v9 = this.f20357i;
            return iHashCode ^ (v9 != null ? v9.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v9) {
            SmallSortedMap2.this.m24206f();
            V v10 = this.f20357i;
            this.f20357i = v9;
            return v10;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f20356e);
            String strValueOf2 = String.valueOf(this.f20357i);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
            sb.append(strValueOf);
            sb.append("=");
            sb.append(strValueOf2);
            return sb.toString();
        }

        public c(K k9, V v9) {
            this.f20356e = k9;
            this.f20357i = v9;
        }
    }

    /* JADX INFO: renamed from: s7.v$e */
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
            SmallSortedMap2.this.m24214o(entry.getKey(), entry.getValue());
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

    public /* synthetic */ SmallSortedMap2(int i9, a aVar) {
        this(i9);
    }

    /* JADX INFO: renamed from: n */
    public static <FieldDescriptorType extends FieldSet2.b<FieldDescriptorType>> SmallSortedMap2<FieldDescriptorType, Object> m24204n(int i9) {
        return new a(i9);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m24206f();
        if (!this.f20350i.isEmpty()) {
            this.f20350i.clear();
        }
        if (this.f20351j.isEmpty()) {
            return;
        }
        this.f20351j.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m24205e(comparable) >= 0 || this.f20351j.containsKey(comparable);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public final int m24205e(K k9) {
        int i9;
        int i10;
        int i11;
        int iCompareTo;
        int size = this.f20350i.size();
        int i12 = size - 1;
        if (i12 < 0) {
            i9 = 0;
            while (i9 <= i12) {
                i11 = (i9 + i12) / 2;
                iCompareTo = k9.compareTo(this.f20350i.get(i11).getKey());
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
            int iCompareTo2 = k9.compareTo(this.f20350i.get(i12).getKey());
            if (iCompareTo2 > 0) {
                i10 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i12;
                }
                i9 = 0;
                while (i9 <= i12) {
                    i11 = (i9 + i12) / 2;
                    iCompareTo = k9.compareTo(this.f20350i.get(i11).getKey());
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

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f20353l == null) {
            this.f20353l = new e(this, null);
        }
        return this.f20353l;
    }

    /* JADX INFO: renamed from: f */
    public final void m24206f() {
        if (this.f20352k) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m24207g() {
        m24206f();
        if (!this.f20350i.isEmpty() || (this.f20350i instanceof ArrayList)) {
            return;
        }
        this.f20350i = new ArrayList(this.f20349e);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM24205e = m24205e(comparable);
        return iM24205e >= 0 ? this.f20350i.get(iM24205e).getValue() : this.f20351j.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public Map.Entry<K, V> m24208h(int i9) {
        return this.f20350i.get(i9);
    }

    /* JADX INFO: renamed from: i */
    public int m24209i() {
        return this.f20350i.size();
    }

    /* JADX INFO: renamed from: j */
    public Iterable<Map.Entry<K, V>> m24210j() {
        return this.f20351j.isEmpty() ? b.m24217b() : this.f20351j.entrySet();
    }

    /* JADX INFO: renamed from: k */
    public final SortedMap<K, V> m24211k() {
        m24206f();
        if (this.f20351j.isEmpty() && !(this.f20351j instanceof TreeMap)) {
            this.f20351j = new TreeMap();
        }
        return (SortedMap) this.f20351j;
    }

    /* JADX INFO: renamed from: l */
    public boolean m24212l() {
        return this.f20352k;
    }

    /* JADX INFO: renamed from: m */
    public void mo24213m() {
        if (this.f20352k) {
            return;
        }
        this.f20351j = this.f20351j.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f20351j);
        this.f20352k = true;
    }

    /* JADX INFO: renamed from: o */
    public V m24214o(K k9, V v9) {
        m24206f();
        int iM24205e = m24205e(k9);
        if (iM24205e >= 0) {
            return this.f20350i.get(iM24205e).setValue(v9);
        }
        m24207g();
        int i9 = -(iM24205e + 1);
        if (i9 >= this.f20349e) {
            return m24211k().put(k9, v9);
        }
        int size = this.f20350i.size();
        int i10 = this.f20349e;
        if (size == i10) {
            SmallSortedMap2<K, V>.c cVarRemove = this.f20350i.remove(i10 - 1);
            m24211k().put(cVarRemove.getKey(), cVarRemove.getValue());
        }
        this.f20350i.add(i9, new c(k9, v9));
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final V m24215p(int i9) {
        m24206f();
        V value = this.f20350i.remove(i9).getValue();
        if (!this.f20351j.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m24211k().entrySet().iterator();
            this.f20350i.add(new c(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m24206f();
        Comparable comparable = (Comparable) obj;
        int iM24205e = m24205e(comparable);
        if (iM24205e >= 0) {
            return m24215p(iM24205e);
        }
        if (this.f20351j.isEmpty()) {
            return null;
        }
        return this.f20351j.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f20350i.size() + this.f20351j.size();
    }

    /* JADX INFO: renamed from: s7.v$d */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class d implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: e */
        public int f20359e;

        /* JADX INFO: renamed from: i */
        public boolean f20360i;

        /* JADX INFO: renamed from: j */
        public Iterator<Map.Entry<K, V>> f20361j;

        public d() {
            this.f20359e = -1;
        }

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, V>> m24221a() {
            if (this.f20361j == null) {
                this.f20361j = SmallSortedMap2.this.f20351j.entrySet().iterator();
            }
            return this.f20361j;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f20360i = true;
            int i9 = this.f20359e + 1;
            this.f20359e = i9;
            return i9 < SmallSortedMap2.this.f20350i.size() ? (Map.Entry) SmallSortedMap2.this.f20350i.get(this.f20359e) : m24221a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20359e + 1 < SmallSortedMap2.this.f20350i.size() || m24221a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f20360i) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f20360i = false;
            SmallSortedMap2.this.m24206f();
            if (this.f20359e >= SmallSortedMap2.this.f20350i.size()) {
                m24221a().remove();
                return;
            }
            SmallSortedMap2 smallSortedMap2 = SmallSortedMap2.this;
            int i9 = this.f20359e;
            this.f20359e = i9 - 1;
            smallSortedMap2.m24215p(i9);
        }

        public /* synthetic */ d(SmallSortedMap2 smallSortedMap2, a aVar) {
            this();
        }
    }

    public SmallSortedMap2(int i9) {
        this.f20349e = i9;
        this.f20350i = Collections.emptyList();
        this.f20351j = Collections.emptyMap();
    }
}
