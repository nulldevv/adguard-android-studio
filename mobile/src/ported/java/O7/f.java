package O7;

/** ReflectKotlinClass.kt */
public final class f implements b8.t {
    public static final O7.f$a c;
    public final Class a;
    public final c8.a b;

    static {
        O7.f$a item = new O7.f$a((kotlin.jvm.internal.h) null);
        c = item;
    }

    public f(Class type, c8.a item) {
        this.a = type;
        this.b = item;
    }

    public f(Class type, c8.a item, kotlin.jvm.internal.h item2) {
        this(type, item);
    }

    public void a(b8.t$d visitor, byte[] array) {
        kotlin.jvm.internal.p.g((Object) visitor, "visitor");
        O7.c item = O7.c.a;
        Class type = this.a;
        item.i(type, visitor);
    }

    public c8.a b() {
        return this.b;
    }

    public void c(b8.t$c visitor, byte[] array) {
        kotlin.jvm.internal.p.g((Object) visitor, "visitor");
        O7.c item = O7.c.a;
        Class type = this.a;
        item.b(type, visitor);
    }

    public final Class d() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof O7.f;
        if (!flag) {
            return false;
        }
        Class type = this.a;
        O7.f item = (O7.f) object;
        Class type2 = item.a;
        boolean flag2 = kotlin.jvm.internal.p.b((Object) type, (Object) type2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public String getLocation() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.a;
        String text = type.getName();
        kotlin.jvm.internal.p.f((Object) text, "getName(...)");
        String text2 = N8.o.D(text, (char) 46, (char) 47, false, 4, (Object) null);
        stringBuilder.append(text2);
        stringBuilder.append(".class");
        return stringBuilder.toString();
    }

    public int hashCode() {
        Class type = this.a;
        return type.hashCode();
    }

    public i8.b j() {
        Class type = this.a;
        return P7.d.a(type);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = O7.f.class;
        String text = type.getName();
        stringBuilder.append(text);
        stringBuilder.append(": ");
        Class type2 = this.a;
        stringBuilder.append((Object) type2);
        return stringBuilder.toString();
    }
}
