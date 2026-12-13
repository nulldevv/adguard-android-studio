package p531x6;

import android.net.Uri;
import android.webkit.URLUtil;
import android.webkit.WebView;
import androidx.core.net.MailTo;
import ch.qos.logback.classic.spi.CallerData;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x6.g, reason: use source file name */
/* JADX INFO: compiled from: VideoIdParser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lx6/g;", "", "<init>", "()V", "", "url", "Landroid/webkit/WebView$HitTestResult;", "hitResult", "Lx6/g$b;", "c", "(Ljava/lang/String;Landroid/webkit/WebView$HitTestResult;)Lx6/g$b;", "Lx6/g$a;", "a", "(Ljava/lang/String;)Lx6/g$a;", "type", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class VideoIdParser {

    /* JADX INFO: renamed from: a */
    public static final VideoIdParser f41828a = new VideoIdParser();

    /* JADX INFO: renamed from: x6.g$a */
    /* JADX INFO: compiled from: VideoIdParser.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"Lx6/g$a;", "", "<init>", "(Ljava/lang/String;I)V", "CopyToClipboard", "OpenInBrowser", "ChooserIntent", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a {
        CopyToClipboard,
        OpenInBrowser,
        ChooserIntent;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: x6.g$b */
    /* JADX INFO: compiled from: VideoIdParser.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m34209d2 = {"Lx6/g$b;", "", "a", "b", "c", "Lx6/g$b$a;", "Lx6/g$b$b;", "Lx6/g$b$c;", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: x6.g$b$a */
        /* JADX INFO: compiled from: VideoIdParser.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lx6/g$b$a;", "Lx6/g$b;", "<init>", "()V", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements b {

            /* JADX INFO: renamed from: a */
            public static final a f41829a = new a();
        }

        /* JADX INFO: renamed from: x6.g$b$b, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: VideoIdParser.kt */
        @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Lx6/g$b$b;", "Lx6/g$b;", "", "url", "Lx6/g$a;", "linkType", "<init>", "(Ljava/lang/String;Lx6/g$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lx6/g$a;", "()Lx6/g$a;", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Redirect implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String url;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final a linkType;

            public Redirect(String url, a linkType) {
                Intrinsics3.m34267g(url, "url");
                Intrinsics3.m34267g(linkType, "linkType");
                this.url = url;
                this.linkType = linkType;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final a getLinkType() {
                return this.linkType;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Redirect)) {
                    return false;
                }
                Redirect redirect = (Redirect) other;
                return Intrinsics3.m34262b(this.url, redirect.url) && this.linkType == redirect.linkType;
            }

            public int hashCode() {
                return (this.url.hashCode() * 31) + this.linkType.hashCode();
            }

            public String toString() {
                return "Redirect(url=" + this.url + ", linkType=" + this.linkType + ")";
            }
        }

        /* JADX INFO: renamed from: x6.g$b$c, reason: from toString */
        /* JADX INFO: compiled from: VideoIdParser.kt */
        @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Lx6/g$b$c;", "Lx6/g$b;", "", "id", "", "timeCode", "<init>", "(Ljava/lang/String;F)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "F", "()F", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Success implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String id;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final float timeCode;

            public Success(String id, float f10) {
                Intrinsics3.m34267g(id, "id");
                this.id = id;
                this.timeCode = f10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final float getTimeCode() {
                return this.timeCode;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics3.m34262b(this.id, success.id) && Float.compare(this.timeCode, success.timeCode) == 0;
            }

            public int hashCode() {
                return (this.id.hashCode() * 31) + Float.hashCode(this.timeCode);
            }

            public String toString() {
                return "Success(id=" + this.id + ", timeCode=" + this.timeCode + ")";
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ b m39987d(VideoIdParser videoIdParser, String str, WebView.HitTestResult hitTestResult, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            hitTestResult = null;
        }
        return videoIdParser.m39990c(str, hitTestResult);
    }

    /* JADX INFO: renamed from: a */
    public final a m39988a(String url) {
        return Strings2.m9018P(url, "?si=", false, 2, null) ? a.ChooserIntent : a.CopyToClipboard;
    }

    /* JADX INFO: renamed from: b */
    public final String m39989b(String url, String type) {
        Pattern patternCompile = Pattern.compile("(?<=" + Pattern.quote(type) + "/)[^?&/]+");
        Intrinsics3.m34266f(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(url);
        Intrinsics3.m34266f(matcher, "matcher(...)");
        if (matcher.find()) {
            return matcher.group(0);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX INFO: renamed from: c */
    public final b m39990c(String url, WebView.HitTestResult hitResult) {
        String extra;
        String strM39989b;
        String strM9037Y0;
        String strM9037Y1;
        if (url == null) {
            return b.a.f41829a;
        }
        Uri uri = Uri.parse(url);
        if (!uri.isHierarchical() || Strings2.m9018P(url, MailTo.MAILTO_SCHEME, false, 2, null)) {
            return new b.Redirect(url, a.OpenInBrowser);
        }
        if (Intrinsics3.m34262b(uri.getQueryParameter("source_ve_path"), "NzY3NTg")) {
            return new b.Redirect(url, a.OpenInBrowser);
        }
        if (Intrinsics3.m34262b(uri.getQueryParameter("source_ve_path"), "MjM4NTE")) {
            return new b.Redirect(url, a.OpenInBrowser);
        }
        if (hitResult == null || (extra = hitResult.getExtra()) == null) {
            extra = null;
        } else {
            if (hitResult.getType() != 7 && hitResult.getType() != 8) {
                extra = null;
            }
            if (extra == null || !URLUtil.isValidUrl(extra)) {
                extra = null;
            }
        }
        if (extra != null && !Intrinsics3.m34262b(Uri.parse(extra).getQueryParameter("feature"), "endscreen") && (Strings2.m9018P(url, extra, false, 2, null) || (Strings2.m9018P(extra, "/watch?v=", false, 2, null) && Strings2.m9018P(url, "shorts", false, 2, null) && Intrinsics3.m34262b(f41828a.m39989b(url, "shorts"), uri.getQueryParameter("v"))))) {
            return new b.Redirect(url, a.OpenInBrowser);
        }
        if (Strings2.m9018P(url, "twitter.com", false, 2, null) || Strings2.m9018P(url, "facebook.com", false, 2, null) || Strings2.m9018P(url, "report_playback", false, 2, null) || Strings2.m9018P(url, "channel", false, 2, null) || Strings2.m9018P(url, "wa.me", false, 2, null) || Strings2.m9018P(url, "sharer.kakao.com", false, 2, null) || Strings2.m9018P(url, "feature=emb_logo", false, 2, null)) {
            return new b.Redirect(url, a.OpenInBrowser);
        }
        if (Strings2.m9018P(url, "feature=emb_share", false, 2, null)) {
            return new b.Redirect(url, f41828a.m39988a(url));
        }
        if (StringsJVM.m8988K(url, "https://youtube.com/watch?v=", false, 2, null)) {
            strM39989b = url.substring(28);
            Intrinsics3.m34266f(strM39989b, "substring(...)");
        } else if (StringsJVM.m8988K(url, "https://www.youtube.com/watch?v=", false, 2, null)) {
            strM39989b = url.substring(32);
            Intrinsics3.m34266f(strM39989b, "substring(...)");
        } else if (StringsJVM.m8988K(url, "https://m.youtube.com/watch?v=", false, 2, null)) {
            strM39989b = url.substring(30);
            Intrinsics3.m34266f(strM39989b, "substring(...)");
        } else if (StringsJVM.m8988K(url, "https://youtu.be/", false, 2, null)) {
            strM39989b = Strings2.m9037Y0(Strings2.m9065s0(url, "https://youtu.be/"), CallerData.f14938NA, null, 2, null);
        } else if (StringsJVM.m8988K(url, "https://youtube.com/shorts/", false, 2, null) || StringsJVM.m8988K(url, "https://www.youtube.com/shorts/", false, 2, null) || StringsJVM.m8988K(url, "https://m.youtube.com/shorts/", false, 2, null)) {
            strM39989b = f41828a.m39989b(url, "shorts");
        } else {
            strM39989b = (StringsJVM.m8988K(url, "https://youtube.com/live/", false, 2, null) || StringsJVM.m8988K(url, "https://www.youtube.com/live/", false, 2, null) || StringsJVM.m8988K(url, "https://m.youtube.com/live/", false, 2, null)) ? f41828a.m39989b(url, "live") : null;
        }
        return (strM39989b == null || (strM9037Y0 = Strings2.m9037Y0(strM39989b, "&", null, 2, null)) == null || (strM9037Y1 = Strings2.m9037Y0(strM9037Y0, CallerData.f14938NA, null, 2, null)) == null) ? b.a.f41829a : new b.Success(strM9037Y1, TimeCodeParser.f41826a.m39986a(uri.getQueryParameter("t")));
    }
}
