package lowered.androidx.arch.core.internal;

/** androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions */
public final class SafeIterableMap$IteratorWithAdditions {
    public boolean mBeforeStart;
    /** Landroidx/arch/core/internal/SafeIterableMap$Entry; */
    public Object mCurrent;
    /** Landroidx/arch/core/internal/SafeIterableMap; */
    public Object this$0;

    /** <init>(Landroidx/arch/core/internal/SafeIterableMap;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) self).this$0 = arg1;
        ((api.androidx.arch.core.internal.SafeIterableMap$SupportRemove) self).$init();
        iA1 = 1;
        ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) self).mBeforeStart = iA1;
        return;
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) self).mBeforeStart;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) self).this$0;
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap) o0).mStart;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) self).mCurrent;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap$Entry) o0).mNext;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i1 = i2;
                case 7:
                    return i1;
            }
        }
    }

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) self).next();
        return o0;
    }

    /** next()Ljava/util/Map$Entry; */
    public static Object next$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) self).mBeforeStart;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) self).mBeforeStart = i0;
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) self).this$0;
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap) o0).mStart;
                    ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) self).mCurrent = o0;
                    block = 6; continue;
                case 2:
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) self).mCurrent;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap$Entry) o0).mNext;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) self).mCurrent = o0;
                case 6:
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) self).mCurrent;
                    return o0;
            }
        }
    }

    /** supportRemove(Landroidx/arch/core/internal/SafeIterableMap$Entry;)V */
    public static void supportRemove(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) self).mCurrent;
                    if (arg1 != o0) { block = 5; continue; }
                case 1:
                    arg1 = ((api.androidx.arch.core.internal.SafeIterableMap$Entry) o0).mPrevious;
                    ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) self).mCurrent = arg1;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) self).mBeforeStart = iA1;
                case 5:
                    return;
            }
        }
    }
}
