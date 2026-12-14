package U1;

/** FragmentExtensions.kt */
public final class a$c extends kotlin.jvm.internal.r implements t7.a {
    public final String e;

    public a$c(String text) {
        super(0);
        this.e = text;
    }

    public final androidx.lifecycle.ViewModelProvider$Factory invokeTyped() {
        String text = this.e;
        v3.t item = new v3.t(text, false);
        return item;
    }

    public Object invoke() {
        androidx.lifecycle.ViewModelProvider$Factory factory = this.invokeTyped();
        return factory;
    }
}
