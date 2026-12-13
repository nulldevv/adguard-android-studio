package p501u9;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.PrintStream;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: u9.y, reason: use source file name */
/* JADX INFO: compiled from: ExtendedResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class ExtendedResolver implements Resolver2 {

    /* JADX INFO: renamed from: a */
    public List f40602a;

    /* JADX INFO: renamed from: b */
    public boolean f40603b = false;

    /* JADX INFO: renamed from: c */
    public int f40604c = 0;

    /* JADX INFO: renamed from: d */
    public int f40605d = 3;

    /* JADX INFO: renamed from: u9.y$a */
    /* JADX INFO: compiled from: ExtendedResolver.java */
    public static class a implements ResolverListener {

        /* JADX INFO: renamed from: a */
        public Resolver2[] f40606a;

        /* JADX INFO: renamed from: b */
        public int[] f40607b;

        /* JADX INFO: renamed from: c */
        public Object[] f40608c;

        /* JADX INFO: renamed from: d */
        public int f40609d;

        /* JADX INFO: renamed from: e */
        public int f40610e;

        /* JADX INFO: renamed from: f */
        public boolean f40611f;

        /* JADX INFO: renamed from: g */
        public Message4 f40612g;

        /* JADX INFO: renamed from: h */
        public Message4 f40613h;

        /* JADX INFO: renamed from: i */
        public Throwable f40614i;

        /* JADX INFO: renamed from: j */
        public ResolverListener f40615j;

        public a(ExtendedResolver extendedResolver, Message4 message4) {
            List list = extendedResolver.f40602a;
            this.f40606a = (Resolver2[]) list.toArray(new Resolver2[list.size()]);
            if (extendedResolver.f40603b) {
                int length = this.f40606a.length;
                int iM38783h = ExtendedResolver.m38783h(extendedResolver) % length;
                if (extendedResolver.f40604c > length) {
                    ExtendedResolver.m38784i(extendedResolver, length);
                }
                if (iM38783h > 0) {
                    Resolver2[] resolver2Arr = new Resolver2[length];
                    for (int i10 = 0; i10 < length; i10++) {
                        resolver2Arr[i10] = this.f40606a[(i10 + iM38783h) % length];
                    }
                    this.f40606a = resolver2Arr;
                }
            }
            Resolver2[] resolver2Arr2 = this.f40606a;
            this.f40607b = new int[resolver2Arr2.length];
            this.f40608c = new Object[resolver2Arr2.length];
            this.f40609d = extendedResolver.f40605d;
            this.f40612g = message4;
        }

        @Override // p501u9.ResolverListener
        /* JADX INFO: renamed from: a */
        public void mo38478a(Object obj, Message4 message4) {
            if (Options2.m38704a("verbose")) {
                System.err.println("ExtendedResolver: received message");
            }
            synchronized (this) {
                try {
                    if (this.f40611f) {
                        return;
                    }
                    this.f40613h = message4;
                    this.f40611f = true;
                    ResolverListener resolverListener = this.f40615j;
                    if (resolverListener == null) {
                        notifyAll();
                    } else {
                        resolverListener.mo38478a(this, message4);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p501u9.ResolverListener
        /* JADX INFO: renamed from: b */
        public void mo38479b(Object obj, Exception exc) {
            Object[] objArr;
            Throwable th;
            if (Options2.m38704a("verbose")) {
                PrintStream printStream = System.err;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("ExtendedResolver: got ");
                stringBuffer.append(exc);
                printStream.println(stringBuffer.toString());
            }
            synchronized (this) {
                try {
                    this.f40610e--;
                    if (this.f40611f) {
                        return;
                    }
                    boolean z9 = false;
                    int i10 = 0;
                    while (true) {
                        objArr = this.f40608c;
                        if (i10 >= objArr.length || objArr[i10] == obj) {
                            break;
                            break;
                        }
                        i10++;
                    }
                    if (i10 == objArr.length) {
                        return;
                    }
                    int i11 = this.f40607b[i10];
                    if (i11 == 1 && i10 < this.f40606a.length - 1) {
                        z9 = true;
                    }
                    if (exc instanceof InterruptedIOException) {
                        if (i11 < this.f40609d) {
                            m38787c(i10);
                        }
                        if (this.f40614i == null) {
                            this.f40614i = exc;
                        }
                    } else if (!(exc instanceof SocketException) || (th = this.f40614i) == null || (th instanceof InterruptedIOException)) {
                        this.f40614i = exc;
                    }
                    if (this.f40611f) {
                        return;
                    }
                    if (z9) {
                        m38787c(i10 + 1);
                    }
                    if (this.f40611f) {
                        return;
                    }
                    if (this.f40610e == 0) {
                        this.f40611f = true;
                        if (this.f40615j == null) {
                            notifyAll();
                            return;
                        }
                    }
                    if (this.f40611f) {
                        if (!(this.f40614i instanceof Exception)) {
                            this.f40614i = new RuntimeException(this.f40614i.getMessage());
                        }
                        this.f40615j.mo38479b(this, (Exception) this.f40614i);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m38787c(int i10) {
            int[] iArr = this.f40607b;
            iArr[i10] = iArr[i10] + 1;
            this.f40610e++;
            try {
                this.f40608c[i10] = this.f40606a[i10].mo38532b(this.f40612g, this);
            } catch (Throwable th) {
                synchronized (this) {
                    try {
                        this.f40614i = th;
                        this.f40611f = true;
                        if (this.f40615j == null) {
                            notifyAll();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public Message4 m38788d() throws IOException {
            try {
                int[] iArr = this.f40607b;
                iArr[0] = iArr[0] + 1;
                this.f40610e++;
                this.f40608c[0] = new Object();
                return this.f40606a[0].mo38534d(this.f40612g);
            } catch (Exception e10) {
                mo38479b(this.f40608c[0], e10);
                synchronized (this) {
                    while (!this.f40611f) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                        }
                    }
                    Message4 message4 = this.f40613h;
                    if (message4 != null) {
                        return message4;
                    }
                    Throwable th = this.f40614i;
                    if (th instanceof IOException) {
                        throw ((IOException) th);
                    }
                    if (th instanceof RuntimeException) {
                        throw ((RuntimeException) th);
                    }
                    if (th instanceof Error) {
                        throw ((Error) th);
                    }
                    throw new IllegalStateException("ExtendedResolver failure");
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public void m38789e(ResolverListener resolverListener) {
            this.f40615j = resolverListener;
            m38787c(0);
        }
    }

    public ExtendedResolver() {
        m38786k();
        String[] strArrM38813v = ResolverConfig.m38793p().m38813v();
        if (strArrM38813v == null) {
            this.f40602a.add(new SimpleResolver());
            return;
        }
        for (String str : strArrM38813v) {
            SimpleResolver simpleResolver = new SimpleResolver(str);
            simpleResolver.mo38531a(5);
            this.f40602a.add(simpleResolver);
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ int m38783h(ExtendedResolver extendedResolver) {
        int i10 = extendedResolver.f40604c;
        extendedResolver.f40604c = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ int m38784i(ExtendedResolver extendedResolver, int i10) {
        int i11 = extendedResolver.f40604c % i10;
        extendedResolver.f40604c = i11;
        return i11;
    }

    @Override // p501u9.Resolver2
    /* JADX INFO: renamed from: a */
    public void mo38531a(int i10) {
        mo38533c(i10, 0);
    }

    @Override // p501u9.Resolver2
    /* JADX INFO: renamed from: b */
    public Object mo38532b(Message4 message4, ResolverListener resolverListener) {
        a aVar = new a(this, message4);
        aVar.m38789e(resolverListener);
        return aVar;
    }

    @Override // p501u9.Resolver2
    /* JADX INFO: renamed from: c */
    public void mo38533c(int i10, int i11) {
        for (int i12 = 0; i12 < this.f40602a.size(); i12++) {
            ((Resolver2) this.f40602a.get(i12)).mo38533c(i10, i11);
        }
    }

    @Override // p501u9.Resolver2
    /* JADX INFO: renamed from: d */
    public Message4 mo38534d(Message4 message4) {
        return new a(this, message4).m38788d();
    }

    /* JADX INFO: renamed from: k */
    public final void m38786k() {
        this.f40602a = new ArrayList();
    }

    public ExtendedResolver(String[] strArr) {
        m38786k();
        for (String str : strArr) {
            SimpleResolver simpleResolver = new SimpleResolver(str);
            simpleResolver.mo38531a(5);
            this.f40602a.add(simpleResolver);
        }
    }
}
