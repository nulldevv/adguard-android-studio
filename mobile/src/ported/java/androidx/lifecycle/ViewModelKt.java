package androidx.lifecycle;

/** ViewModel.kt */
public final class ViewModelKt {
    private static final String JOB_KEY = "androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY";

    private ViewModelKt() {}

    public static final P8.G getViewModelScope(androidx.lifecycle.ViewModel viewModel) {
        kotlin.jvm.internal.p.g((Object) viewModel, "<this>");
        Object object = viewModel.getTag("androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY");
        P8.G item = (P8.G) object;
        if (item == null) {
            P8.u item2 = P8.F0.b((P8.n0) null, 1, (Object) null);
            P8.x0 item3 = P8.T.c();
            P8.x0 item4 = item3.N();
            j7.g item5 = ((j7.g) item2).plus((j7.g) item4);
            androidx.lifecycle.CloseableCoroutineScope closeableCoroutineScope = new androidx.lifecycle.CloseableCoroutineScope(item5);
            Object object2 = viewModel.setTagIfAbsent("androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY", (Object) closeableCoroutineScope);
            kotlin.jvm.internal.p.f(object2, "setTagIfAbsent(\n        \u2026Main.immediate)\n        )");
            return (P8.G) object2;
        }
        return item;
    }
}
