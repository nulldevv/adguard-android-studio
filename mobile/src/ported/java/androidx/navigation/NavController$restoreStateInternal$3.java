package androidx.navigation;

/** NavController.kt */
final class NavController$restoreStateInternal$3 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final String $backStackId;

    public NavController$restoreStateInternal$3(String text) {
        super(1);
        this.$backStackId = text;
    }

    public final Boolean invoke(String text) {
        String text2 = this.$backStackId;
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        Boolean item = this.invoke(text);
        return item;
    }
}
