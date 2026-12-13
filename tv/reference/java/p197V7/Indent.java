package p197V7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p188U7._Sequences;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: V7.q, reason: use source file name */
/* JADX INFO: compiled from: Indent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u000b2\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"", "g", "(Ljava/lang/String;)Ljava/lang/String;", "newIndent", "f", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "indent", "e", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)I", "Lkotlin/Function1;", "c", "(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/text/StringsKt")
public class Indent extends Appendable {

    /* JADX INFO: renamed from: V7.q$a */
    /* JADX INFO: compiled from: Indent.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "line", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public static final a f5984e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String line) {
            Intrinsics.m19859f(line, "line");
            return line;
        }
    }

    /* JADX INFO: renamed from: V7.q$b */
    /* JADX INFO: compiled from: Indent.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "line", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f5985e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(1);
            this.f5985e = str;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String line) {
            Intrinsics.m19859f(line, "line");
            return this.f5985e + line;
        }
    }

    /* JADX INFO: renamed from: V7.q$c */
    /* JADX INFO: compiled from: Indent.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "it", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f5986e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(1);
            this.f5986e = str;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String it) {
            Intrinsics.m19859f(it, "it");
            if (StringsJVM.m7143y(it)) {
                return it.length() < this.f5986e.length() ? this.f5986e : it;
            }
            return this.f5986e + it;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Function1<String, String> m7107c(String str) {
        return str.length() == 0 ? a.f5984e : new b(str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final int m7108d(String str) {
        int length = str.length();
        int i9 = 0;
        while (i9 < length) {
            if (!CharJVM.m6995c(str.charAt(i9))) {
                if (i9 == -1) {
                    return str.length();
                }
                return i9;
            }
            i9++;
        }
        i9 = -1;
        if (i9 == -1) {
            return str.length();
        }
        return i9;
    }

    /* JADX INFO: renamed from: e */
    public static String m7109e(String str, String indent) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(indent, "indent");
        return _Sequences.m6925w(_Sequences.m6927y(Strings2.m7202j0(str), new c(indent)), "\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: f */
    public static final String m7110f(String str, String newIndent) {
        String strInvoke;
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(newIndent, "newIndent");
        List<String> listM7203k0 = Strings2.m7203k0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM7203k0) {
            if (!StringsJVM.m7143y((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(m7108d((String) it.next())));
        }
        Integer num = (Integer) _Collections.m21877C0(arrayList2);
        int i9 = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (newIndent.length() * listM7203k0.size());
        Function1<String, String> function1M7107c = m7107c(newIndent);
        int iM22327o = Collections5.m22327o(listM7203k0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listM7203k0) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            String str2 = (String) obj2;
            if ((i9 == 0 || i9 == iM22327o) && StringsJVM.m7143y(str2)) {
                str2 = null;
            } else {
                String strM6978h1 = _Strings.m6978h1(str2, iIntValue);
                if (strM6978h1 != null && (strInvoke = function1M7107c.invoke(strM6978h1)) != null) {
                    str2 = strInvoke;
                }
            }
            if (str2 != null) {
                arrayList3.add(str2);
            }
            i9 = i10;
        }
        String string = ((StringBuilder) _Collections.m21929s0(arrayList3, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: g */
    public static String m7111g(String str) {
        Intrinsics.m19859f(str, "<this>");
        return m7110f(str, "");
    }
}
