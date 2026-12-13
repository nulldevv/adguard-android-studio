package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.D, reason: use source file name */
/* JADX INFO: compiled from: LazyField.java */
/* JADX INFO: loaded from: classes3.dex */
public class LazyField extends LazyFieldLite {

    /* JADX INFO: renamed from: f */
    public final MessageLite f26129f;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.D$b */
    /* JADX INFO: compiled from: LazyField.java */
    public static class b<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: e */
        public Map.Entry<K, LazyField> f26130e;

        /* JADX INFO: renamed from: a */
        public LazyField m24983a() {
            return this.f26130e.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f26130e.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            LazyField value = this.f26130e.getValue();
            if (value == null) {
                return null;
            }
            return value.m24982f();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof MessageLite) {
                return this.f26130e.getValue().m24988d((MessageLite) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        public b(Map.Entry<K, LazyField> entry) {
            this.f26130e = entry;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.D$c */
    /* JADX INFO: compiled from: LazyField.java */
    public static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: e */
        public Iterator<Map.Entry<K, Object>> f26131e;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f26131e = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f26131e.next();
            return next.getValue() instanceof LazyField ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26131e.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f26131e.remove();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyFieldLite
    public boolean equals(Object obj) {
        return m24982f().equals(obj);
    }

    /* JADX INFO: renamed from: f */
    public MessageLite m24982f() {
        return m24987c(this.f26129f);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyFieldLite
    public int hashCode() {
        return m24982f().hashCode();
    }

    public String toString() {
        return m24982f().toString();
    }
}
