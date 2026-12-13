package p522w8;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p029C8.ErrorUtils;
import p068G7.KotlinBuiltIns;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.NotFoundClasses;
import p098J7.SourceElement;
import p098J7.ValueParameterDescriptor;
import p098J7.findClassInModule;
import p108K7.AnnotationDescriptor;
import p108K7.AnnotationDescriptorImpl;
import p313d8.C7958b;
import p323e7.Tuples;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p334f7.PrimitiveIterators;
import p334f7._Collections;
import p335f8.Flags2;
import p335f8.NameResolver;
import p368i8.ClassId;
import p368i8.Name2;
import p412m8.DescriptorUtils;
import p434o8.AbstractC9874g;
import p434o8.AbstractC9878k;
import p434o8.C9866A;
import p434o8.C9868a;
import p434o8.C9869b;
import p434o8.C9870c;
import p434o8.C9871d;
import p434o8.C9872e;
import p434o8.C9876i;
import p434o8.C9877j;
import p434o8.C9879l;
import p434o8.C9880m;
import p434o8.C9884q;
import p434o8.C9885r;
import p434o8.C9888u;
import p434o8.C9889v;
import p434o8.C9891x;
import p434o8.C9892y;
import p434o8.C9893z;
import p434o8.ConstantValueFactory;
import p552z7._Ranges;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.e, reason: use source file name */
/* JADX INFO: compiled from: AnnotationDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AnnotationDeserializer {

    /* JADX INFO: renamed from: a */
    public final ModuleDescriptor f41583a;

    /* JADX INFO: renamed from: b */
    public final NotFoundClasses f41584b;

    /* JADX INFO: renamed from: w8.e$a */
    /* JADX INFO: compiled from: AnnotationDeserializer.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41585a;

        static {
            int[] iArr = new int[C7958b.b.c.EnumC11559c.values().length];
            try {
                iArr[C7958b.b.c.EnumC11559c.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C7958b.b.c.EnumC11559c.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C7958b.b.c.EnumC11559c.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C7958b.b.c.EnumC11559c.INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C7958b.b.c.EnumC11559c.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C7958b.b.c.EnumC11559c.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C7958b.b.c.EnumC11559c.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[C7958b.b.c.EnumC11559c.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[C7958b.b.c.EnumC11559c.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[C7958b.b.c.EnumC11559c.CLASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[C7958b.b.c.EnumC11559c.ENUM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[C7958b.b.c.EnumC11559c.ANNOTATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[C7958b.b.c.EnumC11559c.ARRAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f41585a = iArr;
        }
    }

    public AnnotationDeserializer(ModuleDescriptor module, NotFoundClasses notFoundClasses) {
        Intrinsics3.m34267g(module, "module");
        Intrinsics3.m34267g(notFoundClasses, "notFoundClasses");
        this.f41583a = module;
        this.f41584b = notFoundClasses;
    }

    /* JADX INFO: renamed from: a */
    public final AnnotationDescriptor m39624a(C7958b proto, NameResolver nameResolver) {
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        ClassDescriptor classDescriptorM39628e = m39628e(NameResolverUtil.m39715a(nameResolver, proto.m26446A()));
        Map mapM28278h = Maps2.m28278h();
        if (proto.m26456x() != 0 && !ErrorUtils.m1471m(classDescriptorM39628e) && DescriptorUtils.m35198t(classDescriptorM39628e)) {
            Collection<ClassConstructorDescriptor> collectionMo4436g = classDescriptorM39628e.mo4436g();
            Intrinsics3.m34266f(collectionMo4436g, "getConstructors(...)");
            ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) _Collections.m28180N0(collectionMo4436g);
            if (classConstructorDescriptor != null) {
                List<ValueParameterDescriptor> listMo1444i = classConstructorDescriptor.mo1444i();
                Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
                LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listMo1444i, 10)), 16));
                for (Object obj : listMo1444i) {
                    linkedHashMap.put(((ValueParameterDescriptor) obj).getName(), obj);
                }
                List<C7958b.b> listM26457y = proto.m26457y();
                Intrinsics3.m34266f(listM26457y, "getArgumentList(...)");
                ArrayList arrayList = new ArrayList();
                for (C7958b.b bVar : listM26457y) {
                    Intrinsics3.m34264d(bVar);
                    Tuples<Name2, AbstractC9874g<?>> tuplesM39627d = m39627d(bVar, linkedHashMap, nameResolver);
                    if (tuplesM39627d != null) {
                        arrayList.add(tuplesM39627d);
                    }
                }
                mapM28278h = Maps2.m28289s(arrayList);
            }
        }
        return new AnnotationDescriptorImpl(classDescriptorM39628e.mo6912r(), mapM28278h, SourceElement.f5860a);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m39625b(AbstractC9874g<?> abstractC9874g, KotlinType2 kotlinType2, C7958b.b.c cVar) {
        C7958b.b.c.EnumC11559c enumC11559cM26519S = cVar.m26519S();
        int i10 = enumC11559cM26519S == null ? -1 : a.f41585a[enumC11559cM26519S.ordinal()];
        if (i10 == 10) {
            ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
            ClassDescriptor classDescriptor = classifierDescriptorMo290r instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo290r : null;
            if (classDescriptor != null && !KotlinBuiltIns.m3944l0(classDescriptor)) {
                return false;
            }
        } else {
            if (i10 != 13) {
                return Intrinsics3.m34262b(abstractC9874g.mo36789a(this.f41583a), kotlinType2);
            }
            if (!(abstractC9874g instanceof C9869b) || ((C9869b) abstractC9874g).mo36799b().size() != cVar.m26511J().size()) {
                throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + abstractC9874g).toString());
            }
            KotlinType2 kotlinType2M3987k = m39626c().m3987k(kotlinType2);
            Intrinsics3.m34266f(kotlinType2M3987k, "getArrayElementType(...)");
            C9869b c9869b = (C9869b) abstractC9874g;
            Iterable iterableM28625n = Collections4.m28625n(c9869b.mo36799b());
            if (!(iterableM28625n instanceof Collection) || !((Collection) iterableM28625n).isEmpty()) {
                Iterator it = iterableM28625n.iterator();
                while (it.hasNext()) {
                    int iNextInt = ((PrimitiveIterators) it).nextInt();
                    AbstractC9874g<?> abstractC9874g2 = c9869b.mo36799b().get(iNextInt);
                    C7958b.b.c cVarM26509H = cVar.m26509H(iNextInt);
                    Intrinsics3.m34266f(cVarM26509H, "getArrayElement(...)");
                    if (!m39625b(abstractC9874g2, kotlinType2M3987k, cVarM26509H)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final KotlinBuiltIns m39626c() {
        return this.f41583a.mo1431o();
    }

    /* JADX INFO: renamed from: d */
    public final Tuples<Name2, AbstractC9874g<?>> m39627d(C7958b.b bVar, Map<Name2, ? extends ValueParameterDescriptor> map, NameResolver nameResolver) {
        ValueParameterDescriptor valueParameterDescriptor = map.get(NameResolverUtil.m39716b(nameResolver, bVar.m26470w()));
        if (valueParameterDescriptor == null) {
            return null;
        }
        Name2 name2M39716b = NameResolverUtil.m39716b(nameResolver, bVar.m26470w());
        KotlinType2 type = valueParameterDescriptor.getType();
        Intrinsics3.m34266f(type, "getType(...)");
        C7958b.b.c cVarM26471x = bVar.m26471x();
        Intrinsics3.m34266f(cVarM26471x, "getValue(...)");
        return new Tuples<>(name2M39716b, m39630g(type, cVarM26471x, nameResolver));
    }

    /* JADX INFO: renamed from: e */
    public final ClassDescriptor m39628e(ClassId classId) {
        return findClassInModule.m6989c(this.f41583a, classId, this.f41584b);
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC9874g<?> m39629f(KotlinType2 expectedType, C7958b.b.c value, NameResolver nameResolver) {
        AbstractC9874g<?> c9891x;
        Intrinsics3.m34267g(expectedType, "expectedType");
        Intrinsics3.m34267g(value, "value");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Boolean boolMo28671d = Flags2.f31961P.mo28671d(value.m26515O());
        Intrinsics3.m34266f(boolMo28671d, "get(...)");
        boolean zBooleanValue = boolMo28671d.booleanValue();
        C7958b.b.c.EnumC11559c enumC11559cM26519S = value.m26519S();
        switch (enumC11559cM26519S == null ? -1 : a.f41585a[enumC11559cM26519S.ordinal()]) {
            case 1:
                byte bM26517Q = (byte) value.m26517Q();
                c9891x = zBooleanValue ? new C9891x(bM26517Q) : new C9871d(bM26517Q);
                break;
            case 2:
                return new C9872e((char) value.m26517Q());
            case 3:
                short sM26517Q = (short) value.m26517Q();
                c9891x = zBooleanValue ? new C9866A(sM26517Q) : new C9888u(sM26517Q);
                break;
            case 4:
                int iM26517Q = (int) value.m26517Q();
                c9891x = zBooleanValue ? new C9892y(iM26517Q) : new C9880m(iM26517Q);
                break;
            case 5:
                long jM26517Q = value.m26517Q();
                return zBooleanValue ? new C9893z(jM26517Q) : new C9885r(jM26517Q);
            case 6:
                return new C9879l(value.m26516P());
            case 7:
                return new C9876i(value.m26513M());
            case 8:
                return new C9870c(value.m26517Q() != 0);
            case 9:
                return new C9889v(nameResolver.getString(value.m26518R()));
            case 10:
                return new C9884q(NameResolverUtil.m39715a(nameResolver, value.m26512K()), value.m26508G());
            case 11:
                return new C9877j(NameResolverUtil.m39715a(nameResolver, value.m26512K()), NameResolverUtil.m39716b(nameResolver, value.m26514N()));
            case 12:
                C7958b c7958bM26507F = value.m26507F();
                Intrinsics3.m34266f(c7958bM26507F, "getAnnotation(...)");
                return new C9868a(m39624a(c7958bM26507F, nameResolver));
            case 13:
                ConstantValueFactory constantValueFactory = ConstantValueFactory.f38846a;
                List<C7958b.b.c> listM26511J = value.m26511J();
                Intrinsics3.m34266f(listM26511J, "getArrayElementList(...)");
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM26511J, 10));
                for (C7958b.b.c cVar : listM26511J) {
                    KotlinType4 kotlinType4M3985i = m39626c().m3985i();
                    Intrinsics3.m34266f(kotlinType4M3985i, "getAnyType(...)");
                    Intrinsics3.m34264d(cVar);
                    arrayList.add(m39629f(kotlinType4M3985i, cVar, nameResolver));
                }
                return constantValueFactory.m36801a(arrayList, expectedType);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.m26519S() + " (expected " + expectedType + CoreConstants.RIGHT_PARENTHESIS_CHAR).toString());
        }
        return c9891x;
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC9874g<?> m39630g(KotlinType2 kotlinType2, C7958b.b.c cVar, NameResolver nameResolver) {
        AbstractC9874g<?> abstractC9874gM39629f = m39629f(kotlinType2, cVar, nameResolver);
        if (!m39625b(abstractC9874gM39629f, kotlinType2, cVar)) {
            abstractC9874gM39629f = null;
        }
        if (abstractC9874gM39629f != null) {
            return abstractC9874gM39629f;
        }
        return AbstractC9878k.f38850b.m36808a("Unexpected argument value: actual type " + cVar.m26519S() + " != expected type " + kotlinType2);
    }
}
