package p534y;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p139N8.Strings2;
import p323e7.Tuples;
import p323e7.Unit;
import p530x5.Urlizer;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y.b, reason: use source file name */
/* JADX INFO: compiled from: DnsFilterInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \"2\u00020\u0001:\u0001\u000bB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\f\u001a\u0004\b\u000f\u0010\rR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u0012R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u0012R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u0012R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u0018\u0010\u0012R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0013\u0010!\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r¨\u0006#"}, m34209d2 = {"Ly/b;", "", "", "content", "url", "title", "description", "version", "homepage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", DateTokenConverter.CONVERTER_KEY, "c", "f", "(Ljava/lang/String;)V", "getHomepage", "setHomepage", "e", "getVersion", "setVersion", "setDescription", "", "g", "I", "getCount", "()I", "setCount", "(I)V", "count", "validSubscriptionUrlOrNull", "h", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsFilterInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String content;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String url;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String homepage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String version;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String description;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int count;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public DnsFilterInfo(String content, String url, String str, String str2, String str3, String str4) {
        Intrinsics3.m34267g(content, "content");
        Intrinsics3.m34267g(url, "url");
        this.content = content;
        this.url = url;
        String str5 = "";
        this.title = "";
        this.homepage = "";
        this.version = "";
        this.description = "";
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
        String str6 = "";
        String str7 = str6;
        String str8 = str7;
        for (Tuples tuples2 : arrayList) {
            String str9 = (String) tuples2.m27664a();
            String str10 = (String) tuples2.m27665b();
            switch (str9.hashCode()) {
                case -1859805255:
                    if (str9.equals("! Version")) {
                        str6 = str10;
                    }
                    break;
                case -1313362339:
                    if (str9.equals("! Description")) {
                        str8 = str10;
                    }
                    break;
                case -319706835:
                    if (str9.equals("! Homepage")) {
                        str7 = str10;
                    }
                    break;
                case 219801977:
                    if (str9.equals("! Title")) {
                        str5 = str10;
                    }
                    break;
            }
        }
        Unit unit = Unit.f31232a;
        String str11 = this.content;
        int i10 = 0;
        for (int i11 = 0; i11 < str11.length(); i11++) {
            if (str11.charAt(i11) == '\n') {
                i10++;
            }
        }
        this.count = i10;
        this.title = str != null ? str : str5;
        this.version = str3 != null ? str3 : str6;
        this.homepage = str4 != null ? str4 : str7;
        this.description = str2 != null ? str2 : str8;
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
    public final String m40021e() {
        if (Urlizer.f41809a.m39970h(this.url)) {
            return null;
        }
        return this.url;
    }

    /* JADX INFO: renamed from: f */
    public final void m40022f(String str) {
        Intrinsics3.m34267g(str, "<set-?>");
        this.title = str;
    }
}
