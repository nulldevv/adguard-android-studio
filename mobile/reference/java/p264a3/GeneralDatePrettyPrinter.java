package p264a3;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Logger2;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: a3.e, reason: use source file name */
/* JADX INFO: compiled from: GeneralDatePrettyPrinter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"La3/e;", "La3/d;", "<init>", "()V", "Ljava/util/Date;", "date", "LC3/n;", "log", "Ljava/util/Locale;", "locale", "La3/b;", "strategy", "", "a", "(Ljava/util/Date;LC3/n;Ljava/util/Locale;La3/b;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class GeneralDatePrettyPrinter implements DatePrettyPrinter {

    /* JADX INFO: renamed from: a3.e$a */
    /* JADX INFO: compiled from: GeneralDatePrettyPrinter.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12867a;

        static {
            int[] iArr = new int[DateFormatStrategy.values().length];
            try {
                iArr[DateFormatStrategy.Full.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DateFormatStrategy.MonthAndDay.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DateFormatStrategy.Date.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12867a = iArr;
        }
    }

    @Override // p264a3.DatePrettyPrinter
    /* JADX INFO: renamed from: a */
    public String mo14340a(Date date, Logger2 log, Locale locale, DateFormatStrategy strategy) {
        Intrinsics3.m34267g(date, "date");
        Intrinsics3.m34267g(log, "log");
        Intrinsics3.m34267g(locale, "locale");
        Intrinsics3.m34267g(strategy, "strategy");
        try {
            int i10 = a.f12867a[strategy.ordinal()];
            if (i10 == 1) {
                return new SimpleDateFormat("dd MMM yyyy, HH:mm", locale).format(date);
            }
            if (i10 == 2) {
                return new SimpleDateFormat("MMM d", locale).format(date);
            }
            if (i10 == 3) {
                return new SimpleDateFormat("d MMM yyyy", locale).format(date);
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e10) {
            log.mo1121b("The error occurred while formatting the 'last time downloaded' date", e10);
            return null;
        }
    }
}
