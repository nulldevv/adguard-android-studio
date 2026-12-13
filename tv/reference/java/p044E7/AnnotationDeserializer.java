package p044E7;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p070H6._Ranges;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p098K7.ErrorUtils;
import p133O6.KotlinBuiltIns;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.NotFoundClasses;
import p160R6.SourceElement;
import p160R6.ValueParameterDescriptor;
import p160R6.findClassInModule;
import p169S6.AnnotationDescriptor;
import p169S6.AnnotationDescriptorImpl;
import p367l7.C6528b;
import p376m6.Tuples;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p386n6.PrimitiveIterators;
import p386n6._Collections;
import p387n7.Flags2;
import p387n7.NameResolver;
import p417q7.ClassId;
import p417q7.Name2;
import p457u7.DescriptorUtils;
import p477w7.AbstractC7384g;
import p477w7.AbstractC7388k;
import p477w7.C7376A;
import p477w7.C7378a;
import p477w7.C7379b;
import p477w7.C7380c;
import p477w7.C7381d;
import p477w7.C7382e;
import p477w7.C7386i;
import p477w7.C7387j;
import p477w7.C7389l;
import p477w7.C7390m;
import p477w7.C7394q;
import p477w7.C7395r;
import p477w7.C7398u;
import p477w7.C7399v;
import p477w7.C7401x;
import p477w7.C7402y;
import p477w7.C7403z;
import p477w7.ConstantValueFactory;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.e, reason: use source file name */
/* JADX INFO: compiled from: AnnotationDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AnnotationDeserializer {

    /* JADX INFO: renamed from: a */
    public final ModuleDescriptor f1041a;

    /* JADX INFO: renamed from: b */
    public final NotFoundClasses f1042b;

    /* JADX INFO: renamed from: E7.e$a */
    /* JADX INFO: compiled from: AnnotationDeserializer.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1043a;

        static {
            int[] iArr = new int[C6528b.b.c.EnumC7825c.values().length];
            try {
                iArr[C6528b.b.c.EnumC7825c.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C6528b.b.c.EnumC7825c.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C6528b.b.c.EnumC7825c.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C6528b.b.c.EnumC7825c.INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C6528b.b.c.EnumC7825c.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C6528b.b.c.EnumC7825c.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C6528b.b.c.EnumC7825c.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[C6528b.b.c.EnumC7825c.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[C6528b.b.c.EnumC7825c.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[C6528b.b.c.EnumC7825c.CLASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[C6528b.b.c.EnumC7825c.ENUM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[C6528b.b.c.EnumC7825c.ANNOTATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[C6528b.b.c.EnumC7825c.ARRAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f1043a = iArr;
        }
    }

    public AnnotationDeserializer(ModuleDescriptor module, NotFoundClasses notFoundClasses) {
        Intrinsics.m19859f(module, "module");
        Intrinsics.m19859f(notFoundClasses, "notFoundClasses");
        this.f1041a = module;
        this.f1042b = notFoundClasses;
    }

    /* JADX INFO: renamed from: a */
    public final AnnotationDescriptor m1259a(C6528b proto, NameResolver nameResolver) {
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        ClassDescriptor classDescriptorM1263e = m1263e(NameResolverUtil.m1356a(nameResolver, proto.m20059A()));
        Map mapM21986h = Maps2.m21986h();
        if (proto.m20069x() != 0 && !ErrorUtils.m3456m(classDescriptorM1263e) && DescriptorUtils.m25325t(classDescriptorM1263e)) {
            Collection<ClassConstructorDescriptor> collectionMo1810g = classDescriptorM1263e.mo1810g();
            Intrinsics.m19858e(collectionMo1810g, "getConstructors(...)");
            ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) _Collections.m21888N0(collectionMo1810g);
            if (classConstructorDescriptor != null) {
                List<ValueParameterDescriptor> listMo3437i = classConstructorDescriptor.mo3437i();
                Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
                LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(listMo3437i, 10)), 16));
                for (Object obj : listMo3437i) {
                    linkedHashMap.put(((ValueParameterDescriptor) obj).getName(), obj);
                }
                List<C6528b.b> listM20070y = proto.m20070y();
                Intrinsics.m19858e(listM20070y, "getArgumentList(...)");
                ArrayList arrayList = new ArrayList();
                for (C6528b.b bVar : listM20070y) {
                    Intrinsics.m19856c(bVar);
                    Tuples<Name2, AbstractC7384g<?>> tuplesM1262d = m1262d(bVar, linkedHashMap, nameResolver);
                    if (tuplesM1262d != null) {
                        arrayList.add(tuplesM1262d);
                    }
                }
                mapM21986h = Maps2.m21997s(arrayList);
            }
        }
        return new AnnotationDescriptorImpl(classDescriptorM1263e.mo1936r(), mapM21986h, SourceElement.f5097a);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1260b(AbstractC7384g<?> abstractC7384g, KotlinType2 kotlinType2, C6528b.b.c cVar) {
        C6528b.b.c.EnumC7825c enumC7825cM20132S = cVar.m20132S();
        int i9 = enumC7825cM20132S == null ? -1 : a.f1043a[enumC7825cM20132S.ordinal()];
        if (i9 == 10) {
            ClassifierDescriptor classifierDescriptorMo1839w = kotlinType2.mo2485J0().mo1839w();
            ClassDescriptor classDescriptor = classifierDescriptorMo1839w instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1839w : null;
            if (classDescriptor != null && !KotlinBuiltIns.m4885l0(classDescriptor)) {
                return false;
            }
        } else {
            if (i9 != 13) {
                return Intrinsics.m19854a(abstractC7384g.mo25646a(this.f1041a), kotlinType2);
            }
            if (!(abstractC7384g instanceof C7379b) || ((C7379b) abstractC7384g).mo25656b().size() != cVar.m20124J().size()) {
                throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + abstractC7384g).toString());
            }
            KotlinType2 kotlinType2M4928k = m1261c().m4928k(kotlinType2);
            Intrinsics.m19858e(kotlinType2M4928k, "getArrayElementType(...)");
            C7379b c7379b = (C7379b) abstractC7384g;
            Iterable iterableM22326n = Collections5.m22326n(c7379b.mo25656b());
            if (!(iterableM22326n instanceof Collection) || !((Collection) iterableM22326n).isEmpty()) {
                Iterator it = iterableM22326n.iterator();
                while (it.hasNext()) {
                    int iNextInt = ((PrimitiveIterators) it).nextInt();
                    AbstractC7384g<?> abstractC7384g2 = c7379b.mo25656b().get(iNextInt);
                    C6528b.b.c cVarM20122H = cVar.m20122H(iNextInt);
                    Intrinsics.m19858e(cVarM20122H, "getArrayElement(...)");
                    if (!m1260b(abstractC7384g2, kotlinType2M4928k, cVarM20122H)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final KotlinBuiltIns m1261c() {
        return this.f1041a.mo3424n();
    }

    /* JADX INFO: renamed from: d */
    public final Tuples<Name2, AbstractC7384g<?>> m1262d(C6528b.b bVar, Map<Name2, ? extends ValueParameterDescriptor> map, NameResolver nameResolver) {
        ValueParameterDescriptor valueParameterDescriptor = map.get(NameResolverUtil.m1357b(nameResolver, bVar.m20083w()));
        if (valueParameterDescriptor == null) {
            return null;
        }
        Name2 name2M1357b = NameResolverUtil.m1357b(nameResolver, bVar.m20083w());
        KotlinType2 type = valueParameterDescriptor.getType();
        Intrinsics.m19858e(type, "getType(...)");
        C6528b.b.c cVarM20084x = bVar.m20084x();
        Intrinsics.m19858e(cVarM20084x, "getValue(...)");
        return new Tuples<>(name2M1357b, m1265g(type, cVarM20084x, nameResolver));
    }

    /* JADX INFO: renamed from: e */
    public final ClassDescriptor m1263e(ClassId classId) {
        return findClassInModule.m5868c(this.f1041a, classId, this.f1042b);
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC7384g<?> m1264f(KotlinType2 expectedType, C6528b.b.c value, NameResolver nameResolver) {
        AbstractC7384g<?> c7401x;
        Intrinsics.m19859f(expectedType, "expectedType");
        Intrinsics.m19859f(value, "value");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Boolean boolMo22372d = Flags2.f18851P.mo22372d(value.m20128O());
        Intrinsics.m19858e(boolMo22372d, "get(...)");
        boolean zBooleanValue = boolMo22372d.booleanValue();
        C6528b.b.c.EnumC7825c enumC7825cM20132S = value.m20132S();
        switch (enumC7825cM20132S == null ? -1 : a.f1043a[enumC7825cM20132S.ordinal()]) {
            case 1:
                byte bM20130Q = (byte) value.m20130Q();
                c7401x = zBooleanValue ? new C7401x(bM20130Q) : new C7381d(bM20130Q);
                break;
            case 2:
                return new C7382e((char) value.m20130Q());
            case 3:
                short sM20130Q = (short) value.m20130Q();
                c7401x = zBooleanValue ? new C7376A(sM20130Q) : new C7398u(sM20130Q);
                break;
            case 4:
                int iM20130Q = (int) value.m20130Q();
                c7401x = zBooleanValue ? new C7402y(iM20130Q) : new C7390m(iM20130Q);
                break;
            case 5:
                long jM20130Q = value.m20130Q();
                return zBooleanValue ? new C7403z(jM20130Q) : new C7395r(jM20130Q);
            case 6:
                return new C7389l(value.m20129P());
            case 7:
                return new C7386i(value.m20126M());
            case 8:
                return new C7380c(value.m20130Q() != 0);
            case 9:
                return new C7399v(nameResolver.getString(value.m20131R()));
            case 10:
                return new C7394q(NameResolverUtil.m1356a(nameResolver, value.m20125K()), value.m20121G());
            case 11:
                return new C7387j(NameResolverUtil.m1356a(nameResolver, value.m20125K()), NameResolverUtil.m1357b(nameResolver, value.m20127N()));
            case 12:
                C6528b c6528bM20120F = value.m20120F();
                Intrinsics.m19858e(c6528bM20120F, "getAnnotation(...)");
                return new C7378a(m1259a(c6528bM20120F, nameResolver));
            case 13:
                ConstantValueFactory constantValueFactory = ConstantValueFactory.f21294a;
                List<C6528b.b.c> listM20124J = value.m20124J();
                Intrinsics.m19858e(listM20124J, "getArrayElementList(...)");
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM20124J, 10));
                for (C6528b.b.c cVar : listM20124J) {
                    KotlinType4 kotlinType4M4926i = m1261c().m4926i();
                    Intrinsics.m19858e(kotlinType4M4926i, "getAnyType(...)");
                    Intrinsics.m19856c(cVar);
                    arrayList.add(m1264f(kotlinType4M4926i, cVar, nameResolver));
                }
                return constantValueFactory.m25658a(arrayList, expectedType);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.m20132S() + " (expected " + expectedType + CoreConstants.RIGHT_PARENTHESIS_CHAR).toString());
        }
        return c7401x;
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC7384g<?> m1265g(KotlinType2 kotlinType2, C6528b.b.c cVar, NameResolver nameResolver) {
        AbstractC7384g<?> abstractC7384gM1264f = m1264f(kotlinType2, cVar, nameResolver);
        if (!m1260b(abstractC7384gM1264f, kotlinType2, cVar)) {
            abstractC7384gM1264f = null;
        }
        if (abstractC7384gM1264f != null) {
            return abstractC7384gM1264f;
        }
        return AbstractC7388k.f21298b.m25665a("Unexpected argument value: actual type " + cVar.m20132S() + " != expected type " + kotlinType2);
    }
}
