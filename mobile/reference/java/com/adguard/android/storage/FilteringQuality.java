package com.adguard.android.storage;

import p323e7.NoWhenBranchMatchedException;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p530x5.Countable;
import p568kotlin.Metadata;

/* JADX INFO: compiled from: FilteringQuality.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/android/storage/FilteringQuality;", "", "Lx5/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "", "toString", "()Ljava/lang/String;", "I", "getCode", "()I", "Companion", "Simple", "Full", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum FilteringQuality implements Countable {
    Simple(0),
    Full(2);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: com.adguard.android.storage.FilteringQuality$a */
    /* JADX INFO: compiled from: FilteringQuality.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4500a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f15987a;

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
            f15987a = iArr;
        }
    }

    FilteringQuality(int i10) {
        this.code = i10;
    }

    public static EnumEntries<FilteringQuality> getEntries() {
        return $ENTRIES;
    }

    @Override // p530x5.Countable
    public int getCode() {
        return this.code;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i10 = C4500a.f15987a[ordinal()];
        if (i10 == 1) {
            return "Simplified";
        }
        if (i10 == 2) {
            return "High-quality";
        }
        throw new NoWhenBranchMatchedException();
    }
}
