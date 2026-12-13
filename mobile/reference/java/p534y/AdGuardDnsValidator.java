package p534y;

import com.adguard.dnslibs.proxy.DnsStamp;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p074H3.DnsValidator;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: y.a, reason: use source file name */
/* JADX INFO: compiled from: AdGuardDnsValidator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Ly/a;", "LH3/g;", "<init>", "()V", "", "upstream", "", "a", "(Ljava/lang/String;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AdGuardDnsValidator implements DnsValidator {

    /* JADX INFO: renamed from: b */
    public static final Logger2 f41842b = LoggerFactory.f756a.m1215b(Reflection.m34216b(AdGuardDnsValidator.class));

    @Override // p074H3.DnsValidator
    /* JADX INFO: renamed from: a */
    public boolean mo4404a(String upstream) {
        Intrinsics3.m34267g(upstream, "upstream");
        try {
            DnsStamp.parse(upstream);
            return true;
        } catch (Throwable unused) {
            f41842b.debug("Invalid DNS upstream format: " + upstream);
            return false;
        }
    }
}
