package p505v2;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v2.n, reason: use source file name */
/* JADX INFO: compiled from: InternalScrollDetector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u001d2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011¨\u0006\u001e"}, m34209d2 = {"Lv2/n;", "", "<init>", "()V", "", "enabled", "Le7/E;", "e", "(Z)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "c", "(Landroid/view/MotionEvent;)Z", "b", DateTokenConverter.CONVERTER_KEY, "a", "()Z", "Z", "isScrolling", "pageScrollChangedWhileScrolling", "", "Ljava/lang/Float;", "initialX", "initialY", "", "I", "activePointerId", "f", "isEnabled", "g", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class InternalScrollDetector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean isScrolling;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean pageScrollChangedWhileScrolling;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Float initialX;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Float initialY;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int activePointerId = -1;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean isEnabled = true;

    /* JADX INFO: renamed from: a */
    public final boolean m39209a() {
        return this.isScrolling && !this.pageScrollChangedWhileScrolling;
    }

    /* JADX INFO: renamed from: b */
    public final void m39210b() {
        if (this.isEnabled && this.isScrolling) {
            this.pageScrollChangedWhileScrolling = true;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m39211c(MotionEvent event) {
        Intrinsics3.m34267g(event, "event");
        if (!this.isEnabled) {
            return false;
        }
        int action = event.getAction();
        if (action == 0) {
            m39212d();
            this.initialX = Float.valueOf(event.getX());
            this.initialY = Float.valueOf(event.getY());
            this.activePointerId = event.getPointerId(0);
            return false;
        }
        if (action != 1) {
            if (action == 2) {
                int iFindPointerIndex = event.findPointerIndex(this.activePointerId);
                Float f10 = this.initialY;
                Float f11 = this.initialX;
                if (iFindPointerIndex == -1 || f10 == null || f11 == null) {
                    return false;
                }
                boolean z9 = (f11.floatValue() - event.getX(iFindPointerIndex) == 0.0f && f10.floatValue() - event.getY(iFindPointerIndex) == 0.0f) ? false : true;
                if (!this.isScrolling && z9) {
                    this.isScrolling = true;
                }
                return m39209a();
            }
            if (action != 3) {
                return false;
            }
        }
        boolean zM39209a = m39209a();
        m39212d();
        return zM39209a;
    }

    /* JADX INFO: renamed from: d */
    public final void m39212d() {
        this.initialX = null;
        this.initialY = null;
        this.activePointerId = -1;
        this.isScrolling = false;
        this.pageScrollChangedWhileScrolling = false;
    }

    /* JADX INFO: renamed from: e */
    public final void m39213e(boolean enabled) {
        if (this.isEnabled != enabled) {
            m39212d();
        }
        this.isEnabled = enabled;
    }
}
