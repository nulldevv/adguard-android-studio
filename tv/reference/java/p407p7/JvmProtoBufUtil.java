package p407p7;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p007A6.JvmPlatformAnnotations;
import p367l7.C6529c;
import p367l7.C6530d;
import p367l7.C6535i;
import p367l7.C6538l;
import p367l7.C6540n;
import p367l7.C6543q;
import p367l7.C6547u;
import p376m6.Tuples;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Collections;
import p387n7.Flags2;
import p387n7.NameResolver;
import p387n7.ProtoBufUtil;
import p387n7.TypeTable;
import p387n7.protoTypeTableUtil;
import p397o7.JvmProtoBuf;
import p437s7.ExtensionRegistryLite2;
import p437s7.GeneratedMessageLite2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p7.i, reason: use source file name */
/* JADX INFO: compiled from: JvmProtoBufUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmProtoBufUtil {

    /* JADX INFO: renamed from: a */
    public static final JvmProtoBufUtil f19526a = new JvmProtoBufUtil();

    /* JADX INFO: renamed from: b */
    public static final ExtensionRegistryLite2 f19527b;

    static {
        ExtensionRegistryLite2 extensionRegistryLite2M24086d = ExtensionRegistryLite2.m24086d();
        JvmProtoBuf.m22733a(extensionRegistryLite2M24086d);
        Intrinsics.m19858e(extensionRegistryLite2M24086d, "apply(...)");
        f19527b = extensionRegistryLite2M24086d;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ JvmMemberSignature.a m23221d(JvmProtoBufUtil jvmProtoBufUtil, C6540n c6540n, NameResolver nameResolver, TypeTable typeTable, boolean z9, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            z9 = true;
        }
        return jvmProtoBufUtil.m23230c(c6540n, nameResolver, typeTable, z9);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: f */
    public static final boolean m23222f(C6540n proto) {
        Intrinsics.m19859f(proto, "proto");
        Flags2.b bVarM23206a = JvmFlags.f19504a.m23206a();
        Object objM24135u = proto.m24135u(JvmProtoBuf.f19178e);
        Intrinsics.m19858e(objM24135u, "getExtension(...)");
        Boolean boolMo22372d = bVarM23206a.mo22372d(((Number) objM24135u).intValue());
        Intrinsics.m19858e(boolMo22372d, "get(...)");
        return boolMo22372d.booleanValue();
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: h */
    public static final Tuples<JvmNameResolver, C6529c> m23223h(byte[] bytes, String[] strings) {
        Intrinsics.m19859f(bytes, "bytes");
        Intrinsics.m19859f(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new Tuples<>(f19526a.m23233k(byteArrayInputStream, strings), C6529c.m20223x1(byteArrayInputStream, f19527b));
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: i */
    public static final Tuples<JvmNameResolver, C6529c> m23224i(String[] data, String[] strings) {
        Intrinsics.m19859f(data, "data");
        Intrinsics.m19859f(strings, "strings");
        byte[] bArrM23202e = BitEncoding.m23202e(data);
        Intrinsics.m19858e(bArrM23202e, "decodeBytes(...)");
        return m23223h(bArrM23202e, strings);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: j */
    public static final Tuples<JvmNameResolver, C6535i> m23225j(String[] data, String[] strings) {
        Intrinsics.m19859f(data, "data");
        Intrinsics.m19859f(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(BitEncoding.m23202e(data));
        return new Tuples<>(f19526a.m23233k(byteArrayInputStream, strings), C6535i.m20484F0(byteArrayInputStream, f19527b));
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: l */
    public static final Tuples<JvmNameResolver, C6538l> m23226l(byte[] bytes, String[] strings) {
        Intrinsics.m19859f(bytes, "bytes");
        Intrinsics.m19859f(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new Tuples<>(f19526a.m23233k(byteArrayInputStream, strings), C6538l.m20572e0(byteArrayInputStream, f19527b));
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: m */
    public static final Tuples<JvmNameResolver, C6538l> m23227m(String[] data, String[] strings) {
        Intrinsics.m19859f(data, "data");
        Intrinsics.m19859f(strings, "strings");
        byte[] bArrM23202e = BitEncoding.m23202e(data);
        Intrinsics.m19858e(bArrM23202e, "decodeBytes(...)");
        return m23226l(bArrM23202e, strings);
    }

    /* JADX INFO: renamed from: a */
    public final ExtensionRegistryLite2 m23228a() {
        return f19527b;
    }

    /* JADX INFO: renamed from: b */
    public final JvmMemberSignature.b m23229b(C6530d proto, NameResolver nameResolver, TypeTable typeTable) {
        String strM21932v0;
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(typeTable, "typeTable");
        GeneratedMessageLite2.f<C6530d, JvmProtoBuf.c> constructorSignature = JvmProtoBuf.f19174a;
        Intrinsics.m19858e(constructorSignature, "constructorSignature");
        JvmProtoBuf.c cVar = (JvmProtoBuf.c) ProtoBufUtil.m22386a(proto, constructorSignature);
        String string = (cVar == null || !cVar.m22772z()) ? "<init>" : nameResolver.getString(cVar.m22770x());
        if (cVar == null || !cVar.m22771y()) {
            List<C6547u> listM20331M = proto.m20331M();
            Intrinsics.m19858e(listM20331M, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM20331M, 10));
            for (C6547u c6547u : listM20331M) {
                JvmProtoBufUtil jvmProtoBufUtil = f19526a;
                Intrinsics.m19856c(c6547u);
                String strM23232g = jvmProtoBufUtil.m23232g(protoTypeTableUtil.m22404q(c6547u, typeTable), nameResolver);
                if (strM23232g == null) {
                    return null;
                }
                arrayList.add(strM23232g);
            }
            strM21932v0 = _Collections.m21932v0(arrayList, "", "(", ")V", 0, null, null, 56, null);
        } else {
            strM21932v0 = nameResolver.getString(cVar.m22769w());
        }
        return new JvmMemberSignature.b(string, strM21932v0);
    }

    /* JADX INFO: renamed from: c */
    public final JvmMemberSignature.a m23230c(C6540n proto, NameResolver nameResolver, TypeTable typeTable, boolean z9) {
        String strM23232g;
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(typeTable, "typeTable");
        GeneratedMessageLite2.f<C6540n, JvmProtoBuf.d> propertySignature = JvmProtoBuf.f19177d;
        Intrinsics.m19858e(propertySignature, "propertySignature");
        JvmProtoBuf.d dVar = (JvmProtoBuf.d) ProtoBufUtil.m22386a(proto, propertySignature);
        if (dVar == null) {
            return null;
        }
        JvmProtoBuf.b bVarM22795A = dVar.m22800F() ? dVar.m22795A() : null;
        if (bVarM22795A == null && z9) {
            return null;
        }
        int iM20673d0 = (bVarM22795A == null || !bVarM22795A.m22747z()) ? proto.m20673d0() : bVarM22795A.m22745x();
        if (bVarM22795A == null || !bVarM22795A.m22746y()) {
            strM23232g = m23232g(protoTypeTableUtil.m22401n(proto, typeTable), nameResolver);
            if (strM23232g == null) {
                return null;
            }
        } else {
            strM23232g = nameResolver.getString(bVarM22795A.m22744w());
        }
        return new JvmMemberSignature.a(nameResolver.getString(iM20673d0), strM23232g);
    }

    /* JADX INFO: renamed from: e */
    public final JvmMemberSignature.b m23231e(C6535i proto, NameResolver nameResolver, TypeTable typeTable) {
        String string;
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(typeTable, "typeTable");
        GeneratedMessageLite2.f<C6535i, JvmProtoBuf.c> methodSignature = JvmProtoBuf.f19175b;
        Intrinsics.m19858e(methodSignature, "methodSignature");
        JvmProtoBuf.c cVar = (JvmProtoBuf.c) ProtoBufUtil.m22386a(proto, methodSignature);
        int iM20511e0 = (cVar == null || !cVar.m22772z()) ? proto.m20511e0() : cVar.m22770x();
        if (cVar == null || !cVar.m22771y()) {
            List listM22329q = Collections5.m22329q(protoTypeTableUtil.m22398k(proto, typeTable));
            List<C6547u> listM20523q0 = proto.m20523q0();
            Intrinsics.m19858e(listM20523q0, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM20523q0, 10));
            for (C6547u c6547u : listM20523q0) {
                Intrinsics.m19856c(c6547u);
                arrayList.add(protoTypeTableUtil.m22404q(c6547u, typeTable));
            }
            List listM21882H0 = _Collections.m21882H0(listM22329q, arrayList);
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(listM21882H0, 10));
            Iterator it = listM21882H0.iterator();
            while (it.hasNext()) {
                String strM23232g = f19526a.m23232g((C6543q) it.next(), nameResolver);
                if (strM23232g == null) {
                    return null;
                }
                arrayList2.add(strM23232g);
            }
            String strM23232g2 = m23232g(protoTypeTableUtil.m22400m(proto, typeTable), nameResolver);
            if (strM23232g2 == null) {
                return null;
            }
            string = _Collections.m21932v0(arrayList2, "", "(", ")", 0, null, null, 56, null) + strM23232g2;
        } else {
            string = nameResolver.getString(cVar.m22769w());
        }
        return new JvmMemberSignature.b(nameResolver.getString(iM20511e0), string);
    }

    /* JADX INFO: renamed from: g */
    public final String m23232g(C6543q c6543q, NameResolver nameResolver) {
        if (c6543q.m20832m0()) {
            return ClassMapperLite.m23205b(nameResolver.mo22383a(c6543q.m20818X()));
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final JvmNameResolver m23233k(InputStream inputStream, String[] strArr) {
        JvmProtoBuf.e eVarM22823D = JvmProtoBuf.e.m22823D(inputStream, f19527b);
        Intrinsics.m19858e(eVarM22823D, "parseDelimitedFrom(...)");
        return new JvmNameResolver(eVarM22823D, strArr);
    }
}
