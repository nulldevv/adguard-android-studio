package p341g3;

import android.content.Intent;
import android.os.Bundle;
import p076H5.RegexPattern;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g3.i, reason: use source file name */
/* JADX INFO: compiled from: YoutubeUrlExtractor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lg3/i;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/os/Bundle;", "a", "(Landroid/content/Intent;)Landroid/os/Bundle;", "", "b", "(Landroid/content/Intent;)Ljava/lang/String;", "", "c", "(Landroid/content/Intent;)Z", "adguard_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class YoutubeUrlExtractor {

    /* JADX INFO: renamed from: a */
    public static final YoutubeUrlExtractor f32232a = new YoutubeUrlExtractor();

    /* JADX INFO: renamed from: a */
    public final Bundle m28970a(Intent intent) {
        Intrinsics3.m34267g(intent, "intent");
        Bundle bundle = new Bundle();
        YoutubeUrlExtractor youtubeUrlExtractor = f32232a;
        bundle.putString("youtube_url", youtubeUrlExtractor.m28971b(intent));
        bundle.putBoolean("youtube_new_video", youtubeUrlExtractor.m28972c(intent));
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public final String m28971b(Intent intent) {
        if (intent.getData() != null) {
            return String.valueOf(intent.getData());
        }
        if (intent.getStringExtra("android.intent.extra.TEXT") == null) {
            return null;
        }
        return RegexPattern.f3248a.m4410a(intent.getStringExtra("android.intent.extra.TEXT"));
    }

    /* JADX INFO: renamed from: c */
    public final boolean m28972c(Intent intent) {
        return Intrinsics3.m34262b(intent.getAction(), "android.intent.action.SEND") || Intrinsics3.m34262b(intent.getAction(), "android.intent.action.VIEW");
    }
}
