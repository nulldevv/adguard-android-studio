package com.adguard.android.storage;

import com.adguard.dnslibs.BuildConfig;
import p016B6.InterfaceC0107a;
import p444t4.Countable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: UpdateChannel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000ej\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m19802d2 = {"Lcom/adguard/android/storage/UpdateChannel;", "", "Lt4/e;", "", "code", "", "channelName", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "I", "getCode", "()I", "Ljava/lang/String;", "getChannelName", "()Ljava/lang/String;", "Companion", "Release", "Beta", "Nightly", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum UpdateChannel implements Countable {
    Release(0, BuildConfig.BUILD_TYPE),
    Beta(1, "beta"),
    Nightly(2, "nightly");

    private final String channelName;
    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: UpdateChannel.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Lcom/adguard/android/storage/UpdateChannel$Companion;", "Lt4/e$a;", "Lcom/adguard/android/storage/UpdateChannel;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion extends Countable.a<UpdateChannel> {

        /* JADX INFO: renamed from: com.adguard.android.storage.UpdateChannel$Companion$a */
        /* JADX INFO: compiled from: UpdateChannel.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C3682a extends FunctionReferenceImpl implements InterfaceC0107a<UpdateChannel[]> {

            /* JADX INFO: renamed from: e */
            public static final C3682a f9612e = new C3682a();

            public C3682a() {
                super(0, UpdateChannel.class, "values", "values()[Lcom/adguard/android/storage/UpdateChannel;", 0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public final UpdateChannel[] invoke() {
                return UpdateChannel.values();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C3682a.f9612e);
        }
    }

    UpdateChannel(int i9, String str) {
        this.code = i9;
        this.channelName = str;
    }

    public static EnumEntries<UpdateChannel> getEntries() {
        return $ENTRIES;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    @Override // p444t4.Countable
    public int getCode() {
        return this.code;
    }
}
