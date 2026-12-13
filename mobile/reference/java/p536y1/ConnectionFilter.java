package p536y1;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.filter.NativeFilterRule;
import com.adguard.filter.NativeNetworkFilter;
import java.io.Closeable;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y1.b, reason: use source file name */
/* JADX INFO: compiled from: ConnectionFilter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m34209d2 = {"Ly1/b;", "Ljava/io/Closeable;", "Lcom/adguard/filter/NativeNetworkFilter;", "nativeNetworkFilter", "<init>", "(Lcom/adguard/filter/NativeNetworkFilter;)V", "", "ipAddress", "packageName", "Lcom/adguard/filter/NativeFilterRule;", "f", "(Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule;", "Le7/E;", "close", "()V", "e", "Lcom/adguard/filter/NativeNetworkFilter;", "", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "sync", "", "j", "Z", "closed", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConnectionFilter implements Closeable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final NativeNetworkFilter nativeNetworkFilter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean closed;

    /* JADX INFO: renamed from: y1.b$a */
    /* JADX INFO: compiled from: ConnectionFilter.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m34209d2 = {"Ly1/b$a;", "", "Lkotlin/Function0;", "Lcom/adguard/filter/NativeNetworkFilter;", "clone", "<init>", "(Lt7/a;)V", "Ly1/b;", "a", "()Ly1/b;", "Lt7/a;", "", "b", "Z", "consumed", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final InterfaceC10177a<NativeNetworkFilter> clone;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean consumed;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC10177a<? extends NativeNetworkFilter> clone) {
            Intrinsics3.m34267g(clone, "clone");
            this.clone = clone;
        }

        /* JADX INFO: renamed from: a */
        public final synchronized ConnectionFilter m40279a() {
            if (!(!this.consumed)) {
                throw new IllegalStateException("VPN filter factory has already been consumed".toString());
            }
            this.consumed = true;
            return new ConnectionFilter(this.clone.invoke());
        }
    }

    public ConnectionFilter(NativeNetworkFilter nativeNetworkFilter) {
        Intrinsics3.m34267g(nativeNetworkFilter, "nativeNetworkFilter");
        this.nativeNetworkFilter = nativeNetworkFilter;
        this.sync = new Object();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.sync) {
            try {
                if (!this.closed) {
                    this.closed = true;
                    this.nativeNetworkFilter.close();
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final NativeFilterRule m40278f(String ipAddress, String packageName) {
        NativeFilterRule nativeFilterRuleMatch;
        Intrinsics3.m34267g(ipAddress, "ipAddress");
        Intrinsics3.m34267g(packageName, "packageName");
        synchronized (this.sync) {
            if (!(!this.closed)) {
                throw new IllegalStateException("Network filter is already closed".toString());
            }
            nativeFilterRuleMatch = this.nativeNetworkFilter.match(ipAddress, packageName);
        }
        return nativeFilterRuleMatch;
    }
}
