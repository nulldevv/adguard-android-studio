package p165S2;

import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import p021C2.CountingInputStream;
import p197V7.StringsJVM;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: S2.l, reason: use source file name */
/* JADX INFO: compiled from: Http.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bg\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m19802d2 = {"LS2/l;", "", "a", "b", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface Http {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f5240a;

    /* JADX INFO: renamed from: S2.l$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Http.kt */
    @Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017¨\u0006\u0019"}, m19802d2 = {"LS2/l$a;", "", "<init>", "()V", "LS2/l$b;", "listener", "Lm6/E;", "a", "(LS2/l$b;)V", "Ljava/net/URL;", "url", "LC2/a;", "inputStream", "", "postDataLength", "c", "(Ljava/net/URL;LC2/a;J)V", "LF2/n;", "b", "LF2/n;", "()LF2/n;", "LOG", "Ljava/util/ArrayList;", "Ljava/util/ArrayList;", "dataUsageListeners", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f5240a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Logger2 LOG = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Http.class));

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final ArrayList<b> dataUsageListeners = new ArrayList<>();

        /* JADX INFO: renamed from: a */
        public final void m6013a(b listener) {
            Intrinsics.m19859f(listener, "listener");
            dataUsageListeners.add(listener);
        }

        /* JADX INFO: renamed from: b */
        public final Logger2 m6014b() {
            return LOG;
        }

        /* JADX INFO: renamed from: c */
        public final void m6015c(URL url, CountingInputStream inputStream, long postDataLength) {
            Intrinsics.m19859f(url, "url");
            Intrinsics.m19859f(inputStream, "inputStream");
            try {
                ArrayList<b> arrayList = dataUsageListeners;
                if (arrayList.isEmpty()) {
                    return;
                }
                long j9 = postDataLength + ((long) 400);
                String protocol = url.getProtocol();
                Intrinsics.m19858e(protocol, "getProtocol(...)");
                if (StringsJVM.m7134K(protocol, "https", false, 2, null)) {
                    j9 += 4000;
                }
                long count = j9 + inputStream.getCount();
                Iterator<b> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().mo6016a(url, count);
                }
            } catch (Exception e9) {
                LOG.warn("Cannot report data usage\n", e9);
            }
        }
    }

    /* JADX INFO: renamed from: S2.l$b */
    /* JADX INFO: compiled from: Http.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LS2/l$b;", "", "Ljava/net/URL;", "url", "", "bytesTransmitted", "Lm6/E;", "a", "(Ljava/net/URL;J)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo6016a(URL url, long bytesTransmitted);
    }
}
