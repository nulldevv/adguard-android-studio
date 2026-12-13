package io.sentry.android.core.internal.threaddump;

import io.sentry.SentryLevel;
import io.sentry.SentryLockReason;
import io.sentry.SentryOptions;
import io.sentry.SentryStackTraceFactory;
import io.sentry.protocol.SentryStackFrame;
import io.sentry.protocol.SentryStackTrace;
import io.sentry.protocol.SentryThread;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: io.sentry.android.core.internal.threaddump.c, reason: use source file name */
/* JADX INFO: compiled from: ThreadDumpParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ThreadDumpParser {

    /* JADX INFO: renamed from: d */
    public static final Pattern f14693d = Pattern.compile("\"(.*)\" (.*) ?prio=(\\d+)\\s+tid=(\\d+)\\s*(.*)");

    /* JADX INFO: renamed from: e */
    public static final Pattern f14694e = Pattern.compile("\"(.*)\" (.*) ?sysTid=(\\d+)");

    /* JADX INFO: renamed from: f */
    public static final Pattern f14695f = Pattern.compile(" *(?:native: )?#\\d+ \\S+ [0-9a-fA-F]+\\s+(.*?)\\s+\\((.*)\\+(\\d+)\\)(?: \\(.*\\))?");

    /* JADX INFO: renamed from: g */
    public static final Pattern f14696g = Pattern.compile(" *(?:native: )?#\\d+ \\S+ [0-9a-fA-F]+\\s+(.*)\\s*\\(?(.*)\\)?(?: \\(.*\\))?");

    /* JADX INFO: renamed from: h */
    public static final Pattern f14697h = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\((.*):([\\d-]+)\\)");

    /* JADX INFO: renamed from: i */
    public static final Pattern f14698i = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\(Native method\\)");

    /* JADX INFO: renamed from: j */
    public static final Pattern f14699j = Pattern.compile(" *- locked \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* JADX INFO: renamed from: k */
    public static final Pattern f14700k = Pattern.compile(" *- sleeping on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* JADX INFO: renamed from: l */
    public static final Pattern f14701l = Pattern.compile(" *- waiting on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* JADX INFO: renamed from: m */
    public static final Pattern f14702m = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* JADX INFO: renamed from: n */
    public static final Pattern f14703n = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)(?: held by thread (\\d+))");

    /* JADX INFO: renamed from: o */
    public static final Pattern f14704o = Pattern.compile(" *- waiting to lock an unknown object");

    /* JADX INFO: renamed from: p */
    public static final Pattern f14705p = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: a */
    public final SentryOptions f14706a;

    /* JADX INFO: renamed from: b */
    public final boolean f14707b;

    /* JADX INFO: renamed from: c */
    public final SentryStackTraceFactory f14708c;

    public ThreadDumpParser(SentryOptions sentryOptions, boolean z9) {
        this.f14706a = sentryOptions;
        this.f14707b = z9;
        this.f14708c = new SentryStackTraceFactory(sentryOptions);
    }

    /* JADX INFO: renamed from: a */
    public final void m16796a(SentryThread sentryThread, SentryLockReason sentryLockReason) {
        Map<String, SentryLockReason> mapM18080k = sentryThread.m18080k();
        if (mapM18080k == null) {
            mapM18080k = new HashMap<>();
        }
        SentryLockReason sentryLockReason2 = mapM18080k.get(sentryLockReason.m17569f());
        if (sentryLockReason2 != null) {
            sentryLockReason2.m17575l(Math.max(sentryLockReason2.m17570g(), sentryLockReason.m17570g()));
        } else {
            mapM18080k.put(sentryLockReason.m17569f(), new SentryLockReason(sentryLockReason));
        }
        sentryThread.m18089t(mapM18080k);
    }

    /* JADX INFO: renamed from: b */
    public final Integer m16797b(Matcher matcher, int i9, Integer num) {
        String strGroup = matcher.group(i9);
        return (strGroup == null || strGroup.length() == 0) ? num : Integer.valueOf(Integer.parseInt(strGroup));
    }

    /* JADX INFO: renamed from: c */
    public final Long m16798c(Matcher matcher, int i9, Long l9) {
        String strGroup = matcher.group(i9);
        return (strGroup == null || strGroup.length() == 0) ? l9 : Long.valueOf(Long.parseLong(strGroup));
    }

    /* JADX INFO: renamed from: d */
    public final Integer m16799d(Matcher matcher, int i9, Integer num) {
        String strGroup = matcher.group(i9);
        if (strGroup == null || strGroup.length() == 0) {
            return num;
        }
        int i10 = Integer.parseInt(strGroup);
        return i10 >= 0 ? Integer.valueOf(i10) : num;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m16800e(Matcher matcher, String str) {
        matcher.reset(str);
        return matcher.matches();
    }

    /* JADX INFO: renamed from: f */
    public List<SentryThread> m16801f(Lines lines) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = f14693d.matcher("");
        Matcher matcher2 = f14694e.matcher("");
        while (lines.m16793a()) {
            Line lineM16794b = lines.m16794b();
            if (lineM16794b == null) {
                this.f14706a.getLogger().mo15857c(SentryLevel.WARNING, "Internal error while parsing thread dump.", new Object[0]);
                return arrayList;
            }
            String str = lineM16794b.f14688b;
            if (m16800e(matcher, str) || m16800e(matcher2, str)) {
                lines.m16795d();
                SentryThread sentryThreadM16803h = m16803h(lines);
                if (sentryThreadM16803h != null) {
                    arrayList.add(sentryThreadM16803h);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final SentryStackTrace m16802g(Lines lines, SentryThread sentryThread) {
        Matcher matcher;
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = f14695f.matcher("");
        Matcher matcher3 = f14696g.matcher("");
        Matcher matcher4 = f14697h.matcher("");
        Matcher matcher5 = f14698i.matcher("");
        Matcher matcher6 = f14699j.matcher("");
        Matcher matcher7 = f14701l.matcher("");
        Matcher matcher8 = f14700k.matcher("");
        Matcher matcher9 = f14703n.matcher("");
        Matcher matcher10 = f14702m.matcher("");
        Matcher matcher11 = f14704o.matcher("");
        Matcher matcher12 = f14705p.matcher("");
        SentryStackFrame sentryStackFrame = null;
        while (lines.m16793a()) {
            Line lineM16794b = lines.m16794b();
            if (lineM16794b == null) {
                this.f14706a.getLogger().mo15857c(SentryLevel.WARNING, "Internal error while parsing thread dump.", new Object[0]);
                break;
            }
            String str = lineM16794b.f14688b;
            Matcher matcher13 = matcher12;
            if (m16800e(matcher2, str)) {
                SentryStackFrame sentryStackFrame2 = new SentryStackFrame();
                sentryStackFrame2.m18050A(matcher2.group(1));
                sentryStackFrame2.m18055u(matcher2.group(2));
                sentryStackFrame2.m18057w(m16797b(matcher2, 3, null));
                arrayList.add(sentryStackFrame2);
            } else {
                if (m16800e(matcher3, str)) {
                    SentryStackFrame sentryStackFrame3 = new SentryStackFrame();
                    sentryStackFrame3.m18050A(matcher3.group(1));
                    sentryStackFrame3.m18055u(matcher3.group(2));
                    arrayList.add(sentryStackFrame3);
                } else {
                    matcher = matcher2;
                    if (m16800e(matcher4, str)) {
                        sentryStackFrame = new SentryStackFrame();
                        String str2 = String.format("%s.%s", matcher4.group(1), matcher4.group(2));
                        sentryStackFrame.m18059y(str2);
                        sentryStackFrame.m18055u(matcher4.group(3));
                        sentryStackFrame.m18054t(matcher4.group(4));
                        sentryStackFrame.m18057w(m16799d(matcher4, 5, null));
                        sentryStackFrame.m18056v(this.f14708c.m18695f(str2));
                        arrayList.add(sentryStackFrame);
                    } else if (m16800e(matcher5, str)) {
                        sentryStackFrame = new SentryStackFrame();
                        String str3 = String.format("%s.%s", matcher5.group(1), matcher5.group(2));
                        sentryStackFrame.m18059y(str3);
                        sentryStackFrame.m18055u(matcher5.group(3));
                        sentryStackFrame.m18056v(this.f14708c.m18695f(str3));
                        arrayList.add(sentryStackFrame);
                    } else if (m16800e(matcher6, str)) {
                        if (sentryStackFrame != null) {
                            SentryLockReason sentryLockReason = new SentryLockReason();
                            sentryLockReason.m17575l(1);
                            sentryLockReason.m17571h(matcher6.group(1));
                            sentryLockReason.m17573j(matcher6.group(2));
                            sentryLockReason.m17572i(matcher6.group(3));
                            sentryStackFrame.m18058x(sentryLockReason);
                            m16796a(sentryThread, sentryLockReason);
                        }
                    } else if (m16800e(matcher7, str)) {
                        if (sentryStackFrame != null) {
                            SentryLockReason sentryLockReason2 = new SentryLockReason();
                            sentryLockReason2.m17575l(2);
                            sentryLockReason2.m17571h(matcher7.group(1));
                            sentryLockReason2.m17573j(matcher7.group(2));
                            sentryLockReason2.m17572i(matcher7.group(3));
                            sentryStackFrame.m18058x(sentryLockReason2);
                            m16796a(sentryThread, sentryLockReason2);
                        }
                    } else if (!m16800e(matcher8, str)) {
                        if (!m16800e(matcher9, str)) {
                            if (!m16800e(matcher10, str)) {
                                if (!m16800e(matcher11, str)) {
                                    if (str.length() == 0) {
                                        break;
                                    }
                                    matcher12 = matcher13;
                                    if (m16800e(matcher12, str)) {
                                        break;
                                    }
                                } else if (sentryStackFrame != null) {
                                    SentryLockReason sentryLockReason3 = new SentryLockReason();
                                    sentryLockReason3.m17575l(8);
                                    sentryStackFrame.m18058x(sentryLockReason3);
                                    m16796a(sentryThread, sentryLockReason3);
                                }
                            } else if (sentryStackFrame != null) {
                                SentryLockReason sentryLockReason4 = new SentryLockReason();
                                sentryLockReason4.m17575l(8);
                                sentryLockReason4.m17571h(matcher10.group(1));
                                sentryLockReason4.m17573j(matcher10.group(2));
                                sentryLockReason4.m17572i(matcher10.group(3));
                                sentryStackFrame.m18058x(sentryLockReason4);
                                m16796a(sentryThread, sentryLockReason4);
                            }
                        } else if (sentryStackFrame != null) {
                            SentryLockReason sentryLockReason5 = new SentryLockReason();
                            sentryLockReason5.m17575l(8);
                            sentryLockReason5.m17571h(matcher9.group(1));
                            sentryLockReason5.m17573j(matcher9.group(2));
                            sentryLockReason5.m17572i(matcher9.group(3));
                            sentryLockReason5.m17574k(m16798c(matcher9, 4, null));
                            sentryStackFrame.m18058x(sentryLockReason5);
                            m16796a(sentryThread, sentryLockReason5);
                        }
                        matcher12 = matcher13;
                    } else if (sentryStackFrame != null) {
                        SentryLockReason sentryLockReason6 = new SentryLockReason();
                        sentryLockReason6.m17575l(4);
                        sentryLockReason6.m17571h(matcher8.group(1));
                        sentryLockReason6.m17573j(matcher8.group(2));
                        sentryLockReason6.m17572i(matcher8.group(3));
                        sentryStackFrame.m18058x(sentryLockReason6);
                        m16796a(sentryThread, sentryLockReason6);
                    }
                    matcher12 = matcher13;
                }
                matcher2 = matcher;
            }
            matcher = matcher2;
            matcher12 = matcher13;
            sentryStackFrame = null;
            matcher2 = matcher;
        }
        Collections.reverse(arrayList);
        SentryStackTrace sentryStackTrace = new SentryStackTrace(arrayList);
        sentryStackTrace.m18066e(Boolean.TRUE);
        return sentryStackTrace;
    }

    /* JADX INFO: renamed from: h */
    public final SentryThread m16803h(Lines lines) {
        SentryThread sentryThread = new SentryThread();
        Matcher matcher = f14693d.matcher("");
        Matcher matcher2 = f14694e.matcher("");
        if (!lines.m16793a()) {
            return null;
        }
        Line lineM16794b = lines.m16794b();
        boolean z9 = false;
        if (lineM16794b == null) {
            this.f14706a.getLogger().mo15857c(SentryLevel.WARNING, "Internal error while parsing thread dump.", new Object[0]);
            return null;
        }
        if (m16800e(matcher, lineM16794b.f14688b)) {
            Long lM16798c = m16798c(matcher, 4, null);
            if (lM16798c == null) {
                this.f14706a.getLogger().mo15857c(SentryLevel.DEBUG, "No thread id in the dump, skipping thread.", new Object[0]);
                return null;
            }
            sentryThread.m18090u(lM16798c);
            sentryThread.m18092w(matcher.group(1));
            String strGroup = matcher.group(5);
            if (strGroup != null) {
                if (strGroup.contains(" ")) {
                    sentryThread.m18095z(strGroup.substring(0, strGroup.indexOf(32)));
                } else {
                    sentryThread.m18095z(strGroup);
                }
            }
        } else if (m16800e(matcher2, lineM16794b.f14688b)) {
            Long lM16798c2 = m16798c(matcher2, 3, null);
            if (lM16798c2 == null) {
                this.f14706a.getLogger().mo15857c(SentryLevel.DEBUG, "No thread id in the dump, skipping thread.", new Object[0]);
                return null;
            }
            sentryThread.m18090u(lM16798c2);
            sentryThread.m18092w(matcher2.group(1));
        }
        String strM18082m = sentryThread.m18082m();
        if (strM18082m != null) {
            boolean zEquals = strM18082m.equals("main");
            sentryThread.m18091v(Boolean.valueOf(zEquals));
            sentryThread.m18086q(Boolean.valueOf(zEquals));
            if (zEquals && !this.f14707b) {
                z9 = true;
            }
            sentryThread.m18087r(Boolean.valueOf(z9));
        }
        sentryThread.m18094y(m16802g(lines, sentryThread));
        return sentryThread;
    }
}
