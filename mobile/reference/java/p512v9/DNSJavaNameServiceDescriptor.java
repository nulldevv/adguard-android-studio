package p512v9;

import java.lang.reflect.Proxy;
import sun.net.spi.nameservice.NameService;
import sun.net.spi.nameservice.NameServiceDescriptor;

/* JADX INFO: renamed from: v9.b, reason: use source file name */
/* JADX INFO: compiled from: DNSJavaNameServiceDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class DNSJavaNameServiceDescriptor implements NameServiceDescriptor {

    /* JADX INFO: renamed from: a */
    public static NameService f41340a;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Class f41341b;

    static {
        Class clsM39448a = f41341b;
        if (clsM39448a == null) {
            clsM39448a = m39448a("sun.net.spi.nameservice.NameService");
            f41341b = clsM39448a;
        }
        ClassLoader classLoader = clsM39448a.getClassLoader();
        Class clsM39448a2 = f41341b;
        if (clsM39448a2 == null) {
            clsM39448a2 = m39448a("sun.net.spi.nameservice.NameService");
            f41341b = clsM39448a2;
        }
        f41340a = (NameService) Proxy.newProxyInstance(classLoader, new Class[]{clsM39448a2}, new DNSJavaNameService());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Class m39448a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e10) {
            throw new NoClassDefFoundError().initCause(e10);
        }
    }
}
