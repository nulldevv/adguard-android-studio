package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.D, reason: use source file name */
/* JADX INFO: compiled from: LazyField.java */
/* JADX INFO: loaded from: classes2.dex */
public class LazyField extends LazyFieldLite {

    /* JADX INFO: renamed from: f */
    public final MessageLite f11742f;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.D$b */
    /* JADX INFO: compiled from: LazyField.java */
    public static class b<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: e */
        public Map.Entry<K, LazyField> f11743e;

        /* JADX INFO: renamed from: a */
        public LazyField m13004a() {
            return this.f11743e.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f11743e.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            LazyField value = this.f11743e.getValue();
            if (value == null) {
                return null;
            }
            return value.m13003f();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof MessageLite) {
                return this.f11743e.getValue().m13009d((MessageLite) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        public b(Map.Entry<K, LazyField> entry) {
            this.f11743e = entry;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.D$c */
    /* JADX INFO: compiled from: LazyField.java */
    public static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: e */
        public Iterator<Map.Entry<K, Object>> f11744e;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f11744e = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f11744e.next();
            return next.getValue() instanceof LazyField ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f11744e.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f11744e.remove();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyFieldLite
    public boolean equals(Object obj) {
        return m13003f().equals(obj);
    }

    /* JADX INFO: renamed from: f */
    public MessageLite m13003f() {
        return m13008c(this.f11742f);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyFieldLite
    public int hashCode() {
        return m13003f().hashCode();
    }

    public String toString() {
        return m13003f().toString();
    }
}
