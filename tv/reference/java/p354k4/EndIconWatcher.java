package p354k4;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k4.a, reason: use source file name */
/* JADX INFO: compiled from: EndIconWatcher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0013\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0016\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001e\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b \u0010!R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, m19802d2 = {"Lk4/a;", "Landroid/text/TextWatcher;", "Landroid/view/View$OnFocusChangeListener;", "Landroid/graphics/drawable/Drawable;", "endIcon", "Landroid/widget/ImageView;", "endIconView", "", "endIconHideStrategy", "Landroid/widget/EditText;", "editTextView", "<init>", "(Landroid/graphics/drawable/Drawable;Landroid/widget/ImageView;ILandroid/widget/EditText;)V", "", "s", "start", "count", "after", "Lm6/E;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "Landroid/view/View;", "view", "", "hasFocus", "onFocusChange", "(Landroid/view/View;Z)V", "a", "(Ljava/lang/CharSequence;)I", "e", "Landroid/graphics/drawable/Drawable;", IntegerTokenConverter.CONVERTER_KEY, "Landroid/widget/ImageView;", "j", "I", "k", "Landroid/widget/EditText;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EndIconWatcher implements TextWatcher, View.OnFocusChangeListener {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Drawable endIcon;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ImageView endIconView;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int endIconHideStrategy;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final EditText editTextView;

    public EndIconWatcher(Drawable drawable, ImageView endIconView, int i9, EditText editTextView) {
        Intrinsics.m19859f(endIconView, "endIconView");
        Intrinsics.m19859f(editTextView, "editTextView");
        this.endIcon = drawable;
        this.endIconView = endIconView;
        this.endIconHideStrategy = i9;
        this.editTextView = editTextView;
    }

    /* JADX INFO: renamed from: a */
    public final int m19275a(CharSequence s9) {
        return (s9 == null || s9.length() == 0 || !this.editTextView.hasFocus()) ? 8 : 0;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean hasFocus) {
        if (this.endIcon != null && this.endIconHideStrategy == 2) {
            this.endIconView.setVisibility(m19275a(this.editTextView.getText()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0017  */
    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s9, int start, int before, int count) {
        if (this.endIcon == null) {
            return;
        }
        ImageView imageView = this.endIconView;
        int i9 = this.endIconHideStrategy;
        int iM19275a = 0;
        if (i9 != -1) {
            if (i9 == 0) {
                iM19275a = 8;
            } else if (i9 != 1) {
                if (i9 != 2) {
                    iM19275a = 8;
                } else {
                    iM19275a = m19275a(s9);
                }
            } else if (s9 == null || s9.length() == 0) {
                iM19275a = 8;
            }
        }
        imageView.setVisibility(iM19275a);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s9) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s9, int start, int count, int after) {
    }
}
