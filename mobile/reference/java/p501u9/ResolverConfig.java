package p501u9;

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

/* JADX INFO: renamed from: u9.z0, reason: use source file name */
/* JADX INFO: compiled from: ResolverConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public class ResolverConfig {

    /* JADX INFO: renamed from: d */
    public static ResolverConfig f40617d;

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Class f40618e;

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Class f40619f;

    /* JADX INFO: renamed from: a */
    public String[] f40620a = null;

    /* JADX INFO: renamed from: b */
    public Name3[] f40621b = null;

    /* JADX INFO: renamed from: c */
    public int f40622c = -1;

    static {
        m38794s();
    }

    public ResolverConfig() throws Throwable {
        if (m38803j() || m38805l()) {
            return;
        }
        if (this.f40620a == null || this.f40621b == null) {
            String property = System.getProperty("os.name");
            String property2 = System.getProperty("java.vendor");
            if (property.indexOf("Windows") != -1) {
                if (property.indexOf("95") == -1 && property.indexOf("98") == -1 && property.indexOf("ME") == -1) {
                    m38801h();
                    return;
                } else {
                    m38799f();
                    return;
                }
            }
            if (property.indexOf("NetWare") != -1) {
                m38802i();
            } else if (property2.indexOf("Android") != -1) {
                m38800g();
            } else {
                m38806m();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Class m38792c(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e10) {
            throw new NoClassDefFoundError().initCause(e10);
        }
    }

    /* JADX INFO: renamed from: p */
    public static synchronized ResolverConfig m38793p() {
        return f40617d;
    }

    /* JADX INFO: renamed from: s */
    public static void m38794s() throws Throwable {
        ResolverConfig resolverConfig = new ResolverConfig();
        Class clsM38792c = f40618e;
        if (clsM38792c == null) {
            clsM38792c = m38792c("org.xbill.DNS.ResolverConfig");
            f40618e = clsM38792c;
        }
        synchronized (clsM38792c) {
            f40617d = resolverConfig;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m38795a(String str, List list) {
        if (Options2.m38704a("verbose")) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("adding search ");
            stringBuffer.append(str);
            printStream.println(stringBuffer.toString());
        }
        try {
            Name3 name3M38648n = Name3.m38648n(str, Name3.f40519m);
            if (list.contains(name3M38648n)) {
                return;
            }
            list.add(name3M38648n);
        } catch (TextParseException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m38796b(String str, List list) {
        if (list.contains(str)) {
            return;
        }
        if (Options2.m38704a("verbose")) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("adding server ");
            stringBuffer.append(str);
            printStream.println(stringBuffer.toString());
        }
        list.add(str);
    }

    /* JADX INFO: renamed from: d */
    public final void m38797d(List list, List list2) {
        if (this.f40620a == null && list.size() > 0) {
            this.f40620a = (String[]) list.toArray(new String[0]);
        }
        if (this.f40621b != null || list2.size() <= 0) {
            return;
        }
        this.f40621b = (Name3[]) list2.toArray(new Name3[0]);
    }

    /* JADX INFO: renamed from: e */
    public final void m38798e(int i10) {
        if (this.f40622c >= 0 || i10 <= 0) {
            return;
        }
        this.f40622c = i10;
    }

    /* JADX INFO: renamed from: f */
    public final void m38799f() throws Throwable {
        try {
            Runtime runtime = Runtime.getRuntime();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("winipcfg /all /batch ");
            stringBuffer.append("winipcfg.out");
            runtime.exec(stringBuffer.toString()).waitFor();
            File file = new File("winipcfg.out");
            m38807n(SentryFileInputStream.b.m31775a(new FileInputStream(file), file));
            new File("winipcfg.out").delete();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m38800g() throws Throwable {
        ArrayList arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Class clsM38792c = f40619f;
            if (clsM38792c == null) {
                clsM38792c = m38792c("java.lang.String");
                f40619f = clsM38792c;
            }
            Method method = cls.getMethod("get", clsM38792c);
            String[] strArr = {"net.dns1", "net.dns2", "net.dns3", "net.dns4"};
            for (int i10 = 0; i10 < 4; i10++) {
                String str = (String) method.invoke(null, strArr[i10]);
                if (str != null && ((str.matches("^\\d+(\\.\\d+){3}$") || str.matches("^[0-9a-f]+(:[0-9a-f]*)+:[0-9a-f]+$")) && !arrayList.contains(str))) {
                    arrayList.add(str);
                }
            }
        } catch (Exception unused) {
        }
        m38797d(arrayList, arrayList2);
    }

    /* JADX INFO: renamed from: h */
    public final void m38801h() throws Throwable {
        try {
            Process processExec = Runtime.getRuntime().exec("ipconfig /all");
            m38807n(processExec.getInputStream());
            processExec.destroy();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m38802i() {
        m38804k("sys:/etc/resolv.cfg");
    }

    /* JADX INFO: renamed from: j */
    public final boolean m38803j() {
        ArrayList arrayList = new ArrayList(0);
        ArrayList arrayList2 = new ArrayList(0);
        String property = System.getProperty("dns.server");
        if (property != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property, ",");
            while (stringTokenizer.hasMoreTokens()) {
                m38796b(stringTokenizer.nextToken(), arrayList);
            }
        }
        String property2 = System.getProperty("dns.search");
        if (property2 != null) {
            StringTokenizer stringTokenizer2 = new StringTokenizer(property2, ",");
            while (stringTokenizer2.hasMoreTokens()) {
                m38795a(stringTokenizer2.nextToken(), arrayList2);
            }
        }
        m38797d(arrayList, arrayList2);
        return (this.f40620a == null || this.f40621b == null) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    public final void m38804k(String str) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(SentryFileInputStream.b.m31777c(new FileInputStream(str), str)));
            ArrayList arrayList = new ArrayList(0);
            ArrayList arrayList2 = new ArrayList(0);
            int iM38810r = -1;
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.startsWith("nameserver")) {
                        StringTokenizer stringTokenizer = new StringTokenizer(line);
                        stringTokenizer.nextToken();
                        m38796b(stringTokenizer.nextToken(), arrayList);
                    } else if (line.startsWith("domain")) {
                        StringTokenizer stringTokenizer2 = new StringTokenizer(line);
                        stringTokenizer2.nextToken();
                        if (stringTokenizer2.hasMoreTokens() && arrayList2.isEmpty()) {
                            m38795a(stringTokenizer2.nextToken(), arrayList2);
                        }
                    } else if (line.startsWith("search")) {
                        if (!arrayList2.isEmpty()) {
                            arrayList2.clear();
                        }
                        StringTokenizer stringTokenizer3 = new StringTokenizer(line);
                        stringTokenizer3.nextToken();
                        while (stringTokenizer3.hasMoreTokens()) {
                            m38795a(stringTokenizer3.nextToken(), arrayList2);
                        }
                    } else if (line.startsWith("options")) {
                        StringTokenizer stringTokenizer4 = new StringTokenizer(line);
                        stringTokenizer4.nextToken();
                        while (stringTokenizer4.hasMoreTokens()) {
                            String strNextToken = stringTokenizer4.nextToken();
                            if (strNextToken.startsWith("ndots:")) {
                                iM38810r = m38810r(strNextToken);
                            }
                        }
                    }
                } catch (IOException unused) {
                }
            }
            bufferedReader.close();
            m38797d(arrayList, arrayList2);
            m38798e(iM38810r);
        } catch (FileNotFoundException unused2) {
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m38805l() {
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
                    m38796b((String) it.next(), arrayList);
                }
            }
            if (list2.size() > 0) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    m38795a((String) it2.next(), arrayList2);
                }
            }
            m38797d(arrayList, arrayList2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m38806m() {
        m38804k("/etc/resolv.conf");
    }

    /* JADX INFO: renamed from: n */
    public final void m38807n(InputStream inputStream) throws Throwable {
        int iIntValue = Integer.getInteger("org.xbill.DNS.windows.parse.buffer", 8192).intValue();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, iIntValue);
        bufferedInputStream.mark(iIntValue);
        m38808o(bufferedInputStream, null);
        if (this.f40620a == null) {
            try {
                bufferedInputStream.reset();
                m38808o(bufferedInputStream, new Locale("", ""));
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m38808o(InputStream inputStream, Locale locale) throws Throwable {
        Class clsM38792c = f40618e;
        if (clsM38792c == null) {
            clsM38792c = m38792c("org.xbill.DNS.ResolverConfig");
            f40618e = clsM38792c;
        }
        String name = clsM38792c.getPackage().getName();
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
                        m38797d(arrayList, arrayList2);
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
                            if (Name3.m38648n(strNextToken, null).m38661q() != 1) {
                                m38795a(strNextToken, arrayList2);
                            }
                        } catch (TextParseException unused) {
                        }
                    } else if (line.indexOf(string3) != -1) {
                        while (stringTokenizer.hasMoreTokens()) {
                            strNextToken = stringTokenizer.nextToken();
                        }
                        if (!strNextToken.equals(":")) {
                            m38795a(strNextToken, arrayList2);
                            z9 = true;
                        }
                    } else if (z9 || line.indexOf(string4) != -1) {
                        while (stringTokenizer.hasMoreTokens()) {
                            strNextToken = stringTokenizer.nextToken();
                        }
                        if (!strNextToken.equals(":")) {
                            m38795a(strNextToken, arrayList2);
                            z9 = true;
                        }
                    } else if (z10 || line.indexOf(string5) != -1) {
                        while (stringTokenizer.hasMoreTokens()) {
                            strNextToken = stringTokenizer.nextToken();
                        }
                        if (!strNextToken.equals(":")) {
                            m38796b(strNextToken, arrayList);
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
    public int m38809q() {
        int i10 = this.f40622c;
        if (i10 < 0) {
            return 1;
        }
        return i10;
    }

    /* JADX INFO: renamed from: r */
    public final int m38810r(String str) {
        String strSubstring = str.substring(6);
        try {
            int i10 = Integer.parseInt(strSubstring);
            if (i10 < 0) {
                return -1;
            }
            if (Options2.m38704a("verbose")) {
                PrintStream printStream = System.out;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("setting ndots ");
                stringBuffer.append(strSubstring);
                printStream.println(stringBuffer.toString());
            }
            return i10;
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: t */
    public Name3[] m38811t() {
        return this.f40621b;
    }

    /* JADX INFO: renamed from: u */
    public String m38812u() {
        String[] strArr = this.f40620a;
        if (strArr == null) {
            return null;
        }
        return strArr[0];
    }

    /* JADX INFO: renamed from: v */
    public String[] m38813v() {
        return this.f40620a;
    }
}
