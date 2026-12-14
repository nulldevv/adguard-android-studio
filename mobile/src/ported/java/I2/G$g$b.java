package I2;
import J.l;
import I2.G$g;

/** HomeViewModel.kt */
public final class G$g$b extends G$g {
    public final l c;
    public final com.adguard.android.model.Card d;

    public G$g$b(l httpsFilteringState) {
        super(false, 1, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) httpsFilteringState, "httpsFilteringState");
        this.c = httpsFilteringState;
        com.adguard.android.model.Card card = com.adguard.android.model.Card.HttpsFiltering;
        this.d = card;
    }

    public com.adguard.android.model.Card a() {
        return this.d;
    }

    public final l c() {
        return this.c;
    }
}
