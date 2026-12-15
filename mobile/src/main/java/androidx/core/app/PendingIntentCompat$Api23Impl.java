package androidx.core.app;

import android.app.PendingIntent;
import android.app.PendingIntent.OnFinished;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

/** PendingIntentCompat.java */
class PendingIntentCompat$Api23Impl {
    private PendingIntentCompat$Api23Impl() {
    }

    public static void send(PendingIntent pendingIntent, Context context, int number, Intent intent, OnFinished onFinished, Handler handler, String text, Bundle bundle) throws android.app.PendingIntent.CanceledException {
        pendingIntent.send(context, number, intent, onFinished, handler, text, bundle);
    }
}
