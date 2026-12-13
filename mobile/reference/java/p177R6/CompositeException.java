package p177R6;

import ch.qos.logback.classic.net.SyslogAppender;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: renamed from: R6.a, reason: use source file name */
/* JADX INFO: compiled from: CompositeException.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CompositeException extends RuntimeException {

    /* JADX INFO: renamed from: e */
    public final List<Throwable> f8887e;

    /* JADX INFO: renamed from: i */
    public final String f8888i;

    /* JADX INFO: renamed from: j */
    public Throwable f8889j;

    /* JADX INFO: renamed from: R6.a$a */
    /* JADX INFO: compiled from: CompositeException.java */
    public static final class a extends RuntimeException {
        public a(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: R6.a$b */
    /* JADX INFO: compiled from: CompositeException.java */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract b mo10368a(Object obj);
    }

    /* JADX INFO: renamed from: R6.a$c */
    /* JADX INFO: compiled from: CompositeException.java */
    public static final class c extends b {

        /* JADX INFO: renamed from: a */
        public final PrintStream f8890a;

        public c(PrintStream printStream) {
            this.f8890a = printStream;
        }

        @Override // p177R6.CompositeException.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c mo10368a(Object obj) {
            this.f8890a.print(obj);
            return this;
        }
    }

    /* JADX INFO: renamed from: R6.a$d */
    /* JADX INFO: compiled from: CompositeException.java */
    public static final class d extends b {

        /* JADX INFO: renamed from: a */
        public final PrintWriter f8891a;

        public d(PrintWriter printWriter) {
            this.f8891a = printWriter;
        }

        @Override // p177R6.CompositeException.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d mo10368a(Object obj) {
            this.f8891a.print(obj);
            return this;
        }
    }

    public CompositeException(Throwable... thArr) {
        this(thArr == null ? Collections.singletonList(new NullPointerException("exceptions was null")) : Arrays.asList(thArr));
    }

    /* JADX INFO: renamed from: a */
    public final void m10365a(b bVar, Throwable th, String str) {
        bVar.mo10368a(str).mo10368a(th).mo10368a('\n');
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            bVar.mo10368a("\t\tat ").mo10368a(stackTraceElement).mo10368a('\n');
        }
        if (th.getCause() != null) {
            bVar.mo10368a("\tCaused by: ");
            m10365a(bVar, th.getCause(), "");
        }
    }

    /* JADX INFO: renamed from: b */
    public List<Throwable> m10366b() {
        return this.f8887e;
    }

    /* JADX INFO: renamed from: c */
    public final void m10367c(b bVar) {
        bVar.mo10368a(this).mo10368a("\n");
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            bVar.mo10368a("\tat ").mo10368a(stackTraceElement).mo10368a("\n");
        }
        int i10 = 1;
        for (Throwable th : this.f8887e) {
            bVar.mo10368a("  ComposedException ").mo10368a(Integer.valueOf(i10)).mo10368a(" :\n");
            m10365a(bVar, th, SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
            i10++;
        }
        bVar.mo10368a("\n");
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        int i10;
        try {
            if (this.f8889j == null) {
                String property = System.getProperty("line.separator");
                if (this.f8887e.size() > 1) {
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    StringBuilder sb = new StringBuilder();
                    sb.append("Multiple exceptions (");
                    sb.append(this.f8887e.size());
                    sb.append(")");
                    sb.append(property);
                    for (Throwable cause : this.f8887e) {
                        int i11 = 0;
                        while (cause != null) {
                            for (int i12 = 0; i12 < i11; i12++) {
                                sb.append("  ");
                            }
                            sb.append("|-- ");
                            sb.append(cause.getClass().getCanonicalName());
                            sb.append(": ");
                            String message = cause.getMessage();
                            if (message == null || !message.contains(property)) {
                                sb.append(message);
                                sb.append(property);
                            } else {
                                sb.append(property);
                                for (String str : message.split(property)) {
                                    for (int i13 = 0; i13 < i11 + 2; i13++) {
                                        sb.append("  ");
                                    }
                                    sb.append(str);
                                    sb.append(property);
                                }
                            }
                            int i14 = 0;
                            while (true) {
                                i10 = i11 + 2;
                                if (i14 >= i10) {
                                    break;
                                }
                                sb.append("  ");
                                i14++;
                            }
                            StackTraceElement[] stackTrace = cause.getStackTrace();
                            if (stackTrace.length > 0) {
                                sb.append("at ");
                                sb.append(stackTrace[0]);
                                sb.append(property);
                            }
                            if (identityHashMap.containsKey(cause)) {
                                Throwable cause2 = cause.getCause();
                                if (cause2 == null) {
                                    break;
                                }
                                for (int i15 = 0; i15 < i10; i15++) {
                                    sb.append("  ");
                                }
                                sb.append("|-- ");
                                sb.append("(cause not expanded again) ");
                                sb.append(cause2.getClass().getCanonicalName());
                                sb.append(": ");
                                sb.append(cause2.getMessage());
                                sb.append(property);
                                break;
                            }
                            identityHashMap.put(cause, Boolean.TRUE);
                            cause = cause.getCause();
                            i11++;
                        }
                    }
                    this.f8889j = new a(sb.toString().trim());
                } else {
                    this.f8889j = this.f8887e.get(0);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f8889j;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f8888i;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m10367c(new c(printStream));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m10367c(new d(printWriter));
    }

    public CompositeException(Iterable<? extends Throwable> iterable) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (iterable != null) {
            for (Throwable th : iterable) {
                if (th instanceof CompositeException) {
                    linkedHashSet.addAll(((CompositeException) th).m10366b());
                } else if (th != null) {
                    linkedHashSet.add(th);
                } else {
                    linkedHashSet.add(new NullPointerException("Throwable was null!"));
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException("errors was null"));
        }
        if (!linkedHashSet.isEmpty()) {
            List<Throwable> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(linkedHashSet));
            this.f8887e = listUnmodifiableList;
            this.f8888i = listUnmodifiableList.size() + " exceptions occurred. ";
            return;
        }
        throw new IllegalArgumentException("errors is empty");
    }
}
