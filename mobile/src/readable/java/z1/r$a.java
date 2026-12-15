package z1;

import X3.a;
import com.adguard.android.storage.TrialExpirationPeriod;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** TrialExpirationNotification.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"},
    d2 = {"Lz1/r$a;", "LX3/a;", "Lz1/r;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lz1/r;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class r$a implements a {
    public r$a() {
    }

    public r$a(h value) {
        this();
    }

    public Object a(c4.a value) {
        return this.b(value);
    }

    public r b(c4.a view) {
        p.g(view, "view");
        String text = view.p("type");
        Object value = null;
        TrialExpirationPeriod trialExpirationPeriod = (TrialExpirationPeriod)value;
        if (text != null) {
            TrialExpirationPeriod[] values = TrialExpirationPeriod.values();
            int number = values.length;
            int number2 = 0;

            while (true) {
                trialExpirationPeriod = (TrialExpirationPeriod)value;
                if (number2 >= number) {
                    break;
                }

                trialExpirationPeriod = values[number2];
                if (p.b(trialExpirationPeriod.name(), text)) {
                    break;
                }

                number2++;
            }
        }

        Long value2 = view.a("time");
        long number3;
        if (value2 != null) {
            number3 = value2;
        } else {
            number3 = 0L;
        }

        return new r(trialExpirationPeriod, number3);
    }
}
