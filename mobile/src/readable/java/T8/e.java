package T8;

import S8.f;
import U8.J;
import j7.d;
import j7.g;
import k7.b;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.M;
import l7.h;

/** ChannelFlow.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005\u001a]\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00028\u00012\b\b\u0002\u0010\n\u001a\u00020\t2\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000bH\u0080@\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0010"},
    d2 = {"T", "LS8/f;", "Lj7/g;", "emitContext", "d", "(LS8/f;Lj7/g;)LS8/f;", "V", "newContext", "value", "", "countOrElement", "Lkotlin/Function2;", "Lj7/d;", "block", "b", "(Lj7/g;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lj7/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"},
    k = 2,
    mv = {1, 8, 0}
)
public final class e {
    private e() {}

    public static final f a(f value, g value2) {
        return d(value, value2);
    }

    public static final Object b(g value, Object value2, Object value3, Function2 function2, d value4) {
        value3 = J.c(value, value3);

        try {
            t value5 = new t(value4, value);
            value2 = ((Function2)M.f(function2, 2)).invoke(value2, value5);
        } finally {
            J.a(value, value3);
        }

        if (value2 == b.d()) {
            h.c(value4);
        }

        return value2;
    }

    public static Object c(g value, Object value2, Object value3, Function2 function2, d value4, int number, Object value5) {
        if ((number & 4) != 0) {
            value3 = J.b(value);
        }

        return b(value, value2, value3, function2, value4);
    }

    public static final f d(f value, g value2) {
        if (!(value instanceof s)) {
            value = new v((f)value, value2);
        }

        return (f)value;
    }
}
