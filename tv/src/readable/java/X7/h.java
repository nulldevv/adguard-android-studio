package X7;

import kotlin.jvm.functions.Function2;
import r6.e;
import r6.g;

/** Builders.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aQ\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001\u00a2\u0006\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\n"},
    d2 = {"T", "Lr6/g;", "context", "Lkotlin/Function2;", "LX7/G;", "Lr6/d;", "", "block", "a", "(Lr6/g;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "kotlinx-coroutines-core"},
    k = 5,
    mv = {1, 8, 0},
    xs = "kotlinx/coroutines/BuildersKt"
)
public final class h {
    private h() {}

    public static final Object a(g context, Function2 block) {
        Thread thread = Thread.currentThread();
        e value = (e)context.get(e.h);
        X value2;
        if (value == null) {
            value2 = I0.a.b();
            context = C.d(g0.e, context.plus(value2));
        } else {
            boolean flag = value instanceof X;
            X value3 = null;
            X value4;
            if (flag) {
                value4 = (X)value;
            } else {
                value4 = null;
            }

            label24: {
                if (value4 != null) {
                    if (value4.S0()) {
                        value3 = value4;
                    }

                    if (value3 != null) {
                        value2 = value3;
                        break label24;
                    }
                }

                value2 = I0.a.a();
            }

            context = C.d(g0.e, context);
        }

        X7.e value5 = new X7.e(context, thread, value2);
        value5.I0(I.DEFAULT, value5, block);
        return value5.J0();
    }

    public static Object b(g value, Function2 function2, int number, Object value2) {
        if ((number & 1) != 0) {
            value = r6.h.e;
        }

        return X7.g.c((g)value, function2);
    }
}
