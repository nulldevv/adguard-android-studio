package p174R3;

import java.net.URL;
import java.util.concurrent.CopyOnWriteArrayList;
import p154P3.Http;
import p164Q3.HttpDataUsage;
import p164Q3.HttpDataUsage2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: R3.b, reason: use source file name */
/* JADX INFO: compiled from: LegacyHttpDataUsageMonitor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\f"}, m34209d2 = {"LR3/b;", "LQ3/d;", "<init>", "()V", "LQ3/c;", "listener", "Le7/E;", "a", "(LQ3/c;)V", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "listeners", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LegacyHttpDataUsageMonitor implements HttpDataUsage2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CopyOnWriteArrayList<HttpDataUsage> listeners = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: R3.b$a */
    /* JADX INFO: compiled from: LegacyHttpDataUsageMonitor.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"R3/b$a", "LP3/l$b;", "Ljava/net/URL;", "url", "", "bytesTransmitted", "Le7/E;", "a", "(Ljava/net/URL;J)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a implements Http.b {
        public a() {
        }

        @Override // p154P3.Http.b
        /* JADX INFO: renamed from: a */
        public void mo9582a(URL url, long bytesTransmitted) {
            Intrinsics3.m34267g(url, "url");
            for (HttpDataUsage httpDataUsage : LegacyHttpDataUsageMonitor.this.listeners) {
                String string = url.toString();
                Intrinsics3.m34266f(string, "toString(...)");
                httpDataUsage.mo10172a(string, bytesTransmitted);
            }
        }
    }

    public LegacyHttpDataUsageMonitor() {
        Http.INSTANCE.m9579a(new a());
    }

    @Override // p164Q3.HttpDataUsage2
    /* JADX INFO: renamed from: a */
    public void mo10173a(HttpDataUsage listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.listeners.addIfAbsent(listener);
    }
}
