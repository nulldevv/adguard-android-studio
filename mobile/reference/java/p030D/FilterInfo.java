package p030D;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.proxy.FilterlistProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p139N8.Strings2;
import p323e7.Tuples;
import p530x5.Urlizer;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D.a, reason: use source file name */
/* JADX INFO: compiled from: FilterInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 \u00152\u00020\u0001:\u0002\f\u000fB!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u000eR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000e\"\u0004\b\u0015\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0013R\"\u0010\u001d\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\r\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0013R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000e¨\u0006\u001f"}, m34209d2 = {"LD/a;", "", "Lcom/adguard/corelibs/proxy/FilterlistProcessor$Metadata;", "meta", "", "content", "url", "<init>", "(Lcom/adguard/corelibs/proxy/FilterlistProcessor$Metadata;Ljava/lang/String;Ljava/lang/String;)V", "LD/a$b;", "f", "(Ljava/lang/String;)LD/a$b;", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", DateTokenConverter.CONVERTER_KEY, "c", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)V", "title", "g", "description", "e", "getHomepage", "h", "homepage", "getVersion", "j", "version", "validSubscriptionUrlOrNull", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilterInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String content;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String url;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String description;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String homepage;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String version;

    /* JADX INFO: renamed from: D.a$b, reason: from toString */
    /* JADX INFO: compiled from: FilterInfo.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, m34209d2 = {"LD/a$b;", "", "", "title", "description", "homepage", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ParsedMeta {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String description;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String homepage;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String version;

        public ParsedMeta(String str, String str2, String str3, String str4) {
            this.title = str;
            this.description = str2;
            this.homepage = str3;
            this.version = str4;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getHomepage() {
            return this.homepage;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParsedMeta)) {
                return false;
            }
            ParsedMeta parsedMeta = (ParsedMeta) other;
            return Intrinsics3.m34262b(this.title, parsedMeta.title) && Intrinsics3.m34262b(this.description, parsedMeta.description) && Intrinsics3.m34262b(this.homepage, parsedMeta.homepage) && Intrinsics3.m34262b(this.version, parsedMeta.version);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.description;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.homepage;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.version;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            return "ParsedMeta(title=" + this.title + ", description=" + this.description + ", homepage=" + this.homepage + ", version=" + this.version + ")";
        }
    }

    public FilterInfo(FilterlistProcessor.Metadata metadata, String content, String url) {
        String title;
        String description;
        String homepage;
        String version;
        Intrinsics3.m34267g(content, "content");
        Intrinsics3.m34267g(url, "url");
        this.content = content;
        this.url = url;
        this.title = "";
        this.description = "";
        this.homepage = "";
        this.version = "";
        ParsedMeta parsedMetaM1489f = m1489f(content);
        if ((metadata == null || (title = metadata.title) == null) && (title = parsedMetaM1489f.getTitle()) == null) {
            title = "";
        }
        this.title = title;
        if ((metadata == null || (description = metadata.description) == null) && (description = parsedMetaM1489f.getDescription()) == null) {
            description = "";
        }
        this.description = description;
        if ((metadata == null || (homepage = metadata.homepage) == null) && (homepage = parsedMetaM1489f.getHomepage()) == null) {
            homepage = "";
        }
        this.homepage = homepage;
        this.version = ((metadata == null || (version = metadata.version) == null) && (version = parsedMetaM1489f.getVersion()) == null) ? "" : version;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: e */
    public final String m1488e() {
        if (Urlizer.f41809a.m39970h(this.url)) {
            return null;
        }
        return this.url;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: f */
    public final ParsedMeta m1489f(String content) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listM9002D0 = Strings2.m9002D0(content, new String[]{"\n", "\r\n", "\r"}, false, 20, 2, null);
        ArrayList<Tuples> arrayList = new ArrayList();
        Iterator it = listM9002D0.iterator();
        while (it.hasNext()) {
            List listM9001C0 = Strings2.m9001C0((String) it.next(), new char[]{CoreConstants.COLON_CHAR}, false, 2, 2, null);
            Tuples tuples = listM9001C0.size() != 2 ? null : new Tuples(Strings2.m9045c1((String) listM9001C0.get(0)).toString(), Strings2.m9045c1((String) listM9001C0.get(1)).toString());
            if (tuples != null) {
                arrayList.add(tuples);
            }
        }
        for (Tuples tuples2 : arrayList) {
            String str = (String) tuples2.m27664a();
            String str2 = (String) tuples2.m27665b();
            switch (str.hashCode()) {
                case -1859805255:
                    if (str.equals("! Version")) {
                        linkedHashMap.put("version", str2);
                    } else {
                        continue;
                    }
                    break;
                case -1313362339:
                    if (str.equals("! Description")) {
                        linkedHashMap.put("description", str2);
                    } else {
                        continue;
                    }
                    break;
                case -319706835:
                    if (str.equals("! Homepage")) {
                        linkedHashMap.put("homepage", str2);
                    } else {
                        continue;
                    }
                    break;
                case 219801977:
                    if (str.equals("! Title")) {
                        break;
                    }
                    break;
                case 1033993352:
                    if (str.equals("# Name")) {
                        break;
                    }
                    break;
                case 1994809339:
                    if (str.equals("# Title")) {
                        break;
                    }
                    break;
                default:
                    continue;
            }
            linkedHashMap.put("title", str2);
        }
        return new ParsedMeta((String) linkedHashMap.get("title"), (String) linkedHashMap.get("description"), (String) linkedHashMap.get("homepage"), (String) linkedHashMap.get("version"));
    }

    /* JADX INFO: renamed from: g */
    public final void m1490g(String str) {
        Intrinsics3.m34267g(str, "<set-?>");
        this.description = str;
    }

    /* JADX INFO: renamed from: h */
    public final void m1491h(String str) {
        Intrinsics3.m34267g(str, "<set-?>");
        this.homepage = str;
    }

    /* JADX INFO: renamed from: i */
    public final void m1492i(String str) {
        Intrinsics3.m34267g(str, "<set-?>");
        this.title = str;
    }

    /* JADX INFO: renamed from: j */
    public final void m1493j(String str) {
        Intrinsics3.m34267g(str, "<set-?>");
        this.version = str;
    }
}
