package p488x8;

import io.sentry.instrumentation.file.SentryFileInputStream;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.StringTokenizer;

/* JADX INFO: renamed from: x8.z0, reason: use source file name */
/* JADX INFO: compiled from: ResolverConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public class ResolverConfig {

    /* JADX INFO: renamed from: d */
    public static ResolverConfig f21709d;

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Class f21710e;

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Class f21711f;

    /* JADX INFO: renamed from: a */
    public String[] f21712a = null;

    /* JADX INFO: renamed from: b */
    public Name3[] f21713b = null;

    /* JADX INFO: renamed from: c */
    public int f21714c = -1;

    static {
        m26106s();
    }

    public ResolverConfig() throws Throwable {
        if (m26115j() || m26117l()) {
            return;
        }
        if (this.f21712a == null || this.f21713b == null) {
            String property = System.getProperty("os.name");
            String property2 = System.getProperty("java.vendor");
            if (property.indexOf("Windows") != -1) {
                if (property.indexOf("95") == -1 && property.indexOf("98") == -1 && property.indexOf("ME") == -1) {
                    m26113h();
                    return;
                } else {
                    m26111f();
                    return;
                }
            }
            if (property.indexOf("NetWare") != -1) {
                m26114i();
            } else if (property2.indexOf("Android") != -1) {
                m26112g();
            } else {
                m26118m();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Class m26104c(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e9) {
            throw new NoClassDefFoundError().initCause(e9);
        }
    }

    /* JADX INFO: renamed from: p */
    public static synchronized ResolverConfig m26105p() {
        return f21709d;
    }

    /* JADX INFO: renamed from: s */
    public static void m26106s() throws Throwable {
        ResolverConfig resolverConfig = new ResolverConfig();
        Class clsM26104c = f21710e;
        if (clsM26104c == null) {
            clsM26104c = m26104c("org.xbill.DNS.ResolverConfig");
            f21710e = clsM26104c;
        }
        synchronized (clsM26104c) {
            f21709d = resolverConfig;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26107a(String str, List list) {
        if (Options2.m26016a("verbose")) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("adding search ");
            stringBuffer.append(str);
            printStream.println(stringBuffer.toString());
        }
        try {
            Name3 name3M25960o = Name3.m25960o(str, Name3.f21611m);
            if (list.contains(name3M25960o)) {
                return;
            }
            list.add(name3M25960o);
        } catch (TextParseException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m26108b(String str, List list) {
        if (list.contains(str)) {
            return;
        }
        if (Options2.m26016a("verbose")) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("adding server ");
            stringBuffer.append(str);
            printStream.println(stringBuffer.toString());
        }
        list.add(str);
    }

    /* JADX INFO: renamed from: d */
    public final void m26109d(List list, List list2) {
        if (this.f21712a == null && list.size() > 0) {
            this.f21712a = (String[]) list.toArray(new String[0]);
        }
        if (this.f21713b != null || list2.size() <= 0) {
            return;
        }
        this.f21713b = (Name3[]) list2.toArray(new Name3[0]);
    }

    /* JADX INFO: renamed from: e */
    public final void m26110e(int i9) {
        if (this.f21714c >= 0 || i9 <= 0) {
            return;
        }
        this.f21714c = i9;
    }

    /* JADX INFO: renamed from: f */
    public final void m26111f() throws Throwable {
        try {
            Runtime runtime = Runtime.getRuntime();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("winipcfg /all /batch ");
            stringBuffer.append("winipcfg.out");
            runtime.exec(stringBuffer.toString()).waitFor();
            File file = new File("winipcfg.out");
            m26119n(SentryFileInputStream.b.m17595a(new FileInputStream(file), file));
            new File("winipcfg.out").delete();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m26112g() throws Throwable {
        ArrayList arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Class clsM26104c = f21711f;
            if (clsM26104c == null) {
                clsM26104c = m26104c("java.lang.String");
                f21711f = clsM26104c;
            }
            Method method = cls.getMethod("get", clsM26104c);
            String[] strArr = {"net.dns1", "net.dns2", "net.dns3", "net.dns4"};
            for (int i9 = 0; i9 < 4; i9++) {
                String str = (String) method.invoke(null, strArr[i9]);
                if (str != null && ((str.matches("^\\d+(\\.\\d+){3}$") || str.matches("^[0-9a-f]+(:[0-9a-f]*)+:[0-9a-f]+$")) && !arrayList.contains(str))) {
                    arrayList.add(str);
                }
            }
        } catch (Exception unused) {
        }
        m26109d(arrayList, arrayList2);
    }

    /* JADX INFO: renamed from: h */
    public final void m26113h() throws Throwable {
        try {
            Process processExec = Runtime.getRuntime().exec("ipconfig /all");
            m26119n(processExec.getInputStream());
            processExec.destroy();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m26114i() {
        m26116k("sys:/etc/resolv.cfg");
    }

    /* JADX INFO: renamed from: j */
    public final boolean m26115j() {
        ArrayList arrayList = new ArrayList(0);
        ArrayList arrayList2 = new ArrayList(0);
        String property = System.getProperty("dns.server");
        if (property != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property, ",");
            while (stringTokenizer.hasMoreTokens()) {
                m26108b(stringTokenizer.nextToken(), arrayList);
            }
        }
        String property2 = System.getProperty("dns.search");
        if (property2 != null) {
            StringTokenizer stringTokenizer2 = new StringTokenizer(property2, ",");
            while (stringTokenizer2.hasMoreTokens()) {
                m26107a(stringTokenizer2.nextToken(), arrayList2);
            }
        }
        m26109d(arrayList, arrayList2);
        return (this.f21712a == null || this.f21713b == null) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    public final void m26116k(String str) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(SentryFileInputStream.b.m17597c(new FileInputStream(str), str)));
            ArrayList arrayList = new ArrayList(0);
            ArrayList arrayList2 = new ArrayList(0);
            int iM26122r = -1;
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.startsWith("nameserver")) {
                        StringTokenizer stringTokenizer = new StringTokenizer(line);
                        stringTokenizer.nextToken();
                        m26108b(stringTokenizer.nextToken(), arrayList);
                    } else if (line.startsWith("domain")) {
                        StringTokenizer stringTokenizer2 = new StringTokenizer(line);
                        stringTokenizer2.nextToken();
                        if (stringTokenizer2.hasMoreTokens() && arrayList2.isEmpty()) {
                            m26107a(stringTokenizer2.nextToken(), arrayList2);
                        }
                    } else if (line.startsWith("search")) {
                        if (!arrayList2.isEmpty()) {
                            arrayList2.clear();
                        }
                        StringTokenizer stringTokenizer3 = new StringTokenizer(line);
                        stringTokenizer3.nextToken();
                        while (stringTokenizer3.hasMoreTokens()) {
                            m26107a(stringTokenizer3.nextToken(), arrayList2);
                        }
                    } else if (line.startsWith("options")) {
                        StringTokenizer stringTokenizer4 = new StringTokenizer(line);
                        stringTokenizer4.nextToken();
                        while (stringTokenizer4.hasMoreTokens()) {
                            String strNextToken = stringTokenizer4.nextToken();
                            if (strNextToken.startsWith("ndots:")) {
                                iM26122r = m26122r(strNextToken);
                            }
                        }
                    }
                } catch (IOException unused) {
                }
            }
            bufferedReader.close();
            m26109d(arrayList, arrayList2);
            m26110e(iM26122r);
        } catch (FileNotFoundException unused2) {
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m26117l() {
        ArrayList arrayList = new ArrayList(0);
        ArrayList arrayList2 = new ArrayList(0);
        try {
            Class<?> cls = Class.forName("sun.net.dns.ResolverConfiguration");
            Object objInvoke = cls.getDeclaredMethod("open", null).invoke(null, null);
            List list = (List) cls.getMethod("nameservers", null).invoke(objInvoke, null);
            List list2 = (List) cls.getMethod("searchlist", null).invoke(objInvoke, null);
            if (list.size() == 0) {
                return false;
            }
            if (list.size() > 0) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    m26108b((String) it.next(), arrayList);
                }
            }
            if (list2.size() > 0) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    m26107a((String) it2.next(), arrayList2);
                }
            }
            m26109d(arrayList, arrayList2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m26118m() {
        m26116k("/etc/resolv.conf");
    }

    /* JADX INFO: renamed from: n */
    public final void m26119n(InputStream inputStream) throws Throwable {
        int iIntValue = Integer.getInteger("org.xbill.DNS.windows.parse.buffer", 8192).intValue();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, iIntValue);
        bufferedInputStream.mark(iIntValue);
        m26120o(bufferedInputStream, null);
        if (this.f21712a == null) {
            try {
                bufferedInputStream.reset();
                m26120o(bufferedInputStream, new Locale("", ""));
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m26120o(InputStream inputStream, Locale locale) throws Throwable {
        Class clsM26104c = f21710e;
        if (clsM26104c == null) {
            clsM26104c = m26104c("org.xbill.DNS.ResolverConfig");
            f21710e = clsM26104c;
        }
        String name = clsM26104c.getPackage().getName();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(name);
        stringBuffer.append(".windows.DNSServer");
        String string = stringBuffer.toString();
        ResourceBundle bundle = locale != null ? ResourceBundle.getBundle(string, locale) : ResourceBundle.getBundle(string);
        String string2 = bundle.getString("host_name");
        String string3 = bundle.getString("primary_dns_suffix");
        String string4 = bundle.getString("dns_suffix");
        String string5 = bundle.getString("dns_servers");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z9 = false;
                boolean z10 = false;
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        m26109d(arrayList, arrayList2);
                        return;
                    }
                    StringTokenizer stringTokenizer = new StringTokenizer(line);
                    if (!stringTokenizer.hasMoreTokens()) {
                        break;
                    }
                    String strNextToken = stringTokenizer.nextToken();
                    if (line.indexOf(":") != -1) {
                        z9 = false;
                        z10 = false;
                    }
                    String str = string2;
                    if (line.indexOf(string2) != -1) {
                        while (stringTokenizer.hasMoreTokens()) {
                            strNextToken = stringTokenizer.nextToken();
                        }
                        try {
                            if (Name3.m25960o(strNextToken, null).m25973r() != 1) {
                                m26107a(strNextToken, arrayList2);
                            }
                        } catch (TextParseException unused) {
                        }
                    } else if (line.indexOf(string3) != -1) {
                        while (stringTokenizer.hasMoreTokens()) {
                            strNextToken = stringTokenizer.nextToken();
                        }
                        if (!strNextToken.equals(":")) {
                            m26107a(strNextToken, arrayList2);
                            z9 = true;
                        }
                    } else if (z9 || line.indexOf(string4) != -1) {
                        while (stringTokenizer.hasMoreTokens()) {
                            strNextToken = stringTokenizer.nextToken();
                        }
                        if (!strNextToken.equals(":")) {
                            m26107a(strNextToken, arrayList2);
                            z9 = true;
                        }
                    } else if (z10 || line.indexOf(string5) != -1) {
                        while (stringTokenizer.hasMoreTokens()) {
                            strNextToken = stringTokenizer.nextToken();
                        }
                        if (!strNextToken.equals(":")) {
                            m26108b(strNextToken, arrayList);
                            z10 = true;
                        }
                    }
                    string2 = str;
                }
            }
        } catch (IOException unused2) {
        }
    }

    /* JADX INFO: renamed from: q */
    public int m26121q() {
        int i9 = this.f21714c;
        if (i9 < 0) {
            return 1;
        }
        return i9;
    }

    /* JADX INFO: renamed from: r */
    public final int m26122r(String str) {
        String strSubstring = str.substring(6);
        try {
            int i9 = Integer.parseInt(strSubstring);
            if (i9 < 0) {
                return -1;
            }
            if (Options2.m26016a("verbose")) {
                PrintStream printStream = System.out;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("setting ndots ");
                stringBuffer.append(strSubstring);
                printStream.println(stringBuffer.toString());
            }
            return i9;
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: t */
    public Name3[] m26123t() {
        return this.f21713b;
    }

    /* JADX INFO: renamed from: u */
    public String m26124u() {
        String[] strArr = this.f21712a;
        if (strArr == null) {
            return null;
        }
        return strArr[0];
    }

    /* JADX INFO: renamed from: v */
    public String[] m26125v() {
        return this.f21712a;
    }
}
