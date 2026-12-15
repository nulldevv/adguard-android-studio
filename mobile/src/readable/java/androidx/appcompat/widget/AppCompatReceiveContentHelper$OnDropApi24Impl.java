package androidx.appcompat.widget;

import android.app.Activity;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.ContentInfoCompat$Builder;

/** AppCompatReceiveContentHelper.java */
final class AppCompatReceiveContentHelper$OnDropApi24Impl {
    private AppCompatReceiveContentHelper$OnDropApi24Impl() {
    }

    public static boolean onDropForTextView(DragEvent dragEvent, TextView textView, Activity activity) {
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();

        try {
            Selection.setSelection((Spannable)textView.getText(), offsetForPosition);
            ContentInfoCompat$Builder builder = new ContentInfoCompat$Builder(dragEvent.getClipData(), 3);
            ViewCompat.performReceiveContent(textView, builder.build());
        } finally {
            textView.endBatchEdit();
        }

        return true;
    }

    public static boolean onDropForView(DragEvent dragEvent, View view, Activity activity) {
        activity.requestDragAndDropPermissions(dragEvent);
        ViewCompat.performReceiveContent(view, new ContentInfoCompat$Builder(dragEvent.getClipData(), 3).build());
        return true;
    }
}
