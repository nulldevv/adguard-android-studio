package com.adguard.android.storage;

import com.adguard.dnslibs.BuildConfig;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: UpdateChannel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000ej\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/storage/UpdateChannel;", "", "Lx5/e;", "", "code", "", "channelName", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "I", "getCode", "()I", "Ljava/lang/String;", "getChannelName", "()Ljava/lang/String;", "Companion", "Release", "Beta", "Nightly", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum UpdateChannel implements Countable {
    Release(0, BuildConfig.BUILD_TYPE),
    Beta(1, "beta"),
    Nightly(2, "nightly");

    private final String channelName;
    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: UpdateChannel.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/storage/UpdateChannel$Companion;", "Lx5/e$a;", "Lcom/adguard/android/storage/UpdateChannel;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends Countable.a<UpdateChannel> {

        /* JADX INFO: renamed from: com.adguard.android.storage.UpdateChannel$Companion$a */
        /* JADX INFO: compiled from: UpdateChannel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C4508a extends FunctionReferenceImpl implements InterfaceC10177a<UpdateChannel[]> {

            /* JADX INFO: renamed from: e */
            public static final C4508a f15995e = new C4508a();

            public C4508a() {
                super(0, UpdateChannel.class, "values", "values()[Lcom/adguard/android/storage/UpdateChannel;", 0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final UpdateChannel[] invoke() {
                return UpdateChannel.values();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C4508a.f15995e);
        }
    }

    UpdateChannel(int i10, String str) {
        this.code = i10;
        this.channelName = str;
    }

    public static EnumEntries<UpdateChannel> getEntries() {
        return $ENTRIES;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    @Override // p530x5.Countable
    public int getCode() {
        return this.code;
    }
}
