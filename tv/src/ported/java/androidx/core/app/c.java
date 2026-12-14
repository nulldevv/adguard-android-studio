package androidx.core.app;

/** R8$$SyntheticClass */
public final class c implements android.app.PendingIntent.OnFinished {
    public final androidx.core.app.PendingIntentCompat$GatedCallback a;

    public c(androidx.core.app.PendingIntentCompat$GatedCallback gatedCallback) {
        this.a = gatedCallback;
    }

    public final void onSendFinished(android.app.PendingIntent pendingIntent, android.content.Intent intent, int value, String text, android.os.Bundle bundle) {
        androidx.core.app.PendingIntentCompat$GatedCallback gatedCallback = this.a;
        androidx.core.app.PendingIntentCompat$GatedCallback.f(gatedCallback, pendingIntent, intent, value, text, bundle);
    }
}
