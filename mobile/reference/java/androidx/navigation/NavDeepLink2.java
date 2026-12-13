package androidx.navigation;

import java.util.ArrayList;
import java.util.List;
import p323e7.Tuples;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.navigation.NavDeepLink$fragArgs$2, reason: use source file name */
/* JADX INFO: compiled from: NavDeepLink.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class NavDeepLink2 extends Lambda implements InterfaceC10177a<List<String>> {
    final /* synthetic */ NavDeepLink this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavDeepLink2(NavDeepLink navDeepLink) {
        super(0);
        this.this$0 = navDeepLink;
    }

    @Override // p488t7.InterfaceC10177a
    public final List<String> invoke() {
        List<String> list;
        Tuples fragArgsAndRegex = this.this$0.getFragArgsAndRegex();
        return (fragArgsAndRegex == null || (list = (List) fragArgsAndRegex.m27666c()) == null) ? new ArrayList() : list;
    }
}
