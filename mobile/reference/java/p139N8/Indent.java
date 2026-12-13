package p139N8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p129M8._Sequences;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: N8.q, reason: use source file name */
/* JADX INFO: compiled from: Indent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u000b2\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"", "g", "(Ljava/lang/String;)Ljava/lang/String;", "newIndent", "f", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "indent", "e", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)I", "Lkotlin/Function1;", "c", "(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/text/StringsKt")
public class Indent extends Appendable {

    /* JADX INFO: renamed from: N8.q$a */
    /* JADX INFO: compiled from: Indent.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "line", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public static final a f7627e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String line) {
            Intrinsics3.m34267g(line, "line");
            return line;
        }
    }

    /* JADX INFO: renamed from: N8.q$b */
    /* JADX INFO: compiled from: Indent.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "line", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f7628e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(1);
            this.f7628e = str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String line) {
            Intrinsics3.m34267g(line, "line");
            return this.f7628e + line;
        }
    }

    /* JADX INFO: renamed from: N8.q$c */
    /* JADX INFO: compiled from: Indent.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "it", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f7629e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(1);
            this.f7629e = str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            if (StringsJVM.m8997y(it)) {
                return it.length() < this.f7629e.length() ? this.f7629e : it;
            }
            return this.f7629e + it;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Function1<String, String> m8961c(String str) {
        return str.length() == 0 ? a.f7627e : new b(str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final int m8962d(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (!CharJVM.m8844c(str.charAt(i10))) {
                if (i10 == -1) {
                    return str.length();
                }
                return i10;
            }
            i10++;
        }
        i10 = -1;
        if (i10 == -1) {
            return str.length();
        }
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public static String m8963e(String str, String indent) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(indent, "indent");
        return _Sequences.m8237w(_Sequences.m8239y(Strings2.m9056j0(str), new c(indent)), "\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: f */
    public static final String m8964f(String str, String newIndent) {
        String strInvoke;
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(newIndent, "newIndent");
        List listM9057k0 = Strings2.m9057k0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM9057k0) {
            if (!StringsJVM.m8997y((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(m8962d((String) it.next())));
        }
        Integer num = (Integer) _Collections.m28168B0(arrayList2);
        int i10 = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (newIndent.length() * listM9057k0.size());
        Function1<String, String> function1M8961c = m8961c(newIndent);
        int iM28626o = Collections4.m28626o(listM9057k0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listM9057k0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            String str2 = (String) obj2;
            if ((i10 == 0 || i10 == iM28626o) && StringsJVM.m8997y(str2)) {
                str2 = null;
            } else {
                String strM8825h1 = _Strings.m8825h1(str2, iIntValue);
                if (strM8825h1 != null && (strInvoke = function1M8961c.invoke(strM8825h1)) != null) {
                    str2 = strInvoke;
                }
            }
            if (str2 != null) {
                arrayList3.add(str2);
            }
            i10 = i11;
        }
        String string = ((StringBuilder) _Collections.m28220r0(arrayList3, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: g */
    public static String m8965g(String str) {
        Intrinsics3.m34267g(str, "<this>");
        return m8964f(str, "");
    }
}
