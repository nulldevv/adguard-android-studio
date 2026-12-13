package p231Z5;

import ch.qos.logback.classic.net.SyslogAppender;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: renamed from: Z5.a, reason: use source file name */
/* JADX INFO: compiled from: CompositeException.java */
/* JADX INFO: loaded from: classes2.dex */
public final class CompositeException extends RuntimeException {

    /* JADX INFO: renamed from: e */
    public final List<Throwable> f6854e;

    /* JADX INFO: renamed from: i */
    public final String f6855i;

    /* JADX INFO: renamed from: j */
    public Throwable f6856j;

    /* JADX INFO: renamed from: Z5.a$a */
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

    /* JADX INFO: renamed from: Z5.a$b */
    /* JADX INFO: compiled from: CompositeException.java */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract b mo8481a(Object obj);
    }

    /* JADX INFO: renamed from: Z5.a$c */
    /* JADX INFO: compiled from: CompositeException.java */
    public static final class c extends b {

        /* JADX INFO: renamed from: a */
        public final PrintStream f6857a;

        public c(PrintStream printStream) {
            this.f6857a = printStream;
        }

        @Override // p231Z5.CompositeException.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c mo8481a(Object obj) {
            this.f6857a.print(obj);
            return this;
        }
    }

    /* JADX INFO: renamed from: Z5.a$d */
    /* JADX INFO: compiled from: CompositeException.java */
    public static final class d extends b {

        /* JADX INFO: renamed from: a */
        public final PrintWriter f6858a;

        public d(PrintWriter printWriter) {
            this.f6858a = printWriter;
        }

        @Override // p231Z5.CompositeException.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d mo8481a(Object obj) {
            this.f6858a.print(obj);
            return this;
        }
    }

    public CompositeException(Throwable... thArr) {
        this(thArr == null ? Collections.singletonList(new NullPointerException("exceptions was null")) : Arrays.asList(thArr));
    }

    /* JADX INFO: renamed from: a */
    public final void m8478a(b bVar, Throwable th, String str) {
        bVar.mo8481a(str).mo8481a(th).mo8481a('\n');
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            bVar.mo8481a("\t\tat ").mo8481a(stackTraceElement).mo8481a('\n');
        }
        if (th.getCause() != null) {
            bVar.mo8481a("\tCaused by: ");
            m8478a(bVar, th.getCause(), "");
        }
    }

    /* JADX INFO: renamed from: b */
    public List<Throwable> m8479b() {
        return this.f6854e;
    }

    /* JADX INFO: renamed from: c */
    public final void m8480c(b bVar) {
        bVar.mo8481a(this).mo8481a("\n");
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            bVar.mo8481a("\tat ").mo8481a(stackTraceElement).mo8481a("\n");
        }
        int i9 = 1;
        for (Throwable th : this.f6854e) {
            bVar.mo8481a("  ComposedException ").mo8481a(Integer.valueOf(i9)).mo8481a(" :\n");
            m8478a(bVar, th, SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
            i9++;
        }
        bVar.mo8481a("\n");
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        int i9;
        try {
            if (this.f6856j == null) {
                String property = System.getProperty("line.separator");
                if (this.f6854e.size() > 1) {
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    StringBuilder sb = new StringBuilder();
                    sb.append("Multiple exceptions (");
                    sb.append(this.f6854e.size());
                    sb.append(")");
                    sb.append(property);
                    for (Throwable cause : this.f6854e) {
                        int i10 = 0;
                        while (cause != null) {
                            for (int i11 = 0; i11 < i10; i11++) {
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
                                    for (int i12 = 0; i12 < i10 + 2; i12++) {
                                        sb.append("  ");
                                    }
                                    sb.append(str);
                                    sb.append(property);
                                }
                            }
                            int i13 = 0;
                            while (true) {
                                i9 = i10 + 2;
                                if (i13 >= i9) {
                                    break;
                                }
                                sb.append("  ");
                                i13++;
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
                                for (int i14 = 0; i14 < i9; i14++) {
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
                            i10++;
                        }
                    }
                    this.f6856j = new a(sb.toString().trim());
                } else {
                    this.f6856j = this.f6854e.get(0);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f6856j;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f6855i;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m8480c(new c(printStream));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m8480c(new d(printWriter));
    }

    public CompositeException(Iterable<? extends Throwable> iterable) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (iterable != null) {
            for (Throwable th : iterable) {
                if (th instanceof CompositeException) {
                    linkedHashSet.addAll(((CompositeException) th).m8479b());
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
            this.f6854e = listUnmodifiableList;
            this.f6855i = listUnmodifiableList.size() + " exceptions occurred. ";
            return;
        }
        throw new IllegalArgumentException("errors is empty");
    }
}
