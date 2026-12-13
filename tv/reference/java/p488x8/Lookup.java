package p488x8;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.PrintStream;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: x8.O, reason: use source file name */
/* JADX INFO: compiled from: Lookup.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Lookup {

    /* JADX INFO: renamed from: A */
    public static Map f21478A;

    /* JADX INFO: renamed from: B */
    public static int f21479B;

    /* JADX INFO: renamed from: C */
    public static final Name3[] f21480C = new Name3[0];

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ Class f21481D;

    /* JADX INFO: renamed from: y */
    public static Resolver2 f21482y;

    /* JADX INFO: renamed from: z */
    public static Name3[] f21483z;

    /* JADX INFO: renamed from: a */
    public Resolver2 f21484a;

    /* JADX INFO: renamed from: b */
    public Name3[] f21485b;

    /* JADX INFO: renamed from: c */
    public Cache2 f21486c;

    /* JADX INFO: renamed from: d */
    public boolean f21487d;

    /* JADX INFO: renamed from: e */
    public int f21488e;

    /* JADX INFO: renamed from: f */
    public Name3 f21489f;

    /* JADX INFO: renamed from: g */
    public int f21490g;

    /* JADX INFO: renamed from: h */
    public int f21491h;

    /* JADX INFO: renamed from: i */
    public boolean f21492i;

    /* JADX INFO: renamed from: j */
    public int f21493j;

    /* JADX INFO: renamed from: k */
    public boolean f21494k;

    /* JADX INFO: renamed from: l */
    public boolean f21495l;

    /* JADX INFO: renamed from: m */
    public boolean f21496m;

    /* JADX INFO: renamed from: n */
    public List f21497n;

    /* JADX INFO: renamed from: o */
    public Record[] f21498o;

    /* JADX INFO: renamed from: p */
    public int f21499p;

    /* JADX INFO: renamed from: q */
    public String f21500q;

    /* JADX INFO: renamed from: r */
    public boolean f21501r;

    /* JADX INFO: renamed from: s */
    public boolean f21502s;

    /* JADX INFO: renamed from: t */
    public String f21503t;

    /* JADX INFO: renamed from: u */
    public boolean f21504u;

    /* JADX INFO: renamed from: v */
    public boolean f21505v;

    /* JADX INFO: renamed from: w */
    public boolean f21506w;

    /* JADX INFO: renamed from: x */
    public boolean f21507x;

    static {
        m25862h();
    }

    public Lookup(Name3 name3, int i9, int i10) throws Throwable {
        Type2.m25898a(i9);
        DClass.m26020a(i10);
        if (!Type2.m25900c(i9) && i9 != 255) {
            throw new IllegalArgumentException("Cannot query for meta-types other than ANY");
        }
        this.f21489f = name3;
        this.f21490g = i9;
        this.f21491h = i10;
        Class clsM25858a = f21481D;
        if (clsM25858a == null) {
            clsM25858a = m25858a("org.xbill.DNS.Lookup");
            f21481D = clsM25858a;
        }
        synchronized (clsM25858a) {
            this.f21484a = m25860d();
            this.f21485b = m25861e();
            this.f21486c = m25859c(i10);
        }
        this.f21488e = 3;
        this.f21492i = Options2.m26016a("verbose");
        this.f21499p = -1;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Class m25858a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e9) {
            throw new NoClassDefFoundError().initCause(e9);
        }
    }

    /* JADX INFO: renamed from: c */
    public static synchronized Cache2 m25859c(int i9) {
        Cache2 cache2;
        DClass.m26020a(i9);
        cache2 = (Cache2) f21478A.get(Mnemonic.m25905j(i9));
        if (cache2 == null) {
            cache2 = new Cache2(i9);
            f21478A.put(Mnemonic.m25905j(i9), cache2);
        }
        return cache2;
    }

    /* JADX INFO: renamed from: d */
    public static synchronized Resolver2 m25860d() {
        return f21482y;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized Name3[] m25861e() {
        return f21483z;
    }

    /* JADX INFO: renamed from: h */
    public static synchronized void m25862h() {
        try {
            f21482y = new ExtendedResolver();
            f21483z = ResolverConfig.m26105p().m26123t();
            f21478A = new HashMap();
            f21479B = ResolverConfig.m26105p().m26121q();
        } catch (UnknownHostException unused) {
            throw new RuntimeException("Failed to initialize resolver");
        }
    }

    /* JADX INFO: renamed from: l */
    public static synchronized void m25863l(Resolver2 resolver2) {
        f21482y = resolver2;
    }

    /* JADX INFO: renamed from: m */
    public static synchronized void m25864m(String[] strArr) {
        try {
            if (strArr == null) {
                f21483z = null;
                return;
            }
            Name3[] name3Arr = new Name3[strArr.length];
            for (int i9 = 0; i9 < strArr.length; i9++) {
                name3Arr[i9] = Name3.m25960o(strArr[i9], Name3.f21611m);
            }
            f21483z = name3Arr;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m25865b(Name3 name3, Name3 name4) {
        this.f21494k = true;
        this.f21502s = false;
        this.f21504u = false;
        this.f21505v = false;
        this.f21501r = false;
        this.f21507x = false;
        int i9 = this.f21493j + 1;
        this.f21493j = i9;
        if (i9 >= 6 || name3.equals(name4)) {
            this.f21499p = 1;
            this.f21500q = "CNAME loop";
            this.f21495l = true;
        } else {
            if (this.f21497n == null) {
                this.f21497n = new ArrayList();
            }
            this.f21497n.add(name4);
            m25866f(name3);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m25866f(Name3 name3) {
        SetResponse setResponseM25952m = this.f21486c.m25952m(name3, this.f21490g, this.f21488e);
        if (this.f21492i) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("lookup ");
            stringBuffer.append(name3);
            stringBuffer.append(" ");
            stringBuffer.append(Type2.m25901d(this.f21490g));
            printStream.println(stringBuffer.toString());
            printStream.println(setResponseM25952m);
        }
        m25867g(name3, setResponseM25952m);
        if (this.f21495l || this.f21496m) {
            return;
        }
        Message4 message4M25881k = Message4.m25881k(Record.m26071t(name3, this.f21490g, this.f21491h));
        try {
            Message4 message4Mo25844b = this.f21484a.mo25844b(message4M25881k);
            int iM25815g = message4Mo25844b.m25884b().m25815g();
            if (iM25815g != 0 && iM25815g != 3) {
                this.f21502s = true;
                this.f21503t = Rcode.m26063b(iM25815g);
                return;
            }
            if (!message4M25881k.m25886d().equals(message4Mo25844b.m25886d())) {
                this.f21502s = true;
                this.f21503t = "response does not match query";
                return;
            }
            SetResponse setResponseM25943c = this.f21486c.m25943c(message4Mo25844b);
            if (setResponseM25943c == null) {
                setResponseM25943c = this.f21486c.m25952m(name3, this.f21490g, this.f21488e);
            }
            if (this.f21492i) {
                PrintStream printStream2 = System.err;
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("queried ");
                stringBuffer2.append(name3);
                stringBuffer2.append(" ");
                stringBuffer2.append(Type2.m25901d(this.f21490g));
                printStream2.println(stringBuffer2.toString());
                printStream2.println(setResponseM25943c);
            }
            m25867g(name3, setResponseM25943c);
        } catch (IOException e9) {
            if (e9 instanceof InterruptedIOException) {
                this.f21505v = true;
            } else {
                this.f21504u = true;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m25867g(Name3 name3, SetResponse setResponse) {
        if (setResponse.m25842j()) {
            RRset[] rRsetArrM25834b = setResponse.m25834b();
            ArrayList arrayList = new ArrayList();
            for (RRset rRset : rRsetArrM25834b) {
                Iterator itM26048j = rRset.m26048j();
                while (itM26048j.hasNext()) {
                    arrayList.add(itM26048j.next());
                }
            }
            this.f21499p = 0;
            this.f21498o = (Record[]) arrayList.toArray(new Record[arrayList.size()]);
            this.f21495l = true;
            return;
        }
        if (setResponse.m25840h()) {
            this.f21501r = true;
            this.f21496m = true;
            if (this.f21493j > 0) {
                this.f21499p = 3;
                this.f21495l = true;
                return;
            }
            return;
        }
        if (setResponse.m25841i()) {
            this.f21499p = 4;
            this.f21498o = null;
            this.f21495l = true;
        } else {
            if (setResponse.m25837e()) {
                m25865b(setResponse.m25835c().m25938J(), name3);
                return;
            }
            if (!setResponse.m25838f()) {
                if (setResponse.m25839g()) {
                    this.f21507x = true;
                }
            } else {
                try {
                    m25865b(name3.m25970m(setResponse.m25836d()), name3);
                } catch (NameTooLongException unused) {
                    this.f21499p = 1;
                    this.f21500q = "Invalid DNAME target";
                    this.f21495l = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m25868i() {
        this.f21493j = 0;
        this.f21494k = false;
        this.f21495l = false;
        this.f21496m = false;
        this.f21497n = null;
        this.f21498o = null;
        this.f21499p = -1;
        this.f21500q = null;
        this.f21501r = false;
        this.f21502s = false;
        this.f21503t = null;
        this.f21504u = false;
        this.f21505v = false;
        this.f21506w = false;
        this.f21507x = false;
        if (this.f21487d) {
            this.f21486c.m25947g();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m25869j(Name3 name3, Name3 name4) {
        this.f21496m = false;
        if (name4 != null) {
            try {
                name3 = Name3.m25957i(name3, name4);
            } catch (NameTooLongException unused) {
                this.f21506w = true;
                return;
            }
        }
        m25866f(name3);
    }

    /* JADX INFO: renamed from: k */
    public Record[] m25870k() {
        if (this.f21495l) {
            m25868i();
        }
        if (!this.f21489f.m25972q()) {
            if (this.f21485b != null) {
                if (this.f21489f.m25973r() > f21479B) {
                    m25869j(this.f21489f, Name3.f21611m);
                }
                if (!this.f21495l) {
                    int i9 = 0;
                    while (true) {
                        Name3[] name3Arr = this.f21485b;
                        if (i9 >= name3Arr.length) {
                            break;
                        }
                        m25869j(this.f21489f, name3Arr[i9]);
                        if (this.f21495l) {
                            return this.f21498o;
                        }
                        if (this.f21494k) {
                            break;
                        }
                        i9++;
                    }
                } else {
                    return this.f21498o;
                }
            } else {
                m25869j(this.f21489f, Name3.f21611m);
            }
        } else {
            m25869j(this.f21489f, null);
        }
        if (!this.f21495l) {
            if (this.f21502s) {
                this.f21499p = 2;
                this.f21500q = this.f21503t;
                this.f21495l = true;
            } else if (this.f21505v) {
                this.f21499p = 2;
                this.f21500q = "timed out";
                this.f21495l = true;
            } else if (this.f21504u) {
                this.f21499p = 2;
                this.f21500q = "network error";
                this.f21495l = true;
            } else if (this.f21501r) {
                this.f21499p = 3;
                this.f21495l = true;
            } else if (this.f21507x) {
                this.f21499p = 1;
                this.f21500q = "referral";
                this.f21495l = true;
            } else if (this.f21506w) {
                this.f21499p = 1;
                this.f21500q = "name too long";
                this.f21495l = true;
            }
        }
        return this.f21498o;
    }

    public Lookup(Name3 name3, int i9) {
        this(name3, i9, 1);
    }
}
