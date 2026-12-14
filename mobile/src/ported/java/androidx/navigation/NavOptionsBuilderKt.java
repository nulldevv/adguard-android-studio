package androidx.navigation;

/** NavOptionsBuilder.kt */
public final class NavOptionsBuilderKt {
    private NavOptionsBuilderKt() {}

    public static final androidx.navigation.NavOptions navOptions(kotlin.jvm.functions.Function1 optionsBuilder) {
        kotlin.jvm.internal.p.g((Object) optionsBuilder, "optionsBuilder");
        androidx.navigation.NavOptionsBuilder navOptionsBuilder = new androidx.navigation.NavOptionsBuilder();
        optionsBuilder.invoke((Object) navOptionsBuilder);
        return navOptionsBuilder.build$navigation_common_release();
    }
}
