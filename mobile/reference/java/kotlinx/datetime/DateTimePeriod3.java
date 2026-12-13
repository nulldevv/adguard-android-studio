package kotlinx.datetime;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.datetime.DateTimePeriodImpl, reason: use source file name */
/* JADX INFO: compiled from: DateTimePeriod.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0006X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Lkotlinx/datetime/DateTimePeriodImpl;", "Lkotlinx/datetime/DateTimePeriod;", "totalMonths", "", "days", "totalNanoseconds", "", "(IIJ)V", "getDays", "()I", "getTotalMonths$kotlinx_datetime", "getTotalNanoseconds$kotlinx_datetime", "()J", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
final class DateTimePeriod3 extends DateTimePeriod {
    private final int days;
    private final int totalMonths;
    private final long totalNanoseconds;

    public DateTimePeriod3(int i10, int i11, long j10) {
        super(null);
        this.totalMonths = i10;
        this.days = i11;
        this.totalNanoseconds = j10;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    public int getDays() {
        return this.days;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    /* JADX INFO: renamed from: getTotalMonths$kotlinx_datetime, reason: from getter */
    public int getTotalMonths() {
        return this.totalMonths;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    /* JADX INFO: renamed from: getTotalNanoseconds$kotlinx_datetime, reason: from getter */
    public long getTotalNanoseconds() {
        return this.totalNanoseconds;
    }
}
