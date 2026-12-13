package com.adguard.android.management.filtering;

import com.adguard.corelibs.proxy.SplitStrategy;
import p323e7.NoWhenBranchMatchedException;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: ClientHelloSplitStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m34209d2 = {"Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "", "Lx5/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "TcpFixed", "Fixed", "SniStart", "SniEnd", "SniMiddle", "SniRandom", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum ClientHelloSplitStrategy implements Countable {
    TcpFixed(0),
    Fixed(1),
    SniStart(2),
    SniEnd(3),
    SniMiddle(4),
    SniRandom(5);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ClientHelloSplitStrategy.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u00020\u0002*\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u00020\u0005*\u00020\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy$Companion;", "Lx5/e$a;", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "<init>", "()V", "Lcom/adguard/corelibs/proxy/SplitStrategy;", "toClientHelloSplitStrategy", "(Lcom/adguard/corelibs/proxy/SplitStrategy;)Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "toSplitStrategy", "(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)Lcom/adguard/corelibs/proxy/SplitStrategy;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends Countable.a<ClientHelloSplitStrategy> {

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion$a */
        /* JADX INFO: compiled from: ClientHelloSplitStrategy.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C4374a extends FunctionReferenceImpl implements InterfaceC10177a<ClientHelloSplitStrategy[]> {

            /* JADX INFO: renamed from: e */
            public static final C4374a f15536e = new C4374a();

            public C4374a() {
                super(0, ClientHelloSplitStrategy.class, "values", "values()[Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", 0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ClientHelloSplitStrategy[] invoke() {
                return ClientHelloSplitStrategy.values();
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion$b */
        /* JADX INFO: compiled from: ClientHelloSplitStrategy.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C4375b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f15537a;

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ int[] f15538b;

            static {
                int[] iArr = new int[SplitStrategy.values().length];
                try {
                    iArr[SplitStrategy.TCP_FIXED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SplitStrategy.FIXED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SplitStrategy.SNI_START.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[SplitStrategy.SNI_END.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[SplitStrategy.SNI_MIDDLE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[SplitStrategy.SNI_RANDOM.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f15537a = iArr;
                int[] iArr2 = new int[ClientHelloSplitStrategy.values().length];
                try {
                    iArr2[ClientHelloSplitStrategy.TcpFixed.ordinal()] = 1;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr2[ClientHelloSplitStrategy.Fixed.ordinal()] = 2;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr2[ClientHelloSplitStrategy.SniStart.ordinal()] = 3;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr2[ClientHelloSplitStrategy.SniEnd.ordinal()] = 4;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr2[ClientHelloSplitStrategy.SniMiddle.ordinal()] = 5;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr2[ClientHelloSplitStrategy.SniRandom.ordinal()] = 6;
                } catch (NoSuchFieldError unused12) {
                }
                f15538b = iArr2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ClientHelloSplitStrategy toClientHelloSplitStrategy(SplitStrategy splitStrategy) {
            Intrinsics3.m34267g(splitStrategy, "<this>");
            switch (C4375b.f15537a[splitStrategy.ordinal()]) {
                case 1:
                    return ClientHelloSplitStrategy.TcpFixed;
                case 2:
                    return ClientHelloSplitStrategy.Fixed;
                case 3:
                    return ClientHelloSplitStrategy.SniStart;
                case 4:
                    return ClientHelloSplitStrategy.SniEnd;
                case 5:
                    return ClientHelloSplitStrategy.SniMiddle;
                case 6:
                    return ClientHelloSplitStrategy.SniRandom;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public final SplitStrategy toSplitStrategy(ClientHelloSplitStrategy clientHelloSplitStrategy) {
            Intrinsics3.m34267g(clientHelloSplitStrategy, "<this>");
            switch (C4375b.f15538b[clientHelloSplitStrategy.ordinal()]) {
                case 1:
                    return SplitStrategy.TCP_FIXED;
                case 2:
                    return SplitStrategy.FIXED;
                case 3:
                    return SplitStrategy.SNI_START;
                case 4:
                    return SplitStrategy.SNI_END;
                case 5:
                    return SplitStrategy.SNI_MIDDLE;
                case 6:
                    return SplitStrategy.SNI_RANDOM;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        private Companion() {
            super(C4374a.f15536e);
        }
    }

    ClientHelloSplitStrategy(int i10) {
        this.code = i10;
    }

    public static EnumEntries<ClientHelloSplitStrategy> getEntries() {
        return $ENTRIES;
    }

    @Override // p530x5.Countable
    public int getCode() {
        return this.code;
    }
}
