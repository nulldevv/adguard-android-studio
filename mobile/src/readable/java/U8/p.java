package U8;

/** LockFreeLinkedList.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0000H\u0001\u00a2\u0006\u0004\b\u0003\u0010\u0004\" \u0010\n\u001a\u00020\u00008\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\b\u0010\t\u001a\u0004\b\u0005\u0010\u0007*\f\b\u0002\u0010\u000b\"\u00020\u00012\u00020\u0001\u00a8\u0006\f"},
    d2 = {"", "LU8/q;", "Lkotlinx/coroutines/internal/Node;", "b", "(Ljava/lang/Object;)LU8/q;", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "getCONDITION_FALSE$annotations", "()V", "CONDITION_FALSE", "Node", "kotlinx-coroutines-core"},
    k = 2,
    mv = {1, 8, 0}
)
public final class p {
    private p() {}

    public static final Object a = new F("CONDITION_FALSE");

    public static final Object a() {
        return a;
    }

    public static final q b(Object value) {
        z value2;
        if (value instanceof z) {
            value2 = (z)value;
        } else {
            value2 = null;
        }

        if (value2 != null) {
            q value3 = value2.a;
            if (value3 != null) {
                return value3;
            }
        }

        kotlin.jvm.internal.p.e(
            value,
            "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
        );
        return (q)value;
    }
}
