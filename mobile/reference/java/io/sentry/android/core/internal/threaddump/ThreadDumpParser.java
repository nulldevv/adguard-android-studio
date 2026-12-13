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
/* JADX INFO: loaded from: classes3.dex */
public class ThreadDumpParser {

    /* JADX INFO: renamed from: d */
    public static final Pattern f34545d = Pattern.compile("\"(.*)\" (.*) ?prio=(\\d+)\\s+tid=(\\d+)\\s*(.*)");

    /* JADX INFO: renamed from: e */
    public static final Pattern f34546e = Pattern.compile("\"(.*)\" (.*) ?sysTid=(\\d+)");

    /* JADX INFO: renamed from: f */
    public static final Pattern f34547f = Pattern.compile(" *(?:native: )?#\\d+ \\S+ [0-9a-fA-F]+\\s+(.*?)\\s+\\((.*)\\+(\\d+)\\)(?: \\(.*\\))?");

    /* JADX INFO: renamed from: g */
    public static final Pattern f34548g = Pattern.compile(" *(?:native: )?#\\d+ \\S+ [0-9a-fA-F]+\\s+(.*)\\s*\\(?(.*)\\)?(?: \\(.*\\))?");

    /* JADX INFO: renamed from: h */
    public static final Pattern f34549h = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\((.*):([\\d-]+)\\)");

    /* JADX INFO: renamed from: i */
    public static final Pattern f34550i = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\(Native method\\)");

