package com.adguard.android.p298ui.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.util.Set;
import p132N1.RoutingActivity;
import p334f7.Sets2;
import p334f7._Sets;
import p341g3.YoutubeUrlExtractor;
import p343g5.Navigation2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: YoutubeRoutingActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/activity/YoutubeRoutingActivity;", "LN1/t;", "<init>", "()V", "Le7/E;", "N", "", "url", "O", "(Ljava/lang/String;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class YoutubeRoutingActivity extends RoutingActivity {
    public YoutubeRoutingActivity() {
        super("youtube-routing-activity");
    }

    @Override // p474s4.RoutingActivity2
    /* JADX INFO: renamed from: N */
    public void mo17173N() {
        YoutubeUrlExtractor youtubeUrlExtractor = YoutubeUrlExtractor.f32232a;
        Intent intent = getIntent();
        Intrinsics3.m34266f(intent, "getIntent(...)");
        Bundle bundleM28970a = youtubeUrlExtractor.m28970a(intent);
        bundleM28970a.putString("youtube_url", m17405O(bundleM28970a.getString("youtube_url")));
        Navigation2.m29032x(Navigation2.f32346a, this, YoutubeActivity.class, bundleM28970a, null, null, 0, 56, null);
        finish();
    }

    /* JADX INFO: renamed from: O */
    public final String m17405O(String url) {
        if (url == null) {
            return null;
        }
        Uri uri = Uri.parse(url);
        String host = Intrinsics3.m34262b(uri.getHost(), "music.youtube.com") ? "www.youtube.com" : uri.getHost();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics3.m34266f(queryParameterNames, "getQueryParameterNames(...)");
        Set<String> setM28327j = _Sets.m28327j(queryParameterNames, Sets2.m28326i("feature", "si"));
        Uri.Builder builderClearQuery = uri.buildUpon().authority(host).clearQuery();
        for (String str : setM28327j) {
            builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
        }
        return builderClearQuery.build().toString();
    }
}
