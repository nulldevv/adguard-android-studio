package c8;

/** KotlinClassHeader.kt */
public final class a {
    public final c8.a$a a;
    public final h8.e b;
    public final String[] c;
    public final String[] d;
    public final String[] e;
    public final String f;
    public final int g;
    public final String h;
    public final byte[] i;

    public a(c8.a$a kind, h8.e metadataVersion, String[] array, String[] array2, String[] array3, String text, int value, String text2, byte[] array4) {
        kotlin.jvm.internal.p.g((Object) kind, "kind");
        kotlin.jvm.internal.p.g((Object) metadataVersion, "metadataVersion");
        this.a = kind;
        this.b = metadataVersion;
        this.c = array;
        this.d = array2;
        this.e = array3;
        this.f = text;
        this.g = value;
        this.h = text2;
        this.i = array4;
    }

    public final String[] a() {
        return this.c;
    }

    public final String[] b() {
        return this.d;
    }

    public final c8.a$a c() {
        return this.a;
    }

    public final h8.e d() {
        return this.b;
    }

    public final String e() {
        String text = this.f;
        c8.a$a item = this.a;
        c8.a$a item2 = c8.a$a.MULTIFILE_CLASS_PART;
        if (item != item2) {
            return null;
        }
        return text;
    }

    public final java.util.List f() {
        String[] array = this.c;
        c8.a$a item = this.a;
        c8.a$a item2 = c8.a$a.MULTIFILE_CLASS;
        if (item != item2) {
            if (0 == 0) {
                if (0 != 0) {
                    return null;
                }
                return f7.q.m();
            }
            java.util.List list = f7.i.f((Object[]) null);
            if (list != null) {
                return list;
            }
            return f7.q.m();
        }
        if (array == null) {
            if (0 != 0) {
                return null;
            }
            return f7.q.m();
        }
        java.util.List list2 = f7.i.f((Object[]) array);
        if (list2 != null) {
            return list2;
        }
        return f7.q.m();
    }

    public final String[] g() {
        return this.e;
    }

    public final boolean h(int value, int value2) {
        int value3 = (value & value2);
        if (value3 == 0) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        int value = this.g;
        return this.h(value, 2);
    }

    public final boolean j() {
        int value = this.g;
        boolean flag = this.h(value, 64);
        if (!flag) {
            return false;
        }
        int value2 = this.g;
        boolean flag2 = this.h(value2, 32);
        if (flag2) {
            return false;
        }
        return true;
    }

    public final boolean k() {
        int value = this.g;
        boolean flag = this.h(value, 16);
        if (!flag) {
            return false;
        }
        int value2 = this.g;
        boolean flag2 = this.h(value2, 32);
        if (flag2) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        c8.a$a item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append(" version=");
        h8.e item2 = this.b;
        stringBuilder.append((Object) item2);
        return stringBuilder.toString();
    }
}
