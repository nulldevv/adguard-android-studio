package p488x8;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.PrintStream;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: x8.y, reason: use source file name */
/* JADX INFO: compiled from: ExtendedResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class ExtendedResolver implements Resolver2 {

    /* JADX INFO: renamed from: a */
    public List f21694a;

    /* JADX INFO: renamed from: b */
    public boolean f21695b = false;

    /* JADX INFO: renamed from: c */
    public int f21696c = 0;

    /* JADX INFO: renamed from: d */
    public int f21697d = 3;

    /* JADX INFO: renamed from: x8.y$a */
    /* JADX INFO: compiled from: ExtendedResolver.java */
    public static class a implements ResolverListener {

        /* JADX INFO: renamed from: a */
        public Resolver2[] f21698a;

        /* JADX INFO: renamed from: b */
        public int[] f21699b;

        /* JADX INFO: renamed from: c */
        public Object[] f21700c;

        /* JADX INFO: renamed from: d */
        public int f21701d;

        /* JADX INFO: renamed from: e */
        public int f21702e;

        /* JADX INFO: renamed from: f */
        public boolean f21703f;

        /* JADX INFO: renamed from: g */
        public Message4 f21704g;

        /* JADX INFO: renamed from: h */
        public Message4 f21705h;

        /* JADX INFO: renamed from: i */
        public Throwable f21706i;

        /* JADX INFO: renamed from: j */
        public ResolverListener f21707j;

        public a(ExtendedResolver extendedResolver, Message4 message4) {
            List list = extendedResolver.f21694a;
            this.f21698a = (Resolver2[]) list.toArray(new Resolver2[list.size()]);
            if (extendedResolver.f21695b) {
                int length = this.f21698a.length;
                int iM26095h = ExtendedResolver.m26095h(extendedResolver) % length;
                if (extendedResolver.f21696c > length) {
                    ExtendedResolver.m26096i(extendedResolver, length);
                }
                if (iM26095h > 0) {
                    Resolver2[] resolver2Arr = new Resolver2[length];
                    for (int i9 = 0; i9 < length; i9++) {
                        resolver2Arr[i9] = this.f21698a[(i9 + iM26095h) % length];
                    }
                    this.f21698a = resolver2Arr;
                }
            }
            Resolver2[] resolver2Arr2 = this.f21698a;
            this.f21699b = new int[resolver2Arr2.length];
            this.f21700c = new Object[resolver2Arr2.length];
            this.f21701d = extendedResolver.f21697d;
            this.f21704g = message4;
        }

        @Override // p488x8.ResolverListener
        /* JADX INFO: renamed from: a */
        public void mo25790a(Object obj, Exception exc) {
            Object[] objArr;
            Throwable th;
            if (Options2.m26016a("verbose")) {
                PrintStream printStream = System.err;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("ExtendedResolver: got ");
                stringBuffer.append(exc);
                printStream.println(stringBuffer.toString());
            }
            synchronized (this) {
                try {
                    this.f21702e--;
                    if (this.f21703f) {
                        return;
                    }
                    boolean z9 = false;
                    int i9 = 0;
                    while (true) {
                        objArr = this.f21700c;
                        if (i9 >= objArr.length || objArr[i9] == obj) {
                            break;
                            break;
                        }
                        i9++;
                    }
                    if (i9 == objArr.length) {
                        return;
                    }
                    int i10 = this.f21699b[i9];
                    if (i10 == 1 && i9 < this.f21698a.length - 1) {
                        z9 = true;
                    }
                    if (exc instanceof InterruptedIOException) {
                        if (i10 < this.f21701d) {
                            m26099c(i9);
                        }
                        if (this.f21706i == null) {
                            this.f21706i = exc;
                        }
                    } else if (!(exc instanceof SocketException) || (th = this.f21706i) == null || (th instanceof InterruptedIOException)) {
                        this.f21706i = exc;
                    }
                    if (this.f21703f) {
                        return;
                    }
                    if (z9) {
                        m26099c(i9 + 1);
                    }
                    if (this.f21703f) {
                        return;
                    }
                    if (this.f21702e == 0) {
                        this.f21703f = true;
                        if (this.f21707j == null) {
                            notifyAll();
                            return;
                        }
                    }
                    if (this.f21703f) {
                        if (!(this.f21706i instanceof Exception)) {
                            this.f21706i = new RuntimeException(this.f21706i.getMessage());
                        }
                        this.f21707j.mo25790a(this, (Exception) this.f21706i);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p488x8.ResolverListener
        /* JADX INFO: renamed from: b */
        public void mo25791b(Object obj, Message4 message4) {
            if (Options2.m26016a("verbose")) {
                System.err.println("ExtendedResolver: received message");
            }
            synchronized (this) {
                try {
                    if (this.f21703f) {
                        return;
                    }
                    this.f21705h = message4;
                    this.f21703f = true;
                    ResolverListener resolverListener = this.f21707j;
                    if (resolverListener == null) {
                        notifyAll();
                    } else {
                        resolverListener.mo25791b(this, message4);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m26099c(int i9) {
            int[] iArr = this.f21699b;
            iArr[i9] = iArr[i9] + 1;
            this.f21702e++;
            try {
                this.f21700c[i9] = this.f21698a[i9].mo25846d(this.f21704g, this);
            } catch (Throwable th) {
                synchronized (this) {
                    try {
                        this.f21706i = th;
                        this.f21703f = true;
                        if (this.f21707j == null) {
                            notifyAll();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public Message4 m26100d() throws IOException {
            try {
                int[] iArr = this.f21699b;
                iArr[0] = iArr[0] + 1;
                this.f21702e++;
                this.f21700c[0] = new Object();
                return this.f21698a[0].mo25844b(this.f21704g);
            } catch (Exception e9) {
                mo25790a(this.f21700c[0], e9);
                synchronized (this) {
                    while (!this.f21703f) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                        }
                    }
                    Message4 message4 = this.f21705h;
                    if (message4 != null) {
                        return message4;
                    }
                    Throwable th = this.f21706i;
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
        public void m26101e(ResolverListener resolverListener) {
            this.f21707j = resolverListener;
            m26099c(0);
        }
    }

    public ExtendedResolver() {
        m26098k();
        String[] strArrM26125v = ResolverConfig.m26105p().m26125v();
        if (strArrM26125v == null) {
            this.f21694a.add(new SimpleResolver());
            return;
        }
        for (String str : strArrM26125v) {
            SimpleResolver simpleResolver = new SimpleResolver(str);
            simpleResolver.mo25843a(5);
            this.f21694a.add(simpleResolver);
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ int m26095h(ExtendedResolver extendedResolver) {
        int i9 = extendedResolver.f21696c;
        extendedResolver.f21696c = i9 + 1;
        return i9;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ int m26096i(ExtendedResolver extendedResolver, int i9) {
        int i10 = extendedResolver.f21696c % i9;
        extendedResolver.f21696c = i10;
        return i10;
    }

    @Override // p488x8.Resolver2
    /* JADX INFO: renamed from: a */
    public void mo25843a(int i9) {
        mo25845c(i9, 0);
    }

    @Override // p488x8.Resolver2
    /* JADX INFO: renamed from: b */
    public Message4 mo25844b(Message4 message4) {
        return new a(this, message4).m26100d();
    }

    @Override // p488x8.Resolver2
    /* JADX INFO: renamed from: c */
    public void mo25845c(int i9, int i10) {
        for (int i11 = 0; i11 < this.f21694a.size(); i11++) {
            ((Resolver2) this.f21694a.get(i11)).mo25845c(i9, i10);
        }
    }

    @Override // p488x8.Resolver2
    /* JADX INFO: renamed from: d */
    public Object mo25846d(Message4 message4, ResolverListener resolverListener) {
        a aVar = new a(this, message4);
        aVar.m26101e(resolverListener);
        return aVar;
    }

    /* JADX INFO: renamed from: k */
    public final void m26098k() {
        this.f21694a = new ArrayList();
    }

    public ExtendedResolver(String[] strArr) {
        m26098k();
        for (String str : strArr) {
            SimpleResolver simpleResolver = new SimpleResolver(str);
            simpleResolver.mo25843a(5);
            this.f21694a.add(simpleResolver);
        }
    }
}
