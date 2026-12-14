package com.google.crypto.tink.shaded.protobuf;

/** ExtensionRegistryLite.java */
public final class p$a {
    public final Object a;
    public final int b;

    public p$a(Object object, int value) {
        this.a = object;
        this.b = value;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof com.google.crypto.tink.shaded.protobuf.p$a;
        if (flag) {
            com.google.crypto.tink.shaded.protobuf.p$a item = (com.google.crypto.tink.shaded.protobuf.p$a) object;
            Object object2 = this.a;
            Object object3 = item.a;
            if (object2 != object3) {
                return false;
            }
            int value = this.b;
            int value2 = item.b;
            if (value != value2) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        Object object = this.a;
        int value = System.identityHashCode(object);
        int value2 = (value * 65535);
        int value3 = this.b;
        return (value2 + value3);
    }
}
