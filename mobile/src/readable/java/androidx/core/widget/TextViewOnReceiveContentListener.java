package androidx.core.widget;

import android.content.ClipData;
import android.content.Context;
import android.content.ClipData.Item;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.OnReceiveContentListener;

public final class TextViewOnReceiveContentListener implements OnReceiveContentListener {
    private static final String LOG_TAG = "ReceiveContent";

    private static CharSequence coerceToText(Context context, Item item, int number) {
        if ((number & 1) != 0) {
            CharSequence charSequence = item.coerceToText(context);
            Object value = charSequence;
            if (charSequence instanceof Spanned) {
                value = charSequence.toString();
            }

            return (CharSequence)value;
        } else {
            return item.coerceToStyledText(context);
        }
    }

    private static void replaceSelection(Editable editable, CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int number = Math.max(0, Math.min(selectionStart, selectionEnd));
        selectionStart = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, selectionStart);
        editable.replace(number, selectionStart, charSequence);
    }

    public ContentInfoCompat onReceiveContent(View view, ContentInfoCompat contentInfoCompat) {
        if (Log.isLoggable("ReceiveContent", 3)) {
            StringBuilder builder = new StringBuilder();
            builder.append("onReceive: ");
            builder.append(contentInfoCompat);
            Log.d("ReceiveContent", builder.toString());
        }

        if (contentInfoCompat.getSource() == 2) {
            return contentInfoCompat;
        } else {
            ClipData clip = contentInfoCompat.getClip();
            int flags = contentInfoCompat.getFlags();
            TextView textView = (TextView)view;
            Editable editable = (Editable)textView.getText();
            Context context = textView.getContext();
            int number = 0;
            boolean flag = false;

            while (number < clip.getItemCount()) {
                CharSequence charSequence = coerceToText(context, clip.getItemAt(number), flags);
                boolean flag2 = flag;
                if (charSequence != null) {
                    if (!flag) {
                        replaceSelection(editable, charSequence);
                        flag2 = true;
                    } else {
                        editable.insert(Selection.getSelectionEnd(editable), "\n");
                        editable.insert(Selection.getSelectionEnd(editable), charSequence);
                        flag2 = flag;
                    }
                }

                number++;
                flag = flag2;
            }

            return null;
        }
    }
}
