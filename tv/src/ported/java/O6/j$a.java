package O6;

/** ReflectionTypes.kt */
public final class j$a {
    public final int a;

    public j$a(int value) {
        this.a = value;
    }

    public final R6.e a(O6.j types, I6.k property) {
        kotlin.jvm.internal.p.f((Object) types, "types");
        kotlin.jvm.internal.p.f((Object) property, "property");
        String text = ((I6.c) property).getName();
        String text2 = Q7.a.a(text);
        int value = this.a;
        return O6.j.a(types, text2, value);
    }
}
