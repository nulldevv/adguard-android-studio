package p437s7;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: s7.l, reason: use source file name */
/* JADX INFO: compiled from: LazyField.java */
/* JADX INFO: loaded from: classes3.dex */
public class LazyField2 extends LazyFieldLite2 {

    /* JADX INFO: renamed from: e */
    public final MessageLite2 f20314e;

    /* JADX INFO: renamed from: s7.l$b */
    /* JADX INFO: compiled from: LazyField.java */
    public static class b<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: e */
        public Map.Entry<K, LazyField2> f20315e;

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f20315e.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            LazyField2 value = this.f20315e.getValue();
            if (value == null) {
                return null;
            }
            return value.m24163e();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof MessageLite2) {
                return this.f20315e.getValue().m24168d((MessageLite2) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        public b(Map.Entry<K, LazyField2> entry) {
            this.f20315e = entry;
        }
    }

    /* JADX INFO: renamed from: s7.l$c */
    /* JADX INFO: compiled from: LazyField.java */
    public static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: e */
        public Iterator<Map.Entry<K, Object>> f20316e;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f20316e = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f20316e.next();
            return next.getValue() instanceof LazyField2 ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20316e.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f20316e.remove();
        }
    }

    /* JADX INFO: renamed from: e */
    public MessageLite2 m24163e() {
        return m24167c(this.f20314e);
    }

    public boolean equals(Object obj) {
        return m24163e().equals(obj);
    }

    public int hashCode() {
        return m24163e().hashCode();
    }

    public String toString() {
        return m24163e().toString();
    }
}
