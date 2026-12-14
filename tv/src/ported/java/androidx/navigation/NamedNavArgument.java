package androidx.navigation;

/** NamedNavArgument.kt */
public final class NamedNavArgument {
    private final androidx.navigation.NavArgument argument;
    private final String name;

    public NamedNavArgument(String name, androidx.navigation.NavArgument argument) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) argument, "argument");
        this.name = name;
        this.argument = argument;
    }

    public final String component1() {
        return this.name;
    }

    public final androidx.navigation.NavArgument component2() {
        return this.argument;
    }

    public final androidx.navigation.NavArgument getArgument() {
        return this.argument;
    }

    public final String getName() {
        return this.name;
    }
}
