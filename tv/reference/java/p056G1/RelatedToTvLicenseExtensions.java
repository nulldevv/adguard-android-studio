package p056G1;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.p516lifecycle.Lifecycle;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p058G3.TvDialog2;
import p058G3.TvDialog3;
import p137P1.LoginStrategy;
import p289e.C5312g;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G1.b, reason: use source file name */
/* JADX INFO: compiled from: RelatedToTvLicenseExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a)\u0010\n\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\t\u001a)\u0010\u000b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\t\u001a)\u0010\f\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\t\u001a)\u0010\r\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\t¨\u0006\u000e"}, m19802d2 = {"LG1/a;", "Landroid/app/Activity;", "activity", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Landroid/view/View;", "sourceView", "LG3/c;", DateTokenConverter.CONVERTER_KEY, "(LG1/a;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;Landroid/view/View;)LG3/c;", "b", "a", "c", "e", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class RelatedToTvLicenseExtensions {
    /* JADX INFO: renamed from: a */
    public static final TvDialog2 m1674a(RelatedToTvLicense relatedToTvLicense, Activity activity, Lifecycle lifecycle, View sourceView) {
        Intrinsics.m19859f(relatedToTvLicense, "<this>");
        Intrinsics.m19859f(activity, "activity");
        Intrinsics.m19859f(lifecycle, "lifecycle");
        Intrinsics.m19859f(sourceView, "sourceView");
        return TvDialog3.m1732d("Already purchased key", activity, lifecycle, C5312g.f12485h, 0, null, sourceView, 48, null);
    }

    /* JADX INFO: renamed from: b */
    public static final TvDialog2 m1675b(RelatedToTvLicense relatedToTvLicense, Activity activity, Lifecycle lifecycle, View sourceView) {
        Intrinsics.m19859f(relatedToTvLicense, "<this>");
        Intrinsics.m19859f(activity, "activity");
        Intrinsics.m19859f(lifecycle, "lifecycle");
        Intrinsics.m19859f(sourceView, "sourceView");
        return TvDialog3.m1732d("License key", activity, lifecycle, C5312g.f12492o, 0, null, sourceView, 48, null);
    }

    /* JADX INFO: renamed from: c */
    public static final TvDialog2 m1676c(RelatedToTvLicense relatedToTvLicense, Activity activity, Lifecycle lifecycle, View sourceView) {
        Intrinsics.m19859f(relatedToTvLicense, "<this>");
        Intrinsics.m19859f(activity, "activity");
        Intrinsics.m19859f(lifecycle, "lifecycle");
        Intrinsics.m19859f(sourceView, "sourceView");
        int i9 = C5312g.f12495r;
        Bundle bundle = new Bundle();
        bundle.putSerializable("STRATEGY_KEY", LoginStrategy.All);
        Unit unit = Unit.f18551a;
        return TvDialog3.m1732d("Log in", activity, lifecycle, i9, 0, bundle, sourceView, 16, null);
    }

    /* JADX INFO: renamed from: d */
    public static final TvDialog2 m1677d(RelatedToTvLicense relatedToTvLicense, Activity activity, Lifecycle lifecycle, View sourceView) {
        Intrinsics.m19859f(relatedToTvLicense, "<this>");
        Intrinsics.m19859f(activity, "activity");
        Intrinsics.m19859f(lifecycle, "lifecycle");
        Intrinsics.m19859f(sourceView, "sourceView");
        return TvDialog3.m1732d("TV purchase dialog", activity, lifecycle, C5312g.f12494q, 0, null, sourceView, 48, null);
    }

    /* JADX INFO: renamed from: e */
    public static final TvDialog2 m1678e(RelatedToTvLicense relatedToTvLicense, Activity activity, Lifecycle lifecycle, View sourceView) {
        Intrinsics.m19859f(relatedToTvLicense, "<this>");
        Intrinsics.m19859f(activity, "activity");
        Intrinsics.m19859f(lifecycle, "lifecycle");
        Intrinsics.m19859f(sourceView, "sourceView");
        return TvDialog3.m1732d("TV renew dialog", activity, lifecycle, C5312g.f12497t, 0, null, sourceView, 48, null);
    }
}
