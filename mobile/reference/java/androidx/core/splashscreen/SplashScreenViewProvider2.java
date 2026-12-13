package androidx.core.splashscreen;

import android.view.View;
import android.view.ViewGroup;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl$_splashScreenView$2, reason: use source file name */
/* JADX INFO: compiled from: SplashScreenViewProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "Landroid/view/ViewGroup;", "invoke"}, m34210k = 3, m34211mv = {1, 6, 0}, m34213xi = 48)
public final class SplashScreenViewProvider2 extends Lambda implements InterfaceC10177a<ViewGroup> {
    final /* synthetic */ SplashScreenViewProvider.ViewImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashScreenViewProvider2(SplashScreenViewProvider.ViewImpl viewImpl) {
        super(0);
        this.this$0 = viewImpl;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p488t7.InterfaceC10177a
    public final ViewGroup invoke() {
        View viewInflate = View.inflate(this.this$0.getActivity(), C3203R.layout.splash_screen_view, null);
        if (viewInflate != null) {
            return (ViewGroup) viewInflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
    }
}
