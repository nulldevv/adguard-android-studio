package com.google.crypto.tink.shaded.protobuf;

/** LazyField.java */
public class D$b implements java.util.Map.Entry {
    public java.util.Map.Entry e;

    public D$b(java.util.Map.Entry entry) {
        this.e = entry;
    }

    public D$b(java.util.Map.Entry entry, com.google.crypto.tink.shaded.protobuf.D$a item) {
        this(entry);
    }

    public com.google.crypto.tink.shaded.protobuf.D a() {
        java.util.Map.Entry entry = this.e;
        Object object = entry.getValue();
        return (com.google.crypto.tink.shaded.protobuf.D) object;
    }

    public Object getKey() {
        java.util.Map.Entry entry = this.e;
        return entry.getKey();
    }

    public Object getValue() {
        java.util.Map.Entry entry = this.e;
        Object object = entry.getValue();
        com.google.crypto.tink.shaded.protobuf.D item = (com.google.crypto.tink.shaded.protobuf.D) object;
        if (item != null) {
            com.google.crypto.tink.shaded.protobuf.S item2 = item.f();
            return item2;
        }
        return null;
    }

    public Object setValue(Object object) {
        boolean flag = object instanceof com.google.crypto.tink.shaded.protobuf.S;
        if (!flag) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            throw illegalArgumentException;
        }
        java.util.Map.Entry entry = this.e;
        Object object2 = entry.getValue();
        com.google.crypto.tink.shaded.protobuf.D item = (com.google.crypto.tink.shaded.protobuf.D) object2;
        com.google.crypto.tink.shaded.protobuf.S item2 = (com.google.crypto.tink.shaded.protobuf.S) object;
        com.google.crypto.tink.shaded.protobuf.S item3 = ((com.google.crypto.tink.shaded.protobuf.E) item).d(item2);
        return item3;
    }
}
