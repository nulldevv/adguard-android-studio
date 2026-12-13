package p225W4;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.Commons;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W4.k, reason: use source file name */
/* JADX INFO: compiled from: RequestFocusExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\t\u001a\u00020\u0003*\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\r0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Landroid/view/View;", "", "touchDelay", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(Landroid/view/View;J)V", "Landroid/widget/EditText;", "", "setCursorToEnd", "e", "(Landroid/widget/EditText;JZ)V", "", "action", "Landroid/view/MotionEvent;", "kotlin.jvm.PlatformType", "c", "(I)Landroid/view/MotionEvent;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class RequestFocusExtensions {
    /* JADX INFO: renamed from: c */
    public static final MotionEvent m13007c(int i10) {
        return MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), i10, 0.0f, 0.0f, 0);
    }

    /* JADX INFO: renamed from: d */
    public static final void m13008d(final View view, long j10) {
        Intrinsics3.m34267g(view, "<this>");
        view.postDelayed(new Runnable() { // from class: W4.j
            @Override // java.lang.Runnable
            public final void run() {
                RequestFocusExtensions.m13012h(view);
            }
        }, j10);
    }

    /* JADX INFO: renamed from: e */
    public static final void m13009e(final EditText editText, long j10, final boolean z9) {
        Intrinsics3.m34267g(editText, "<this>");
        editText.postDelayed(new Runnable() { // from class: W4.i
            @Override // java.lang.Runnable
            public final void run() {
                RequestFocusExtensions.m13013i(editText, z9);
            }
        }, j10);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m13010f(View view, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 100;
        }
        m13008d(view, j10);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m13011g(EditText editText, long j10, boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 100;
        }
        m13009e(editText, j10, z9);
    }

    /* JADX INFO: renamed from: h */
    public static final void m13012h(View this_requestFocusByTouch) {
        Intrinsics3.m34267g(this_requestFocusByTouch, "$this_requestFocusByTouch");
        try {
            this_requestFocusByTouch.dispatchTouchEvent(m13007c(0));
            this_requestFocusByTouch.dispatchTouchEvent(m13007c(1));
        } catch (Throwable th) {
            Commons.m23975a().error("The error occurred while requesting focus over touch", th);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m13013i(EditText this_requestFocusByTouch, boolean z9) {
        Intrinsics3.m34267g(this_requestFocusByTouch, "$this_requestFocusByTouch");
        try {
            this_requestFocusByTouch.dispatchTouchEvent(m13007c(0));
            this_requestFocusByTouch.dispatchTouchEvent(m13007c(1));
            if (z9) {
                this_requestFocusByTouch.setSelection(this_requestFocusByTouch.getText().length());
            }
        } catch (Throwable th) {
            Commons.m23975a().error("The error occurred while requesting focus over touch", th);
        }
    }
}
