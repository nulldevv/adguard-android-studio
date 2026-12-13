package p501u9;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.PrintStream;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: u9.O, reason: use source file name */
/* JADX INFO: compiled from: Lookup.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Lookup {

    /* JADX INFO: renamed from: A */
    public static Map f40386A;

    /* JADX INFO: renamed from: B */
    public static int f40387B;

    /* JADX INFO: renamed from: C */
    public static final Name3[] f40388C = new Name3[0];

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ Class f40389D;

    /* JADX INFO: renamed from: y */
    public static Resolver2 f40390y;

    /* JADX INFO: renamed from: z */
    public static Name3[] f40391z;

    /* JADX INFO: renamed from: a */
    public Resolver2 f40392a;

    /* JADX INFO: renamed from: b */
    public Name3[] f40393b;

    /* JADX INFO: renamed from: c */
    public Cache2 f40394c;

    /* JADX INFO: renamed from: d */
    public boolean f40395d;

    /* JADX INFO: renamed from: e */
    public int f40396e;

    /* JADX INFO: renamed from: f */
    public Name3 f40397f;

    /* JADX INFO: renamed from: g */
    public int f40398g;

    /* JADX INFO: renamed from: h */
    public int f40399h;

    /* JADX INFO: renamed from: i */
    public boolean f40400i;

    /* JADX INFO: renamed from: j */
    public int f40401j;

    /* JADX INFO: renamed from: k */
    public boolean f40402k;

    /* JADX INFO: renamed from: l */
    public boolean f40403l;

    /* JADX INFO: renamed from: m */
    public boolean f40404m;

    /* JADX INFO: renamed from: n */
    public List f40405n;

    /* JADX INFO: renamed from: o */
    public Record[] f40406o;

    /* JADX INFO: renamed from: p */
    public int f40407p;

    /* JADX INFO: renamed from: q */
    public String f40408q;

    /* JADX INFO: renamed from: r */
    public boolean f40409r;

    /* JADX INFO: renamed from: s */
    public boolean f40410s;

    /* JADX INFO: renamed from: t */
    public String f40411t;

    /* JADX INFO: renamed from: u */
    public boolean f40412u;

    /* JADX INFO: renamed from: v */
    public boolean f40413v;

    /* JADX INFO: renamed from: w */
    public boolean f40414w;

    /* JADX INFO: renamed from: x */
    public boolean f40415x;

    static {
        m38550h();
    }

    public Lookup(Name3 name3, int i10, int i11) throws Throwable {
        Type2.m38586a(i10);
        DClass.m38708a(i11);
        if (!Type2.m38588c(i10) && i10 != 255) {
            throw new IllegalArgumentException("Cannot query for meta-types other than ANY");
        }
        this.f40397f = name3;
        this.f40398g = i10;
        this.f40399h = i11;
        Class clsM38546a = f40389D;
        if (clsM38546a == null) {
            clsM38546a = m38546a("org.xbill.DNS.Lookup");
            f40389D = clsM38546a;
        }
        synchronized (clsM38546a) {
            this.f40392a = m38548d();
            this.f40393b = m38549e();
            this.f40394c = m38547c(i11);
        }
        this.f40396e = 3;
        this.f40400i = Options2.m38704a("verbose");
        this.f40407p = -1;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Class m38546a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e10) {
            throw new NoClassDefFoundError().initCause(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static synchronized Cache2 m38547c(int i10) {
        Cache2 cache2;
        DClass.m38708a(i10);
        cache2 = (Cache2) f40386A.get(Mnemonic.m38593j(i10));
        if (cache2 == null) {
            cache2 = new Cache2(i10);
            f40386A.put(Mnemonic.m38593j(i10), cache2);
        }
        return cache2;
    }

    /* JADX INFO: renamed from: d */
    public static synchronized Resolver2 m38548d() {
        return f40390y;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized Name3[] m38549e() {
        return f40391z;
    }

    /* JADX INFO: renamed from: h */
    public static synchronized void m38550h() {
        try {
            f40390y = new ExtendedResolver();
            f40391z = ResolverConfig.m38793p().m38811t();
            f40386A = new HashMap();
            f40387B = ResolverConfig.m38793p().m38809q();
        } catch (UnknownHostException unused) {
            throw new RuntimeException("Failed to initialize resolver");
        }
    }

    /* JADX INFO: renamed from: l */
    public static synchronized void m38551l(Resolver2 resolver2) {
        f40390y = resolver2;
    }

    /* JADX INFO: renamed from: m */
    public static synchronized void m38552m(String[] strArr) {
        try {
            if (strArr == null) {
                f40391z = null;
                return;
            }
            Name3[] name3Arr = new Name3[strArr.length];
            for (int i10 = 0; i10 < strArr.length; i10++) {
                name3Arr[i10] = Name3.m38648n(strArr[i10], Name3.f40519m);
            }
            f40391z = name3Arr;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m38553b(Name3 name3, Name3 name4) {
        this.f40402k = true;
        this.f40410s = false;
        this.f40412u = false;
        this.f40413v = false;
        this.f40409r = false;
        this.f40415x = false;
        int i10 = this.f40401j + 1;
        this.f40401j = i10;
        if (i10 >= 6 || name3.equals(name4)) {
            this.f40407p = 1;
            this.f40408q = "CNAME loop";
            this.f40403l = true;
        } else {
            if (this.f40405n == null) {
                this.f40405n = new ArrayList();
            }
            this.f40405n.add(name4);
            m38554f(name3);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m38554f(Name3 name3) {
        SetResponse setResponseM38640m = this.f40394c.m38640m(name3, this.f40398g, this.f40396e);
        if (this.f40400i) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("lookup ");
            stringBuffer.append(name3);
            stringBuffer.append(" ");
            stringBuffer.append(Type2.m38589d(this.f40398g));
            printStream.println(stringBuffer.toString());
            printStream.println(setResponseM38640m);
        }
        m38555g(name3, setResponseM38640m);
        if (this.f40403l || this.f40404m) {
            return;
        }
        Message4 message4M38569k = Message4.m38569k(Record.m38759t(name3, this.f40398g, this.f40399h));
        try {
            Message4 message4Mo38534d = this.f40392a.mo38534d(message4M38569k);
            int iM38503g = message4Mo38534d.m38572b().m38503g();
            if (iM38503g != 0 && iM38503g != 3) {
                this.f40410s = true;
                this.f40411t = Rcode.m38751b(iM38503g);
                return;
            }
            if (!message4M38569k.m38574d().equals(message4Mo38534d.m38574d())) {
                this.f40410s = true;
                this.f40411t = "response does not match query";
                return;
            }
            SetResponse setResponseM38631c = this.f40394c.m38631c(message4Mo38534d);
            if (setResponseM38631c == null) {
                setResponseM38631c = this.f40394c.m38640m(name3, this.f40398g, this.f40396e);
            }
            if (this.f40400i) {
                PrintStream printStream2 = System.err;
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("queried ");
                stringBuffer2.append(name3);
                stringBuffer2.append(" ");
                stringBuffer2.append(Type2.m38589d(this.f40398g));
                printStream2.println(stringBuffer2.toString());
                printStream2.println(setResponseM38631c);
            }
            m38555g(name3, setResponseM38631c);
        } catch (IOException e10) {
            if (e10 instanceof InterruptedIOException) {
                this.f40413v = true;
            } else {
                this.f40412u = true;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m38555g(Name3 name3, SetResponse setResponse) {
        if (setResponse.m38530j()) {
            RRset[] rRsetArrM38522b = setResponse.m38522b();
            ArrayList arrayList = new ArrayList();
            for (RRset rRset : rRsetArrM38522b) {
                Iterator itM38736j = rRset.m38736j();
                while (itM38736j.hasNext()) {
                    arrayList.add(itM38736j.next());
                }
            }
            this.f40407p = 0;
            this.f40406o = (Record[]) arrayList.toArray(new Record[arrayList.size()]);
            this.f40403l = true;
            return;
        }
        if (setResponse.m38528h()) {
            this.f40409r = true;
            this.f40404m = true;
            if (this.f40401j > 0) {
                this.f40407p = 3;
                this.f40403l = true;
                return;
            }
            return;
        }
        if (setResponse.m38529i()) {
            this.f40407p = 4;
            this.f40406o = null;
            this.f40403l = true;
        } else {
            if (setResponse.m38525e()) {
                m38553b(setResponse.m38523c().m38626J(), name3);
                return;
            }
            if (!setResponse.m38526f()) {
                if (setResponse.m38527g()) {
                    this.f40415x = true;
                }
            } else {
                try {
                    m38553b(name3.m38658m(setResponse.m38524d()), name3);
                } catch (NameTooLongException unused) {
                    this.f40407p = 1;
                    this.f40408q = "Invalid DNAME target";
                    this.f40403l = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m38556i() {
        this.f40401j = 0;
        this.f40402k = false;
        this.f40403l = false;
        this.f40404m = false;
        this.f40405n = null;
        this.f40406o = null;
        this.f40407p = -1;
        this.f40408q = null;
        this.f40409r = false;
        this.f40410s = false;
        this.f40411t = null;
        this.f40412u = false;
        this.f40413v = false;
        this.f40414w = false;
        this.f40415x = false;
        if (this.f40395d) {
            this.f40394c.m38635g();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m38557j(Name3 name3, Name3 name4) {
        this.f40404m = false;
        if (name4 != null) {
            try {
                name3 = Name3.m38645i(name3, name4);
            } catch (NameTooLongException unused) {
                this.f40414w = true;
                return;
            }
        }
        m38554f(name3);
    }

    /* JADX INFO: renamed from: k */
    public Record[] m38558k() {
        if (this.f40403l) {
            m38556i();
        }
        if (!this.f40397f.m38660p()) {
            if (this.f40393b != null) {
                if (this.f40397f.m38661q() > f40387B) {
                    m38557j(this.f40397f, Name3.f40519m);
                }
                if (!this.f40403l) {
                    int i10 = 0;
                    while (true) {
                        Name3[] name3Arr = this.f40393b;
                        if (i10 >= name3Arr.length) {
                            break;
                        }
                        m38557j(this.f40397f, name3Arr[i10]);
                        if (this.f40403l) {
                            return this.f40406o;
                        }
                        if (this.f40402k) {
                            break;
                        }
                        i10++;
                    }
                } else {
                    return this.f40406o;
                }
            } else {
                m38557j(this.f40397f, Name3.f40519m);
            }
        } else {
            m38557j(this.f40397f, null);
        }
        if (!this.f40403l) {
            if (this.f40410s) {
                this.f40407p = 2;
                this.f40408q = this.f40411t;
                this.f40403l = true;
            } else if (this.f40413v) {
                this.f40407p = 2;
                this.f40408q = "timed out";
                this.f40403l = true;
            } else if (this.f40412u) {
                this.f40407p = 2;
                this.f40408q = "network error";
                this.f40403l = true;
            } else if (this.f40409r) {
                this.f40407p = 3;
                this.f40403l = true;
            } else if (this.f40415x) {
                this.f40407p = 1;
                this.f40408q = "referral";
                this.f40403l = true;
            } else if (this.f40414w) {
                this.f40407p = 1;
                this.f40408q = "name too long";
                this.f40403l = true;
            }
        }
        return this.f40406o;
    }

    public Lookup(Name3 name3, int i10) {
        this(name3, i10, 1);
    }
}
