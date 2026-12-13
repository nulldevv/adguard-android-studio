package androidx.navigation;

import ch.qos.logback.core.joran.action.Action;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.navigation.NavDestination$addDeepLink$missingRequiredArguments$1, reason: use source file name */
/* JADX INFO: compiled from: NavDestination.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "", Action.KEY_ATTRIBUTE, "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class NavDestination3 extends Lambda implements Function1<String, Boolean> {
    final /* synthetic */ NavDeepLink $navDeepLink;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavDestination3(NavDeepLink navDeepLink) {
        super(1);
        this.$navDeepLink = navDeepLink;
    }

    @Override // p522kotlin.jvm.functions.Function1
    public final Boolean invoke(String key) {
        Intrinsics.m19859f(key, "key");
        return Boolean.valueOf(!this.$navDeepLink.getArgumentsNames$navigation_common_release().contains(key));
    }
}
