package androidx.navigation;

/** NavDeepLink.kt */
final class NavDeepLink$getMatchingArguments$missingRequiredArguments$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final android.os.Bundle $bundle;

    public NavDeepLink$getMatchingArguments$missingRequiredArguments$1(android.os.Bundle bundle) {
        super(1);
        this.$bundle = bundle;
    }

    public final Boolean invoke(String argName) {
        kotlin.jvm.internal.p.f((Object) argName, "argName");
        android.os.Bundle bundle = this.$bundle;
        boolean flag = ((android.os.BaseBundle) bundle).containsKey(argName);
        boolean flag2 = (flag ^ true);
        return Boolean.valueOf(flag2);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        Boolean item = this.invoke(text);
        return item;
    }
}
