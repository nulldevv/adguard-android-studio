package androidx.navigation;

/** NamedNavArgument.kt */
public final class NamedNavArgumentKt {
    private NamedNavArgumentKt() {}

    public static final androidx.navigation.NamedNavArgument navArgument(String name, kotlin.jvm.functions.Function1 builder) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        androidx.navigation.NavArgumentBuilder navArgumentBuilder = new androidx.navigation.NavArgumentBuilder();
        builder.invoke((Object) navArgumentBuilder);
        androidx.navigation.NavArgument navArgument = navArgumentBuilder.build();
        return new androidx.navigation.NamedNavArgument(name, navArgument);
    }
}
