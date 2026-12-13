package p357h8;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p313d8.C7959c;
import p313d8.C7960d;
import p313d8.C7965i;
import p313d8.C7968l;
import p313d8.C7970n;
import p313d8.C7973q;
import p313d8.C7977u;
import p323e7.Tuples;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p335f8.Flags2;
import p335f8.NameResolver;
import p335f8.ProtoBufUtil;
import p335f8.TypeTable;
import p335f8.protoTypeTableUtil;
import p346g8.JvmProtoBuf;
import p390k8.ExtensionRegistryLite2;
import p390k8.GeneratedMessageLite2;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: h8.i, reason: use source file name */
/* JADX INFO: compiled from: JvmProtoBufUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmProtoBufUtil {

    /* JADX INFO: renamed from: a */
    public static final JvmProtoBufUtil f32855a = new JvmProtoBufUtil();

    /* JADX INFO: renamed from: b */
    public static final ExtensionRegistryLite2 f32856b;

    static {
        ExtensionRegistryLite2 extensionRegistryLite2M34026d = ExtensionRegistryLite2.m34026d();
        JvmProtoBuf.m29189a(extensionRegistryLite2M34026d);
        Intrinsics3.m34266f(extensionRegistryLite2M34026d, "apply(...)");
        f32856b = extensionRegistryLite2M34026d;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ JvmMemberSignature.a m29621d(JvmProtoBufUtil jvmProtoBufUtil, C7970n c7970n, NameResolver nameResolver, TypeTable typeTable, boolean z9, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z9 = true;
        }
        return jvmProtoBufUtil.m29630c(c7970n, nameResolver, typeTable, z9);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: f */
    public static final boolean m29622f(C7970n proto) {
        Intrinsics3.m34267g(proto, "proto");
        Flags2.b bVarM29606a = JvmFlags.f32833a.m29606a();
        Object objM34075u = proto.m34075u(JvmProtoBuf.f32436e);
        Intrinsics3.m34266f(objM34075u, "getExtension(...)");
        Boolean boolMo28671d = bVarM29606a.mo28671d(((Number) objM34075u).intValue());
        Intrinsics3.m34266f(boolMo28671d, "get(...)");
        return boolMo28671d.booleanValue();
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: h */
    public static final Tuples<JvmNameResolver, C7959c> m29623h(byte[] bytes, String[] strings) {
        Intrinsics3.m34267g(bytes, "bytes");
        Intrinsics3.m34267g(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new Tuples<>(f32855a.m29633k(byteArrayInputStream, strings), C7959c.m26610x1(byteArrayInputStream, f32856b));
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: i */
    public static final Tuples<JvmNameResolver, C7959c> m29624i(String[] data, String[] strings) {
        Intrinsics3.m34267g(data, "data");
        Intrinsics3.m34267g(strings, "strings");
        byte[] bArrM29602e = BitEncoding.m29602e(data);
        Intrinsics3.m34266f(bArrM29602e, "decodeBytes(...)");
        return m29623h(bArrM29602e, strings);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: j */
    public static final Tuples<JvmNameResolver, C7965i> m29625j(String[] data, String[] strings) {
        Intrinsics3.m34267g(data, "data");
        Intrinsics3.m34267g(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(BitEncoding.m29602e(data));
        return new Tuples<>(f32855a.m29633k(byteArrayInputStream, strings), C7965i.m26871F0(byteArrayInputStream, f32856b));
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: l */
    public static final Tuples<JvmNameResolver, C7968l> m29626l(byte[] bytes, String[] strings) {
        Intrinsics3.m34267g(bytes, "bytes");
        Intrinsics3.m34267g(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new Tuples<>(f32855a.m29633k(byteArrayInputStream, strings), C7968l.m26959e0(byteArrayInputStream, f32856b));
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: m */
    public static final Tuples<JvmNameResolver, C7968l> m29627m(String[] data, String[] strings) {
        Intrinsics3.m34267g(data, "data");
        Intrinsics3.m34267g(strings, "strings");
        byte[] bArrM29602e = BitEncoding.m29602e(data);
        Intrinsics3.m34266f(bArrM29602e, "decodeBytes(...)");
        return m29626l(bArrM29602e, strings);
    }

    /* JADX INFO: renamed from: a */
    public final ExtensionRegistryLite2 m29628a() {
        return f32856b;
    }

    /* JADX INFO: renamed from: b */
    public final JvmMemberSignature.b m29629b(C7960d proto, NameResolver nameResolver, TypeTable typeTable) {
        String strM28223u0;
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(typeTable, "typeTable");
        GeneratedMessageLite2.f<C7960d, JvmProtoBuf.c> constructorSignature = JvmProtoBuf.f32432a;
        Intrinsics3.m34266f(constructorSignature, "constructorSignature");
        JvmProtoBuf.c cVar = (JvmProtoBuf.c) ProtoBufUtil.m28685a(proto, constructorSignature);
        String string = (cVar == null || !cVar.m29228z()) ? "<init>" : nameResolver.getString(cVar.m29226x());
        if (cVar == null || !cVar.m29227y()) {
            List<C7977u> listM26718M = proto.m26718M();
            Intrinsics3.m34266f(listM26718M, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM26718M, 10));
            for (C7977u c7977u : listM26718M) {
                JvmProtoBufUtil jvmProtoBufUtil = f32855a;
                Intrinsics3.m34264d(c7977u);
                String strM29632g = jvmProtoBufUtil.m29632g(protoTypeTableUtil.m28703q(c7977u, typeTable), nameResolver);
                if (strM29632g == null) {
                    return null;
                }
                arrayList.add(strM29632g);
            }
            strM28223u0 = _Collections.m28223u0(arrayList, "", "(", ")V", 0, null, null, 56, null);
        } else {
            strM28223u0 = nameResolver.getString(cVar.m29225w());
        }
        return new JvmMemberSignature.b(string, strM28223u0);
    }

    /* JADX INFO: renamed from: c */
    public final JvmMemberSignature.a m29630c(C7970n proto, NameResolver nameResolver, TypeTable typeTable, boolean z9) {
        String strM29632g;
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(typeTable, "typeTable");
        GeneratedMessageLite2.f<C7970n, JvmProtoBuf.d> propertySignature = JvmProtoBuf.f32435d;
        Intrinsics3.m34266f(propertySignature, "propertySignature");
        JvmProtoBuf.d dVar = (JvmProtoBuf.d) ProtoBufUtil.m28685a(proto, propertySignature);
        if (dVar == null) {
            return null;
        }
        JvmProtoBuf.b bVarM29251A = dVar.m29256F() ? dVar.m29251A() : null;
        if (bVarM29251A == null && z9) {
            return null;
        }
        int iM27060d0 = (bVarM29251A == null || !bVarM29251A.m29203z()) ? proto.m27060d0() : bVarM29251A.m29201x();
        if (bVarM29251A == null || !bVarM29251A.m29202y()) {
            strM29632g = m29632g(protoTypeTableUtil.m28700n(proto, typeTable), nameResolver);
            if (strM29632g == null) {
                return null;
            }
        } else {
            strM29632g = nameResolver.getString(bVarM29251A.m29200w());
        }
        return new JvmMemberSignature.a(nameResolver.getString(iM27060d0), strM29632g);
    }

    /* JADX INFO: renamed from: e */
    public final JvmMemberSignature.b m29631e(C7965i proto, NameResolver nameResolver, TypeTable typeTable) {
        String string;
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(typeTable, "typeTable");
        GeneratedMessageLite2.f<C7965i, JvmProtoBuf.c> methodSignature = JvmProtoBuf.f32433b;
        Intrinsics3.m34266f(methodSignature, "methodSignature");
        JvmProtoBuf.c cVar = (JvmProtoBuf.c) ProtoBufUtil.m28685a(proto, methodSignature);
        int iM26898e0 = (cVar == null || !cVar.m29228z()) ? proto.m26898e0() : cVar.m29226x();
        if (cVar == null || !cVar.m29227y()) {
            List listM28628q = Collections4.m28628q(protoTypeTableUtil.m28697k(proto, typeTable));
            List<C7977u> listM26910q0 = proto.m26910q0();
            Intrinsics3.m34266f(listM26910q0, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM26910q0, 10));
            for (C7977u c7977u : listM26910q0) {
                Intrinsics3.m34264d(c7977u);
                arrayList.add(protoTypeTableUtil.m28703q(c7977u, typeTable));
            }
            List listM28174H0 = _Collections.m28174H0(listM28628q, arrayList);
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM28174H0, 10));
            Iterator it = listM28174H0.iterator();
            while (it.hasNext()) {
                String strM29632g = f32855a.m29632g((C7973q) it.next(), nameResolver);
                if (strM29632g == null) {
                    return null;
                }
                arrayList2.add(strM29632g);
            }
            String strM29632g2 = m29632g(protoTypeTableUtil.m28699m(proto, typeTable), nameResolver);
            if (strM29632g2 == null) {
                return null;
            }
            string = _Collections.m28223u0(arrayList2, "", "(", ")", 0, null, null, 56, null) + strM29632g2;
        } else {
            string = nameResolver.getString(cVar.m29225w());
        }
        return new JvmMemberSignature.b(nameResolver.getString(iM26898e0), string);
    }

    /* JADX INFO: renamed from: g */
    public final String m29632g(C7973q c7973q, NameResolver nameResolver) {
        if (c7973q.m27219m0()) {
            return ClassMapperLite.m29605b(nameResolver.mo28682a(c7973q.m27205W()));
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final JvmNameResolver m29633k(InputStream inputStream, String[] strArr) {
        JvmProtoBuf.e eVarM29279D = JvmProtoBuf.e.m29279D(inputStream, f32856b);
        Intrinsics3.m34266f(eVarM29279D, "parseDelimitedFrom(...)");
        return new JvmNameResolver(eVarM29279D, strArr);
    }
}
