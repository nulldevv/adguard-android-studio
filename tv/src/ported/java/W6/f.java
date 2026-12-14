package W6;

/** ReflectKotlinClass.kt */
public final class f implements j7.t {
    public static final W6.f$a c;
    public final Class a;
    public final k7.a b;

    static {
        W6.f$a item = new W6.f$a((kotlin.jvm.internal.h) null);
        c = item;
    }

    public f(Class type, k7.a item) {
        this.a = type;
        this.b = item;
    }

    public f(Class type, k7.a item, kotlin.jvm.internal.h item2) {
        this(type, item);
    }

    public void a(j7.t$d visitor, byte[] array) {
        kotlin.jvm.internal.p.f((Object) visitor, "visitor");
        W6.c item = W6.c.a;
        Class type = this.a;
        item.i(type, visitor);
    }

    public k7.a b() {
        return this.b;
    }

    public void c(j7.t$c visitor, byte[] array) {
        kotlin.jvm.internal.p.f((Object) visitor, "visitor");
        W6.c item = W6.c.a;
        Class type = this.a;
        item.b(type, visitor);
    }

    public final Class d() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof W6.f;
        if (!flag) {
            return false;
        }
        Class type = this.a;
        W6.f item = (W6.f) object;
        Class type2 = item.a;
        boolean flag2 = kotlin.jvm.internal.p.a((Object) type, (Object) type2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public String getLocation() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.a;
        String text = type.getName();
        kotlin.jvm.internal.p.e((Object) text, "getName(...)");
        String text2 = V7.o.D(text, (char) 46, (char) 47, false, 4, (Object) null);
        stringBuilder.append(text2);
        stringBuilder.append(".class");
        return stringBuilder.toString();
    }

    public int hashCode() {
        Class type = this.a;
        return type.hashCode();
    }

    public q7.b j() {
        Class type = this.a;
        return X6.d.a(type);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = W6.f.class;
        String text = type.getName();
        stringBuilder.append(text);
        stringBuilder.append(": ");
        Class type2 = this.a;
        stringBuilder.append((Object) type2);
        return stringBuilder.toString();
    }
}
