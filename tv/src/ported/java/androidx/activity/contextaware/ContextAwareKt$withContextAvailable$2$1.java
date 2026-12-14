package androidx.activity.contextaware;

/** ContextAware.kt */
public final class ContextAwareKt$withContextAvailable$2$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1 $listener;
    final androidx.activity.contextaware.ContextAware $this_withContextAvailable;

    public ContextAwareKt$withContextAvailable$2$1(androidx.activity.contextaware.ContextAware contextAware, androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1 item) {
        super(1);
        this.$this_withContextAvailable = contextAware;
        this.$listener = item;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        androidx.activity.contextaware.ContextAware contextAware = this.$this_withContextAvailable;
        androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1 item = this.$listener;
        contextAware.removeOnContextAvailableListener((androidx.activity.contextaware.OnContextAvailableListener) item);
    }
}
