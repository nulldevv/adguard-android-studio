package p125M4;

import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.GravityInt;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p225W4.VisibilityExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M4.c, reason: use source file name */
/* JADX INFO: compiled from: PopupRecyclerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"LM4/c;", "LM4/d;", "Landroid/widget/PopupWindow;", "popupWindow", "", "gravity", "Landroid/view/View;", "anchor", "layout", "<init>", "(Landroid/widget/PopupWindow;ILandroid/view/View;Landroid/view/View;)V", "offsetX", "offsetY", "Le7/E;", "a", "(II)V", "x", "y", "b", "c", "()V", "Landroid/widget/PopupWindow;", "I", "Landroid/view/View;", DateTokenConverter.CONVERTER_KEY, "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PopupRecyclerImpl implements PopupRecyclerInterface {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PopupWindow popupWindow;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int gravity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final View anchor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final View layout;

    public PopupRecyclerImpl(PopupWindow popupWindow, @GravityInt int i10, View anchor, View layout) {
        Intrinsics3.m34267g(popupWindow, "popupWindow");
        Intrinsics3.m34267g(anchor, "anchor");
        Intrinsics3.m34267g(layout, "layout");
        this.popupWindow = popupWindow;
        this.gravity = i10;
        this.anchor = anchor;
        this.layout = layout;
    }

    @Override // p125M4.PopupRecyclerInterface
    /* JADX INFO: renamed from: a */
    public void mo7863a(int offsetX, int offsetY) {
        m7865c();
        this.popupWindow.showAsDropDown(this.anchor, offsetX, (offsetY - this.layout.getMeasuredHeight()) - this.anchor.getHeight(), this.gravity);
    }

    @Override // p125M4.PopupRecyclerInterface
    /* JADX INFO: renamed from: b */
    public void mo7864b(int x9, int y9) {
        int height = (this.anchor.getHeight() - y9) - this.layout.getMeasuredHeight() < 0 ? -this.layout.getMeasuredHeight() : y9 - this.anchor.getHeight();
        m7865c();
        this.popupWindow.showAsDropDown(this.anchor, x9, height, 0);
    }

    /* JADX INFO: renamed from: c */
    public final void m7865c() {
        View contentView = this.popupWindow.getContentView();
        Intrinsics3.m34266f(contentView, "getContentView(...)");
        VisibilityExtensions.m13036c(contentView);
        this.popupWindow.getContentView().setAlpha(1.0f);
    }
}
