package androidx.core.os;

import android.os.PersistableBundle;
import androidx.annotation.RequiresApi;
import java.util.Map;
import p323e7.Tuples;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.os.PersistableBundleKt, reason: use source file name */
/* JADX INFO: compiled from: PersistableBundle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\u001a?\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0006\u0010\b\u001a!\u0010\n\u001a\u00020\u0005*\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\tH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"", "Le7/n;", "", "", "pairs", "Landroid/os/PersistableBundle;", "persistableBundleOf", "([Le7/n;)Landroid/os/PersistableBundle;", "()Landroid/os/PersistableBundle;", "", "toPersistableBundle", "(Ljava/util/Map;)Landroid/os/PersistableBundle;", "core-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class PersistableBundle3 {
    @RequiresApi(21)
    public static final PersistableBundle persistableBundleOf(Tuples<String, ? extends Object>... tuplesArr) {
        PersistableBundle persistableBundleCreatePersistableBundle = PersistableBundle.createPersistableBundle(tuplesArr.length);
        for (Tuples<String, ? extends Object> tuples : tuplesArr) {
            PersistableBundle.putValue(persistableBundleCreatePersistableBundle, tuples.m27664a(), tuples.m27665b());
        }
        return persistableBundleCreatePersistableBundle;
    }

    @RequiresApi(21)
    public static final PersistableBundle toPersistableBundle(Map<String, ? extends Object> map) {
        PersistableBundle persistableBundleCreatePersistableBundle = PersistableBundle.createPersistableBundle(map.size());
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            PersistableBundle.putValue(persistableBundleCreatePersistableBundle, entry.getKey(), entry.getValue());
        }
        return persistableBundleCreatePersistableBundle;
    }

    @RequiresApi(21)
    public static final PersistableBundle persistableBundleOf() {
        return PersistableBundle.createPersistableBundle(0);
    }
}
