package p512v9;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.StringTokenizer;
import p501u9.AAAARecord;
import p501u9.ARecord;
import p501u9.ExtendedResolver;
import p501u9.Lookup;
import p501u9.Name3;
import p501u9.PTRRecord;
import p501u9.Record;
import p501u9.ReverseMap;
import p501u9.TextParseException;

/* JADX INFO: renamed from: v9.a, reason: use source file name */
/* JADX INFO: compiled from: DNSJavaNameService.java */
/* JADX INFO: loaded from: classes3.dex */
public class DNSJavaNameService implements InvocationHandler {

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Class f41337b;

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Class f41338c;

    /* JADX INFO: renamed from: a */
    public boolean f41339a;

    public DNSJavaNameService() {
        int i10 = 0;
        this.f41339a = false;
        String property = System.getProperty("sun.net.spi.nameservice.nameservers");
        String property2 = System.getProperty("sun.net.spi.nameservice.domain");
        String property3 = System.getProperty("java.net.preferIPv6Addresses");
        if (property != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property, ",");
            String[] strArr = new String[stringTokenizer.countTokens()];
            while (stringTokenizer.hasMoreTokens()) {
                strArr[i10] = stringTokenizer.nextToken();
                i10++;
            }
            try {
                Lookup.m38551l(new ExtendedResolver(strArr));
            } catch (UnknownHostException unused) {
                System.err.println("DNSJavaNameService: invalid sun.net.spi.nameservice.nameservers");
            }
        }
        if (property2 != null) {
            try {
                Lookup.m38552m(new String[]{property2});
            } catch (TextParseException unused2) {
                System.err.println("DNSJavaNameService: invalid sun.net.spi.nameservice.domain");
            }
        }
        if (property3 == null || !property3.equalsIgnoreCase("true")) {
            return;
        }
        this.f41339a = true;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Class m39445a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e10) {
            throw new NoClassDefFoundError().initCause(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public String m39446b(byte[] bArr) throws UnknownHostException {
        Record[] recordArrM38558k = new Lookup(ReverseMap.m38489a(InetAddress.getByAddress(bArr)), 12).m38558k();
        if (recordArrM38558k != null) {
            return ((PTRRecord) recordArrM38558k[0]).m38710J().toString();
        }
        throw new UnknownHostException();
    }

    /* JADX INFO: renamed from: c */
    public InetAddress[] m39447c(String str) throws UnknownHostException {
        try {
            Name3 name3 = new Name3(str);
            Record[] recordArrM38558k = this.f41339a ? new Lookup(name3, 28).m38558k() : null;
            if (recordArrM38558k == null) {
                recordArrM38558k = new Lookup(name3, 1).m38558k();
            }
            if (recordArrM38558k == null && !this.f41339a) {
                recordArrM38558k = new Lookup(name3, 28).m38558k();
            }
            if (recordArrM38558k == null) {
                throw new UnknownHostException(str);
            }
            InetAddress[] inetAddressArr = new InetAddress[recordArrM38558k.length];
            for (int i10 = 0; i10 < recordArrM38558k.length; i10++) {
                Record record = recordArrM38558k[i10];
                if (record instanceof ARecord) {
                    inetAddressArr[i10] = ((ARecord) record).m38621J();
                } else {
                    inetAddressArr[i10] = ((AAAARecord) record).m38606I();
                }
            }
            return inetAddressArr;
        } catch (TextParseException unused) {
            throw new UnknownHostException(str);
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        try {
            if (method.getName().equals("getHostByAddr")) {
                return m39446b((byte[]) objArr[0]);
            }
            if (method.getName().equals("lookupAllHostAddr")) {
                InetAddress[] inetAddressArrM39447c = m39447c((String) objArr[0]);
                Class<?> returnType = method.getReturnType();
                Class clsM39445a = f41337b;
                if (clsM39445a == null) {
                    clsM39445a = m39445a("[Ljava.net.InetAddress;");
                    f41337b = clsM39445a;
                }
                if (returnType.equals(clsM39445a)) {
                    return inetAddressArrM39447c;
                }
                Class clsM39445a2 = f41338c;
                if (clsM39445a2 == null) {
                    clsM39445a2 = m39445a("[[B");
                    f41338c = clsM39445a2;
                }
                if (returnType.equals(clsM39445a2)) {
                    int length = inetAddressArrM39447c.length;
                    byte[][] bArr = new byte[length][];
                    for (int i10 = 0; i10 < length; i10++) {
                        bArr[i10] = inetAddressArrM39447c[i10].getAddress();
                    }
                    return bArr;
                }
            }
            throw new IllegalArgumentException("Unknown function name or arguments.");
        } catch (Throwable th) {
            System.err.println("DNSJavaNameService: Unexpected error.");
            th.printStackTrace();
            throw th;
        }
    }
}
