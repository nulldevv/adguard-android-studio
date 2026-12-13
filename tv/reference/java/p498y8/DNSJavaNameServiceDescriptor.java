package p498y8;

import java.lang.reflect.Proxy;
import sun.net.spi.nameservice.NameService;
import sun.net.spi.nameservice.NameServiceDescriptor;

/* JADX INFO: renamed from: y8.b, reason: use source file name */
/* JADX INFO: compiled from: DNSJavaNameServiceDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class DNSJavaNameServiceDescriptor implements NameServiceDescriptor {

    /* JADX INFO: renamed from: a */
    public static NameService f21872a;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Class f21873b;

    static {
        Class clsM26284a = f21873b;
        if (clsM26284a == null) {
            clsM26284a = m26284a("sun.net.spi.nameservice.NameService");
            f21873b = clsM26284a;
        }
        ClassLoader classLoader = clsM26284a.getClassLoader();
        Class clsM26284a2 = f21873b;
        if (clsM26284a2 == null) {
            clsM26284a2 = m26284a("sun.net.spi.nameservice.NameService");
            f21873b = clsM26284a2;
        }
        f21872a = (NameService) Proxy.newProxyInstance(classLoader, new Class[]{clsM26284a2}, new DNSJavaNameService());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Class m26284a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e9) {
            throw new NoClassDefFoundError().initCause(e9);
        }
    }
}
