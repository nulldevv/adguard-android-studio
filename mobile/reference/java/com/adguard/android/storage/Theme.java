package com.adguard.android.storage;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u00022\u00020\u0003:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/storage/Theme;", "", "Lx5/e;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "", "getName", "()Ljava/lang/String;", "I", "getCode", "()I", "Companion", "System", "Light", "Dark", "SystemDynamic", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum Theme implements Countable {
    System(0),
    Light(1),
    Dark(2),
    SystemDynamic(3);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Theme.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/storage/Theme$Companion;", "Lx5/e$a;", "Lcom/adguard/android/storage/Theme;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends Countable.a<Theme> {

        /* JADX INFO: renamed from: com.adguard.android.storage.Theme$Companion$a */
        /* JADX INFO: compiled from: Theme.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C4506a extends FunctionReferenceImpl implements InterfaceC10177a<Theme[]> {

            /* JADX INFO: renamed from: e */
            public static final C4506a f15993e = new C4506a();

            public C4506a() {
                super(0, Theme.class, "values", "values()[Lcom/adguard/android/storage/Theme;", 0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Theme[] invoke() {
                return Theme.values();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C4506a.f15993e);
        }
    }

    Theme(int i10) {
        this.code = i10;
    }

    public static EnumEntries<Theme> getEntries() {
        return $ENTRIES;
    }

    @Override // p530x5.Countable
    public int getCode() {
        return this.code;
    }

    public String getName() {
        return name();
    }
}
