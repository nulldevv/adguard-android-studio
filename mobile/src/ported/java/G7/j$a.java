package G7;

/** ReflectionTypes.kt */
public final class j$a {
    public final int a;

    public j$a(int value) {
        this.a = value;
    }

    public final J7.e a(G7.j types, A7.k property) {
        kotlin.jvm.internal.p.g((Object) types, "types");
        kotlin.jvm.internal.p.g((Object) property, "property");
        String text = ((A7.c) property).getName();
        String text2 = I8.a.a(text);
        int value = this.a;
        return G7.j.a(types, text2, value);
    }
}
