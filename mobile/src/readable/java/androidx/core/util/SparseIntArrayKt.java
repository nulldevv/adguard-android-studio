package androidx.core.util;

import android.util.SparseIntArray;
import androidx.core.util.SparseIntArrayKt$keyIterator$1;
import androidx.core.util.SparseIntArrayKt$valueIterator$1;
import f7.I;
import kotlin.jvm.functions.Function2;
import t7.a;

/** SparseIntArray.kt */
@kotlin.Metadata(
    d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\n\u00a2\u0006\u0004\b\u0004\u0010\u0005\u001a$\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0086\n\u00a2\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002\u00a2\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\b\u00a2\u0006\u0004\b\r\u0010\u0005\u001a\u001c\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0001H\u0086\b\u00a2\u0006\u0004\b\u000e\u0010\u0005\u001a$\u0010\u0010\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0086\b\u00a2\u0006\u0004\b\u0010\u0010\u0011\u001a*\u0010\u0013\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0086\b\u00a2\u0006\u0004\b\u0013\u0010\u0014\u001a\u0014\u0010\u0015\u001a\u00020\u0003*\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\u0015\u0010\u0016\u001a\u0014\u0010\u0017\u001a\u00020\u0003*\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\u0017\u0010\u0016\u001a!\u0010\u0018\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001\u00a2\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001a\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000\u00a2\u0006\u0004\b\u001a\u0010\u001b\u001a.\u0010\u001e\u001a\u00020\u0007*\u00020\u00002\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u001cH\u0086\b\u00a2\u0006\u0004\b\u001e\u0010\u001f\u001a\u0011\u0010!\u001a\u00020 *\u00020\u0000\u00a2\u0006\u0004\b!\u0010\"\u001a\u0011\u0010#\u001a\u00020 *\u00020\u0000\u00a2\u0006\u0004\b#\u0010\"\"\u0016\u0010&\u001a\u00020\u0001*\u00020\u00008\u00c6\u0002\u00a2\u0006\u0006\u001a\u0004\b$\u0010%\u00a8\u0006'"},
    d2 = {"Landroid/util/SparseIntArray;", "", "key", "", "contains", "(Landroid/util/SparseIntArray;I)Z", "value", "Le7/E;", "set", "(Landroid/util/SparseIntArray;II)V", "other", "plus", "(Landroid/util/SparseIntArray;Landroid/util/SparseIntArray;)Landroid/util/SparseIntArray;", "containsKey", "containsValue", "defaultValue", "getOrDefault", "(Landroid/util/SparseIntArray;II)I", "Lkotlin/Function0;", "getOrElse", "(Landroid/util/SparseIntArray;ILt7/a;)I", "isEmpty", "(Landroid/util/SparseIntArray;)Z", "isNotEmpty", "remove", "(Landroid/util/SparseIntArray;II)Z", "putAll", "(Landroid/util/SparseIntArray;Landroid/util/SparseIntArray;)V", "Lkotlin/Function2;", "action", "forEach", "(Landroid/util/SparseIntArray;Lkotlin/jvm/functions/Function2;)V", "Lf7/I;", "keyIterator", "(Landroid/util/SparseIntArray;)Lf7/I;", "valueIterator", "getSize", "(Landroid/util/SparseIntArray;)I", "size", "core-ktx_release"},
    k = 2,
    mv = {1, 8, 0}
)
public final class SparseIntArrayKt {
    private SparseIntArrayKt() {}

    public static final boolean contains(SparseIntArray sparseIntArray, int n2) {
        boolean bl = sparseIntArray.indexOfKey(n2) >= 0;
        return bl;
    }

    public static final boolean containsKey(SparseIntArray sparseIntArray, int n2) {
        boolean bl = sparseIntArray.indexOfKey(n2) >= 0;
        return bl;
    }

    public static final boolean containsValue(SparseIntArray sparseIntArray, int n2) {
        boolean bl = sparseIntArray.indexOfValue(n2) >= 0;
        return bl;
    }

    public static final void forEach(SparseIntArray sparseIntArray, Function2 function2) {
        int n2 = sparseIntArray.size();
        for (int i3 = 0; i3 < n2; ++i3) {
            function2.invoke(sparseIntArray.keyAt(i3), sparseIntArray.valueAt(i3));
        }
    }

    public static final int getOrDefault(SparseIntArray sparseIntArray, int n2, int n3) {
        return sparseIntArray.get(n2, n3);
    }

    public static final int getOrElse(SparseIntArray sparseIntArray, int n2, a a3) {
        n2 = (n2 = sparseIntArray.indexOfKey(n2)) >= 0 ? sparseIntArray.valueAt(n2) : ((Number)a3.invoke()).intValue();
        return n2;
    }

    public static final int getSize(SparseIntArray sparseIntArray) {
        return sparseIntArray.size();
    }

    public static final boolean isEmpty(SparseIntArray sparseIntArray) {
        boolean bl = sparseIntArray.size() == 0;
        return bl;
    }

    public static final boolean isNotEmpty(SparseIntArray sparseIntArray) {
        boolean bl = sparseIntArray.size() != 0;
        return bl;
    }

    public static final I keyIterator(SparseIntArray sparseIntArray) {
        return new SparseIntArrayKt$keyIterator$1(sparseIntArray);
    }

    public static final SparseIntArray plus(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2) {
        SparseIntArray sparseIntArray3 = new SparseIntArray(sparseIntArray.size() + sparseIntArray2.size());
        SparseIntArrayKt.putAll(sparseIntArray3, sparseIntArray);
        SparseIntArrayKt.putAll(sparseIntArray3, sparseIntArray2);
        return sparseIntArray3;
    }

    public static final void putAll(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2) {
        int n2 = sparseIntArray2.size();
        for (int i3 = 0; i3 < n2; ++i3) {
            sparseIntArray.put(sparseIntArray2.keyAt(i3), sparseIntArray2.valueAt(i3));
        }
    }

    public static final boolean remove(SparseIntArray sparseIntArray, int n2, int n3) {
        if ((n2 = sparseIntArray.indexOfKey(n2)) >= 0 && n3 == sparseIntArray.valueAt(n2)) {
            sparseIntArray.removeAt(n2);
            return true;
        }
        return false;
    }

    public static final void set(SparseIntArray sparseIntArray, int n2, int n3) {
        sparseIntArray.put(n2, n3);
    }

    public static final I valueIterator(SparseIntArray sparseIntArray) {
        return new SparseIntArrayKt$valueIterator$1(sparseIntArray);
    }
}
