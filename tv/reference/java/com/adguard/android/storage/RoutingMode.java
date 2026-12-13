package com.adguard.android.storage;

import p016B6.InterfaceC0107a;
import p444t4.Countable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: RoutingMode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m19802d2 = {"Lcom/adguard/android/storage/RoutingMode;", "", "Lt4/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "LocalVpn", "ManualProxy", "AutoProxy", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum RoutingMode implements Countable {
    LocalVpn(1),
    ManualProxy(2),
    AutoProxy(3);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: RoutingMode.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Lcom/adguard/android/storage/RoutingMode$Companion;", "Lt4/e$a;", "Lcom/adguard/android/storage/RoutingMode;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion extends Countable.a<RoutingMode> {

        /* JADX INFO: renamed from: com.adguard.android.storage.RoutingMode$Companion$a */
        /* JADX INFO: compiled from: RoutingMode.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C3678a extends FunctionReferenceImpl implements InterfaceC0107a<RoutingMode[]> {

            /* JADX INFO: renamed from: e */
            public static final C3678a f9608e = new C3678a();

            public C3678a() {
                super(0, RoutingMode.class, "values", "values()[Lcom/adguard/android/storage/RoutingMode;", 0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public final RoutingMode[] invoke() {
                return RoutingMode.values();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C3678a.f9608e);
        }
    }

    RoutingMode(int i9) {
        this.code = i9;
    }

    public static EnumEntries<RoutingMode> getEntries() {
        return $ENTRIES;
    }

    @Override // p444t4.Countable
    public int getCode() {
        return this.code;
    }
}
