package p144O3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p501u9.Message4;
import p501u9.Name3;
import p501u9.Record;
import p501u9.SimpleResolver;
import p528x3.CharSequenceExtensions3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: O3.a, reason: use source file name */
/* JADX INFO: compiled from: Fallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0007J!\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m34209d2 = {"LO3/a;", "", "<init>", "()V", "", "host", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/lang/String;", "c", Action.NAME_ATTRIBUTE, "", "reqType", "Lu9/X;", "e", "(Ljava/lang/String;I)Lu9/X;", "", "a", "Ljava/util/Map;", "cache", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Fallback {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    public static final Logger2 f7746c = LoggerFactory.f756a.m1215b(Reflection.m34216b(Fallback.class));

    /* JADX INFO: renamed from: d */
    public static volatile Fallback f7747d;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<String, String> cache;

    /* JADX INFO: renamed from: O3.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Fallback.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"LO3/a$a;", "", "<init>", "()V", "LO3/a;", "a", "()LO3/a;", "", "DEFAULT_TIMEOUT_IN_SECONDS", "I", "", "DEFAULT_UPSTREAM", "Ljava/lang/String;", "INSTANCE", "LO3/a;", "LC3/n;", "LOG", "LC3/n;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Fallback m9187a() {
            Fallback fallback = Fallback.f7747d;
            if (fallback == null) {
                synchronized (this) {
                    fallback = Fallback.f7747d;
                    if (fallback == null) {
                        fallback = new Fallback(null);
                        Fallback.f7747d = fallback;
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
    public final String m9184c(String host) {
        Record[] recordArrM38576f;
        Record record;
        try {
            Message4 message4M9186e = m9186e(host, 16);
            String strM38774w = (message4M9186e == null || (recordArrM38576f = message4M9186e.m38576f(1)) == null || (record = recordArrM38576f[0]) == null) ? null : record.m38774w();
            if (strM38774w == null) {
                return null;
            }
            return "https://" + CharSequenceExtensions3.m39812f(strM38774w, "\"", "\"");
        } catch (Exception e10) {
            f7746c.warn("Failed to resolve fallback host with " + host, e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m9185d(String host) {
        Intrinsics3.m34267g(host, "host");
        String str = this.cache.get(host);
        if (str != null) {
            return str;
        }
        String strM9184c = m9184c(host);
        if (strM9184c == null) {
            return null;
        }
        this.cache.put(host, strM9184c);
        return strM9184c;
    }

    /* JADX INFO: renamed from: e */
    public final Message4 m9186e(String name, int reqType) {
        SimpleResolver simpleResolver = new SimpleResolver("8.8.8.8");
        simpleResolver.mo38531a(4);
        return simpleResolver.mo38534d(Message4.m38569k(Record.m38759t(new Name3(name), reqType, 1)));
    }

    public Fallback() {
        this.cache = new HashMap();
    }
}
