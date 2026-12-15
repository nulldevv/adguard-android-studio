package m2;

import F5.f;
import com.adguard.android.storage.DatePeriod;
import e.e;
import e7.l;
import e7.n;
import e7.t;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.p;
import z7.k;

/** LongRangeExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0001H\u0007\u00a2\u0006\u0004\b\n\u0010\u000b\u00a8\u0006\f"},
    d2 = {"Lz7/k;", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "LF5/f;", "localization", "Le7/n;", "", "b", "(Lz7/k;Lcom/adguard/android/storage/DatePeriod;LF5/f;)Le7/n;", "", "a", "(Lcom/adguard/android/storage/DatePeriod;)I", "base_mobileRelease"},
    k = 2,
    mv = {1, 9, 0}
)
public final class a {
    private a() {}

    public static final int a(DatePeriod datePeriod) {
        p.g(datePeriod, "<this>");
        int number = m2.a$a.a[datePeriod.ordinal()];
        if (number != 1) {
            if (number != 2) {
                if (number != 3) {
                    if (number != 4) {
                        throw new l();
                    }

                    number = e.z0;
                } else {
                    number = e.x0;
                }
            } else {
                number = e.y0;
            }
        } else {
            number = e.w0;
        }

        return number;
    }

    public static final n b(k value, DatePeriod datePeriod, f localization) {
        p.g(value, "<this>");
        p.g(datePeriod, "datePeriod");
        p.g(localization, "localization");
        int number = m2.a$a.a[datePeriod.ordinal()];
        String text;
        if (number != 1 && number != 2 && number != 3) {
            if (number != 4) {
                throw new l();
            }

            text = "dd MMM ''yy";
        } else {
            text = "dd MMM";
        }

        SimpleDateFormat simpleDateFormat;
        try {
            simpleDateFormat = new SimpleDateFormat(text, localization.a().b().a());
        } catch (IllegalArgumentException illegalArgumentException) {
            DateFormat instance = DateFormat.getInstance();
            return t.a(instance.format(new Date(value.b())), instance.format(new Date(value.j())));
        }

        return t.a(simpleDateFormat.format(new Date(value.b())), simpleDateFormat.format(new Date(value.j())));
    }
}
