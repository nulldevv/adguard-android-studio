package p509F2;

import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p197V7.StringBuilderJVM;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.MutableCollections;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: F2.g, reason: use source file name */
/* JADX INFO: compiled from: LogFailures.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ'\u0010\u001a\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u000eJ\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0018J\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u0004*\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!RH\u0010'\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040$\u0012\u0004\u0012\u00020\u00070#j\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040$\u0012\u0004\u0012\u00020\u0007`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010&R.\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R.\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010*\u001a\u0004\b)\u0010,\"\u0004\b0\u0010.¨\u00062"}, m19802d2 = {"LF2/g;", "", "<init>", "()V", "", "label", "what", "LF2/c;", "f", "(Ljava/lang/String;Ljava/lang/String;)LF2/c;", "source", "", "failure", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String;", "budget", "Lm6/E;", "h", "(LF2/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "line", "k", "(Ljava/lang/String;)V", "", "g", "(Ljava/lang/String;)Ljava/util/List;", "e", "c", "b", "", "j", "(Ljava/lang/String;)I", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Throwable;)Ljava/lang/String;", "Ljava/lang/Object;", "labelBudgetsLock", "Ljava/util/HashMap;", "Lm6/n;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "labelBudgets", "Lkotlin/Function1;", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "getPlatformChannel$logging_release", "()Lkotlin/jvm/functions/Function1;", "setPlatformChannel$logging_release", "(Lkotlin/jvm/functions/Function1;)V", "platformChannel", "setPlatformLogEntry$logging_release", "platformLogEntry", "logging_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LogFailures2 {

    /* JADX INFO: renamed from: a */
    public static final LogFailures2 f1304a = new LogFailures2();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Object labelBudgetsLock = new Object();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final HashMap<Tuples<String, String>, LogFailures> labelBudgets = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static volatile Function1<? super String, Unit> platformChannel = b.f1310e;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static volatile Function1<? super String, Unit> platformLogEntry = c.f1311e;

    /* JADX INFO: renamed from: F2.g$a */
    /* JADX INFO: compiled from: LogFailures.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1309a;

        static {
            int[] iArr = new int[LogFailures.a.values().length];
            try {
                iArr[LogFailures.a.WRITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogFailures.a.NOTICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogFailures.a.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f1309a = iArr;
        }
    }

    /* JADX INFO: renamed from: F2.g$b */
    /* JADX INFO: compiled from: LogFailures.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "line", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f1310e = new b();

        public b() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m1539a(String line) {
            Intrinsics.m19859f(line, "line");
            LogFailures2 logFailures2 = LogFailures2.f1304a;
            List<String> listM1534g = logFailures2.m1534g(line);
            Function1<String, Unit> function1M1531d = logFailures2.m1531d();
            Iterator<T> it = listM1534g.iterator();
            while (it.hasNext()) {
                function1M1531d.invoke(it.next());
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1539a(str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: F2.g$c */
    /* JADX INFO: compiled from: LogFailures.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f1311e = new c();

        public c() {
            super(1, C0359h.class, "writeToPlatformLog", "writeToPlatformLog(Ljava/lang/String;)V", 1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1540t(str);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m1540t(String p9) {
            Intrinsics.m19859f(p9, "p0");
            C0359h.m1542b(p9);
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m1528a(String source, String what, Throwable failure) {
        Intrinsics.m19859f(source, "source");
        Intrinsics.m19859f(what, "what");
        Intrinsics.m19859f(failure, "failure");
        try {
            return m1530c(source, what, failure);
        } catch (Exception unused) {
            return m1532e(source, what, failure);
        }
    }

    /* JADX INFO: renamed from: b */
    public final List<String> m1529b(String line) {
        int i9;
        if (m1537j(line) <= 900) {
            return CollectionsJVM.m22317e(line);
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < line.length()) {
            int i13 = ((Character.isHighSurrogate(line.charAt(i10)) && (i9 = i10 + 1) < line.length() && Character.isLowSurrogate(line.charAt(i9))) ? 2 : 1) + i10;
            String strSubstring = line.substring(i10, i13);
            Intrinsics.m19858e(strSubstring, "substring(...)");
            int iM1537j = m1537j(strSubstring);
            if (i12 + iM1537j > 900) {
                String strSubstring2 = line.substring(i11, i10);
                Intrinsics.m19858e(strSubstring2, "substring(...)");
                arrayList.add(strSubstring2);
                i12 = 0;
                i11 = i10;
            }
            i12 += iM1537j;
            i10 = i13;
        }
        String strSubstring3 = line.substring(i11);
        Intrinsics.m19858e(strSubstring3, "substring(...)");
        arrayList.add(strSubstring3);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042 A[LOOP:0: B:3:0x001a->B:17:0x0042, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0058 A[EDGE_INSN: B:28:0x0058->B:18:0x0058 BREAK  A[LOOP:0: B:3:0x001a->B:17:0x0042], SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final String m1530c(String source, String what, Throwable failure) {
        StringBuilder sb = new StringBuilder();
        sb.append(f1304a.m1532e(source, what, failure));
        List listM22331s = Collections5.m22331s(failure);
        Throwable cause = failure.getCause();
        loop0: while (cause != null) {
            if ((listM22331s instanceof Collection) && listM22331s.isEmpty()) {
                if (listM22331s.size() <= 8) {
                    break;
                    break;
                }
                sb.append("\nCaused by: ");
                sb.append(f1304a.m1536i(cause));
                listM22331s.add(cause);
                cause = cause.getCause();
            } else {
                Iterator it = listM22331s.iterator();
                while (it.hasNext()) {
                    if (((Throwable) it.next()) == cause) {
                        break loop0;
                    }
                }
                if (listM22331s.size() <= 8) {
                    break;
                }
                sb.append("\nCaused by: ");
                sb.append(f1304a.m1536i(cause));
                listM22331s.add(cause);
                cause = cause.getCause();
            }
        }
        if (cause != null) {
            sb.append("\nCaused by: (the cause chain is cut here)");
        }
        for (String str : _Collections.m21895U0(C0359h.m1541a(failure), 24)) {
            sb.append("\n\tat ");
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: d */
    public final Function1<String, Unit> m1531d() {
        return platformLogEntry;
    }

    /* JADX INFO: renamed from: e */
    public final String m1532e(String source, String what, Throwable failure) {
        return "Logging failure: " + what + " failed in " + source + ": " + m1536i(failure);
    }

    /* JADX INFO: renamed from: f */
    public final LogFailures m1533f(String label, String what) {
        LogFailures logFailures;
        Intrinsics.m19859f(label, "label");
        Intrinsics.m19859f(what, "what");
        synchronized (labelBudgetsLock) {
            try {
                HashMap<Tuples<String, String>, LogFailures> map = labelBudgets;
                Tuples<String, String> tuplesM21624a = Tuples3.m21624a(label, what);
                LogFailures logFailures2 = map.get(tuplesM21624a);
                if (logFailures2 == null) {
                    logFailures2 = new LogFailures();
                    map.put(tuplesM21624a, logFailures2);
                }
                logFailures = logFailures2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return logFailures;
    }

    /* JADX INFO: renamed from: g */
    public final List<String> m1534g(String line) {
        Intrinsics.m19859f(line, "line");
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        List listM7147C0 = Strings2.m7147C0(line, new char[]{'\n'}, false, 0, 6, null);
        ArrayList<String> arrayList2 = new ArrayList();
        Iterator it = listM7147C0.iterator();
        while (it.hasNext()) {
            MutableCollections.m22341C(arrayList2, m1529b((String) it.next()));
        }
        int i9 = 0;
        for (String str : arrayList2) {
            int iM1537j = m1537j(str);
            if (sb.length() > 0 && i9 + 1 + iM1537j > 900) {
                arrayList.add(sb.toString());
                StringBuilderJVM.m7115h(sb);
                i9 = 0;
            }
            if (sb.length() > 0) {
                sb.append('\n');
                i9++;
            }
            sb.append(str);
            i9 += iM1537j;
        }
        if (sb.length() > 0 || arrayList.isEmpty()) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final void m1535h(LogFailures budget, String source, String what, Throwable failure) {
        String strM1528a;
        Intrinsics.m19859f(budget, "budget");
        Intrinsics.m19859f(source, "source");
        Intrinsics.m19859f(what, "what");
        Intrinsics.m19859f(failure, "failure");
        int i9 = a.f1309a[budget.m1519a().ordinal()];
        if (i9 == 1) {
            strM1528a = m1528a(source, what, failure);
        } else {
            if (i9 != 2) {
                return;
            }
            strM1528a = "Logging failure: further " + what + " failures in " + source + " are not reported";
        }
        m1538k(strM1528a);
    }

    /* JADX INFO: renamed from: i */
    public final String m1536i(Throwable th) {
        String strMo3858b = Reflection.m19809b(th.getClass()).mo3858b();
        if (strMo3858b != null) {
            return strMo3858b;
        }
        String strMo3863o = Reflection.m19809b(th.getClass()).mo3863o();
        return strMo3863o == null ? "Throwable" : strMo3863o;
    }

    /* JADX INFO: renamed from: j */
    public final int m1537j(String str) {
        return StringsJVM.m7139u(str).length;
    }

    /* JADX INFO: renamed from: k */
    public final void m1538k(String line) {
        Intrinsics.m19859f(line, "line");
        try {
            platformChannel.invoke(line);
        } catch (Throwable unused) {
        }
    }
}
