package p043E2;

import android.webkit.URLUtil;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p528x3.CharSequenceExtensions3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E2.a, reason: use source file name */
/* JADX INFO: compiled from: FileNameExtractor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, m34209d2 = {"LE2/a;", "", "<init>", "()V", "", "url", "contentDisposition", "mimetype", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "c", "(Ljava/lang/String;)Ljava/lang/String;", "", "maxBytes", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;I)Ljava/lang/String;", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FileNameExtractor {

    /* JADX INFO: renamed from: a */
    public static final FileNameExtractor f1805a = new FileNameExtractor();

    /* JADX INFO: renamed from: a */
    public final String m2860a(String url, String contentDisposition, String mimetype) {
        Object next;
        String strGuessFileName;
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(contentDisposition, "contentDisposition");
        Intrinsics3.m34267g(mimetype, "mimetype");
        Iterator it = CharSequenceExtensions3.m39811e(contentDisposition, ";", false, 2, null).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsJVM.m8988K((String) next, "filename*=", false, 2, null));
        String str = (String) next;
        if (str == null || (strGuessFileName = m2861b(str)) == null) {
            strGuessFileName = URLUtil.guessFileName(url, contentDisposition, mimetype);
        }
        if (strGuessFileName != null) {
            return m2862c(strGuessFileName);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final String m2861b(String str) {
        String strM9065s0 = Strings2.m9065s0(str, "filename*=");
        int iM9044c0 = Strings2.m9044c0(strM9065s0, "''", 0, false, 6, null);
        if (iM9044c0 == -1) {
            return null;
        }
        try {
            String strSubstring = strM9065s0.substring(0, iM9044c0);
            Intrinsics3.m34266f(strSubstring, "substring(...)");
            String strSubstring2 = strM9065s0.substring(iM9044c0 + 2);
            Intrinsics3.m34266f(strSubstring2, "substring(...)");
            return URLDecoder.decode(strSubstring2, strSubstring);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m2862c(String str) {
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics3.m34266f(UTF_8, "UTF_8");
        byte[] bytes = str.getBytes(UTF_8);
        Intrinsics3.m34266f(bytes, "getBytes(...)");
        if (bytes.length <= 255) {
            return str;
        }
        int iM9052g0 = Strings2.m9052g0(str, CoreConstants.DOT, 0, false, 6, null);
        if (iM9052g0 == -1) {
            return m2863d(str, 255);
        }
        String strSubstring = str.substring(iM9052g0);
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        Intrinsics3.m34266f(UTF_8, "UTF_8");
        byte[] bytes2 = strSubstring.getBytes(UTF_8);
        Intrinsics3.m34266f(bytes2, "getBytes(...)");
        int length = bytes2.length;
        if (length >= 255) {
            return m2863d(str, 255);
        }
        String strSubstring2 = str.substring(0, iM9052g0);
        Intrinsics3.m34266f(strSubstring2, "substring(...)");
        return m2863d(strSubstring2, 255 - length) + strSubstring;
    }

    /* JADX INFO: renamed from: d */
    public final String m2863d(String str, int i10) {
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics3.m34266f(UTF_8, "UTF_8");
        byte[] bytes = str.getBytes(UTF_8);
        Intrinsics3.m34266f(bytes, "getBytes(...)");
        if (bytes.length <= i10) {
            return str;
        }
        while (i10 > 0 && (bytes[i10] & 192) == 128) {
            i10--;
        }
        Charset UTF_9 = StandardCharsets.UTF_8;
        Intrinsics3.m34266f(UTF_9, "UTF_8");
        return new String(bytes, 0, i10, UTF_9);
    }
}
