package p309g;

import com.adguard.corelibs.proxy.userscripts.UserscriptParser;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: g.j, reason: use source file name */
/* JADX INFO: compiled from: UserscriptParserExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a7\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u0010"}, m19802d2 = {"Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;", "", "version", "updateUrl", "", "a", "(Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Boolean;", "url", "userscript", "downloadRequireResources", "oldMetaJson", "b", "(Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Ljava/lang/String;", "LF2/n;", "LF2/n;", "LOG", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class UserscriptParserExtensions {

    /* JADX INFO: renamed from: a */
    public static final Logger2 f13284a = LoggerFactory.f1319a.m1582b(Reflection.m19809b(UserscriptParser.class));

    /* JADX INFO: renamed from: a */
    public static final Boolean m15008a(UserscriptParser userscriptParser, String version, String updateUrl) {
        Intrinsics.m19859f(userscriptParser, "<this>");
        Intrinsics.m19859f(version, "version");
        Intrinsics.m19859f(updateUrl, "updateUrl");
        Logger2 logger2 = f13284a;
        try {
            return Boolean.valueOf(userscriptParser.isUpdateAvailable(version, updateUrl));
        } catch (Throwable th) {
            logger2.error("The error occurred while getting known whether update is available or not", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m15009b(UserscriptParser userscriptParser, String url, String userscript, boolean z9, String str) {
        Intrinsics.m19859f(userscriptParser, "<this>");
        Intrinsics.m19859f(url, "url");
        Intrinsics.m19859f(userscript, "userscript");
        Logger2 logger2 = f13284a;
        try {
            return userscriptParser.makeMetaJson(url, userscript, str, z9);
        } catch (Throwable th) {
            logger2.error("The error occurred while making meta json", th);
            return null;
        }
    }
}
