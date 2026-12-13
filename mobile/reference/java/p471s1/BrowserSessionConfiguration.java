package p471s1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: s1.b, reason: use source file name */
/* JADX INFO: compiled from: BrowserSessionConfiguration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000b\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0013"}, m34209d2 = {"Ls1/b;", "", "", "javaScriptEnabled", "domStorageEnabled", "mediaPlaybackRequiresUserGesture", "loadWithOverviewMode", "supportZoom", "javaScriptCanOpenWindowsAutomatically", "<init>", "(ZZZZZZ)V", "a", "Z", "c", "()Z", "b", "e", DateTokenConverter.CONVERTER_KEY, "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BrowserSessionConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean javaScriptEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean domStorageEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean mediaPlaybackRequiresUserGesture;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final boolean loadWithOverviewMode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean supportZoom;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean javaScriptCanOpenWindowsAutomatically;

    public BrowserSessionConfiguration(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.javaScriptEnabled = z9;
        this.domStorageEnabled = z10;
        this.mediaPlaybackRequiresUserGesture = z11;
        this.loadWithOverviewMode = z12;
        this.supportZoom = z13;
        this.javaScriptCanOpenWindowsAutomatically = z14;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getDomStorageEnabled() {
        return this.domStorageEnabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getJavaScriptCanOpenWindowsAutomatically() {
        return this.javaScriptCanOpenWindowsAutomatically;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getJavaScriptEnabled() {
        return this.javaScriptEnabled;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getLoadWithOverviewMode() {
        return this.loadWithOverviewMode;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getMediaPlaybackRequiresUserGesture() {
        return this.mediaPlaybackRequiresUserGesture;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getSupportZoom() {
        return this.supportZoom;
    }
}
