package I2;

/** HomeViewModel.kt */
public abstract class G$g$f extends I2.G$g {
    public final com.adguard.android.storage.DatePeriod c;
    public long d;

    public G$g$f(com.adguard.android.storage.DatePeriod datePeriod, long value) {
        super(true, (kotlin.jvm.internal.h) null);
        this.c = datePeriod;
        this.d = value;
    }

    public G$g$f(com.adguard.android.storage.DatePeriod datePeriod, long value, kotlin.jvm.internal.h item) {
        this(datePeriod, value);
    }

    public final long c() {
        return this.d;
    }
}
