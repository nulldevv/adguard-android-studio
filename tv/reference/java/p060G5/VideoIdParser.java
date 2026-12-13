package p060G5;

import android.net.Uri;
import android.webkit.URLUtil;
import android.webkit.WebView;
import androidx.core.net.MailTo;
import ch.qos.logback.classic.spi.CallerData;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G5.g, reason: use source file name */
/* JADX INFO: compiled from: VideoIdParser.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"LG5/g;", "", "<init>", "()V", "", "url", "Landroid/webkit/WebView$HitTestResult;", "hitResult", "LG5/g$b;", "c", "(Ljava/lang/String;Landroid/webkit/WebView$HitTestResult;)LG5/g$b;", "LG5/g$a;", "a", "(Ljava/lang/String;)LG5/g$a;", "type", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class VideoIdParser {

    /* JADX INFO: renamed from: a */
    public static final VideoIdParser f1501a = new VideoIdParser();

    /* JADX INFO: renamed from: G5.g$a */
    /* JADX INFO: compiled from: VideoIdParser.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m19802d2 = {"LG5/g$a;", "", "<init>", "(Ljava/lang/String;I)V", "CopyToClipboard", "OpenInBrowser", "ChooserIntent", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum a {
        CopyToClipboard,
        OpenInBrowser,
        ChooserIntent;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: G5.g$b */
    /* JADX INFO: compiled from: VideoIdParser.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m19802d2 = {"LG5/g$b;", "", "a", "b", "c", "LG5/g$b$a;", "LG5/g$b$b;", "LG5/g$b$c;", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: G5.g$b$a */
        /* JADX INFO: compiled from: VideoIdParser.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LG5/g$b$a;", "LG5/g$b;", "<init>", "()V", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a implements b {

            /* JADX INFO: renamed from: a */
            public static final a f1502a = new a();
        }

        /* JADX INFO: renamed from: G5.g$b$b, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: VideoIdParser.kt */
        @Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"LG5/g$b$b;", "LG5/g$b;", "", "url", "LG5/g$a;", "linkType", "<init>", "(Ljava/lang/String;LG5/g$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "LG5/g$a;", "()LG5/g$a;", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class Redirect implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String url;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final a linkType;

            public Redirect(String url, a linkType) {
                Intrinsics.m19859f(url, "url");
                Intrinsics.m19859f(linkType, "linkType");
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
                return Intrinsics.m19854a(this.url, redirect.url) && this.linkType == redirect.linkType;
            }

            public int hashCode() {
                return (this.url.hashCode() * 31) + this.linkType.hashCode();
            }

            public String toString() {
                return "Redirect(url=" + this.url + ", linkType=" + this.linkType + ")";
            }
        }

        /* JADX INFO: renamed from: G5.g$b$c, reason: from toString */
        /* JADX INFO: compiled from: VideoIdParser.kt */
        @Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"LG5/g$b$c;", "LG5/g$b;", "", "id", "", "timeCode", "<init>", "(Ljava/lang/String;F)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "F", "()F", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class Success implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String id;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final float timeCode;

            public Success(String id, float f9) {
                Intrinsics.m19859f(id, "id");
                this.id = id;
                this.timeCode = f9;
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
                return Intrinsics.m19854a(this.id, success.id) && Float.compare(this.timeCode, success.timeCode) == 0;
            }

            public int hashCode() {
                return (this.id.hashCode() * 31) + Float.hashCode(this.timeCode);
            }

            public String toString() {
                return "Success(id=" + this.id + ", timeCode=" + this.timeCode + ")";
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m1756a(String url) {
        return Strings2.m7164P(url, "?si=", false, 2, null) ? a.ChooserIntent : a.CopyToClipboard;
    }

    /* JADX INFO: renamed from: b */
    public final String m1757b(String url, String type) {
        Pattern patternCompile = Pattern.compile("(?<=" + Pattern.quote(type) + "/)[^?&/]+");
        Intrinsics.m19858e(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(url);
        Intrinsics.m19858e(matcher, "matcher(...)");
        if (matcher.find()) {
            return matcher.group(0);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX INFO: renamed from: c */
    public final b m1758c(String url, WebView.HitTestResult hitResult) {
        String extra;
        String strM1757b;
        String strM7183Y0;
        String strM7183Y1;
        if (url == null) {
            return b.a.f1502a;
        }
        Uri uri = Uri.parse(url);
        if (!uri.isHierarchical() || Strings2.m7164P(url, MailTo.MAILTO_SCHEME, false, 2, null)) {
            return new b.Redirect(url, a.OpenInBrowser);
        }
        if (Intrinsics.m19854a(uri.getQueryParameter("source_ve_path"), "NzY3NTg")) {
            return new b.Redirect(url, a.OpenInBrowser);
        }
        if (Intrinsics.m19854a(uri.getQueryParameter("source_ve_path"), "MjM4NTE")) {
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
        if (extra != null && !Intrinsics.m19854a(Uri.parse(extra).getQueryParameter("feature"), "endscreen") && (Strings2.m7164P(url, extra, false, 2, null) || (Strings2.m7164P(extra, "/watch?v=", false, 2, null) && Strings2.m7164P(url, "shorts", false, 2, null) && Intrinsics.m19854a(f1501a.m1757b(url, "shorts"), uri.getQueryParameter("v"))))) {
            return new b.Redirect(url, a.OpenInBrowser);
        }
        if (Strings2.m7164P(url, "twitter.com", false, 2, null) || Strings2.m7164P(url, "facebook.com", false, 2, null) || Strings2.m7164P(url, "report_playback", false, 2, null) || Strings2.m7164P(url, "channel", false, 2, null) || Strings2.m7164P(url, "wa.me", false, 2, null) || Strings2.m7164P(url, "sharer.kakao.com", false, 2, null) || Strings2.m7164P(url, "feature=emb_logo", false, 2, null)) {
            return new b.Redirect(url, a.OpenInBrowser);
        }
        if (Strings2.m7164P(url, "feature=emb_share", false, 2, null)) {
            return new b.Redirect(url, f1501a.m1756a(url));
        }
        if (StringsJVM.m7134K(url, "https://youtube.com/watch?v=", false, 2, null)) {
            strM1757b = url.substring(28);
            Intrinsics.m19858e(strM1757b, "substring(...)");
        } else if (StringsJVM.m7134K(url, "https://www.youtube.com/watch?v=", false, 2, null)) {
            strM1757b = url.substring(32);
            Intrinsics.m19858e(strM1757b, "substring(...)");
        } else if (StringsJVM.m7134K(url, "https://m.youtube.com/watch?v=", false, 2, null)) {
            strM1757b = url.substring(30);
            Intrinsics.m19858e(strM1757b, "substring(...)");
        } else if (StringsJVM.m7134K(url, "https://youtu.be/", false, 2, null)) {
            strM1757b = Strings2.m7183Y0(Strings2.m7211s0(url, "https://youtu.be/"), CallerData.f8635NA, null, 2, null);
        } else if (StringsJVM.m7134K(url, "https://youtube.com/shorts/", false, 2, null) || StringsJVM.m7134K(url, "https://www.youtube.com/shorts/", false, 2, null) || StringsJVM.m7134K(url, "https://m.youtube.com/shorts/", false, 2, null)) {
            strM1757b = f1501a.m1757b(url, "shorts");
        } else {
            strM1757b = (StringsJVM.m7134K(url, "https://youtube.com/live/", false, 2, null) || StringsJVM.m7134K(url, "https://www.youtube.com/live/", false, 2, null) || StringsJVM.m7134K(url, "https://m.youtube.com/live/", false, 2, null)) ? f1501a.m1757b(url, "live") : null;
        }
        return (strM1757b == null || (strM7183Y0 = Strings2.m7183Y0(strM1757b, "&", null, 2, null)) == null || (strM7183Y1 = Strings2.m7183Y0(strM7183Y0, CallerData.f8635NA, null, 2, null)) == null) ? b.a.f1502a : new b.Success(strM7183Y1, TimeCodeParser.f1499a.m1755a(uri.getQueryParameter("t")));
    }
}
