package androidx.lifecycle;

/** ViewModel.kt */
public final class ViewModelKt {
    private static final String JOB_KEY = "androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY";

    private ViewModelKt() {}

    public static final X7.G getViewModelScope(androidx.lifecycle.ViewModel viewModel) {
        kotlin.jvm.internal.p.f((Object) viewModel, "<this>");
        Object object = viewModel.getTag("androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY");
        X7.G item = (X7.G) object;
        if (item == null) {
            X7.u item2 = X7.F0.b((X7.n0) null, 1, (Object) null);
            X7.x0 item3 = X7.T.c();
            X7.x0 item4 = item3.N();
            r6.g item5 = ((r6.g) item2).plus((r6.g) item4);
            androidx.lifecycle.CloseableCoroutineScope closeableCoroutineScope = new androidx.lifecycle.CloseableCoroutineScope(item5);
            Object object2 = viewModel.setTagIfAbsent("androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY", (Object) closeableCoroutineScope);
            kotlin.jvm.internal.p.e(object2, "setTagIfAbsent(\n        \u2026Main.immediate)\n        )");
            return (X7.G) object2;
        }
        return item;
    }
}
