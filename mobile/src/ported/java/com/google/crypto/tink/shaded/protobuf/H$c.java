package com.google.crypto.tink.shaded.protobuf;

/** ListFieldSchema.java */
public final class H$c extends com.google.crypto.tink.shaded.protobuf.H {
    public H$c() {
        super((com.google.crypto.tink.shaded.protobuf.H$a) null);
    }

    public H$c(com.google.crypto.tink.shaded.protobuf.H$a item) {
        this();
    }

    public static com.google.crypto.tink.shaded.protobuf.A$i f(Object object, long value) {
        Object object2 = com.google.crypto.tink.shaded.protobuf.s0.C(object, value);
        return (com.google.crypto.tink.shaded.protobuf.A$i) object2;
    }

    public void c(Object object, long value) {
        com.google.crypto.tink.shaded.protobuf.A$i item = com.google.crypto.tink.shaded.protobuf.H$c.f(object, value);
        item.v();
    }

    public void d(Object object, Object object2, long value) {
        com.google.crypto.tink.shaded.protobuf.A$i item = com.google.crypto.tink.shaded.protobuf.H$c.f(object, value);
        com.google.crypto.tink.shaded.protobuf.A$i item2 = com.google.crypto.tink.shaded.protobuf.H$c.f(object2, value);
        int value2 = ((java.util.List) item).size();
        int value3 = ((java.util.List) item2).size();
        if (value2 <= 0) {
            if (value2 <= 0) {
                com.google.crypto.tink.shaded.protobuf.s0.R(object, value, (Object) item2);
                return;
            }
            com.google.crypto.tink.shaded.protobuf.s0.R(object, value, (Object) item);
            return;
        }
        if (value3 <= 0) {
            if (value2 <= 0) {
                com.google.crypto.tink.shaded.protobuf.s0.R(object, value, (Object) item2);
                return;
            }
            com.google.crypto.tink.shaded.protobuf.s0.R(object, value, (Object) item);
            return;
        }
        boolean flag = item.P0();
        if (flag) {
            ((java.util.List) item).addAll((java.util.Collection) item2);
            if (value2 <= 0) {
                com.google.crypto.tink.shaded.protobuf.s0.R(object, value, (Object) item2);
                return;
            }
            com.google.crypto.tink.shaded.protobuf.s0.R(object, value, (Object) item);
            return;
        }
        int value4 = (value3 + value2);
        com.google.crypto.tink.shaded.protobuf.A$i item3 = item.D(value4);
        ((java.util.List) item3).addAll((java.util.Collection) item2);
        if (value2 <= 0) {
            com.google.crypto.tink.shaded.protobuf.s0.R(object, value, (Object) item2);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.s0.R(object, value, (Object) item3);
    }

    public java.util.List e(Object object, long value) {
        com.google.crypto.tink.shaded.protobuf.A$i item = com.google.crypto.tink.shaded.protobuf.H$c.f(object, value);
        boolean flag = item.P0();
        if (flag) {
            return item;
        }
        int value2 = ((java.util.List) item).size();
        if (value2 != 0) {
            int value3 = (value2 * 2);
            com.google.crypto.tink.shaded.protobuf.A$i item2 = item.D(value3);
            com.google.crypto.tink.shaded.protobuf.s0.R(object, value, (Object) item2);
            return item2;
        }
        com.google.crypto.tink.shaded.protobuf.A$i item3 = item.D(10);
        com.google.crypto.tink.shaded.protobuf.s0.R(object, value, (Object) item3);
        return item3;
    }
}
