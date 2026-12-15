package q5;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.View.OnFocusChangeListener;
import android.widget.EditText;
import android.widget.ImageView;
import kotlin.jvm.internal.p;

/** EndIconWatcher.kt */
@kotlin.Metadata(
    d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0013\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0016\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\b\u0016\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\u0017H\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001e\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002\u00a2\u0006\u0004\b \u0010!R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b(\u0010)\u00a8\u0006*"},
    d2 = {"Lq5/a;", "Landroid/text/TextWatcher;", "Landroid/view/View$OnFocusChangeListener;", "Landroid/graphics/drawable/Drawable;", "endIcon", "Landroid/widget/ImageView;", "endIconView", "", "endIconHideStrategy", "Landroid/widget/EditText;", "editTextView", "<init>", "(Landroid/graphics/drawable/Drawable;Landroid/widget/ImageView;ILandroid/widget/EditText;)V", "", "s", "start", "count", "after", "Le7/E;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "Landroid/view/View;", "view", "", "hasFocus", "onFocusChange", "(Landroid/view/View;Z)V", "a", "(Ljava/lang/CharSequence;)I", "endIcon", "Landroid/graphics/drawable/Drawable;", "endIconView", "Landroid/widget/ImageView;", "endIconHideStrategy", "I", "editTextView", "Landroid/widget/EditText;", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class a implements TextWatcher, OnFocusChangeListener {
    public final Drawable endIcon;
    public final ImageView endIconView;
    public final int endIconHideStrategy;
    public final EditText editTextView;

    public a(Drawable endIcon, ImageView endIconView, int endIconHideStrategy, EditText editTextView) {
        p.g(endIconView, "endIconView");
        p.g(editTextView, "editTextView");
        this.endIcon = endIcon;
        this.endIconView = endIconView;
        this.endIconHideStrategy = endIconHideStrategy;
        this.editTextView = editTextView;
    }

    public final int a(CharSequence charSequence) {
        byte octet;
        if (charSequence != null && charSequence.length() != 0 && this.editTextView.hasFocus()) {
            octet = 0;
        } else {
            octet = 8;
        }

        return octet;
    }

    public void afterTextChanged(Editable editable) {
    }

    public void beforeTextChanged(CharSequence charSequence, int start, int count, int after) {
    }

    public void onFocusChange(View view, boolean hasFocus) {
        if (this.endIcon != null) {
            if (this.endIconHideStrategy == 2) {
                this.endIconView.setVisibility(this.a(this.editTextView.getText()));
            }
        }
    }

    public void onTextChanged(CharSequence charSequence, int start, int before, int count) {
        if (this.endIcon != null) {
            ImageView endIconView;
            endIconView = this.endIconView;
            count = this.endIconHideStrategy;
            byte octet = 0;
            start = octet;
            label24:
            if (count != -1) {
                if (count != 0) {
                    if (count != 1) {
                        if (count == 2) {
                            start = this.a(charSequence);
                            break label24;
                        }
                    } else if (charSequence != null) {
                        start = octet;
                        if (charSequence.length() != 0) {
                            break label24;
                        }
                    }
                }

                start = 8;
            }

            endIconView.setVisibility(start);
        }
    }
}
