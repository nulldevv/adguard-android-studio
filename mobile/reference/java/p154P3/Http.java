package p154P3;

import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.StringsJVM;
import p548z3.CountingInputStream;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: P3.l, reason: use source file name */
/* JADX INFO: compiled from: Http.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bg\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m34209d2 = {"LP3/l;", "", "a", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface Http {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f8297a;

    /* JADX INFO: renamed from: P3.l$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Http.kt */
    @Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"LP3/l$a;", "", "<init>", "()V", "LP3/l$b;", "listener", "Le7/E;", "a", "(LP3/l$b;)V", "Ljava/net/URL;", "url", "Lz3/a;", "inputStream", "", "postDataLength", "c", "(Ljava/net/URL;Lz3/a;J)V", "LC3/n;", "b", "LC3/n;", "()LC3/n;", "LOG", "Ljava/util/ArrayList;", "Ljava/util/ArrayList;", "dataUsageListeners", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f8297a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Logger2 LOG = LoggerFactory.f756a.m1215b(Reflection.m34216b(Http.class));

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final ArrayList<b> dataUsageListeners = new ArrayList<>();

        /* JADX INFO: renamed from: a */
        public final void m9579a(b listener) {
            Intrinsics3.m34267g(listener, "listener");
            dataUsageListeners.add(listener);
        }

        /* JADX INFO: renamed from: b */
        public final Logger2 m9580b() {
            return LOG;
        }

        /* JADX INFO: renamed from: c */
        public final void m9581c(URL url, CountingInputStream inputStream, long postDataLength) {
            Intrinsics3.m34267g(url, "url");
            Intrinsics3.m34267g(inputStream, "inputStream");
            try {
                ArrayList<b> arrayList = dataUsageListeners;
                if (arrayList.isEmpty()) {
                    return;
                }
                long j10 = postDataLength + ((long) 400);
                String protocol = url.getProtocol();
                Intrinsics3.m34266f(protocol, "getProtocol(...)");
                if (StringsJVM.m8988K(protocol, "https", false, 2, null)) {
                    j10 += 4000;
                }
                long count = j10 + inputStream.getCount();
                Iterator<b> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().mo9582a(url, count);
                }
            } catch (Exception e10) {
                LOG.warn("Cannot report data usage\n", e10);
            }
        }
    }

    /* JADX INFO: renamed from: P3.l$b */
    /* JADX INFO: compiled from: Http.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LP3/l$b;", "", "Ljava/net/URL;", "url", "", "bytesTransmitted", "Le7/E;", "a", "(Ljava/net/URL;J)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo9582a(URL url, long bytesTransmitted);
    }
}
