package androidx.lifecycle;

/** SavedStateHandleSupport.kt */
final class SavedStateHandleSupport$savedStateHandlesVM$1$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1$1 INSTANCE;

    static {
        androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1$1 item = new androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1$1();
        INSTANCE = item;
    }

    public SavedStateHandleSupport$savedStateHandlesVM$1$1() {
        super(1);
    }

    public final androidx.lifecycle.SavedStateHandlesVM invoke(androidx.lifecycle.viewmodel.CreationExtras creationExtras) {
        kotlin.jvm.internal.p.g((Object) creationExtras, "$this$initializer");
        return new androidx.lifecycle.SavedStateHandlesVM();
    }

    public Object invoke(Object object) {
        androidx.lifecycle.viewmodel.CreationExtras creationExtras = (androidx.lifecycle.viewmodel.CreationExtras) object;
        androidx.lifecycle.SavedStateHandlesVM savedStateHandlesVM = this.invoke(creationExtras);
        return savedStateHandlesVM;
    }
}
