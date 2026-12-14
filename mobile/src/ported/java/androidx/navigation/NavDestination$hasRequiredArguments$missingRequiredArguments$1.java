package androidx.navigation;

/** NavDestination.kt */
final class NavDestination$hasRequiredArguments$missingRequiredArguments$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final android.os.Bundle $matchingArgs;

    public NavDestination$hasRequiredArguments$missingRequiredArguments$1(android.os.Bundle bundle) {
        super(1);
        this.$matchingArgs = bundle;
    }

    public final Boolean invoke(String key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        android.os.Bundle bundle = this.$matchingArgs;
        boolean flag = ((android.os.BaseBundle) bundle).containsKey(key);
        boolean flag2 = (flag ^ true);
        return Boolean.valueOf(flag2);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        Boolean item = this.invoke(text);
        return item;
    }
}
