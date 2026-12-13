package com.adguard.android.storage;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DnsFallbackUpstreamsType.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "", "Lx5/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "Automatic", "None", "CustomDns", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum DnsFallbackUpstreamsType implements Countable {
    Automatic(0),
    None(1),
    CustomDns(2);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: DnsFallbackUpstreamsType.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/storage/DnsFallbackUpstreamsType$Companion;", "Lx5/e$a;", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends Countable.a<DnsFallbackUpstreamsType> {

        /* JADX INFO: renamed from: com.adguard.android.storage.DnsFallbackUpstreamsType$Companion$a */
        /* JADX INFO: compiled from: DnsFallbackUpstreamsType.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C4497a extends FunctionReferenceImpl implements InterfaceC10177a<DnsFallbackUpstreamsType[]> {

            /* JADX INFO: renamed from: e */
            public static final C4497a f15984e = new C4497a();

            public C4497a() {
                super(0, DnsFallbackUpstreamsType.class, "values", "values()[Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", 0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DnsFallbackUpstreamsType[] invoke() {
                return DnsFallbackUpstreamsType.values();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C4497a.f15984e);
        }
    }

    DnsFallbackUpstreamsType(int i10) {
        this.code = i10;
    }

    public static EnumEntries<DnsFallbackUpstreamsType> getEntries() {
        return $ENTRIES;
    }

    @Override // p530x5.Countable
    public int getCode() {
        return this.code;
    }
}
