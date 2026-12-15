package o2;

import com.adguard.android.storage.AutoUpdatePeriod;
import com.adguard.android.storage.UpdateChannel;
import e.l;
import kotlin.jvm.internal.p;

/** UpdatesSettingsCatalog.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0007\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"},
    d2 = {"Lcom/adguard/android/storage/UpdateChannel;", "channel", "", "c", "(Lcom/adguard/android/storage/UpdateChannel;)I", "b", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "a", "(Lcom/adguard/android/storage/AutoUpdatePeriod;)I", "base_mobileRelease"},
    k = 2,
    mv = {1, 9, 0}
)
public final class P0 {
    private P0() {}

    public static final int a(AutoUpdatePeriod autoUpdatePeriod) {
        p.g(autoUpdatePeriod, "<this>");
        int number;
        switch (P0$a.b[autoUpdatePeriod.ordinal()]) {
            case 1:
                number = l.F4;
                break;
            case 2:
                number = l.I4;
                break;
            case 3:
                number = l.H4;
                break;
            case 4:
                number = l.J4;
                break;
            case 5:
                number = l.G4;
                break;
            case 6:
                number = l.K4;
                break;
            default:
                throw new e7.l();
        }

        return number;
    }

    public static final int b(UpdateChannel channel) {
        p.g(channel, "channel");
        int number = P0$a.a[channel.ordinal()];
        if (number != 1) {
            if (number != 2) {
                if (number != 3) {
                    throw new e7.l();
                }

                number = l.S4;
            } else {
                number = l.R4;
            }
        } else {
            number = l.T4;
        }

        return number;
    }

    public static final int c(UpdateChannel channel) {
        p.g(channel, "channel");
        int number = P0$a.a[channel.ordinal()];
        if (number != 1) {
            if (number != 2) {
                if (number != 3) {
                    throw new e7.l();
                }

                number = l.V4;
            } else {
                number = l.Q4;
            }
        } else {
            number = l.W4;
        }

        return number;
    }
}
