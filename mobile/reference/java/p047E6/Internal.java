package p047E6;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.squareup.wire.AbstractC7871q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p008A7.KDeclarationContainer;
import p139N8.Strings2;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: E6.f, reason: use source file name */
/* JADX INFO: compiled from: Internal.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u001a/\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a3\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001aM\u0010\r\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000b2\u0016\u0010\u000f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b0\u000e\"\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u0011\u001a\u0015\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0016\u001a\u00020\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\f\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\u0014¨\u0006\u0019"}, m34209d2 = {"T", "", Action.NAME_ATTRIBUTE, "", "list", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "Lcom/squareup/wire/q;", "adapter", "a", "(Ljava/util/List;Lcom/squareup/wire/q;)Ljava/util/List;", "", "b", "c", "", "rest", "", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)I", "value", "e", "(Ljava/lang/String;)Ljava/lang/String;", "values", "f", "(Ljava/util/List;)Ljava/lang/String;", "oneOfName", "wire-runtime"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "com/squareup/wire/internal/Internal")
public final /* synthetic */ class Internal {

    /* JADX INFO: renamed from: E6.f$a */
    /* JADX INFO: compiled from: Internal.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReference implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public static final a f1884e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "sanitize";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34218d(Internal.class, "wire-runtime");
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "sanitize(Ljava/lang/String;)Ljava/lang/String;";
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final String invoke(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            return C0482d.m2954f(p10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> List<T> m2957a(List<? extends T> list, AbstractC7871q<T> adapter) {
        Intrinsics3.m34267g(list, "<this>");
        Intrinsics3.m34267g(adapter, "adapter");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(adapter.redact(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static final String m2958b(String oneOfName) {
        Intrinsics3.m34267g(oneOfName, "oneOfName");
        String upperCase = (oneOfName + "_keys").toUpperCase(Locale.ROOT);
        Intrinsics3.m34266f(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    /* JADX INFO: renamed from: c */
    public static final int m2959c(Object obj, Object obj2, Object obj3, Object obj4, Object... rest) {
        Intrinsics3.m34267g(rest, "rest");
        int i10 = obj != null ? 1 : 0;
        if (obj2 != null) {
            i10++;
        }
        if (obj3 != null) {
            i10++;
        }
        if (obj4 != null) {
            i10++;
        }
        for (Object obj5 : rest) {
            if (obj5 != null) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: d */
    public static final <T> List<T> m2960d(String name, List<? extends T> list) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(list, "list");
        if (list instanceof MutableOnWriteList) {
            list = (List<T>) ((MutableOnWriteList) list).m2976c();
        }
        if (list == Collections4.m28624m() || (list instanceof ImmutableList)) {
            return (List<T>) list;
        }
        ImmutableList immutableList = new ImmutableList(list);
        if (!immutableList.contains(null)) {
            return immutableList;
        }
        throw new IllegalArgumentException((name + ".contains(null)").toString());
    }

    /* JADX INFO: renamed from: e */
    public static final String m2961e(String value) {
        Intrinsics3.m34267g(value, "value");
        StringBuilder sb = new StringBuilder(value.length());
        for (int i10 = 0; i10 < value.length(); i10++) {
            char cCharAt = value.charAt(i10);
            if (Strings2.m9016O(",[]{}\\", cCharAt, false, 2, null)) {
                sb.append(CoreConstants.ESCAPE_CHAR);
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: f */
    public static final String m2962f(List<String> values) {
        Intrinsics3.m34267g(values, "values");
        return _Collections.m28223u0(values, null, "[", "]", 0, null, a.f1884e, 25, null);
    }
}
