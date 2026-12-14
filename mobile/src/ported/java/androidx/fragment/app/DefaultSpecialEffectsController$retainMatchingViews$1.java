package androidx.fragment.app;

/** DefaultSpecialEffectsController.kt */
final class DefaultSpecialEffectsController$retainMatchingViews$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final java.util.Collection $names;

    public DefaultSpecialEffectsController$retainMatchingViews$1(java.util.Collection collection) {
        super(1);
        this.$names = collection;
    }

    public final Boolean invoke(java.util.Map.Entry entry) {
        kotlin.jvm.internal.p.g((Object) entry, "entry");
        java.util.Collection collection = this.$names;
        Object object = entry.getValue();
        android.view.View view = (android.view.View) object;
        String text = androidx.core.view.ViewCompat.getTransitionName(view);
        boolean flag = f7.q.b0((Iterable) collection, (Object) text);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        java.util.Map.Entry entry = (java.util.Map.Entry) object;
        Boolean item = this.invoke(entry);
        return item;
    }
}
