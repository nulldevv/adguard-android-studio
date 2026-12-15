package N8;

import kotlin.jvm.functions.Function1;

/** Appendable.kt */
@kotlin.Metadata(
    d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\u00028\u0000\"\f\b\u0000\u0010\u0002*\u00060\u0000j\u0002`\u0001*\u00028\u00002\u0016\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0003\"\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u001a;\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0002*\u00060\u0000j\u0002`\u00012\u0006\u0010\b\u001a\u00028\u00002\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0000\u00a2\u0006\u0004\b\f\u0010\r\u00a8\u0006\u000e"},
    d2 = {"Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "T", "", "", "value", "a", "(Ljava/lang/Appendable;[Ljava/lang/CharSequence;)Ljava/lang/Appendable;", "element", "Lkotlin/Function1;", "transform", "Le7/E;", "b", "(Ljava/lang/Appendable;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "kotlin-stdlib"},
    k = 5,
    mv = {1, 9, 0},
    xs = "kotlin/text/StringsKt"
)
public class p {
    public static Appendable a(Appendable output, CharSequence... values) {
        kotlin.jvm.internal.p.g(output, "<this>");
        kotlin.jvm.internal.p.g(values, "value");
        try {
            for (CharSequence text : values) output.append(text);
            return output;
        } catch (java.io.IOException failure) {
            throw propagate(failure);
        }
    }

    public static void b(Appendable output, Object element, Function1 transform) {
        kotlin.jvm.internal.p.g(output, "<this>");
        try {
            if (transform != null) {
                output.append((CharSequence) transform.invoke(element));
            } else if (element == null || element instanceof CharSequence) {
                output.append((CharSequence) element);
            } else if (element instanceof Character) {
                output.append((Character) element);
            } else {
                output.append(String.valueOf(element));
            }
        } catch (java.io.IOException failure) {
            throw propagate(failure);
        }
    }

    // Kotlin exposes the original exception without declaring a checked exception.
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException propagate(java.io.IOException failure) throws T {
        throw (T) failure;
    }
}
