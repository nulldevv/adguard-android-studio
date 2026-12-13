package p156R2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import java.util.Map;
import p003A2.CharSequenceExtensions;
import p488x8.Message4;
import p488x8.Name3;
import p488x8.Record;
import p488x8.SimpleResolver;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: R2.a, reason: use source file name */
/* JADX INFO: compiled from: Fallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0007J!\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m19802d2 = {"LR2/a;", "", "<init>", "()V", "", "host", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/lang/String;", "c", Action.NAME_ATTRIBUTE, "", "reqType", "Lx8/X;", "e", "(Ljava/lang/String;I)Lx8/X;", "", "a", "Ljava/util/Map;", "cache", "b", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Fallback {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    public static final Logger2 f5055c = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Fallback.class));

    /* JADX INFO: renamed from: d */
    public static volatile Fallback f5056d;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<String, String> cache;

    /* JADX INFO: renamed from: R2.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Fallback.kt */
    @Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"LR2/a$a;", "", "<init>", "()V", "LR2/a;", "a", "()LR2/a;", "", "DEFAULT_TIMEOUT_IN_SECONDS", "I", "", "DEFAULT_UPSTREAM", "Ljava/lang/String;", "INSTANCE", "LR2/a;", "LF2/n;", "LOG", "LF2/n;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Fallback m5727a() {
            Fallback fallback = Fallback.f5056d;
            if (fallback == null) {
                synchronized (this) {
                    fallback = Fallback.f5056d;
                    if (fallback == null) {
                        fallback = new Fallback(null);
                        Fallback.f5056d = fallback;
                    }
                }
            }
            return fallback;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ Fallback(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: c */
    public final String m5724c(String host) {
        Record[] recordArrM25888f;
        Record record;
        try {
            Message4 message4M5726e = m5726e(host, 16);
            String strM26086w = (message4M5726e == null || (recordArrM25888f = message4M5726e.m25888f(1)) == null || (record = recordArrM25888f[0]) == null) ? null : record.m26086w();
            if (strM26086w == null) {
                return null;
            }
            return "https://" + CharSequenceExtensions.m83f(strM26086w, "\"", "\"");
        } catch (Exception e9) {
            f5055c.warn("Failed to resolve fallback host with " + host, e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m5725d(String host) {
        Intrinsics.m19859f(host, "host");
        String str = this.cache.get(host);
        if (str != null) {
            return str;
        }
        String strM5724c = m5724c(host);
        if (strM5724c == null) {
            return null;
        }
        this.cache.put(host, strM5724c);
        return strM5724c;
    }

    /* JADX INFO: renamed from: e */
    public final Message4 m5726e(String name, int reqType) {
        SimpleResolver simpleResolver = new SimpleResolver("8.8.8.8");
        simpleResolver.mo25843a(4);
        return simpleResolver.mo25844b(Message4.m25881k(Record.m26071t(new Name3(name), reqType, 1)));
    }

    public Fallback() {
        this.cache = new HashMap();
    }
}
