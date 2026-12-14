package androidx.navigation;

/** ActivityNavArgsLazy.kt */
public final class ActivityNavArgsLazyKt$navArgs$1 extends kotlin.jvm.internal.r implements t7.a {
    final android.app.Activity $this_navArgs;

    public ActivityNavArgsLazyKt$navArgs$1(android.app.Activity activity) {
        super(0);
        this.$this_navArgs = activity;
    }

    public final android.os.Bundle invokeTyped() {
        android.app.Activity activity = this.$this_navArgs;
        android.content.Intent intent = activity.getIntent();
        if (intent == null) {
            if (0 == 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Activity ");
                android.app.Activity activity2 = this.$this_navArgs;
                stringBuilder.append((Object) activity2);
                stringBuilder.append(" has a null Intent");
                String text = stringBuilder.toString();
                IllegalStateException illegalStateException = new IllegalStateException(text);
                throw illegalStateException;
            }
            return null;
        }
        android.app.Activity activity3 = this.$this_navArgs;
        android.os.Bundle bundle = intent.getExtras();
        if (bundle == null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Activity ");
            stringBuilder2.append((Object) activity3);
            stringBuilder2.append(" has null extras in ");
            stringBuilder2.append((Object) intent);
            String text2 = stringBuilder2.toString();
            IllegalStateException illegalStateException2 = new IllegalStateException(text2);
            throw illegalStateException2;
        }
        if (bundle == null) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Activity ");
            android.app.Activity activity4 = this.$this_navArgs;
            stringBuilder3.append((Object) activity4);
            stringBuilder3.append(" has a null Intent");
            String text3 = stringBuilder3.toString();
            IllegalStateException illegalStateException3 = new IllegalStateException(text3);
            throw illegalStateException3;
        }
        return bundle;
    }

    public Object invoke() {
        android.os.Bundle bundle = this.invokeTyped();
        return bundle;
    }
}
