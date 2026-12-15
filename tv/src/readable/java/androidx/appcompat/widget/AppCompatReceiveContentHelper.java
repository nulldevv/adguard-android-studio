package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl;
import androidx.core.view.ViewCompat;
import androidx.core.view.ContentInfoCompat$Builder;

final class AppCompatReceiveContentHelper {
    private static final String LOG_TAG = "ReceiveContent";

    private AppCompatReceiveContentHelper() {
    }

    public static boolean maybeHandleDragEventViaPerformReceiveContent(View view, DragEvent dragEvent) {
        if (VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && ViewCompat.getOnReceiveContentMimeTypes(view) != null) {
            Activity activity = tryGetActivity(view);
            if (activity == null) {
                StringBuilder builder = new StringBuilder();
                builder.append("Can't handle drop: no activity: view=");
                builder.append(view);
                Log.i("ReceiveContent", builder.toString());
                return false;
            }

            if (dragEvent.getAction() == 1) {
                return view instanceof TextView ^ true;
            }

            if (dragEvent.getAction() == 3) {
                boolean flag;
                if (view instanceof TextView) {
                    flag = AppCompatReceiveContentHelper$OnDropApi24Impl.onDropForTextView(dragEvent, (TextView)view, activity);
                } else {
                    flag = AppCompatReceiveContentHelper$OnDropApi24Impl.onDropForView(dragEvent, view, activity);
                }

                return flag;
            }
        }

        return false;
    }

    public static boolean maybeHandleMenuActionViaPerformReceiveContent(TextView textView, int number) {
        int number2 = VERSION.SDK_INT;
        byte octet = 0;
        if (number2 < 31 && ViewCompat.getOnReceiveContentMimeTypes(textView) != null && (number == 16908322 || number == 16908337)) {
            ClipboardManager clipboardManager = (ClipboardManager)textView.getContext().getSystemService("clipboard");
            ClipData primaryClip;
            if (clipboardManager == null) {
                primaryClip = null;
            } else {
                primaryClip = clipboardManager.getPrimaryClip();
            }

            if (primaryClip != null && primaryClip.getItemCount() > 0) {
                ContentInfoCompat$Builder builder = new ContentInfoCompat$Builder(primaryClip, 1);
                byte octet2;
                if (number == 16908322) {
                    octet2 = octet;
                } else {
                    octet2 = 1;
                }

                ViewCompat.performReceiveContent(textView, builder.setFlags(octet2).build());
            }

            return true;
        } else {
            return false;
        }
    }

    public static Activity tryGetActivity(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper)context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity)context;
            }
        }

        return null;
    }
}
