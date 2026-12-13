package p072I;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p005A4.Icon;
import p174T2.HttpClient;
import p402p2.Threading;
import p444t4.MemCache;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I.a, reason: use source file name */
/* JADX INFO: compiled from: IconsProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00162\u00020\u0001:\u0001\u000eB3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"LI/a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lt4/n;", "", "LA4/b;", "iconCache", "LT2/a;", "httpClient", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Lt4/n;LT2/a;Lp2/M;)V", "a", "Landroid/content/Context;", "b", "Lt4/n;", "c", "LT2/a;", DateTokenConverter.CONVERTER_KEY, "Lp2/M;", "e", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class IconsProvider {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f1975f = LoggerFactory.f1319a.m1582b(Reflection.m19809b(IconsProvider.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MemCache<String, Icon> iconCache;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Threading threading;

    public IconsProvider(Context context, MemCache<String, Icon> iconCache, HttpClient httpClient, Threading threading) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(iconCache, "iconCache");
        Intrinsics.m19859f(httpClient, "httpClient");
        Intrinsics.m19859f(threading, "threading");
        this.context = context;
        this.iconCache = iconCache;
        this.httpClient = httpClient;
        this.threading = threading;
    }
}
