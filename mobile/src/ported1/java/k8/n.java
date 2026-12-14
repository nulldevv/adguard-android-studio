package k8;

/** LazyStringArrayList.java */
public class n extends java.util.AbstractList implements java.util.RandomAccess, k8.o {
    public static final k8.o i;
    public final java.util.List e;

    static {
        k8.n item = new k8.n();
        k8.o item2 = item.n();
        i = item2;
    }

    public n() {
        super();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.e = arrayList;
    }

    public n(k8.o item) {
        super();
        int value = ((java.util.List) item).size();
        java.util.ArrayList arrayList = new java.util.ArrayList(value);
        this.e = arrayList;
        this.addAll((java.util.Collection) item);
    }

    public static k8.d b(Object object) {
        boolean flag = object instanceof k8.d;
        if (!flag) {
            boolean flag2 = object instanceof String;
            if (!flag2) {
                byte[] array = (byte[]) object;
                return k8.d.d(array);
            }
            String text = (String) object;
            return k8.d.g(text);
        }
        return (k8.d) object;
    }

    public static String c(Object object) {
        boolean flag = object instanceof String;
        if (!flag) {
            boolean flag2 = object instanceof k8.d;
            if (!flag2) {
                byte[] array = (byte[]) object;
                return k8.j.b(array);
            }
            k8.d item = (k8.d) object;
            return item.y();
        }
        return (String) object;
    }

    public void a(int value, String text) {
        java.util.List list = this.e;
        list.add(value, (Object) text);
        int value2 = this.modCount;
        int value3 = (value2 + 1);
        this.modCount = value3;
    }

    public void add(int value, Object object) {
        String text = (String) object;
        this.a(value, text);
    }

    public boolean addAll(int value, java.util.Collection collection) {
        boolean flag = collection instanceof k8.o;
        if (!flag) {
            java.util.List list = this.e;
            boolean flag2 = list.addAll(value, collection);
            int value2 = this.modCount;
            int value3 = (value2 + 1);
            this.modCount = value3;
            return flag2;
        }
        k8.o item = (k8.o) collection;
        java.util.List list2 = item.i();
        java.util.List list3 = this.e;
        boolean flag3 = list3.addAll(value, (java.util.Collection) list2);
        int value4 = this.modCount;
        int value5 = (value4 + 1);
        this.modCount = value5;
        return flag3;
    }

    public boolean addAll(java.util.Collection collection) {
        int value = this.size();
        return this.addAll(value, collection);
    }

    public void clear() {
        java.util.List list = this.e;
        list.clear();
        int value = this.modCount;
        int value2 = (value + 1);
        this.modCount = value2;
    }

    public String d(int value) {
        java.util.List list = this.e;
        Object object = list.get(value);
        boolean flag = object instanceof String;
        if (!flag) {
            boolean flag2 = object instanceof k8.d;
            if (!flag2) {
                byte[] array = (byte[]) object;
                String text = k8.j.b(array);
                boolean flag3 = k8.j.a(array);
                if (!flag3) {
                    return text;
                }
                java.util.List list2 = this.e;
                list2.set(value, (Object) text);
                return text;
            }
            k8.d item = (k8.d) object;
            String text2 = item.y();
            boolean flag4 = item.m();
            if (!flag4) {
                return text2;
            }
            java.util.List list3 = this.e;
            list3.set(value, (Object) text2);
            return text2;
        }
        return (String) object;
    }

    public String e(int value) {
        java.util.List list = this.e;
        Object object = list.remove(value);
        int value2 = this.modCount;
        int value3 = (value2 + 1);
        this.modCount = value3;
        return k8.n.c(object);
    }

    public String g(int value, String text) {
        java.util.List list = this.e;
        Object object = list.set(value, (Object) text);
        return k8.n.c(object);
    }

    public Object get(int value) {
        String text = this.d(value);
        return text;
    }

    public java.util.List i() {
        java.util.List list = this.e;
        return java.util.Collections.unmodifiableList(list);
    }

    public void l0(k8.d item) {
        java.util.List list = this.e;
        list.add((Object) item);
        int value = this.modCount;
        int value2 = (value + 1);
        this.modCount = value2;
    }

    public k8.o n() {
        k8.x item = new k8.x((k8.o) this);
        return item;
    }

    public Object remove(int value) {
        String text = this.e(value);
        return text;
    }

    public k8.d s0(int value) {
        java.util.List list = this.e;
        Object object = list.get(value);
        k8.d item = k8.n.b(object);
        if (item == object) {
            return item;
        }
        java.util.List list2 = this.e;
        list2.set(value, (Object) item);
        return item;
    }

    public Object set(int value, Object object) {
        String text = (String) object;
        String text2 = this.g(value, text);
        return text2;
    }

    public int size() {
        java.util.List list = this.e;
        return list.size();
    }
}
