package p197V7;

import java.io.IOException;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V7.p, reason: use source file name */
/* JADX INFO: compiled from: Appendable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\u00028\u0000\"\f\b\u0000\u0010\u0002*\u00060\u0000j\u0002`\u0001*\u00028\u00002\u0016\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0003\"\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a;\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0002*\u00060\u0000j\u0002`\u00012\u0006\u0010\b\u001a\u00028\u00002\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "T", "", "", "value", "a", "(Ljava/lang/Appendable;[Ljava/lang/CharSequence;)Ljava/lang/Appendable;", "element", "Lkotlin/Function1;", "transform", "Lm6/E;", "b", "(Ljava/lang/Appendable;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/text/StringsKt")
public class Appendable {
    /* JADX INFO: renamed from: a */
    public static <T extends java.lang.Appendable> T m7105a(T t9, CharSequence... value) throws IOException {
        Intrinsics.m19859f(t9, "<this>");
        Intrinsics.m19859f(value, "value");
        for (CharSequence charSequence : value) {
            t9.append(charSequence);
        }
        return t9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static <T> void m7106b(java.lang.Appendable appendable, T t9, Function1<? super T, ? extends CharSequence> function1) {
        Intrinsics.m19859f(appendable, "<this>");
        if (function1 != null) {
            appendable.append(function1.invoke(t9));
            return;
        }
        if (t9 == 0 || (t9 instanceof CharSequence)) {
            appendable.append((CharSequence) t9);
        } else if (t9 instanceof Character) {
            appendable.append(((Character) t9).charValue());
        } else {
            appendable.append(String.valueOf(t9));
        }
    }
}