    /* JADX INFO: renamed from: j */
    public static final Pattern f34551j = Pattern.compile(" *- locked \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* JADX INFO: renamed from: k */
    public static final Pattern f34552k = Pattern.compile(" *- sleeping on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* JADX INFO: renamed from: l */
    public static final Pattern f34553l = Pattern.compile(" *- waiting on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* JADX INFO: renamed from: m */
    public static final Pattern f34554m = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* JADX INFO: renamed from: n */
    public static final Pattern f34555n = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)(?: held by thread (\\d+))");

    /* JADX INFO: renamed from: o */
    public static final Pattern f34556o = Pattern.compile(" *- waiting to lock an unknown object");

    /* JADX INFO: renamed from: p */
    public static final Pattern f34557p = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: a */
    public final SentryOptions f34558a;

    /* JADX INFO: renamed from: b */
    public final boolean f34559b;

    /* JADX INFO: renamed from: c */
    public final SentryStackTraceFactory f34560c;

    public ThreadDumpParser(SentryOptions sentryOptions, boolean z9) {
        this.f34558a = sentryOptions;
        this.f34559b = z9;
        this.f34560c = new SentryStackTraceFactory(sentryOptions);
    }

    /* JADX INFO: renamed from: a */
    public final void m30976a(SentryThread sentryThread, SentryLockReason sentryLockReason) {
        Map<String, SentryLockReason> mapM32260k = sentryThread.m32260k();
        if (mapM32260k == null) {
            mapM32260k = new HashMap<>();
        }
        SentryLockReason sentryLockReason2 = mapM32260k.get(sentryLockReason.m31749f());
        if (sentryLockReason2 != null) {
            sentryLockReason2.m31755l(Math.max(sentryLockReason2.m31750g(), sentryLockReason.m31750g()));
        } else {
            mapM32260k.put(sentryLockReason.m31749f(), new SentryLockReason(sentryLockReason));
        }
        sentryThread.m32269t(mapM32260k);
    }

    /* JADX INFO: renamed from: b */
    public final Integer m30977b(Matcher matcher, int i10, Integer num) {
        String strGroup = matcher.group(i10);
        return (strGroup == null || strGroup.length() == 0) ? num : Integer.valueOf(Integer.parseInt(strGroup));
    }

    /* JADX INFO: renamed from: c */
    public final Long m30978c(Matcher matcher, int i10, Long l10) {
        String strGroup = matcher.group(i10);
        return (strGroup == null || strGroup.length() == 0) ? l10 : Long.valueOf(Long.parseLong(strGroup));
    }

    /* JADX INFO: renamed from: d */
    public final Integer m30979d(Matcher matcher, int i10, Integer num) {
        String strGroup = matcher.group(i10);
        if (strGroup == null || strGroup.length() == 0) {
            return num;
        }
        int i11 = Integer.parseInt(strGroup);
        return i11 >= 0 ? Integer.valueOf(i11) : num;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m30980e(Matcher matcher, String str) {
        matcher.reset(str);
        return matcher.matches();
    }

    /* JADX INFO: renamed from: f */
    public List<SentryThread> m30981f(Lines lines) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = f34545d.matcher("");
        Matcher matcher2 = f34546e.matcher("");
        while (lines.m30973a()) {
            Line lineM30974b = lines.m30974b();
            if (lineM30974b == null) {
                this.f34558a.getLogger().mo30037c(SentryLevel.WARNING, "Internal error while parsing thread dump.", new Object[0]);
                return arrayList;
            }
            String str = lineM30974b.f34540b;
            if (m30980e(matcher, str) || m30980e(matcher2, str)) {
                lines.m30975d();
                SentryThread sentryThreadM30983h = m30983h(lines);
                if (sentryThreadM30983h != null) {
                    arrayList.add(sentryThreadM30983h);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final SentryStackTrace m30982g(Lines lines, SentryThread sentryThread) {
        Matcher matcher;
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = f34547f.matcher("");
        Matcher matcher3 = f34548g.matcher("");
        Matcher matcher4 = f34549h.matcher("");
        Matcher matcher5 = f34550i.matcher("");
        Matcher matcher6 = f34551j.matcher("");
        Matcher matcher7 = f34553l.matcher("");
        Matcher matcher8 = f34552k.matcher("");
        Matcher matcher9 = f34555n.matcher("");
        Matcher matcher10 = f34554m.matcher("");
        Matcher matcher11 = f34556o.matcher("");
        Matcher matcher12 = f34557p.matcher("");
        SentryStackFrame sentryStackFrame = null;
        while (lines.m30973a()) {
            Line lineM30974b = lines.m30974b();
            if (lineM30974b == null) {
                this.f34558a.getLogger().mo30037c(SentryLevel.WARNING, "Internal error while parsing thread dump.", new Object[0]);
                break;
            }
            String str = lineM30974b.f34540b;
            Matcher matcher13 = matcher12;
            if (m30980e(matcher2, str)) {
                SentryStackFrame sentryStackFrame2 = new SentryStackFrame();
                sentryStackFrame2.m32230A(matcher2.group(1));
                sentryStackFrame2.m32235u(matcher2.group(2));
                sentryStackFrame2.m32237w(m30977b(matcher2, 3, null));
                arrayList.add(sentryStackFrame2);
            } else {
                if (m30980e(matcher3, str)) {
                    SentryStackFrame sentryStackFrame3 = new SentryStackFrame();
                    sentryStackFrame3.m32230A(matcher3.group(1));
                    sentryStackFrame3.m32235u(matcher3.group(2));
                    arrayList.add(sentryStackFrame3);
                } else {
                    matcher = matcher2;
                    if (m30980e(matcher4, str)) {
                        sentryStackFrame = new SentryStackFrame();
                        String str2 = String.format("%s.%s", matcher4.group(1), matcher4.group(2));
                        sentryStackFrame.m32239y(str2);
                        sentryStackFrame.m32235u(matcher4.group(3));
                        sentryStackFrame.m32234t(matcher4.group(4));
                        sentryStackFrame.m32237w(m30979d(matcher4, 5, null));
                        sentryStackFrame.m32236v(this.f34560c.m32875f(str2));
                        arrayList.add(sentryStackFrame);
                    } else if (m30980e(matcher5, str)) {
                        sentryStackFrame = new SentryStackFrame();
                        String str3 = String.format("%s.%s", matcher5.group(1), matcher5.group(2));
                        sentryStackFrame.m32239y(str3);
                        sentryStackFrame.m32235u(matcher5.group(3));
                        sentryStackFrame.m32236v(this.f34560c.m32875f(str3));
                        arrayList.add(sentryStackFrame);
                    } else if (m30980e(matcher6, str)) {
                        if (sentryStackFrame != null) {
                            SentryLockReason sentryLockReason = new SentryLockReason();
                            sentryLockReason.m31755l(1);
                            sentryLockReason.m31751h(matcher6.group(1));
                            sentryLockReason.m31753j(matcher6.group(2));
                            sentryLockReason.m31752i(matcher6.group(3));
                            sentryStackFrame.m32238x(sentryLockReason);
                            m30976a(sentryThread, sentryLockReason);
                        }
                    } else if (m30980e(matcher7, str)) {
                        if (sentryStackFrame != null) {
                            SentryLockReason sentryLockReason2 = new SentryLockReason();
                            sentryLockReason2.m31755l(2);
                            sentryLockReason2.m31751h(matcher7.group(1));
                            sentryLockReason2.m31753j(matcher7.group(2));
                            sentryLockReason2.m31752i(matcher7.group(3));
                            sentryStackFrame.m32238x(sentryLockReason2);
                            m30976a(sentryThread, sentryLockReason2);
                        }
                    } else if (!m30980e(matcher8, str)) {
                        if (!m30980e(matcher9, str)) {
                            if (!m30980e(matcher10, str)) {
                                if (!m30980e(matcher11, str)) {
                                    if (str.length() == 0) {
                                        break;
                                    }
                                    matcher12 = matcher13;
                                    if (m30980e(matcher12, str)) {
                                        break;
                                    }
                                } else if (sentryStackFrame != null) {
                                    SentryLockReason sentryLockReason3 = new SentryLockReason();
                                    sentryLockReason3.m31755l(8);
                                    sentryStackFrame.m32238x(sentryLockReason3);
                                    m30976a(sentryThread, sentryLockReason3);
                                }
                            } else if (sentryStackFrame != null) {
                                SentryLockReason sentryLockReason4 = new SentryLockReason();
                                sentryLockReason4.m31755l(8);
                                sentryLockReason4.m31751h(matcher10.group(1));
                                sentryLockReason4.m31753j(matcher10.group(2));
                                sentryLockReason4.m31752i(matcher10.group(3));
                                sentryStackFrame.m32238x(sentryLockReason4);
                                m30976a(sentryThread, sentryLockReason4);
                            }
                        } else if (sentryStackFrame != null) {
                            SentryLockReason sentryLockReason5 = new SentryLockReason();
                            sentryLockReason5.m31755l(8);
                            sentryLockReason5.m31751h(matcher9.group(1));
                            sentryLockReason5.m31753j(matcher9.group(2));
                            sentryLockReason5.m31752i(matcher9.group(3));
                            sentryLockReason5.m31754k(m30978c(matcher9, 4, null));
                            sentryStackFrame.m32238x(sentryLockReason5);
                            m30976a(sentryThread, sentryLockReason5);
                        }
                        matcher12 = matcher13;
                    } else if (sentryStackFrame != null) {
                        SentryLockReason sentryLockReason6 = new SentryLockReason();
                        sentryLockReason6.m31755l(4);
                        sentryLockReason6.m31751h(matcher8.group(1));
                        sentryLockReason6.m31753j(matcher8.group(2));
                        sentryLockReason6.m31752i(matcher8.group(3));
                        sentryStackFrame.m32238x(sentryLockReason6);
                        m30976a(sentryThread, sentryLockReason6);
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
        sentryStackTrace.m32246e(Boolean.TRUE);
        return sentryStackTrace;
    }

    /* JADX INFO: renamed from: h */
    public final SentryThread m30983h(Lines lines) {
        SentryThread sentryThread = new SentryThread();
        Matcher matcher = f34545d.matcher("");
        Matcher matcher2 = f34546e.matcher("");
        if (!lines.m30973a()) {
            return null;
        }
        Line lineM30974b = lines.m30974b();
        boolean z9 = false;
        if (lineM30974b == null) {
            this.f34558a.getLogger().mo30037c(SentryLevel.WARNING, "Internal error while parsing thread dump.", new Object[0]);
            return null;
        }
        if (m30980e(matcher, lineM30974b.f34540b)) {
            Long lM30978c = m30978c(matcher, 4, null);
            if (lM30978c == null) {
                this.f34558a.getLogger().mo30037c(SentryLevel.DEBUG, "No thread id in the dump, skipping thread.", new Object[0]);
                return null;
            }
            sentryThread.m32270u(lM30978c);
            sentryThread.m32272w(matcher.group(1));
            String strGroup = matcher.group(5);
            if (strGroup != null) {
                if (strGroup.contains(" ")) {
                    sentryThread.m32275z(strGroup.substring(0, strGroup.indexOf(32)));
                } else {
                    sentryThread.m32275z(strGroup);
                }
            }
        } else if (m30980e(matcher2, lineM30974b.f34540b)) {
            Long lM30978c2 = m30978c(matcher2, 3, null);
            if (lM30978c2 == null) {
                this.f34558a.getLogger().mo30037c(SentryLevel.DEBUG, "No thread id in the dump, skipping thread.", new Object[0]);
                return null;
            }
            sentryThread.m32270u(lM30978c2);
            sentryThread.m32272w(matcher2.group(1));
        }
        String strM32262m = sentryThread.m32262m();
        if (strM32262m != null) {
            boolean zEquals = strM32262m.equals("main");
            sentryThread.m32271v(Boolean.valueOf(zEquals));
            sentryThread.m32266q(Boolean.valueOf(zEquals));
            if (zEquals && !this.f34559b) {
                z9 = true;
            }
            sentryThread.m32267r(Boolean.valueOf(z9));
        }
        sentryThread.m32274y(m30982g(lines, sentryThread));
        return sentryThread;
    }
}
