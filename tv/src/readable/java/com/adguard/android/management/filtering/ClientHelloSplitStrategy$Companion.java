package com.adguard.android.management.filtering;

import com.adguard.corelibs.proxy.SplitStrategy;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;
import m6.l;
import t4.e$a;

/** ClientHelloSplitStrategy.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u00020\u0002*\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u00020\u0005*\u00020\u0002\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"},
    d2 = {"Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy$Companion;", "Lt4/e$a;", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "<init>", "()V", "Lcom/adguard/corelibs/proxy/SplitStrategy;", "toClientHelloSplitStrategy", "(Lcom/adguard/corelibs/proxy/SplitStrategy;)Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "toSplitStrategy", "(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)Lcom/adguard/corelibs/proxy/SplitStrategy;", "base_tvRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class ClientHelloSplitStrategy$Companion extends e$a {
    private ClientHelloSplitStrategy$Companion() {
        super(com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion$a.e);
    }

    public ClientHelloSplitStrategy$Companion(h value) {
        this();
    }

    public final ClientHelloSplitStrategy toClientHelloSplitStrategy(SplitStrategy splitStrategy) {
        p.f(splitStrategy, "<this>");
        ClientHelloSplitStrategy clientHelloSplitStrategy;
        switch (ClientHelloSplitStrategy$Companion$b.a[splitStrategy.ordinal()]) {
            case 1:
                clientHelloSplitStrategy = ClientHelloSplitStrategy.TcpFixed;
                break;
            case 2:
                clientHelloSplitStrategy = ClientHelloSplitStrategy.Fixed;
                break;
            case 3:
                clientHelloSplitStrategy = ClientHelloSplitStrategy.SniStart;
                break;
            case 4:
                clientHelloSplitStrategy = ClientHelloSplitStrategy.SniEnd;
                break;
            case 5:
                clientHelloSplitStrategy = ClientHelloSplitStrategy.SniMiddle;
                break;
            case 6:
                clientHelloSplitStrategy = ClientHelloSplitStrategy.SniRandom;
                break;
            default:
                throw new l();
        }

        return clientHelloSplitStrategy;
    }

    public final SplitStrategy toSplitStrategy(ClientHelloSplitStrategy clientHelloSplitStrategy) {
        p.f(clientHelloSplitStrategy, "<this>");
        SplitStrategy splitStrategy;
        switch (ClientHelloSplitStrategy$Companion$b.b[clientHelloSplitStrategy.ordinal()]) {
            case 1:
                splitStrategy = SplitStrategy.TCP_FIXED;
                break;
            case 2:
                splitStrategy = SplitStrategy.FIXED;
                break;
            case 3:
                splitStrategy = SplitStrategy.SNI_START;
                break;
            case 4:
                splitStrategy = SplitStrategy.SNI_END;
                break;
            case 5:
                splitStrategy = SplitStrategy.SNI_MIDDLE;
                break;
            case 6:
                splitStrategy = SplitStrategy.SNI_RANDOM;
                break;
            default:
                throw new l();
        }

        return splitStrategy;
    }
}
