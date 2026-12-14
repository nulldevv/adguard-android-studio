package H7;

/** FunctionTypeKind.kt */
public abstract class f {
    public final i8.c a;
    public final String b;
    public final boolean c;
    public final i8.b d;

    public f(i8.c packageFqName, String classNamePrefix, boolean flag, i8.b item) {
        kotlin.jvm.internal.p.g((Object) packageFqName, "packageFqName");
        kotlin.jvm.internal.p.g((Object) classNamePrefix, "classNamePrefix");
        this.a = packageFqName;
        this.b = classNamePrefix;
        this.c = flag;
        this.d = item;
    }

    public final String a() {
        return this.b;
    }

    public final i8.c b() {
        return this.a;
    }

    public final i8.f c(int value) {
        StringBuilder stringBuilder = new StringBuilder();
        String text = this.b;
        stringBuilder.append(text);
        stringBuilder.append(value);
        String text2 = stringBuilder.toString();
        i8.f item = i8.f.j(text2);
        kotlin.jvm.internal.p.f((Object) item, "identifier(...)");
        return item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        i8.c item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 46);
        String text = this.b;
        stringBuilder.append(text);
        stringBuilder.append((char) 78);
        return stringBuilder.toString();
    }
}
