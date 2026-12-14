package P6;

/** FunctionTypeKind.kt */
public abstract class f {
    public final q7.c a;
    public final String b;
    public final boolean c;
    public final q7.b d;

    public f(q7.c packageFqName, String classNamePrefix, boolean flag, q7.b item) {
        kotlin.jvm.internal.p.f((Object) packageFqName, "packageFqName");
        kotlin.jvm.internal.p.f((Object) classNamePrefix, "classNamePrefix");
        this.a = packageFqName;
        this.b = classNamePrefix;
        this.c = flag;
        this.d = item;
    }

    public final String a() {
        return this.b;
    }

    public final q7.c b() {
        return this.a;
    }

    public final q7.f c(int value) {
        StringBuilder stringBuilder = new StringBuilder();
        String text = this.b;
        stringBuilder.append(text);
        stringBuilder.append(value);
        String text2 = stringBuilder.toString();
        q7.f item = q7.f.j(text2);
        kotlin.jvm.internal.p.e((Object) item, "identifier(...)");
        return item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        q7.c item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 46);
        String text = this.b;
        stringBuilder.append(text);
        stringBuilder.append((char) 78);
        return stringBuilder.toString();
    }
}
