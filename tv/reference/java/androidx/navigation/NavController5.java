package androidx.navigation;

import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.navigation.NavController$navInflater$2, reason: use source file name */
/* JADX INFO: compiled from: NavController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "Landroidx/navigation/NavInflater;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class NavController5 extends Lambda implements InterfaceC0107a<NavInflater> {
    final /* synthetic */ NavController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavController5(NavController navController) {
        super(0);
        this.this$0 = navController;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p016B6.InterfaceC0107a
    public final NavInflater invoke() {
        NavInflater navInflater = this.this$0.inflater;
        return navInflater == null ? new NavInflater(this.this$0.getContext(), this.this$0._navigatorProvider) : navInflater;
    }
}
