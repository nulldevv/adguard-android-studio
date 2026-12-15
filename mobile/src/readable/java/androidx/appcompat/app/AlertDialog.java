package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnClickListener;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.R.attr;

public class AlertDialog extends AppCompatDialog implements DialogInterface {
    static final int LAYOUT_HINT_NONE = 0;
    static final int LAYOUT_HINT_SIDE = 1;
    final AlertController mAlert = new AlertController(this.getContext(), this, this.getWindow());

    public AlertDialog(Context context) {
        this(context, 0);
    }

    public AlertDialog(Context context, int number) {
        super(context, resolveDialogTheme(context, number));
    }

    public AlertDialog(Context context, boolean flag, OnCancelListener onCancelListener) {
        this(context, 0);
        this.setCancelable(flag);
        this.setOnCancelListener(onCancelListener);
    }

    public static int resolveDialogTheme(Context context, int number) {
        if ((number >>> 24 & 0xFF) >= 1) {
            return number;
        } else {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(attr.alertDialogTheme, typedValue, true);
            return typedValue.resourceId;
        }
    }

    public Button getButton(int number) {
        return this.mAlert.getButton(number);
    }

    public ListView getListView() {
        return this.mAlert.getListView();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mAlert.installContent();
    }

    public boolean onKeyDown(int number, KeyEvent keyEvent) {
        return this.mAlert.onKeyDown(number, keyEvent) ? true : super.onKeyDown(number, keyEvent);
    }

    public boolean onKeyUp(int number, KeyEvent keyEvent) {
        return this.mAlert.onKeyUp(number, keyEvent) ? true : super.onKeyUp(number, keyEvent);
    }

    public void setButton(int number, CharSequence charSequence, OnClickListener onClickListener) {
        this.mAlert.setButton(number, charSequence, onClickListener, null, null);
    }

    public void setButton(int number, CharSequence charSequence, Drawable drawable, OnClickListener onClickListener) {
        this.mAlert.setButton(number, charSequence, onClickListener, null, drawable);
    }

    public void setButton(int number, CharSequence charSequence, Message message) {
        this.mAlert.setButton(number, charSequence, null, message, null);
    }

    public void setButtonPanelLayoutHint(int number) {
        this.mAlert.setButtonPanelLayoutHint(number);
    }

    public void setCustomTitle(View view) {
        this.mAlert.setCustomTitle(view);
    }

    public void setIcon(int number) {
        this.mAlert.setIcon(number);
    }

    public void setIcon(Drawable drawable) {
        this.mAlert.setIcon(drawable);
    }

    public void setIconAttribute(int number) {
        TypedValue typedValue = new TypedValue();
        this.getContext().getTheme().resolveAttribute(number, typedValue, true);
        this.mAlert.setIcon(typedValue.resourceId);
    }

    public void setMessage(CharSequence charSequence) {
        this.mAlert.setMessage(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.mAlert.setTitle(charSequence);
    }

    public void setView(View view) {
        this.mAlert.setView(view);
    }

    public void setView(View view, int number, int number2, int number3, int number4) {
        this.mAlert.setView(view, number, number2, number3, number4);
    }
}
