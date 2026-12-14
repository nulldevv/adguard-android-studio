package androidx.navigation.fragment;

/** FragmentNavigator.kt */
final class FragmentNavigator$addPendingOps$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final String $id;

    public FragmentNavigator$addPendingOps$1(String text) {
        super(1);
        this.$id = text;
    }

    public final Boolean invoke(m6.n it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        Object object = it.c();
        String text = this.$id;
        boolean flag = kotlin.jvm.internal.p.a(object, (Object) text);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        m6.n item = (m6.n) object;
        Boolean item2 = this.invoke(item);
        return item2;
    }
}
