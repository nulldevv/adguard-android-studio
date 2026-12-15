package androidx.core.util;

import android.util.SparseLongArray;
import androidx.core.util.SparseLongArrayKt$keyIterator$1;
import androidx.core.util.SparseLongArrayKt$valueIterator$1;
import f7.I;
import f7.J;
import kotlin.jvm.functions.Function2;
import t7.a;

/** SparseLongArray.kt */
@kotlin.Metadata(
    d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\n\u00a2\u0006\u0004\b\u0004\u0010\u0005\u001a$\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\n\u00a2\u0006\u0004\b\t\u0010\n\u001a\u001c\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002\u00a2\u0006\u0004\b\f\u0010\r\u001a\u001c\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\b\u00a2\u0006\u0004\b\u000e\u0010\u0005\u001a\u001c\u0010\u000f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\b\u00a2\u0006\u0004\b\u000f\u0010\u0010\u001a$\u0010\u0012\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0006H\u0086\b\u00a2\u0006\u0004\b\u0012\u0010\u0013\u001a*\u0010\u0015\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0014H\u0086\b\u00a2\u0006\u0004\b\u0015\u0010\u0016\u001a\u0014\u0010\u0017\u001a\u00020\u0003*\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\u0017\u0010\u0018\u001a\u0014\u0010\u0019\u001a\u00020\u0003*\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\u0019\u0010\u0018\u001a!\u0010\u001a\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\u001a\u0010\u001b\u001a\u0019\u0010\u001c\u001a\u00020\b*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000\u00a2\u0006\u0004\b\u001c\u0010\u001d\u001a.\u0010 \u001a\u00020\b*\u00020\u00002\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u001eH\u0086\b\u00a2\u0006\u0004\b \u0010!\u001a\u0011\u0010#\u001a\u00020\"*\u00020\u0000\u00a2\u0006\u0004\b#\u0010$\u001a\u0011\u0010&\u001a\u00020%*\u00020\u0000\u00a2\u0006\u0004\b&\u0010'\"\u0016\u0010*\u001a\u00020\u0001*\u00020\u00008\u00c6\u0002\u00a2\u0006\u0006\u001a\u0004\b(\u0010)\u00a8\u0006+"},
    d2 = {"Landroid/util/SparseLongArray;", "", "key", "", "contains", "(Landroid/util/SparseLongArray;I)Z", "", "value", "Le7/E;", "set", "(Landroid/util/SparseLongArray;IJ)V", "other", "plus", "(Landroid/util/SparseLongArray;Landroid/util/SparseLongArray;)Landroid/util/SparseLongArray;", "containsKey", "containsValue", "(Landroid/util/SparseLongArray;J)Z", "defaultValue", "getOrDefault", "(Landroid/util/SparseLongArray;IJ)J", "Lkotlin/Function0;", "getOrElse", "(Landroid/util/SparseLongArray;ILt7/a;)J", "isEmpty", "(Landroid/util/SparseLongArray;)Z", "isNotEmpty", "remove", "(Landroid/util/SparseLongArray;IJ)Z", "putAll", "(Landroid/util/SparseLongArray;Landroid/util/SparseLongArray;)V", "Lkotlin/Function2;", "action", "forEach", "(Landroid/util/SparseLongArray;Lkotlin/jvm/functions/Function2;)V", "Lf7/I;", "keyIterator", "(Landroid/util/SparseLongArray;)Lf7/I;", "Lf7/J;", "valueIterator", "(Landroid/util/SparseLongArray;)Lf7/J;", "getSize", "(Landroid/util/SparseLongArray;)I", "size", "core-ktx_release"},
    k = 2,
    mv = {1, 8, 0}
)
public final class SparseLongArrayKt {
    private SparseLongArrayKt() {}

    public static final boolean contains(SparseLongArray sparseLongArray, int n2) {
        boolean bl = sparseLongArray.indexOfKey(n2) >= 0;
        return bl;
    }

    public static final boolean containsKey(SparseLongArray sparseLongArray, int n2) {
        boolean bl = sparseLongArray.indexOfKey(n2) >= 0;
        return bl;
    }

    public static final boolean containsValue(SparseLongArray sparseLongArray, long l2) {
        boolean bl = sparseLongArray.indexOfValue(l2) >= 0;
        return bl;
    }

    public static final void forEach(SparseLongArray sparseLongArray, Function2 function2) {
        int n2 = sparseLongArray.size();
        for (int i3 = 0; i3 < n2; ++i3) {
            function2.invoke(sparseLongArray.keyAt(i3), sparseLongArray.valueAt(i3));
        }
    }

    public static final long getOrDefault(SparseLongArray sparseLongArray, int n2, long l2) {
        return sparseLongArray.get(n2, l2);
    }

    public static final long getOrElse(SparseLongArray sparseLongArray, int n2, a a3) {
        long l2 = (n2 = sparseLongArray.indexOfKey(n2)) >= 0 ? sparseLongArray.valueAt(n2) : ((Number)a3.invoke()).longValue();
        return l2;
    }

    public static final int getSize(SparseLongArray sparseLongArray) {
        return sparseLongArray.size();
    }

    public static final boolean isEmpty(SparseLongArray sparseLongArray) {
        boolean bl = sparseLongArray.size() == 0;
        return bl;
    }

    public static final boolean isNotEmpty(SparseLongArray sparseLongArray) {
        boolean bl = sparseLongArray.size() != 0;
        return bl;
    }

    public static final I keyIterator(SparseLongArray sparseLongArray) {
        return new SparseLongArrayKt$keyIterator$1(sparseLongArray);
    }

    public static final SparseLongArray plus(SparseLongArray sparseLongArray, SparseLongArray sparseLongArray2) {
        SparseLongArray sparseLongArray3 = new SparseLongArray(sparseLongArray.size() + sparseLongArray2.size());
        SparseLongArrayKt.putAll(sparseLongArray3, sparseLongArray);
        SparseLongArrayKt.putAll(sparseLongArray3, sparseLongArray2);
        return sparseLongArray3;
    }

    public static final void putAll(SparseLongArray sparseLongArray, SparseLongArray sparseLongArray2) {
        int n2 = sparseLongArray2.size();
        for (int i3 = 0; i3 < n2; ++i3) {
            sparseLongArray.put(sparseLongArray2.keyAt(i3), sparseLongArray2.valueAt(i3));
        }
    }

    public static final boolean remove(SparseLongArray sparseLongArray, int n2, long l2) {
        if ((n2 = sparseLongArray.indexOfKey(n2)) >= 0 && l2 == sparseLongArray.valueAt(n2)) {
            sparseLongArray.removeAt(n2);
            return true;
        }
        return false;
    }

    public static final void set(SparseLongArray sparseLongArray, int n2, long l2) {
        sparseLongArray.put(n2, l2);
    }

    public static final J valueIterator(SparseLongArray sparseLongArray) {
        return new SparseLongArrayKt$valueIterator$1(sparseLongArray);
    }
}
