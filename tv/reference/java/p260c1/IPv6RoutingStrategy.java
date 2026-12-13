package p260c1;

import p376m6.NoWhenBranchMatchedException;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: c1.g, reason: use source file name */
/* JADX INFO: compiled from: IPv6RoutingStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m19802d2 = {"Lc1/g;", "", "<init>", "(Ljava/lang/String;I)V", "", "getExplanation", "()Ljava/lang/String;", "explanation", "DisableRouting", "DoNothing", "RouteUsingTransparentProxy", "RouteUsingNatTable", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum IPv6RoutingStrategy {
    DisableRouting,
    DoNothing,
    RouteUsingTransparentProxy,
    RouteUsingNatTable;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: c1.g$a */
    /* JADX INFO: compiled from: IPv6RoutingStrategy.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f8464a;

        static {
            int[] iArr = new int[IPv6RoutingStrategy.values().length];
            try {
                iArr[IPv6RoutingStrategy.DisableRouting.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IPv6RoutingStrategy.DoNothing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IPv6RoutingStrategy.RouteUsingTransparentProxy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IPv6RoutingStrategy.RouteUsingNatTable.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f8464a = iArr;
        }
    }

    public static EnumEntries<IPv6RoutingStrategy> getEntries() {
        return $ENTRIES;
    }

    public final String getExplanation() {
        int i9 = a.f8464a[ordinal()];
        if (i9 == 1) {
            return "Disable routing";
        }
        if (i9 == 2) {
            return "Do nothing";
        }
        if (i9 == 3) {
            return "Route using transparent proxy";
        }
        if (i9 == 4) {
            return "Route using a nat table";
        }
        throw new NoWhenBranchMatchedException();
    }
}
