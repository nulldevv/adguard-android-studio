package p183U2;

import java.net.URL;
import java.util.concurrent.CopyOnWriteArrayList;
import p165S2.Http;
import p174T2.HttpDataUsage;
import p174T2.HttpDataUsage2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U2.b, reason: use source file name */
/* JADX INFO: compiled from: LegacyHttpDataUsageMonitor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\f"}, m19802d2 = {"LU2/b;", "LT2/d;", "<init>", "()V", "LT2/c;", "listener", "Lm6/E;", "a", "(LT2/c;)V", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "listeners", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LegacyHttpDataUsageMonitor implements HttpDataUsage2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CopyOnWriteArrayList<HttpDataUsage> listeners = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: U2.b$a */
    /* JADX INFO: compiled from: LegacyHttpDataUsageMonitor.kt */
    @Metadata(m19801d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"U2/b$a", "LS2/l$b;", "Ljava/net/URL;", "url", "", "bytesTransmitted", "Lm6/E;", "a", "(Ljava/net/URL;J)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a implements Http.b {
        public a() {
        }

        @Override // p165S2.Http.b
        /* JADX INFO: renamed from: a */
        public void mo6016a(URL url, long bytesTransmitted) {
            Intrinsics.m19859f(url, "url");
            for (HttpDataUsage httpDataUsage : LegacyHttpDataUsageMonitor.this.listeners) {
                String string = url.toString();
                Intrinsics.m19858e(string, "toString(...)");
                httpDataUsage.mo6235a(string, bytesTransmitted);
            }
        }
    }

    public LegacyHttpDataUsageMonitor() {
        Http.INSTANCE.m6013a(new a());
    }

    @Override // p174T2.HttpDataUsage2
    /* JADX INFO: renamed from: a */
    public void mo6236a(HttpDataUsage listener) {
        Intrinsics.m19859f(listener, "listener");
        this.listeners.addIfAbsent(listener);
    }
}
