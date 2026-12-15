package o2;

import com.adguard.android.management.https.HttpsFilteringMode;
import kotlin.jvm.internal.r;
import t7.a;

/** HttpsFilteredWebsitesCatalog.kt */
@kotlin.Metadata(
    d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003"},
    d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"},
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class K$j extends r implements a {
    public final K e;

    public K$j(K value) {
        super(0);
        this.e = value;
    }

    public final Boolean invoke() {
        boolean flag = K.c(this.e).v1() == HttpsFilteringMode.OnlyDomainsFromList;

        return flag;
    }

}
