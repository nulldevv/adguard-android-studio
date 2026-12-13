package p501u9;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: renamed from: u9.A, reason: use source file name */
/* JADX INFO: compiled from: FormattedTime.java */
/* JADX INFO: loaded from: classes3.dex */
public final class FormattedTime {

    /* JADX INFO: renamed from: a */
    public static NumberFormat f40311a;

    /* JADX INFO: renamed from: b */
    public static NumberFormat f40312b;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        f40311a = decimalFormat;
        decimalFormat.setMinimumIntegerDigits(2);
        DecimalFormat decimalFormat2 = new DecimalFormat();
        f40312b = decimalFormat2;
        decimalFormat2.setMinimumIntegerDigits(4);
        f40312b.setGroupingUsed(false);
    }

    /* JADX INFO: renamed from: a */
    public static String m38477a(Date date) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
        StringBuffer stringBuffer = new StringBuffer();
        gregorianCalendar.setTime(date);
        stringBuffer.append(f40312b.format(gregorianCalendar.get(1)));
        stringBuffer.append(f40311a.format(gregorianCalendar.get(2) + 1));
        stringBuffer.append(f40311a.format(gregorianCalendar.get(5)));
        stringBuffer.append(f40311a.format(gregorianCalendar.get(11)));
        stringBuffer.append(f40311a.format(gregorianCalendar.get(12)));
        stringBuffer.append(f40311a.format(gregorianCalendar.get(13)));
        return stringBuffer.toString();
    }
}
