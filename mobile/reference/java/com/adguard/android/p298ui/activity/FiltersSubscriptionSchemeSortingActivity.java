package com.adguard.android.p298ui.activity;

import android.content.Intent;
import android.net.Uri;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p132N1.RoutingActivity;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: FiltersSubscriptionSchemeSortingActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, m34209d2 = {"Lcom/adguard/android/ui/activity/FiltersSubscriptionSchemeSortingActivity;", "LN1/t;", "<init>", "()V", "Le7/E;", "N", "O", "", "url", "P", "(Ljava/lang/String;)Ljava/lang/String;", "v", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FiltersSubscriptionSchemeSortingActivity extends RoutingActivity {

    /* JADX INFO: renamed from: w */
    public static final Pattern f16152w = Pattern.compile("^(?:abp|adg):subscribe(.*)");

    /* JADX INFO: renamed from: x */
    public static final Pattern f16153x = Pattern.compile("^(?:http|https)://subscribe\\.adblockplus\\.org/([^&]+).*");

    /* JADX INFO: renamed from: y */
    public static final Logger2 f16154y = LoggerFactory.f756a.m1215b(Reflection.m34216b(FiltersSubscriptionSchemeSortingActivity.class));

    public FiltersSubscriptionSchemeSortingActivity() {
        super("filters-subscription-scheme-sorting-activity");
    }

    @Override // p474s4.RoutingActivity2
    /* JADX INFO: renamed from: N */
    public void mo17173N() {
        m17216O();
        finish();
    }

    /* JADX INFO: renamed from: O */
    public final void m17216O() {
        Uri data = getIntent().getData();
        if (data == null) {
            return;
        }
        String string = data.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        String strM17217P = m17217P(string);
        if (strM17217P != null) {
            Intent data2 = new Intent(this, (Class<?>) AdGuardSchemeSortingActivity.class).setData(Uri.parse(strM17217P));
            Intrinsics3.m34266f(data2, "setData(...)");
            startActivity(data2);
        } else {
            f16154y.error("Failed to match scheme for url: " + data);
        }
    }

    /* JADX INFO: renamed from: P */
    public final String m17217P(String url) {
        Matcher matcher = f16153x.matcher(url);
        Intrinsics3.m34266f(matcher, "matcher(...)");
        Matcher matcher2 = f16152w.matcher(url);
        Intrinsics3.m34266f(matcher2, "matcher(...)");
        if (matcher.matches()) {
            return "adguard:subscribe" + matcher.group(1);
        }
        if (!matcher2.matches()) {
            return null;
        }
        return "adguard:subscribe" + matcher2.group(1);
    }
}
