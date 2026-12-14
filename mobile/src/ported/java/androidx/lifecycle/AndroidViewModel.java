package androidx.lifecycle;

/** AndroidViewModel.kt */
public class AndroidViewModel extends androidx.lifecycle.ViewModel {
    private final android.app.Application application;

    public AndroidViewModel(android.app.Application application) {
        super();
        kotlin.jvm.internal.p.g((Object) application, "application");
        this.application = application;
    }

    public android.app.Application getApplication() {
        android.app.Application application2 = this.application;
        kotlin.jvm.internal.p.e((Object) application2, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
        return application2;
    }
}
