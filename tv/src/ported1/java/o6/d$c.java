package o6;

/** MapBuilder.kt */
public final class d$c implements java.util.Map.Entry, C6.a {
    public final o6.d e;
    public final int i;

    public d$c(o6.d map, int value) {
        kotlin.jvm.internal.p.f((Object) map, "map");
        this.e = map;
        this.i = value;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof java.util.Map.Entry;
        if (!flag) {
            return false;
        }
        java.util.Map.Entry entry = (java.util.Map.Entry) object;
        Object object2 = entry.getKey();
        Object object3 = this.getKey();
        boolean flag2 = kotlin.jvm.internal.p.a(object2, object3);
        if (!flag2) {
            return false;
        }
        Object object4 = entry.getValue();
        Object object5 = this.getValue();
        boolean flag3 = kotlin.jvm.internal.p.a(object4, object5);
        if (!flag3) {
            return false;
        }
        return true;
    }

    public Object getKey() {
        o6.d item = this.e;
        Object[] array = o6.d.c(item);
        int value = this.i;
        return array[value];
    }

    public Object getValue() {
        o6.d item = this.e;
        Object[] array = o6.d.h(item);
        kotlin.jvm.internal.p.c((Object) array);
        int value = this.i;
        return array[value];
    }

    public int hashCode() {
        Object object = this.getKey();
        if (object == null) {
            Object object2 = this.getValue();
            if (object2 == null) {
                return (0 ^ 0);
            }
            int value = object2.hashCode();
            return (0 ^ value);
        }
        int value2 = object.hashCode();
        Object object3 = this.getValue();
        if (object3 == null) {
            return (value2 ^ 0);
        }
        int value3 = object3.hashCode();
        return (value2 ^ value3);
    }

    public Object setValue(Object object) {
        o6.d item = this.e;
        item.m();
        o6.d item2 = this.e;
        Object[] array = o6.d.a(item2);
        int value = this.i;
        Object object2 = array[value];
        array[value] = object;
        return object2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Object object = this.getKey();
        stringBuilder.append(object);
        stringBuilder.append((char) 61);
        Object object2 = this.getValue();
        stringBuilder.append(object2);
        return stringBuilder.toString();
    }
}
