package p302f2;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p376m6.NoWhenBranchMatchedException;
import p509F2.Logger2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f2.e, reason: use source file name */
/* JADX INFO: compiled from: GeneralDatePrettyPrinter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lf2/e;", "Lf2/d;", "<init>", "()V", "Ljava/util/Date;", "date", "LF2/n;", "log", "Ljava/util/Locale;", "locale", "Lf2/b;", "strategy", "", "a", "(Ljava/util/Date;LF2/n;Ljava/util/Locale;Lf2/b;)Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class GeneralDatePrettyPrinter implements DatePrettyPrinter {

    /* JADX INFO: renamed from: f2.e$a */
    /* JADX INFO: compiled from: GeneralDatePrettyPrinter.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13145a;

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
            f13145a = iArr;
        }
    }

    @Override // p302f2.DatePrettyPrinter
    /* JADX INFO: renamed from: a */
    public String mo14816a(Date date, Logger2 log, Locale locale, DateFormatStrategy strategy) {
        Intrinsics.m19859f(date, "date");
        Intrinsics.m19859f(log, "log");
        Intrinsics.m19859f(locale, "locale");
        Intrinsics.m19859f(strategy, "strategy");
        try {
            int i9 = a.f13145a[strategy.ordinal()];
            if (i9 == 1) {
                return new SimpleDateFormat("dd MMM yyyy, HH:mm", locale).format(date);
            }
            if (i9 == 2) {
                return new SimpleDateFormat("MMM d", locale).format(date);
            }
            if (i9 == 3) {
                return new SimpleDateFormat("d MMM yyyy", locale).format(date);
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e9) {
            log.mo1491c("The error occurred while formatting the 'last time downloaded' date", e9);
            return null;
        }
    }
}
