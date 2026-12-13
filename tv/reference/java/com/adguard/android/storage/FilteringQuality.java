package com.adguard.android.storage;

import p376m6.NoWhenBranchMatchedException;
import p444t4.Countable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;

/* JADX INFO: compiled from: FilteringQuality.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m19802d2 = {"Lcom/adguard/android/storage/FilteringQuality;", "", "Lt4/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "", "toString", "()Ljava/lang/String;", "I", "getCode", "()I", "Companion", "Simple", "Full", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum FilteringQuality implements Countable {
    Simple(0),
    Full(2);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: com.adguard.android.storage.FilteringQuality$a */
    /* JADX INFO: compiled from: FilteringQuality.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C3674a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9604a;

        static {
            int[] iArr = new int[FilteringQuality.values().length];
            try {
                iArr[FilteringQuality.Simple.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FilteringQuality.Full.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9604a = iArr;
        }
    }

    FilteringQuality(int i9) {
        this.code = i9;
    }

    public static EnumEntries<FilteringQuality> getEntries() {
        return $ENTRIES;
    }

    @Override // p444t4.Countable
    public int getCode() {
        return this.code;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i9 = C3674a.f9604a[ordinal()];
        if (i9 == 1) {
            return "Simplified";
        }
        if (i9 == 2) {
            return "High-quality";
        }
        throw new NoWhenBranchMatchedException();
    }
}
