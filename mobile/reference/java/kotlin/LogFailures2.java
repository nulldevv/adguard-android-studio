package kotlin;

import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p139N8.StringBuilderJVM;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.MutableCollections;
import p334f7._Collections;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C3.g, reason: use source file name */
/* JADX INFO: compiled from: LogFailures.kt */
/* JADX INFO: loaded from: classes2.dex */
@p568kotlin.Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ'\u0010\u001a\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u000eJ\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0018J\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u0004*\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!RH\u0010'\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040$\u0012\u0004\u0012\u00020\u00070#j\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040$\u0012\u0004\u0012\u00020\u0007`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010&R.\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R.\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010*\u001a\u0004\b)\u0010,\"\u0004\b0\u0010.¨\u00062"}, m34209d2 = {"LC3/g;", "", "<init>", "()V", "", "label", "what", "LC3/c;", "f", "(Ljava/lang/String;Ljava/lang/String;)LC3/c;", "source", "", "failure", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String;", "budget", "Le7/E;", "h", "(LC3/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "line", "k", "(Ljava/lang/String;)V", "", "g", "(Ljava/lang/String;)Ljava/util/List;", "e", "c", "b", "", "j", "(Ljava/lang/String;)I", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Throwable;)Ljava/lang/String;", "Ljava/lang/Object;", "labelBudgetsLock", "Ljava/util/HashMap;", "Le7/n;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "labelBudgets", "Lkotlin/Function1;", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "getPlatformChannel$logging_release", "()Lkotlin/jvm/functions/Function1;", "setPlatformChannel$logging_release", "(Lkotlin/jvm/functions/Function1;)V", "platformChannel", "setPlatformLogEntry$logging_release", "platformLogEntry", "logging_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LogFailures2 {

    /* JADX INFO: renamed from: a */
    public static final LogFailures2 f741a = new LogFailures2();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Object labelBudgetsLock = new Object();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final HashMap<Tuples<String, String>, LogFailures> labelBudgets = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static volatile Function1<? super String, Unit> platformChannel = b.f747e;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static volatile Function1<? super String, Unit> platformLogEntry = c.f748e;

    /* JADX INFO: renamed from: C3.g$a */
    /* JADX INFO: compiled from: LogFailures.kt */
    @p568kotlin.Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f746a;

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
            f746a = iArr;
        }
    }

    /* JADX INFO: renamed from: C3.g$b */
    /* JADX INFO: compiled from: LogFailures.kt */
    @p568kotlin.Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "line", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f747e = new b();

        public b() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m1171a(String line) {
            Intrinsics3.m34267g(line, "line");
            LogFailures2 logFailures2 = LogFailures2.f741a;
            List<String> listM1166g = logFailures2.m1166g(line);
            Function1<String, Unit> function1M1163d = logFailures2.m1163d();
            Iterator<T> it = listM1166g.iterator();
            while (it.hasNext()) {
                function1M1163d.invoke(it.next());
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1171a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: C3.g$c */
    /* JADX INFO: compiled from: LogFailures.kt */
    @p568kotlin.Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f748e = new c();

        public c() {
            super(1, C0251h.class, "writeToPlatformLog", "writeToPlatformLog(Ljava/lang/String;)V", 1);
        }

        /* JADX INFO: renamed from: b */
        public final void m1172b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            C0251h.m1174b(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1172b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m1160a(String source, String what, Throwable failure) {
        Intrinsics3.m34267g(source, "source");
        Intrinsics3.m34267g(what, "what");
        Intrinsics3.m34267g(failure, "failure");
        try {
            return m1162c(source, what, failure);
        } catch (Exception unused) {
            return m1164e(source, what, failure);
        }
    }

    /* JADX INFO: renamed from: b */
    public final List<String> m1161b(String line) {
        int i10;
        if (m1169j(line) <= 900) {
            return CollectionsJVM.m28616e(line);
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < line.length()) {
            int i14 = ((Character.isHighSurrogate(line.charAt(i11)) && (i10 = i11 + 1) < line.length() && Character.isLowSurrogate(line.charAt(i10))) ? 2 : 1) + i11;
            String strSubstring = line.substring(i11, i14);
            Intrinsics3.m34266f(strSubstring, "substring(...)");
            int iM1169j = m1169j(strSubstring);
            if (i13 + iM1169j > 900) {
                String strSubstring2 = line.substring(i12, i11);
                Intrinsics3.m34266f(strSubstring2, "substring(...)");
                arrayList.add(strSubstring2);
                i13 = 0;
                i12 = i11;
            }
            i13 += iM1169j;
            i11 = i14;
        }
        String strSubstring3 = line.substring(i12);
        Intrinsics3.m34266f(strSubstring3, "substring(...)");
        arrayList.add(strSubstring3);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042 A[LOOP:0: B:3:0x001a->B:17:0x0042, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0058 A[EDGE_INSN: B:28:0x0058->B:18:0x0058 BREAK  A[LOOP:0: B:3:0x001a->B:17:0x0042], SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final String m1162c(String source, String what, Throwable failure) {
        StringBuilder sb = new StringBuilder();
        sb.append(f741a.m1164e(source, what, failure));
        List listM28630s = Collections4.m28630s(failure);
        Throwable cause = failure.getCause();
        loop0: while (cause != null) {
            if ((listM28630s instanceof Collection) && listM28630s.isEmpty()) {
                if (listM28630s.size() <= 8) {
                    break;
                    break;
                }
                sb.append("\nCaused by: ");
                sb.append(f741a.m1168i(cause));
                listM28630s.add(cause);
                cause = cause.getCause();
            } else {
                Iterator it = listM28630s.iterator();
                while (it.hasNext()) {
                    if (((Throwable) it.next()) == cause) {
                        break loop0;
                    }
                }
                if (listM28630s.size() <= 8) {
                    break;
                }
                sb.append("\nCaused by: ");
                sb.append(f741a.m1168i(cause));
                listM28630s.add(cause);
                cause = cause.getCause();
            }
        }
        if (cause != null) {
            sb.append("\nCaused by: (the cause chain is cut here)");
        }
        for (String str : _Collections.m28187U0(C0251h.m1173a(failure), 24)) {
            sb.append("\n\tat ");
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: d */
    public final Function1<String, Unit> m1163d() {
        return platformLogEntry;
    }

    /* JADX INFO: renamed from: e */
    public final String m1164e(String source, String what, Throwable failure) {
        return "Logging failure: " + what + " failed in " + source + ": " + m1168i(failure);
    }

    /* JADX INFO: renamed from: f */
    public final LogFailures m1165f(String label, String what) {
        LogFailures logFailures;
        Intrinsics3.m34267g(label, "label");
        Intrinsics3.m34267g(what, "what");
        synchronized (labelBudgetsLock) {
            try {
                HashMap<Tuples<String, String>, LogFailures> map = labelBudgets;
                Tuples<String, String> tuplesM27680a = Tuples3.m27680a(label, what);
                LogFailures logFailures2 = map.get(tuplesM27680a);
                if (logFailures2 == null) {
                    logFailures2 = new LogFailures();
                    map.put(tuplesM27680a, logFailures2);
                }
                logFailures = logFailures2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return logFailures;
    }

    /* JADX INFO: renamed from: g */
    public final List<String> m1166g(String line) {
        Intrinsics3.m34267g(line, "line");
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        List listM9001C0 = Strings2.m9001C0(line, new char[]{'\n'}, false, 0, 6, null);
        ArrayList<String> arrayList2 = new ArrayList();
        Iterator it = listM9001C0.iterator();
        while (it.hasNext()) {
            MutableCollections.m28640C(arrayList2, m1161b((String) it.next()));
        }
        int i10 = 0;
        for (String str : arrayList2) {
            int iM1169j = m1169j(str);
            if (sb.length() > 0 && i10 + 1 + iM1169j > 900) {
                arrayList.add(sb.toString());
                StringBuilderJVM.m8969h(sb);
                i10 = 0;
            }
            if (sb.length() > 0) {
                sb.append('\n');
                i10++;
            }
            sb.append(str);
            i10 += iM1169j;
        }
        if (sb.length() > 0 || arrayList.isEmpty()) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final void m1167h(LogFailures budget, String source, String what, Throwable failure) {
        String strM1160a;
        Intrinsics3.m34267g(budget, "budget");
        Intrinsics3.m34267g(source, "source");
        Intrinsics3.m34267g(what, "what");
        Intrinsics3.m34267g(failure, "failure");
        int i10 = a.f746a[budget.m1151a().ordinal()];
        if (i10 == 1) {
            strM1160a = m1160a(source, what, failure);
        } else {
            if (i10 != 2) {
                return;
            }
            strM1160a = "Logging failure: further " + what + " failures in " + source + " are not reported";
        }
        m1170k(strM1160a);
    }

    /* JADX INFO: renamed from: i */
    public final String m1168i(Throwable th) {
        String strMo2015d = Reflection.m34216b(th.getClass()).mo2015d();
        if (strMo2015d != null) {
            return strMo2015d;
        }
        String strMo2019o = Reflection.m34216b(th.getClass()).mo2019o();
        return strMo2019o == null ? "Throwable" : strMo2019o;
    }

    /* JADX INFO: renamed from: j */
    public final int m1169j(String str) {
        return StringsJVM.m8993u(str).length;
    }

    /* JADX INFO: renamed from: k */
    public final void m1170k(String line) {
        Intrinsics3.m34267g(line, "line");
        try {
            platformChannel.invoke(line);
        } catch (Throwable unused) {
        }
    }
}
