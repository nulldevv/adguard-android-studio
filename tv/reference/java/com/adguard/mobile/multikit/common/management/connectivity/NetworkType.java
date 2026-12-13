package com.adguard.mobile.multikit.common.management.connectivity;

import p016B6.InterfaceC0107a;
import p444t4.Countable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: NetworkType.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "", "Lt4/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "None", "WiFi", "Cellular", "Any", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum NetworkType implements Countable {
    None(0),
    WiFi(1),
    Cellular(2),
    Any(3);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: NetworkType.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType$Companion;", "Lt4/e$a;", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion extends Countable.a<NetworkType> {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.management.connectivity.NetworkType$Companion$a */
        /* JADX INFO: compiled from: NetworkType.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C4194a extends FunctionReferenceImpl implements InterfaceC0107a<NetworkType[]> {

            /* JADX INFO: renamed from: e */
            public static final C4194a f10722e = new C4194a();

            public C4194a() {
                super(0, NetworkType.class, "values", "values()[Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", 0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public final NetworkType[] invoke() {
                return NetworkType.values();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C4194a.f10722e);
        }
    }

    NetworkType(int i9) {
        this.code = i9;
    }

    public static EnumEntries<NetworkType> getEntries() {
        return $ENTRIES;
    }

    @Override // p444t4.Countable
    public int getCode() {
        return this.code;
    }
}
