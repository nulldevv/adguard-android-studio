package androidx.core.util;

import ch.qos.logback.core.joran.action.Action;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p386n6.PrimitiveIterators;
import p386n6.PrimitiveIterators3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.core.util.SparseBooleanArrayKt, reason: use source file name */
/* JADX INFO: compiled from: SparseBooleanArray.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\n¢\u0006\u0004\b\u0004\u0010\u0005\u001a$\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\r\u0010\u0005\u001a\u001c\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0003H\u0086\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a$\u0010\u0011\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0003H\u0086\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a*\u0010\u0014\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H\u0086\b¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0014\u0010\u0016\u001a\u00020\u0003*\u00020\u0000H\u0086\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0014\u0010\u0018\u001a\u00020\u0003*\u00020\u0000H\u0086\b¢\u0006\u0004\b\u0018\u0010\u0017\u001a!\u0010\u0019\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u0012\u001a\u0019\u0010\u001a\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a.\u0010\u001e\u001a\u00020\u0007*\u00020\u00002\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u001cH\u0086\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0011\u0010!\u001a\u00020 *\u00020\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0011\u0010$\u001a\u00020#*\u00020\u0000¢\u0006\u0004\b$\u0010%\"\u0016\u0010(\u001a\u00020\u0001*\u00020\u00008Æ\u0002¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, m19802d2 = {"Landroid/util/SparseBooleanArray;", "", Action.KEY_ATTRIBUTE, "", "contains", "(Landroid/util/SparseBooleanArray;I)Z", "value", "Lm6/E;", "set", "(Landroid/util/SparseBooleanArray;IZ)V", "other", "plus", "(Landroid/util/SparseBooleanArray;Landroid/util/SparseBooleanArray;)Landroid/util/SparseBooleanArray;", "containsKey", "containsValue", "(Landroid/util/SparseBooleanArray;Z)Z", "defaultValue", "getOrDefault", "(Landroid/util/SparseBooleanArray;IZ)Z", "Lkotlin/Function0;", "getOrElse", "(Landroid/util/SparseBooleanArray;ILB6/a;)Z", "isEmpty", "(Landroid/util/SparseBooleanArray;)Z", "isNotEmpty", "remove", "putAll", "(Landroid/util/SparseBooleanArray;Landroid/util/SparseBooleanArray;)V", "Lkotlin/Function2;", "action", "forEach", "(Landroid/util/SparseBooleanArray;Lkotlin/jvm/functions/Function2;)V", "Ln6/I;", "keyIterator", "(Landroid/util/SparseBooleanArray;)Ln6/I;", "Ln6/o;", "valueIterator", "(Landroid/util/SparseBooleanArray;)Ln6/o;", "getSize", "(Landroid/util/SparseBooleanArray;)I", "size", "core-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class SparseBooleanArray {
    public static final boolean contains(android.util.SparseBooleanArray sparseBooleanArray, int i9) {
        return sparseBooleanArray.indexOfKey(i9) >= 0;
    }

    public static final boolean containsKey(android.util.SparseBooleanArray sparseBooleanArray, int i9) {
        return sparseBooleanArray.indexOfKey(i9) >= 0;
    }

    public static final boolean containsValue(android.util.SparseBooleanArray sparseBooleanArray, boolean z9) {
        return sparseBooleanArray.indexOfValue(z9) >= 0;
    }

    public static final void forEach(android.util.SparseBooleanArray sparseBooleanArray, Function2<? super Integer, ? super Boolean, Unit> function2) {
        int size = sparseBooleanArray.size();
        for (int i9 = 0; i9 < size; i9++) {
            function2.mo26418invoke(Integer.valueOf(sparseBooleanArray.keyAt(i9)), Boolean.valueOf(sparseBooleanArray.valueAt(i9)));
        }
    }

    public static final boolean getOrDefault(android.util.SparseBooleanArray sparseBooleanArray, int i9, boolean z9) {
        return sparseBooleanArray.get(i9, z9);
    }

    public static final boolean getOrElse(android.util.SparseBooleanArray sparseBooleanArray, int i9, InterfaceC0107a<Boolean> interfaceC0107a) {
        int iIndexOfKey = sparseBooleanArray.indexOfKey(i9);
        return iIndexOfKey >= 0 ? sparseBooleanArray.valueAt(iIndexOfKey) : interfaceC0107a.invoke().booleanValue();
    }

    public static final int getSize(android.util.SparseBooleanArray sparseBooleanArray) {
        return sparseBooleanArray.size();
    }

    public static final boolean isEmpty(android.util.SparseBooleanArray sparseBooleanArray) {
        return sparseBooleanArray.size() == 0;
    }

    public static final boolean isNotEmpty(android.util.SparseBooleanArray sparseBooleanArray) {
        return sparseBooleanArray.size() != 0;
    }

    public static final PrimitiveIterators keyIterator(final android.util.SparseBooleanArray sparseBooleanArray) {
        return new PrimitiveIterators() { // from class: androidx.core.util.SparseBooleanArrayKt.keyIterator.1
            private int index;

            public final int getIndex() {
                return this.index;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < sparseBooleanArray.size();
            }

            @Override // p386n6.PrimitiveIterators
            public int nextInt() {
                android.util.SparseBooleanArray sparseBooleanArray2 = sparseBooleanArray;
                int i9 = this.index;
                this.index = i9 + 1;
                return sparseBooleanArray2.keyAt(i9);
            }

            public final void setIndex(int i9) {
                this.index = i9;
            }
        };
    }

    public static final android.util.SparseBooleanArray plus(android.util.SparseBooleanArray sparseBooleanArray, android.util.SparseBooleanArray sparseBooleanArray2) {
        android.util.SparseBooleanArray sparseBooleanArray3 = new android.util.SparseBooleanArray(sparseBooleanArray.size() + sparseBooleanArray2.size());
        putAll(sparseBooleanArray3, sparseBooleanArray);
        putAll(sparseBooleanArray3, sparseBooleanArray2);
        return sparseBooleanArray3;
    }

    public static final void putAll(android.util.SparseBooleanArray sparseBooleanArray, android.util.SparseBooleanArray sparseBooleanArray2) {
        int size = sparseBooleanArray2.size();
        for (int i9 = 0; i9 < size; i9++) {
            sparseBooleanArray.put(sparseBooleanArray2.keyAt(i9), sparseBooleanArray2.valueAt(i9));
        }
    }

    public static final boolean remove(android.util.SparseBooleanArray sparseBooleanArray, int i9, boolean z9) {
        int iIndexOfKey = sparseBooleanArray.indexOfKey(i9);
        if (iIndexOfKey < 0 || z9 != sparseBooleanArray.valueAt(iIndexOfKey)) {
            return false;
        }
        sparseBooleanArray.delete(i9);
        return true;
    }

    public static final void set(android.util.SparseBooleanArray sparseBooleanArray, int i9, boolean z9) {
        sparseBooleanArray.put(i9, z9);
    }

    public static final PrimitiveIterators3 valueIterator(final android.util.SparseBooleanArray sparseBooleanArray) {
        return new PrimitiveIterators3() { // from class: androidx.core.util.SparseBooleanArrayKt.valueIterator.1
            private int index;

            public final int getIndex() {
                return this.index;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < sparseBooleanArray.size();
            }

            @Override // p386n6.PrimitiveIterators3
            public boolean nextBoolean() {
                android.util.SparseBooleanArray sparseBooleanArray2 = sparseBooleanArray;
                int i9 = this.index;
                this.index = i9 + 1;
                return sparseBooleanArray2.valueAt(i9);
            }

            public final void setIndex(int i9) {
                this.index = i9;
            }
        };
    }
}
