package androidx.navigation.fragment;

/** FragmentNavArgsLazy.kt */
public final class FragmentNavArgsLazyKt$navArgs$1 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.fragment.app.Fragment $this_navArgs;

    public FragmentNavArgsLazyKt$navArgs$1(androidx.fragment.app.Fragment fragment) {
        super(0);
        this.$this_navArgs = fragment;
    }

    public final android.os.Bundle invokeTyped() {
        androidx.fragment.app.Fragment fragment = this.$this_navArgs;
        android.os.Bundle bundle = fragment.getArguments();
        if (bundle == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Fragment ");
            androidx.fragment.app.Fragment fragment2 = this.$this_navArgs;
            stringBuilder.append((Object) fragment2);
            stringBuilder.append(" has null arguments");
            String text = stringBuilder.toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        return bundle;
    }

    public Object invoke() {
        android.os.Bundle bundle = this.invokeTyped();
        return bundle;
    }
}
