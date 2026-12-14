package m7;

/** EnumEntries.kt */
public final class c extends f7.c implements m7.a, java.io.Serializable {
    public final Enum[] i;

    public c(Enum[] entries) {
        super();
        kotlin.jvm.internal.p.g((Object) entries, "entries");
        this.i = entries;
    }

    public int a() {
        Enum[] array = this.i;
        return array.length;
    }

    public boolean b(Enum element) {
        kotlin.jvm.internal.p.g((Object) element, "element");
        Enum[] array = this.i;
        int value = element.ordinal();
        Object object = f7.i.O((Object[]) array, value);
        Enum item = (Enum) object;
        if (item != element) {
            return false;
        }
        return true;
    }

    public Enum c(int value) {
        f7.c$a item = f7.c.e;
        Enum[] array = this.i;
        int length = array.length;
        item.b(value, length);
        Enum[] array2 = this.i;
        return array2[value];
    }

    public final boolean contains(Object object) {
        boolean flag = object instanceof Enum;
        if (flag) {
            Enum item = (Enum) object;
            return this.b(item);
        }
        return false;
    }

    public int d(Enum element) {
        kotlin.jvm.internal.p.g((Object) element, "element");
        int value = element.ordinal();
        Enum[] array = this.i;
        Object object = f7.i.O((Object[]) array, value);
        Enum item = (Enum) object;
        if (item != element) {
            return -1;
        }
        return value;
    }

    public int e(Enum element) {
        kotlin.jvm.internal.p.g((Object) element, "element");
        return this.indexOf((Object) element);
    }

    public Object get(int value) {
        Enum item = this.c(value);
        return item;
    }

    public final int indexOf(Object object) {
        boolean flag = object instanceof Enum;
        if (flag) {
            Enum item = (Enum) object;
            return this.d(item);
        }
        return -1;
    }

    public final int lastIndexOf(Object object) {
        boolean flag = object instanceof Enum;
        if (flag) {
            Enum item = (Enum) object;
            return this.e(item);
        }
        return -1;
    }
}
