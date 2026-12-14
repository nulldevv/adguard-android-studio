package androidx.activity;

/** R8$$SyntheticClass */
public final class d implements androidx.activity.contextaware.OnContextAvailableListener {
    public final androidx.activity.ComponentActivity a;

    public d(androidx.activity.ComponentActivity componentActivity) {
        this.a = componentActivity;
    }

    public final void onContextAvailable(android.content.Context context) {
        androidx.activity.ComponentActivity componentActivity = this.a;
        androidx.activity.ComponentActivity.c(componentActivity, context);
    }
}
