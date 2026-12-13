package p006A5;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p540y5.DataUnit;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: A5.e, reason: use source file name */
/* JADX INFO: compiled from: NumberDegreeUnit.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m34209d2 = {"LA5/e;", "", "Ly5/c;", "<init>", "(Ljava/lang/String;I)V", "Units", "Thousands", "TenThousands", "HundredThousands", "Millions", "TenMillions", "HundredMillions", "Billions", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum NumberDegreeUnit implements DataUnit {
    Units,
    Thousands,
    TenThousands,
    HundredThousands,
    Millions,
    TenMillions,
    HundredMillions,
    Billions;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    public static EnumEntries<NumberDegreeUnit> getEntries() {
        return $ENTRIES;
    }
}
