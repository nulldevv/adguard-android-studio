package androidx.navigation;

import android.os.Bundle;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.navigation.NavDeepLink$getMatchingArguments$missingRequiredArguments$1, reason: use source file name */
/* JADX INFO: compiled from: NavDeepLink.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "", "argName", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class NavDeepLink6 extends Lambda implements Function1<String, Boolean> {
    final /* synthetic */ Bundle $bundle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavDeepLink6(Bundle bundle) {
        super(1);
        this.$bundle = bundle;
    }

    @Override // p522kotlin.jvm.functions.Function1
    public final Boolean invoke(String argName) {
        Intrinsics.m19859f(argName, "argName");
        return Boolean.valueOf(!this.$bundle.containsKey(argName));
    }
}
