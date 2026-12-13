package p337g;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import com.adguard.android.p298ui.viewmodel.statistics.support.NetworkTypeForUI;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g.i, reason: use source file name */
/* JADX INFO: compiled from: NetworkTypeForUIExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "a", "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Landroid/content/Context;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class NetworkTypeForUIExtensions {

    /* JADX INFO: renamed from: g.i$a */
    /* JADX INFO: compiled from: NetworkTypeForUIExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32014a;

        static {
            int[] iArr = new int[NetworkTypeForUI.values().length];
            try {
                iArr[NetworkTypeForUI.Any.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkTypeForUI.Cellular.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkTypeForUI.WiFi.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32014a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m28743a(NetworkTypeForUI networkTypeForUI, Context context) {
        Intrinsics3.m34267g(networkTypeForUI, "<this>");
        Intrinsics3.m34267g(context, "context");
        int i10 = a.f32014a[networkTypeForUI.ordinal()];
        if (i10 == 1) {
            String string = context.getString(C7996l.f29477WA);
            Intrinsics3.m34266f(string, "getString(...)");
            return string;
        }
        if (i10 == 2) {
            String string2 = context.getString(C7996l.f29519XA);
            Intrinsics3.m34266f(string2, "getString(...)");
            return string2;
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String string3 = context.getString(C7996l.f29561YA);
        Intrinsics3.m34266f(string3, "getString(...)");
        return string3;
    }
}
