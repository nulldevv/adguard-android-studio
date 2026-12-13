package p175T3;

import android.content.Context;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.extension.Commons3;
import com.adguard.mobile.multikit.common.p274ui.extension.ContextExtensions2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: T3.j, reason: use source file name */
/* JADX INFO: compiled from: RequestFocusExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"Landroid/widget/EditText;", "", "touchDelay", "", "setCursorToEnd", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Landroid/widget/EditText;JZ)V", "", "action", "code", "Landroid/view/KeyEvent;", "c", "(II)Landroid/view/KeyEvent;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class RequestFocusExtensions {
    /* JADX INFO: renamed from: c */
    public static final KeyEvent m6321c(int i9, int i10) {
        return new KeyEvent(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), i9, i10, 0, 0);
    }

    /* JADX INFO: renamed from: d */
    public static final void m6322d(final EditText editText, long j9, final boolean z9) {
        Intrinsics.m19859f(editText, "<this>");
        editText.postDelayed(new Runnable() { // from class: T3.h
            @Override // java.lang.Runnable
            public final void run() {
                RequestFocusExtensions.m6324f(editText, z9);
            }
        }, j9);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m6323e(EditText editText, long j9, boolean z9, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            j9 = 100;
        }
        if ((i9 & 2) != 0) {
            z9 = true;
        }
        m6322d(editText, j9, z9);
    }

    /* JADX INFO: renamed from: f */
    public static final void m6324f(final EditText this_requestFocusByDpad, boolean z9) {
        Intrinsics.m19859f(this_requestFocusByDpad, "$this_requestFocusByDpad");
        try {
            this_requestFocusByDpad.requestFocus();
            this_requestFocusByDpad.setOnClickListener(new View.OnClickListener() { // from class: T3.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RequestFocusExtensions.m6325g(this_requestFocusByDpad, view);
                }
            });
            this_requestFocusByDpad.dispatchKeyEvent(m6321c(1, 23));
            this_requestFocusByDpad.dispatchKeyEvent(m6321c(0, 23));
            this_requestFocusByDpad.dispatchKeyEvent(m6321c(1, 66));
            if (z9) {
                this_requestFocusByDpad.setSelection(this_requestFocusByDpad.getText().length());
            }
        } catch (Throwable th) {
            Commons3.m12037a().error("The error occurred while requesting focus over touch", th);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m6325g(EditText this_requestFocusByDpad, View view) {
        Intrinsics.m19859f(this_requestFocusByDpad, "$this_requestFocusByDpad");
        Context context = this_requestFocusByDpad.getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        Intrinsics.m19856c(view);
        ContextExtensions2.m12042d(context, view);
    }
}
