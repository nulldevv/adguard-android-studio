package androidx.navigation;

import android.content.Context;
import android.content.ContextWrapper;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.navigation.ActivityNavigator$hostActivity$1, reason: use source file name */
/* JADX INFO: compiled from: ActivityNavigator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "Landroid/content/Context;", "it", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class ActivityNavigator2 extends Lambda implements Function1<Context, Context> {
    public static final ActivityNavigator2 INSTANCE = new ActivityNavigator2();

    public ActivityNavigator2() {
        super(1);
    }

    @Override // p522kotlin.jvm.functions.Function1
    public final Context invoke(Context it) {
        Intrinsics.m19859f(it, "it");
        if (it instanceof ContextWrapper) {
            return ((ContextWrapper) it).getBaseContext();
        }
        return null;
    }
}
