package y2;

/** ViewModelFactory.kt */
public final class n implements androidx.lifecycle.ViewModelProvider$Factory {
    public final String a;
    public final boolean b;

    public n(String text, boolean flag) {
        this.a = text;
        this.b = flag;
    }

    public androidx.lifecycle.ViewModel create(Class modelClass) {
        kotlin.jvm.internal.p.f((Object) modelClass, "modelClass");
        boolean flag = this.b;
        if (!flag) {
            y2.d item = y2.d.a;
            String text = this.a;
            Object object = item.c((Object) modelClass, text);
            kotlin.jvm.internal.p.d(object, "null cannot be cast to non-null type T of com.adguard.mobile.multikit.common.di.ViewModelFactory.create");
            return (androidx.lifecycle.ViewModel) object;
        }
        y2.d item2 = y2.d.a;
        String text2 = this.a;
        Object object2 = item2.b((Object) modelClass, text2);
        kotlin.jvm.internal.p.d(object2, "null cannot be cast to non-null type T of com.adguard.mobile.multikit.common.di.ViewModelFactory.create");
        androidx.lifecycle.ViewModel viewModel = (androidx.lifecycle.ViewModel) object2;
        return viewModel;
    }
}
