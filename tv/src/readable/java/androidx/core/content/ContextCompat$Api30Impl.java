package androidx.core.content;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import io.sentry.android.core.w0;

/** ContextCompat.java */
class ContextCompat$Api30Impl {
    private ContextCompat$Api30Impl() {
    }

    public static Context createAttributionContext(Context context, String text) {
        return context.createAttributionContext(text);
    }

    public static String getAttributionTag(Context context) {
        return context.getAttributionTag();
    }

    public static Display getDisplayOrDefault(Context context) {
        try {
            return context.getDisplay();
        } catch (UnsupportedOperationException unsupportedOperationException) {
            StringBuilder builder = new StringBuilder();
            builder.append("The context:");
            builder.append(context);
            builder.append(" is not associated with any display. Return a fallback display instead.");
            w0.f("ContextCompat", builder.toString());
            return ((DisplayManager)context.getSystemService(DisplayManager.class)).getDisplay(0);
        }
    }
}
