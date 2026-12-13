package androidx.navigation;

import java.util.List;
import p323e7.Tuples;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.navigation.NavDeepLink$fragArgsAndRegex$2, reason: use source file name */
/* JADX INFO: compiled from: NavDeepLink.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le7/n;", "", "", "invoke", "()Le7/n;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
public final class NavDeepLink3 extends Lambda implements InterfaceC10177a<Tuples<? extends List<String>, ? extends String>> {
    final /* synthetic */ NavDeepLink this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavDeepLink3(NavDeepLink navDeepLink) {
        super(0);
        this.this$0 = navDeepLink;
    }

    @Override // p488t7.InterfaceC10177a
    public final Tuples<? extends List<String>, ? extends String> invoke() {
        return this.this$0.parseFragment();
    }
}
