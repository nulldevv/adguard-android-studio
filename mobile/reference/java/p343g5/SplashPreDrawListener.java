package p343g5;

import android.view.View;
import android.view.ViewTreeObserver;
import p407m3.AtomicHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g5.s, reason: use source file name */
/* JADX INFO: compiled from: SplashPreDrawListener.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lg5/s;", "", "Landroid/view/View;", "content", "Lm3/b;", "", "shouldCloseSplashScreenHolder", "<init>", "(Landroid/view/View;Lm3/b;)V", "Le7/E;", "c", "()V", "a", "Landroid/view/View;", "b", "Lm3/b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SplashPreDrawListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final View content;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AtomicHolder<Boolean> shouldCloseSplashScreenHolder;

    /* JADX INFO: renamed from: g5.s$a */
    /* JADX INFO: compiled from: SplashPreDrawListener.kt */
    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"g5/s$a", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "", "onPreDraw", "()Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!((Boolean) SplashPreDrawListener.this.shouldCloseSplashScreenHolder.m34994a()).booleanValue()) {
                return false;
            }
            SplashPreDrawListener.this.content.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    public SplashPreDrawListener(View content, AtomicHolder<Boolean> shouldCloseSplashScreenHolder) {
        Intrinsics3.m34267g(content, "content");
        Intrinsics3.m34267g(shouldCloseSplashScreenHolder, "shouldCloseSplashScreenHolder");
        this.content = content;
        this.shouldCloseSplashScreenHolder = shouldCloseSplashScreenHolder;
    }

    /* JADX INFO: renamed from: c */
    public final void m29093c() {
        this.content.getViewTreeObserver().addOnPreDrawListener(new a());
    }
}
