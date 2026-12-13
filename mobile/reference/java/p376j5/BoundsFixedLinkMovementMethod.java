package p376j5;

import android.graphics.Rect;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: j5.a, reason: use source file name */
/* JADX INFO: compiled from: BoundsFixedLinkMovementMethod.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lj5/a;", "Landroid/text/method/LinkMovementMethod;", "<init>", "()V", "Landroid/widget/TextView;", "widget", "Landroid/text/Spannable;", "spannable", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "(Landroid/widget/TextView;Landroid/text/Spannable;Landroid/view/MotionEvent;)Z", "textView", "", "text", "", "x", "a", "(Landroid/widget/TextView;Ljava/lang/String;I)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BoundsFixedLinkMovementMethod extends LinkMovementMethod {

    /* JADX INFO: renamed from: a */
    public static final BoundsFixedLinkMovementMethod f36036a = new BoundsFixedLinkMovementMethod();

    /* JADX INFO: renamed from: a */
    public final boolean m33063a(TextView textView, String text, int x9) {
        TextPaint paint = textView.getPaint();
        Intrinsics3.m34266f(paint, "getPaint(...)");
        Rect rect = new Rect();
        paint.getTextBounds(text, 0, text.length(), rect);
        return x9 < rect.left || x9 > rect.right;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView widget, Spannable spannable, MotionEvent event) {
        if (widget == null || event == null || !(spannable instanceof SpannableString)) {
            return super.onTouchEvent(widget, spannable, event);
        }
        int action = event.getAction();
        if (action == 0 || action == 1 || action == 2) {
            SpannableString spannableString = (SpannableString) spannable;
            Object[] spans = spannableString.getSpans(0, spannableString.length(), URLSpan.class);
            Intrinsics3.m34266f(spans, "getSpans(...)");
            for (URLSpan uRLSpan : (URLSpan[]) spans) {
                if (m33063a(widget, widget.getText().subSequence(spannableString.getSpanStart(uRLSpan), spannableString.getSpanEnd(uRLSpan)).toString(), (int) event.getX())) {
                    return true;
                }
            }
        }
        return super.onTouchEvent(widget, spannable, event);
    }
}
