package p550z5;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p540y5.DataUnit;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: z5.c, reason: use source file name */
/* JADX INFO: compiled from: InformationQuantityUnit.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m34209d2 = {"Lz5/c;", "", "Ly5/c;", "<init>", "(Ljava/lang/String;I)V", "Bytes", "Kilobytes", "Megabytes", "Gigabytes", "Terabytes", "Petabytes", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum InformationQuantityUnit implements DataUnit {
    Bytes,
    Kilobytes,
    Megabytes,
    Gigabytes,
    Terabytes,
    Petabytes;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    public static EnumEntries<InformationQuantityUnit> getEntries() {
        return $ENTRIES;
    }
}
