package p337g;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import p110L.Category;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g.c, reason: use source file name */
/* JADX INFO: compiled from: CategoryExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m34209d2 = {"LL/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "a", "(LL/a;Landroid/content/Context;)Ljava/lang/String;", "b", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class CategoryExtensions {

    /* JADX INFO: renamed from: g.c$a */
    /* JADX INFO: compiled from: CategoryExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32009a;

        static {
            int[] iArr = new int[Category.values().length];
            try {
                iArr[Category.AdBlocking.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Category.Tracking.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Category.Annoyances.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Category.Dns.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Category.Firewall.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Category.BrowsingSecurity.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Category.VpnIntegration.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Category.GeneralSettings.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Category.NetworkSettings.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Category.Extensions.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Category.LicenseInfo.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Category.AdvancedSettings.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[Category.Filters.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[Category.TrafficFiltering.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[Category.PrivateBrowser.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f32009a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m28729a(Category category, Context context) {
        String string;
        Intrinsics3.m34267g(category, "<this>");
        Intrinsics3.m34267g(context, "context");
        switch (a.f32009a[category.ordinal()]) {
            case 1:
                string = context.getString(C7996l.f30561vj);
                break;
            case 2:
                string = context.getString(C7996l.f28987Kj);
                break;
            case 3:
                string = context.getString(C7996l.f30690yj);
                break;
            case 4:
                string = context.getString(C7996l.f28561Aj);
                break;
            case 5:
                string = context.getString(C7996l.f28733Ej);
                break;
            case 6:
                string = context.getString(C7996l.f30733zj);
                break;
            case 7:
                string = context.getString(C7996l.f29071Mj);
                break;
            case 8:
                string = context.getString(C7996l.f28776Fj);
                break;
            case 9:
                string = context.getString(C7996l.f28903Ij);
                break;
            case 10:
                string = context.getString(C7996l.f28604Bj);
                break;
            case 11:
                string = context.getString(C7996l.f28819Gj);
                break;
            case 12:
                string = context.getString(C7996l.f30647xj);
                break;
            case 13:
                string = context.getString(C7996l.f28647Cj);
                break;
            case 14:
                string = context.getString(C7996l.f29029Lj);
                break;
            case 15:
                string = context.getString(C7996l.f28945Jj);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Intrinsics3.m34264d(string);
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static final String m28730b(Category category, Context context) {
        Intrinsics3.m34267g(category, "<this>");
        Intrinsics3.m34267g(context, "context");
        int i10 = a.f32009a[category.ordinal()];
        if (i10 == 1) {
            return context.getString(C7996l.f30604wj);
        }
        if (i10 == 11) {
            return context.getString(C7996l.f28861Hj);
        }
        if (i10 != 13) {
            return null;
        }
        return context.getString(C7996l.f28690Dj);
    }
}
