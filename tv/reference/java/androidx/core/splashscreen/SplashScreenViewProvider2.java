package androidx.core.splashscreen;

import android.view.View;
import android.view.ViewGroup;
import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl$_splashScreenView$2, reason: use source file name */
/* JADX INFO: compiled from: SplashScreenViewProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "Landroid/view/ViewGroup;", "invoke"}, m19803k = 3, m19804mv = {1, 6, 0}, m19806xi = 48)
public final class SplashScreenViewProvider2 extends Lambda implements InterfaceC0107a<ViewGroup> {
    final /* synthetic */ SplashScreenViewProvider.ViewImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashScreenViewProvider2(SplashScreenViewProvider.ViewImpl viewImpl) {
        super(0);
        this.this$0 = viewImpl;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p016B6.InterfaceC0107a
    public final ViewGroup invoke() {
        View viewInflate = View.inflate(this.this$0.getActivity(), C2482R.layout.splash_screen_view, null);
        if (viewInflate != null) {
            return (ViewGroup) viewInflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
    }
}
