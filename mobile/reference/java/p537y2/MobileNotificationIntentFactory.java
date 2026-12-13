package p537y2;

import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import com.adguard.android.p298ui.activity.AssistantActivity;
import com.adguard.android.p298ui.activity.MainActivity;
import com.adguard.android.p298ui.activity.PromoActivity;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y2.i, reason: use source file name */
/* JADX INFO: compiled from: MobileNotificationIntentFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Ly2/i;", "Ly2/j;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "Ly2/k;", "route", "b", "(Landroid/content/Context;Ly2/k;)Landroid/content/Intent;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MobileNotificationIntentFactory implements NotificationIntentFactory {

    /* JADX INFO: renamed from: y2.i$a */
    /* JADX INFO: compiled from: MobileNotificationIntentFactory.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f42048a;

        static {
            int[] iArr = new int[NotificationRoute.values().length];
            try {
                iArr[NotificationRoute.Updates.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NotificationRoute.AboutLicense.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NotificationRoute.CallToBuy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NotificationRoute.FirewallQuickActions.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NotificationRoute.Promo.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NotificationRoute.Assistant.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f42048a = iArr;
        }
    }

    @Override // p537y2.NotificationIntentFactory
    /* JADX INFO: renamed from: a */
    public Intent mo40360a(Context context) {
        Intrinsics3.m34267g(context, "context");
        return new Intent(context, (Class<?>) MainActivity.class);
    }

    @Override // p537y2.NotificationIntentFactory
    /* JADX INFO: renamed from: b */
    public Intent mo40361b(Context context, NotificationRoute route) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(route, "route");
        switch (a.f42048a[route.ordinal()]) {
            case 1:
                Intent intentPutExtra = new Intent(context, (Class<?>) MainActivity.class).setAction("android.intent.action.VIEW").putExtra("navigate to updates fragment", true);
                Intrinsics3.m34266f(intentPutExtra, "putExtra(...)");
                return intentPutExtra;
            case 2:
                Intent flags = new Intent(context, (Class<?>) MainActivity.class).putExtra("navigate to about license", true).setFlags(131072);
                Intrinsics3.m34266f(flags, "setFlags(...)");
                return flags;
            case 3:
                Intent flags2 = new Intent(context, (Class<?>) MainActivity.class).putExtra("navigate to promo activity", true).setFlags(131072);
                Intrinsics3.m34266f(flags2, "setFlags(...)");
                return flags2;
            case 4:
                Intent flags3 = new Intent(context, (Class<?>) MainActivity.class).putExtra("navigate to firewall quick actions", true).setFlags(131072);
                Intrinsics3.m34266f(flags3, "setFlags(...)");
                return flags3;
            case 5:
                Intent intentPutExtra2 = new Intent(context, (Class<?>) PromoActivity.class).setFlags(131072).putExtra("promo_shown", true);
                Intrinsics3.m34266f(intentPutExtra2, "putExtra(...)");
                return intentPutExtra2;
            case 6:
                Intent intentPutExtra3 = new Intent(context, (Class<?>) AssistantActivity.class).setFlags(1082163200).putExtra("navigate strategy", MainActivity.EnumC4569b.Nested);
                Intrinsics3.m34266f(intentPutExtra3, "putExtra(...)");
                return intentPutExtra3;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
