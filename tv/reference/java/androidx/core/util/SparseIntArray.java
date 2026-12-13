package androidx.core.util;

import ch.qos.logback.core.joran.action.Action;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p386n6.PrimitiveIterators;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.core.util.SparseIntArrayKt, reason: use source file name */
/* JADX INFO: compiled from: SparseIntArray.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\n¢\u0006\u0004\b\u0004\u0010\u0005\u001a$\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0086\n¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\r\u0010\u0005\u001a\u001c\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u000e\u0010\u0005\u001a$\u0010\u0010\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a*\u0010\u0013\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0086\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0014\u0010\u0015\u001a\u00020\u0003*\u00020\u0000H\u0086\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0014\u0010\u0017\u001a\u00020\u0003*\u00020\u0000H\u0086\b¢\u0006\u0004\b\u0017\u0010\u0016\u001a!\u0010\u0018\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001a\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a.\u0010\u001e\u001a\u00020\u0007*\u00020\u00002\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u001cH\u0086\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0011\u0010!\u001a\u00020 *\u00020\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0011\u0010#\u001a\u00020 *\u00020\u0000¢\u0006\u0004\b#\u0010\"\"\u0016\u0010&\u001a\u00020\u0001*\u00020\u00008Æ\u0002¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m19802d2 = {"Landroid/util/SparseIntArray;", "", Action.KEY_ATTRIBUTE, "", "contains", "(Landroid/util/SparseIntArray;I)Z", "value", "Lm6/E;", "set", "(Landroid/util/SparseIntArray;II)V", "other", "plus", "(Landroid/util/SparseIntArray;Landroid/util/SparseIntArray;)Landroid/util/SparseIntArray;", "containsKey", "containsValue", "defaultValue", "getOrDefault", "(Landroid/util/SparseIntArray;II)I", "Lkotlin/Function0;", "getOrElse", "(Landroid/util/SparseIntArray;ILB6/a;)I", "isEmpty", "(Landroid/util/SparseIntArray;)Z", "isNotEmpty", "remove", "(Landroid/util/SparseIntArray;II)Z", "putAll", "(Landroid/util/SparseIntArray;Landroid/util/SparseIntArray;)V", "Lkotlin/Function2;", "action", "forEach", "(Landroid/util/SparseIntArray;Lkotlin/jvm/functions/Function2;)V", "Ln6/I;", "keyIterator", "(Landroid/util/SparseIntArray;)Ln6/I;", "valueIterator", "getSize", "(Landroid/util/SparseIntArray;)I", "size", "core-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class SparseIntArray {
    public static final boolean contains(android.util.SparseIntArray sparseIntArray, int i9) {
        return sparseIntArray.indexOfKey(i9) >= 0;
    }

    public static final boolean containsKey(android.util.SparseIntArray sparseIntArray, int i9) {
        return sparseIntArray.indexOfKey(i9) >= 0;
    }

    public static final boolean containsValue(android.util.SparseIntArray sparseIntArray, int i9) {
        return sparseIntArray.indexOfValue(i9) >= 0;
    }

    public static final void forEach(android.util.SparseIntArray sparseIntArray, Function2<? super Integer, ? super Integer, Unit> function2) {
        int size = sparseIntArray.size();
        for (int i9 = 0; i9 < size; i9++) {
            function2.mo26418invoke(Integer.valueOf(sparseIntArray.keyAt(i9)), Integer.valueOf(sparseIntArray.valueAt(i9)));
        }
    }

    public static final int getOrDefault(android.util.SparseIntArray sparseIntArray, int i9, int i10) {
        return sparseIntArray.get(i9, i10);
    }

    public static final int getOrElse(android.util.SparseIntArray sparseIntArray, int i9, InterfaceC0107a<Integer> interfaceC0107a) {
        int iIndexOfKey = sparseIntArray.indexOfKey(i9);
        return iIndexOfKey >= 0 ? sparseIntArray.valueAt(iIndexOfKey) : interfaceC0107a.invoke().intValue();
    }

    public static final int getSize(android.util.SparseIntArray sparseIntArray) {
        return sparseIntArray.size();
    }

    public static final boolean isEmpty(android.util.SparseIntArray sparseIntArray) {
        return sparseIntArray.size() == 0;
    }

    public static final boolean isNotEmpty(android.util.SparseIntArray sparseIntArray) {
        return sparseIntArray.size() != 0;
    }

    public static final PrimitiveIterators keyIterator(final android.util.SparseIntArray sparseIntArray) {
        return new PrimitiveIterators() { // from class: androidx.core.util.SparseIntArrayKt.keyIterator.1
            private int index;

            public final int getIndex() {
                return this.index;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < sparseIntArray.size();
            }

            @Override // p386n6.PrimitiveIterators
            public int nextInt() {
                android.util.SparseIntArray sparseIntArray2 = sparseIntArray;
                int i9 = this.index;
                this.index = i9 + 1;
                return sparseIntArray2.keyAt(i9);
            }

            public final void setIndex(int i9) {
                this.index = i9;
            }
        };
    }

    public static final android.util.SparseIntArray plus(android.util.SparseIntArray sparseIntArray, android.util.SparseIntArray sparseIntArray2) {
        android.util.SparseIntArray sparseIntArray3 = new android.util.SparseIntArray(sparseIntArray.size() + sparseIntArray2.size());
        putAll(sparseIntArray3, sparseIntArray);
        putAll(sparseIntArray3, sparseIntArray2);
        return sparseIntArray3;
    }

    public static final void putAll(android.util.SparseIntArray sparseIntArray, android.util.SparseIntArray sparseIntArray2) {
        int size = sparseIntArray2.size();
        for (int i9 = 0; i9 < size; i9++) {
            sparseIntArray.put(sparseIntArray2.keyAt(i9), sparseIntArray2.valueAt(i9));
        }
    }

    public static final boolean remove(android.util.SparseIntArray sparseIntArray, int i9, int i10) {
        int iIndexOfKey = sparseIntArray.indexOfKey(i9);
        if (iIndexOfKey < 0 || i10 != sparseIntArray.valueAt(iIndexOfKey)) {
            return false;
        }
        sparseIntArray.removeAt(iIndexOfKey);
        return true;
    }

    public static final void set(android.util.SparseIntArray sparseIntArray, int i9, int i10) {
        sparseIntArray.put(i9, i10);
    }

    public static final PrimitiveIterators valueIterator(final android.util.SparseIntArray sparseIntArray) {
        return new PrimitiveIterators() { // from class: androidx.core.util.SparseIntArrayKt.valueIterator.1
            private int index;

            public final int getIndex() {
                return this.index;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < sparseIntArray.size();
            }

            @Override // p386n6.PrimitiveIterators
            public int nextInt() {
                android.util.SparseIntArray sparseIntArray2 = sparseIntArray;
                int i9 = this.index;
                this.index = i9 + 1;
                return sparseIntArray2.valueAt(i9);
            }

            public final void setIndex(int i9) {
                this.index = i9;
            }
        };
    }
}
