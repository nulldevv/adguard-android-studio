package p498y8;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.StringTokenizer;
import p488x8.AAAARecord;
import p488x8.ARecord;
import p488x8.ExtendedResolver;
import p488x8.Lookup;
import p488x8.Name3;
import p488x8.PTRRecord;
import p488x8.Record;
import p488x8.ReverseMap;
import p488x8.TextParseException;

/* JADX INFO: renamed from: y8.a, reason: use source file name */
/* JADX INFO: compiled from: DNSJavaNameService.java */
/* JADX INFO: loaded from: classes3.dex */
public class DNSJavaNameService implements InvocationHandler {

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Class f21869b;

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Class f21870c;

    /* JADX INFO: renamed from: a */
    public boolean f21871a;

    public DNSJavaNameService() {
        int i9 = 0;
        this.f21871a = false;
        String property = System.getProperty("sun.net.spi.nameservice.nameservers");
        String property2 = System.getProperty("sun.net.spi.nameservice.domain");
        String property3 = System.getProperty("java.net.preferIPv6Addresses");
        if (property != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property, ",");
            String[] strArr = new String[stringTokenizer.countTokens()];
            while (stringTokenizer.hasMoreTokens()) {
                strArr[i9] = stringTokenizer.nextToken();
                i9++;
            }
            try {
                Lookup.m25863l(new ExtendedResolver(strArr));
            } catch (UnknownHostException unused) {
                System.err.println("DNSJavaNameService: invalid sun.net.spi.nameservice.nameservers");
            }
        }
        if (property2 != null) {
            try {
                Lookup.m25864m(new String[]{property2});
            } catch (TextParseException unused2) {
                System.err.println("DNSJavaNameService: invalid sun.net.spi.nameservice.domain");
            }
        }
        if (property3 == null || !property3.equalsIgnoreCase("true")) {
            return;
        }
        this.f21871a = true;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Class m26281a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e9) {
            throw new NoClassDefFoundError().initCause(e9);
        }
    }

    /* JADX INFO: renamed from: b */
    public String m26282b(byte[] bArr) throws UnknownHostException {
        Record[] recordArrM25870k = new Lookup(ReverseMap.m25801a(InetAddress.getByAddress(bArr)), 12).m25870k();
        if (recordArrM25870k != null) {
            return ((PTRRecord) recordArrM25870k[0]).m26022J().toString();
        }
        throw new UnknownHostException();
    }

    /* JADX INFO: renamed from: c */
    public InetAddress[] m26283c(String str) throws UnknownHostException {
        try {
            Name3 name3 = new Name3(str);
            Record[] recordArrM25870k = this.f21871a ? new Lookup(name3, 28).m25870k() : null;
            if (recordArrM25870k == null) {
                recordArrM25870k = new Lookup(name3, 1).m25870k();
            }
            if (recordArrM25870k == null && !this.f21871a) {
                recordArrM25870k = new Lookup(name3, 28).m25870k();
            }
            if (recordArrM25870k == null) {
                throw new UnknownHostException(str);
            }
            InetAddress[] inetAddressArr = new InetAddress[recordArrM25870k.length];
            for (int i9 = 0; i9 < recordArrM25870k.length; i9++) {
                Record record = recordArrM25870k[i9];
                if (record instanceof ARecord) {
                    inetAddressArr[i9] = ((ARecord) record).m25933J();
                } else {
                    inetAddressArr[i9] = ((AAAARecord) record).m25918I();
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
                return m26282b((byte[]) objArr[0]);
            }
            if (method.getName().equals("lookupAllHostAddr")) {
                InetAddress[] inetAddressArrM26283c = m26283c((String) objArr[0]);
                Class<?> returnType = method.getReturnType();
                Class clsM26281a = f21869b;
                if (clsM26281a == null) {
                    clsM26281a = m26281a("[Ljava.net.InetAddress;");
                    f21869b = clsM26281a;
                }
                if (returnType.equals(clsM26281a)) {
                    return inetAddressArrM26283c;
                }
                Class clsM26281a2 = f21870c;
                if (clsM26281a2 == null) {
                    clsM26281a2 = m26281a("[[B");
                    f21870c = clsM26281a2;
                }
                if (returnType.equals(clsM26281a2)) {
                    int length = inetAddressArrM26283c.length;
                    byte[][] bArr = new byte[length][];
                    for (int i9 = 0; i9 < length; i9++) {
                        bArr[i9] = inetAddressArrM26283c[i9].getAddress();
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
