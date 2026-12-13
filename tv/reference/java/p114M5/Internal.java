package p114M5;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.squareup.wire.AbstractC5259q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p079I6.KDeclarationContainer;
import p197V7.Strings2;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: M5.f, reason: use source file name */
/* JADX INFO: compiled from: Internal.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u001a/\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a3\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001aM\u0010\r\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000b2\u0016\u0010\u000f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b0\u000e\"\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u0011\u001a\u0015\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0016\u001a\u00020\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\f\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\u0014¨\u0006\u0019"}, m19802d2 = {"T", "", Action.NAME_ATTRIBUTE, "", "list", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "Lcom/squareup/wire/q;", "adapter", "a", "(Ljava/util/List;Lcom/squareup/wire/q;)Ljava/util/List;", "", "b", "c", "", "rest", "", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)I", "value", "e", "(Ljava/lang/String;)Ljava/lang/String;", "values", "f", "(Ljava/util/List;)Ljava/lang/String;", "oneOfName", "wire-runtime"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "com/squareup/wire/internal/Internal")
public final /* synthetic */ class Internal {

    /* JADX INFO: renamed from: M5.f$a */
    /* JADX INFO: compiled from: Internal.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReference implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public static final a f3444e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "sanitize";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19811d(Internal.class, "wire-runtime");
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "sanitize(Ljava/lang/String;)Ljava/lang/String;";
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final String invoke(String p9) {
            Intrinsics.m19859f(p9, "p0");
            return C0971d.m4155f(p9);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> List<T> m4158a(List<? extends T> list, AbstractC5259q<T> adapter) {
        Intrinsics.m19859f(list, "<this>");
        Intrinsics.m19859f(adapter, "adapter");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(adapter.redact(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static final String m4159b(String oneOfName) {
        Intrinsics.m19859f(oneOfName, "oneOfName");
        String upperCase = (oneOfName + "_keys").toUpperCase(Locale.ROOT);
        Intrinsics.m19858e(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    /* JADX INFO: renamed from: c */
    public static final int m4160c(Object obj, Object obj2, Object obj3, Object obj4, Object... rest) {
        Intrinsics.m19859f(rest, "rest");
        int i9 = obj != null ? 1 : 0;
        if (obj2 != null) {
            i9++;
        }
        if (obj3 != null) {
            i9++;
        }
        if (obj4 != null) {
            i9++;
        }
        for (Object obj5 : rest) {
            if (obj5 != null) {
                i9++;
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: d */
    public static final <T> List<T> m4161d(String name, List<? extends T> list) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(list, "list");
        if (list instanceof MutableOnWriteList) {
            list = (List<T>) ((MutableOnWriteList) list).m4177c();
        }
        if (list == Collections5.m22325m() || (list instanceof ImmutableList)) {
            return (List<T>) list;
        }
        ImmutableList immutableList = new ImmutableList(list);
        if (!immutableList.contains(null)) {
            return immutableList;
        }
        throw new IllegalArgumentException((name + ".contains(null)").toString());
    }

    /* JADX INFO: renamed from: e */
    public static final String m4162e(String value) {
        Intrinsics.m19859f(value, "value");
        StringBuilder sb = new StringBuilder(value.length());
        for (int i9 = 0; i9 < value.length(); i9++) {
            char cCharAt = value.charAt(i9);
            if (Strings2.m7162O(",[]{}\\", cCharAt, false, 2, null)) {
                sb.append(CoreConstants.ESCAPE_CHAR);
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: f */
    public static final String m4163f(List<String> values) {
        Intrinsics.m19859f(values, "values");
        return _Collections.m21932v0(values, null, "[", "]", 0, null, a.f3444e, 25, null);
    }
}
