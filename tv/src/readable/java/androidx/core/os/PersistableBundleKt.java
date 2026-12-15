package androidx.core.os;

import android.os.PersistableBundle;
import java.util.Map;
import java.util.Map.Entry;
import m6.n;

/** PersistableBundle.kt */
@kotlin.Metadata(
    d1 = {"\u0000\"\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\u001a?\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\u0006\u001a\u00020\u0005H\u0007\u00a2\u0006\u0004\b\u0006\u0010\b\u001a!\u0010\n\u001a\u00020\u0005*\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\tH\u0007\u00a2\u0006\u0004\b\n\u0010\u000b\u00a8\u0006\f"},
    d2 = {"", "Lm6/n;", "", "", "pairs", "Landroid/os/PersistableBundle;", "persistableBundleOf", "([Lm6/n;)Landroid/os/PersistableBundle;", "()Landroid/os/PersistableBundle;", "", "toPersistableBundle", "(Ljava/util/Map;)Landroid/os/PersistableBundle;", "core-ktx_release"},
    k = 2,
    mv = {1, 8, 0}
)
public final class PersistableBundleKt {
    private PersistableBundleKt() {}

    public static final PersistableBundle persistableBundleOf() {
        return PersistableBundleApi21ImplKt.createPersistableBundle(0);
    }

    public static final PersistableBundle persistableBundleOf(n... pairs) {
        PersistableBundle persistableBundle = PersistableBundleApi21ImplKt.createPersistableBundle(pairs.length);

        for (Object elementOfvar4 : pairs) {
            n value = (n) elementOfvar4;
            PersistableBundleApi21ImplKt.putValue(persistableBundle, (String)value.a(), value.b());
        }

        return persistableBundle;
    }

    public static final PersistableBundle toPersistableBundle(Map map) {
        PersistableBundle persistableBundle = PersistableBundleApi21ImplKt.createPersistableBundle(map.size());

        for (Object elementOfvar3 : map.entrySet()) {
            Entry entry = (Entry) elementOfvar3;
            PersistableBundleApi21ImplKt.putValue(persistableBundle, (String)entry.getKey(), entry.getValue());
        }

        return persistableBundle;
    }
}
