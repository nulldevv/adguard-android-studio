package com.adguard.android.storage;

import p016B6.InterfaceC0107a;
import p444t4.Countable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: renamed from: com.adguard.android.storage.TVTheme, reason: use source file name */
/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u00022\u00020\u0003:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000f¨\u0006\u0010"}, m19802d2 = {"Lcom/adguard/android/storage/TVTheme;", "", "Lt4/e;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "", "getName", "()Ljava/lang/String;", "I", "getCode", "()I", "Companion", "Dark", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum Theme2 implements Countable {
    Dark(0);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.adguard.android.storage.TVTheme$Companion, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Theme.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Lcom/adguard/android/storage/TVTheme$Companion;", "Lt4/e$a;", "Lcom/adguard/android/storage/TVTheme;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion extends Countable.a<Theme2> {

        /* JADX INFO: renamed from: com.adguard.android.storage.TVTheme$Companion$a */
        /* JADX INFO: compiled from: Theme.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C3679a extends FunctionReferenceImpl implements InterfaceC0107a<Theme2[]> {

            /* JADX INFO: renamed from: e */
            public static final C3679a f9609e = new C3679a();

            public C3679a() {
                super(0, Theme2.class, "values", "values()[Lcom/adguard/android/storage/TVTheme;", 0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public final Theme2[] invoke() {
                return Theme2.values();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C3679a.f9609e);
        }
    }

    Theme2(int i9) {
        this.code = i9;
    }

    public static EnumEntries<Theme2> getEntries() {
        return $ENTRIES;
    }

    @Override // p444t4.Countable
    public int getCode() {
        return this.code;
    }

    public String getName() {
        return name();
    }
}
