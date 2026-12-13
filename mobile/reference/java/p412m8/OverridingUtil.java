package p412m8;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.location.LocationRequestCompat;
import androidx.core.text.HtmlCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import java.util.ServiceLoader;
import java.util.Set;
import p009A8.AbstractTypeChecker2;
import p009A8.AbstractTypeChecker3;
import p009A8.KotlinType2;
import p009A8.KotlinType3;
import p009A8.TypeConstructor;
import p009A8.flexibleTypes2;
import p019B8.KotlinTypeChecker;
import p019B8.KotlinTypePreparator;
import p019B8.KotlinTypeRefiner;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorWithVisibility;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.FunctionDescriptor;
import p098J7.MemberDescriptor;
import p098J7.Modality;
import p098J7.PropertyAccessorDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.ReceiverParameterDescriptor;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p109K8.SmartSet;
import p128M7.FunctionDescriptorImpl;
import p128M7.PropertyAccessorDescriptorImpl;
import p128M7.PropertyDescriptorImpl;
import p323e7.Tuples;
import p323e7.Unit;
import p334f7._Collections;
import p368i8.Name2;
import p456q8.DescriptorUtils2;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: m8.l, reason: use source file name */
/* JADX INFO: compiled from: OverridingUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class OverridingUtil {

    /* JADX INFO: renamed from: e */
    public static final List<ExternalOverridabilityCondition> f37449e = _Collections.m28194Z0(ServiceLoader.load(ExternalOverridabilityCondition.class, ExternalOverridabilityCondition.class.getClassLoader()));

    /* JADX INFO: renamed from: f */
    public static final OverridingUtil f37450f;

    /* JADX INFO: renamed from: g */
    public static final KotlinTypeChecker.a f37451g;

    /* JADX INFO: renamed from: a */
    public final KotlinTypeRefiner f37452a;

    /* JADX INFO: renamed from: b */
    public final KotlinTypePreparator f37453b;

    /* JADX INFO: renamed from: c */
    public final KotlinTypeChecker.a f37454c;

    /* JADX INFO: renamed from: d */
    public final Function2<KotlinType2, KotlinType2, Boolean> f37455d;

    /* JADX INFO: renamed from: m8.l$a */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class a implements KotlinTypeChecker.a {
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m35259b(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "a";
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            objArr[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p019B8.KotlinTypeChecker.a
        /* JADX INFO: renamed from: a */
        public boolean mo860a(TypeConstructor typeConstructor, TypeConstructor typeConstructor2) {
            if (typeConstructor == null) {
                m35259b(0);
            }
            if (typeConstructor2 == null) {
                m35259b(1);
            }
            return typeConstructor.equals(typeConstructor2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* JADX INFO: renamed from: m8.l$b */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class b<D> implements Function2<D, D, Tuples<CallableDescriptor, CallableDescriptor>> {
        /* JADX WARN: Incorrect types in method signature: (TD;TD;)Le7/n<LJ7/a;LJ7/a;>; */
        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Tuples mo40893invoke(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
            return new Tuples(callableDescriptor, callableDescriptor2);
        }
    }

    /* JADX INFO: renamed from: m8.l$c */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class c implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DeclarationDescriptor f37456e;

        public c(DeclarationDescriptor declarationDescriptor) {
            this.f37456e = declarationDescriptor;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
            return Boolean.valueOf(callableMemberDescriptor.mo1427b() == this.f37456e);
        }
    }

    /* JADX INFO: renamed from: m8.l$e */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class e implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ClassDescriptor f37457e;

        public e(ClassDescriptor classDescriptor) {
            this.f37457e = classDescriptor;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
            boolean z9 = false;
            if (!DescriptorVisibilities.m6969g(callableMemberDescriptor.getVisibility()) && DescriptorVisibilities.m6970h(callableMemberDescriptor, this.f37457e, false)) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: m8.l$g */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class g implements Function1<CallableMemberDescriptor, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OverridingStrategy2 f37458e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CallableMemberDescriptor f37459i;

        public g(OverridingStrategy2 overridingStrategy2, CallableMemberDescriptor callableMemberDescriptor) {
            this.f37458e = overridingStrategy2;
            this.f37459i = callableMemberDescriptor;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(CallableMemberDescriptor callableMemberDescriptor) {
            this.f37458e.mo35219b(this.f37459i, callableMemberDescriptor);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: m8.l$h */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static /* synthetic */ class h {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37460a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f37461b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f37462c;

        static {
            int[] iArr = new int[Modality.values().length];
            f37462c = iArr;
            try {
                iArr[Modality.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37462c[Modality.SEALED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37462c[Modality.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37462c[Modality.ABSTRACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[i.a.values().length];
            f37461b = iArr2;
            try {
                iArr2[i.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37461b[i.a.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f37461b[i.a.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[ExternalOverridabilityCondition.b.values().length];
            f37460a = iArr3;
            try {
                iArr3[ExternalOverridabilityCondition.b.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f37460a[ExternalOverridabilityCondition.b.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f37460a[ExternalOverridabilityCondition.b.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f37460a[ExternalOverridabilityCondition.b.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* JADX INFO: renamed from: m8.l$i */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class i {

        /* JADX INFO: renamed from: c */
        public static final i f37463c = new i(a.OVERRIDABLE, "SUCCESS");

        /* JADX INFO: renamed from: a */
        public final a f37464a;

        /* JADX INFO: renamed from: b */
        public final String f37465b;

        /* JADX INFO: renamed from: m8.l$i$a */
        /* JADX INFO: compiled from: OverridingUtil.java */
        public enum a {
            OVERRIDABLE,
            INCOMPATIBLE,
            CONFLICT
        }

        public i(a aVar, String str) {
            if (aVar == null) {
                m35266a(3);
            }
            if (str == null) {
                m35266a(4);
            }
            this.f37464a = aVar;
            this.f37465b = str;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0031  */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m35266a(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 3 : 2];
            if (i10 == 1 || i10 == 2) {
                objArr[0] = "debugMessage";
            } else if (i10 == 3) {
                objArr[0] = "success";
            } else if (i10 != 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
            } else {
                objArr[0] = "debugMessage";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                    break;
                case 5:
                    objArr[1] = "getResult";
                    break;
                case 6:
                    objArr[1] = "getDebugMessage";
                    break;
                default:
                    objArr[1] = "success";
                    break;
            }
            if (i10 == 1) {
                objArr[2] = "incompatible";
            } else if (i10 == 2) {
                objArr[2] = "conflict";
            } else if (i10 == 3 || i10 == 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
                throw new IllegalStateException(str2);
            }
            throw new IllegalArgumentException(str2);
        }

        /* JADX INFO: renamed from: b */
        public static i m35267b(String str) {
            if (str == null) {
                m35266a(2);
            }
            return new i(a.CONFLICT, str);
        }

        /* JADX INFO: renamed from: d */
        public static i m35268d(String str) {
            if (str == null) {
                m35266a(1);
            }
            return new i(a.INCOMPATIBLE, str);
        }

        /* JADX INFO: renamed from: e */
        public static i m35269e() {
            i iVar = f37463c;
            if (iVar == null) {
                m35266a(0);
            }
            return iVar;
        }

        /* JADX INFO: renamed from: c */
        public a m35270c() {
            a aVar = this.f37464a;
            if (aVar == null) {
                m35266a(5);
            }
            return aVar;
        }
    }

    static {
        a aVar = new a();
        f37451g = aVar;
        f37450f = new OverridingUtil(aVar, KotlinTypeRefiner.a.f562a, KotlinTypePreparator.a.f561a, null);
    }

    public OverridingUtil(KotlinTypeChecker.a aVar, KotlinTypeRefiner kotlinTypeRefiner, KotlinTypePreparator kotlinTypePreparator, Function2<KotlinType2, KotlinType2, Boolean> function2) {
        if (aVar == null) {
            m35230a(5);
        }
        if (kotlinTypeRefiner == null) {
            m35230a(6);
        }
        if (kotlinTypePreparator == null) {
            m35230a(7);
        }
        this.f37454c = aVar;
        this.f37452a = kotlinTypeRefiner;
        this.f37453b = kotlinTypePreparator;
        this.f37455d = function2;
    }

    /* JADX INFO: renamed from: A */
    public static boolean m35221A(PropertyAccessorDescriptor propertyAccessorDescriptor, PropertyAccessorDescriptor propertyAccessorDescriptor2) {
        if (propertyAccessorDescriptor == null || propertyAccessorDescriptor2 == null) {
            return true;
        }
        return m35225H(propertyAccessorDescriptor, propertyAccessorDescriptor2);
    }

    /* JADX INFO: renamed from: B */
    public static boolean m35222B(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        if (callableDescriptor == null) {
            m35230a(67);
        }
        if (callableDescriptor2 == null) {
            m35230a(68);
        }
        KotlinType2 returnType = callableDescriptor.getReturnType();
        KotlinType2 returnType2 = callableDescriptor2.getReturnType();
        if (!m35225H(callableDescriptor, callableDescriptor2)) {
            return false;
        }
        AbstractTypeChecker3 abstractTypeChecker3M35256l = f37450f.m35256l(callableDescriptor.getTypeParameters(), callableDescriptor2.getTypeParameters());
        if (callableDescriptor instanceof FunctionDescriptor) {
            return m35224G(callableDescriptor, returnType, callableDescriptor2, returnType2, abstractTypeChecker3M35256l);
        }
        if (!(callableDescriptor instanceof PropertyDescriptor2)) {
            throw new IllegalArgumentException("Unexpected callable: " + callableDescriptor.getClass());
        }
        PropertyDescriptor2 propertyDescriptor2 = (PropertyDescriptor2) callableDescriptor;
        PropertyDescriptor2 propertyDescriptor3 = (PropertyDescriptor2) callableDescriptor2;
        if (!m35221A(propertyDescriptor2.getSetter(), propertyDescriptor3.getSetter())) {
            return false;
        }
        if (propertyDescriptor2.mo1440c0() && propertyDescriptor3.mo1440c0()) {
            return AbstractTypeChecker2.f341a.m427k(abstractTypeChecker3M35256l, returnType.mo296M0(), returnType2.mo296M0());
        }
        return (propertyDescriptor2.mo1440c0() || !propertyDescriptor3.mo1440c0()) && m35224G(callableDescriptor, returnType, callableDescriptor2, returnType2, abstractTypeChecker3M35256l);
    }

    /* JADX INFO: renamed from: C */
    public static boolean m35223C(CallableDescriptor callableDescriptor, Collection<CallableDescriptor> collection) {
        if (callableDescriptor == null) {
            m35230a(71);
        }
        if (collection == null) {
            m35230a(72);
        }
        Iterator<CallableDescriptor> it = collection.iterator();
        while (it.hasNext()) {
            if (!m35222B(callableDescriptor, it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: G */
    public static boolean m35224G(CallableDescriptor callableDescriptor, KotlinType2 kotlinType2, CallableDescriptor callableDescriptor2, KotlinType2 kotlinType3, AbstractTypeChecker3 abstractTypeChecker3) {
        if (callableDescriptor == null) {
            m35230a(73);
        }
        if (kotlinType2 == null) {
            m35230a(74);
        }
        if (callableDescriptor2 == null) {
            m35230a(75);
        }
        if (kotlinType3 == null) {
            m35230a(76);
        }
        if (abstractTypeChecker3 == null) {
            m35230a(77);
        }
        return AbstractTypeChecker2.f341a.m434r(abstractTypeChecker3, kotlinType2.mo296M0(), kotlinType3.mo296M0());
    }

    /* JADX INFO: renamed from: H */
    public static boolean m35225H(DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility2) {
        if (declarationDescriptorWithVisibility == null) {
            m35230a(69);
        }
        if (declarationDescriptorWithVisibility2 == null) {
            m35230a(70);
        }
        Integer numM6966d = DescriptorVisibilities.m6966d(declarationDescriptorWithVisibility.getVisibility(), declarationDescriptorWithVisibility2.getVisibility());
        return numM6966d == null || numM6966d.intValue() >= 0;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m35226I(MemberDescriptor memberDescriptor, MemberDescriptor memberDescriptor2, boolean z9) {
        if (memberDescriptor == null) {
            m35230a(57);
        }
        if (memberDescriptor2 == null) {
            m35230a(58);
        }
        return !DescriptorVisibilities.m6969g(memberDescriptor2.getVisibility()) && DescriptorVisibilities.m6970h(memberDescriptor2, memberDescriptor, z9);
    }

    /* JADX INFO: renamed from: J */
    public static <D extends CallableDescriptor> boolean m35227J(D d10, D d11, boolean z9, boolean z10) {
        if (d10 == null) {
            m35230a(13);
        }
        if (d11 == null) {
            m35230a(14);
        }
        if (!d10.equals(d11) && DescriptorEquivalenceForOverrides.f37440a.m35140f(d10.mo1426a(), d11.mo1426a(), z9, z10)) {
            return true;
        }
        CallableDescriptor callableDescriptorMo1426a = d11.mo1426a();
        Iterator it = DescriptorUtils.m35182d(d10).iterator();
        while (it.hasNext()) {
            if (DescriptorEquivalenceForOverrides.f37440a.m35140f(callableDescriptorMo1426a, (CallableDescriptor) it.next(), z9, z10)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public static void m35228K(CallableMemberDescriptor callableMemberDescriptor, Function1<CallableMemberDescriptor, Unit> function1) {
        DescriptorVisibility2 descriptorVisibility2;
        if (callableMemberDescriptor == null) {
            m35230a(107);
        }
        for (CallableMemberDescriptor callableMemberDescriptor2 : callableMemberDescriptor.mo1441e()) {
            if (callableMemberDescriptor2.getVisibility() == DescriptorVisibilities.f5891g) {
                m35228K(callableMemberDescriptor2, function1);
            }
        }
        if (callableMemberDescriptor.getVisibility() != DescriptorVisibilities.f5891g) {
            return;
        }
        DescriptorVisibility2 descriptorVisibility2M35237h = m35237h(callableMemberDescriptor);
        if (descriptorVisibility2M35237h == null) {
            if (function1 != null) {
                function1.invoke(callableMemberDescriptor);
            }
            descriptorVisibility2 = DescriptorVisibilities.f5889e;
        } else {
            descriptorVisibility2 = descriptorVisibility2M35237h;
        }
        if (callableMemberDescriptor instanceof PropertyDescriptorImpl) {
            ((PropertyDescriptorImpl) callableMemberDescriptor).m7923Z0(descriptorVisibility2);
            Iterator<PropertyAccessorDescriptor> it = ((PropertyDescriptor2) callableMemberDescriptor).mo1450u().iterator();
            while (it.hasNext()) {
                m35228K(it.next(), descriptorVisibility2M35237h == null ? null : function1);
            }
            return;
        }
        if (callableMemberDescriptor instanceof FunctionDescriptorImpl) {
            ((FunctionDescriptorImpl) callableMemberDescriptor).m8080g1(descriptorVisibility2);
            return;
        }
        PropertyAccessorDescriptorImpl propertyAccessorDescriptorImpl = (PropertyAccessorDescriptorImpl) callableMemberDescriptor;
        propertyAccessorDescriptorImpl.m7903L0(descriptorVisibility2);
        if (descriptorVisibility2 != propertyAccessorDescriptorImpl.mo6897v0().getVisibility()) {
            propertyAccessorDescriptorImpl.m7901J0(false);
        }
    }

    /* JADX INFO: renamed from: L */
    public static <H> H m35229L(Collection<H> collection, Function1<H, CallableDescriptor> function1) {
        H h10;
        if (collection == null) {
            m35230a(78);
        }
        if (function1 == null) {
            m35230a(79);
        }
        if (collection.size() == 1) {
            H h11 = (H) _Collections.m28213k0(collection);
            if (h11 == null) {
                m35230a(80);
            }
            return h11;
        }
        ArrayList arrayList = new ArrayList(2);
        List listM28228z0 = _Collections.m28228z0(collection, function1);
        H h12 = (H) _Collections.m28213k0(collection);
        CallableDescriptor callableDescriptorInvoke = function1.invoke(h12);
        for (H h13 : collection) {
            CallableDescriptor callableDescriptorInvoke2 = function1.invoke(h13);
            if (m35223C(callableDescriptorInvoke2, listM28228z0)) {
                arrayList.add(h13);
            }
            if (m35222B(callableDescriptorInvoke2, callableDescriptorInvoke) && !m35222B(callableDescriptorInvoke, callableDescriptorInvoke2)) {
                h12 = h13;
            }
        }
        if (arrayList.isEmpty()) {
            if (h12 == null) {
                m35230a(81);
            }
            return h12;
        }
        if (arrayList.size() == 1) {
            H h14 = (H) _Collections.m28213k0(arrayList);
            if (h14 == null) {
                m35230a(82);
            }
            return h14;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                h10 = null;
                break;
            }
            h10 = (H) it.next();
        } while (flexibleTypes2.m272b(function1.invoke(h10).getReturnType()));
        if (h10 != null) {
            return h10;
        }
        H h15 = (H) _Collections.m28213k0(arrayList);
        if (h15 == null) {
            m35230a(84);
        }
        return h15;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m35230a(int i10) {
        String str;
        int i11;
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 95 && i10 != 98 && i10 != 103 && i10 != 44 && i10 != 45) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 90:
                                        case 91:
                                        case 92:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 95 && i10 != 98 && i10 != 103 && i10 != 44 && i10 != 45) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case 90:
                                        case 91:
                                        case 92:
                                            i11 = 2;
                                            break;
                                        default:
                                            i11 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 7:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case 3:
            case 6:
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 4:
                objArr[0] = "equalityAxioms";
                break;
            case 5:
                objArr[0] = "axioms";
                break;
            case 8:
            case 9:
                objArr[0] = "candidateSet";
                break;
            case 10:
                objArr[0] = "transformFirst";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 44:
            case 45:
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
            case 81:
            case 82:
            case 83:
            case 84:
            case 90:
            case 91:
            case 92:
            case 95:
            case 98:
            case 103:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = "f";
                break;
            case 14:
                objArr[0] = "g";
                break;
            case 15:
            case 17:
                objArr[0] = "descriptor";
                break;
            case 18:
                objArr[0] = "result";
                break;
            case 19:
            case 22:
            case 30:
            case 40:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case 23:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 41:
                objArr[0] = "subDescriptor";
                break;
            case 42:
                objArr[0] = "firstParameters";
                break;
            case 43:
                objArr[0] = "secondParameters";
                break;
            case 46:
                objArr[0] = "typeInSuper";
                break;
            case 47:
                objArr[0] = "typeInSub";
                break;
            case 48:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case 77:
                objArr[0] = "typeCheckerState";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                objArr[0] = "superTypeParameter";
                break;
            case 50:
                objArr[0] = "subTypeParameter";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 53:
                objArr[0] = "membersFromSupertypes";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                objArr[0] = "membersFromCurrent";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case 61:
            case 64:
            case 86:
            case 89:
            case SyslogConstants.LOG_NTP /* 96 */:
                objArr[0] = "current";
                break;
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 62:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
            case 87:
            case 106:
                objArr[0] = "strategy";
                break;
            case 57:
                objArr[0] = "overriding";
                break;
            case 58:
                objArr[0] = "fromSuper";
                break;
            case 59:
                objArr[0] = "fromCurrent";
                break;
            case 60:
                objArr[0] = "descriptorsFromSuper";
                break;
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                objArr[0] = "notOverridden";
                break;
            case 67:
            case 69:
            case 73:
                objArr[0] = "a";
                break;
            case 68:
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
            case 75:
                objArr[0] = "b";
                break;
            case 71:
                objArr[0] = "candidate";
                break;
            case SyslogConstants.LOG_CRON /* 72 */:
            case SyslogConstants.LOG_FTP /* 88 */:
            case 93:
            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY /* 109 */:
                objArr[0] = "descriptors";
                break;
            case 74:
                objArr[0] = "aReturnType";
                break;
            case 76:
                objArr[0] = "bReturnType";
                break;
            case 78:
            case 85:
                objArr[0] = "overridables";
                break;
            case 79:
            case TypedValues.TYPE_TARGET /* 101 */:
                objArr[0] = "descriptorByHandle";
                break;
            case 94:
                objArr[0] = "classModality";
                break;
            case 97:
                objArr[0] = "toFilter";
                break;
            case 99:
            case 104:
                objArr[0] = "overrider";
                break;
            case 100:
            case 105:
                objArr[0] = "extractFrom";
                break;
            case LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY /* 102 */:
                objArr[0] = "onConflict";
                break;
            case 107:
            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR /* 108 */:
                objArr[0] = "memberDescriptor";
                break;
        }
        if (i10 == 11 || i10 == 12) {
            objArr[1] = "filterOverrides";
        } else if (i10 == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i10 == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i10 == 95) {
            objArr[1] = "getMinimalModality";
        } else if (i10 == 98) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i10 == 103) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i10 != 44 && i10 != 45) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    objArr[1] = "isOverridableBy";
                    break;
                default:
                    switch (i10) {
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            objArr[1] = "isOverridableByWithoutExternalConditions";
                            break;
                        default:
                            switch (i10) {
                                case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i10) {
                                        case 90:
                                        case 91:
                                        case 92:
                                            objArr[1] = "determineModalityForFakeOverride";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "createTypeCheckerState";
        }
        switch (i10) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case 3:
            case 4:
                objArr[2] = "create";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "<init>";
                break;
            case 8:
                objArr[2] = "filterOutOverridden";
                break;
            case 9:
            case 10:
                objArr[2] = "filterOverrides";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 44:
            case 45:
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
            case 81:
            case 82:
            case 83:
            case 84:
            case 90:
            case 91:
            case 92:
            case 95:
            case 98:
            case 103:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case 15:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case 18:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 19:
            case 20:
            case 22:
            case 23:
                objArr[2] = "isOverridableBy";
                break;
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 40:
            case 41:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case 42:
            case 43:
                objArr[2] = "createTypeCheckerState";
                break;
            case 46:
            case 47:
            case 48:
                objArr[2] = "areTypesEquivalent";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case SyslogConstants.LOG_NEWS /* 56 */:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case 57:
            case 58:
                objArr[2] = "isVisibleForOverride";
                break;
            case 59:
            case 60:
            case 61:
            case 62:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 64:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 67:
            case 68:
                objArr[2] = "isMoreSpecific";
                break;
            case 69:
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case 71:
            case SyslogConstants.LOG_CRON /* 72 */:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case 78:
            case 79:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 85:
            case 86:
            case 87:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case SyslogConstants.LOG_FTP /* 88 */:
            case 89:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case 93:
            case 94:
                objArr[2] = "getMinimalModality";
                break;
            case SyslogConstants.LOG_NTP /* 96 */:
            case 97:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 99:
            case 100:
            case TypedValues.TYPE_TARGET /* 101 */:
            case LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY /* 102 */:
            case 104:
            case 105:
            case 106:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 107:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR /* 108 */:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY /* 109 */:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 95 && i10 != 98 && i10 != 103 && i10 != 44 && i10 != 45) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    break;
                default:
                    switch (i10) {
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            break;
                        default:
                            switch (i10) {
                                case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    break;
                                default:
                                    switch (i10) {
                                        case 90:
                                        case 91:
                                        case 92:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m35231b(Collection<CallableMemberDescriptor> collection) {
        if (collection == null) {
            m35230a(63);
        }
        if (collection.size() < 2) {
            return true;
        }
        return _Collections.m28191Y(collection, new c(collection.iterator().next().mo1427b()));
    }

    /* JADX INFO: renamed from: c */
    public static boolean m35232c(TypeParameterDescriptor typeParameterDescriptor, TypeParameterDescriptor typeParameterDescriptor2, AbstractTypeChecker3 abstractTypeChecker3) {
        if (typeParameterDescriptor == null) {
            m35230a(49);
        }
        if (typeParameterDescriptor2 == null) {
            m35230a(50);
        }
        if (abstractTypeChecker3 == null) {
            m35230a(51);
        }
        List<KotlinType2> upperBounds = typeParameterDescriptor.getUpperBounds();
        ArrayList arrayList = new ArrayList(typeParameterDescriptor2.getUpperBounds());
        if (upperBounds.size() != arrayList.size()) {
            return false;
        }
        for (KotlinType2 kotlinType2 : upperBounds) {
            ListIterator listIterator = arrayList.listIterator();
            while (listIterator.hasNext()) {
                if (m35233d(kotlinType2, (KotlinType2) listIterator.next(), abstractTypeChecker3)) {
                    listIterator.remove();
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m35233d(KotlinType2 kotlinType2, KotlinType2 kotlinType3, AbstractTypeChecker3 abstractTypeChecker3) {
        if (kotlinType2 == null) {
            m35230a(46);
        }
        if (kotlinType3 == null) {
            m35230a(47);
        }
        if (abstractTypeChecker3 == null) {
            m35230a(48);
        }
        if (KotlinType3.m314a(kotlinType2) && KotlinType3.m314a(kotlinType3)) {
            return true;
        }
        return AbstractTypeChecker2.f341a.m427k(abstractTypeChecker3, kotlinType2.mo296M0(), kotlinType3.mo296M0());
    }

    /* JADX INFO: renamed from: e */
    public static i m35234e(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        if ((callableDescriptor.mo1442e0() == null) != (callableDescriptor2.mo1442e0() == null)) {
            return i.m35268d("Receiver presence mismatch");
        }
        if (callableDescriptor.mo1444i().size() != callableDescriptor2.mo1444i().size()) {
            return i.m35268d("Value parameter number mismatch");
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static void m35235f(CallableMemberDescriptor callableMemberDescriptor, Set<CallableMemberDescriptor> set) {
        if (callableMemberDescriptor == null) {
            m35230a(17);
        }
        if (set == null) {
            m35230a(18);
        }
        if (callableMemberDescriptor.mo1446j().isReal()) {
            set.add(callableMemberDescriptor);
            return;
        }
        if (callableMemberDescriptor.mo1441e().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + callableMemberDescriptor);
        }
        Iterator<? extends CallableMemberDescriptor> it = callableMemberDescriptor.mo1441e().iterator();
        while (it.hasNext()) {
            m35235f(it.next(), set);
        }
    }

    /* JADX INFO: renamed from: g */
    public static List<KotlinType2> m35236g(CallableDescriptor callableDescriptor) {
        ReceiverParameterDescriptor receiverParameterDescriptorMo1442e0 = callableDescriptor.mo1442e0();
        ArrayList arrayList = new ArrayList();
        if (receiverParameterDescriptorMo1442e0 != null) {
            arrayList.add(receiverParameterDescriptorMo1442e0.getType());
        }
        Iterator<ValueParameterDescriptor> it = callableDescriptor.mo1444i().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getType());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static DescriptorVisibility2 m35237h(CallableMemberDescriptor callableMemberDescriptor) {
        if (callableMemberDescriptor == null) {
            m35230a(AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR);
        }
        Collection<? extends CallableMemberDescriptor> collectionMo1441e = callableMemberDescriptor.mo1441e();
        DescriptorVisibility2 descriptorVisibility2M35248u = m35248u(collectionMo1441e);
        if (descriptorVisibility2M35248u == null) {
            return null;
        }
        if (callableMemberDescriptor.mo1446j() != CallableMemberDescriptor.a.FAKE_OVERRIDE) {
            return descriptorVisibility2M35248u.mo6958f();
        }
        for (CallableMemberDescriptor callableMemberDescriptor2 : collectionMo1441e) {
            if (callableMemberDescriptor2.mo1448k() != Modality.ABSTRACT && !callableMemberDescriptor2.getVisibility().equals(descriptorVisibility2M35248u)) {
                return null;
            }
        }
        return descriptorVisibility2M35248u;
    }

    /* JADX INFO: renamed from: i */
    public static OverridingUtil m35238i(KotlinTypeRefiner kotlinTypeRefiner, KotlinTypeChecker.a aVar) {
        if (kotlinTypeRefiner == null) {
            m35230a(3);
        }
        if (aVar == null) {
            m35230a(4);
        }
        return new OverridingUtil(aVar, kotlinTypeRefiner, KotlinTypePreparator.a.f561a, null);
    }

    /* JADX INFO: renamed from: j */
    public static void m35239j(Collection<CallableMemberDescriptor> collection, ClassDescriptor classDescriptor, OverridingStrategy2 overridingStrategy2) {
        if (collection == null) {
            m35230a(85);
        }
        if (classDescriptor == null) {
            m35230a(86);
        }
        if (overridingStrategy2 == null) {
            m35230a(87);
        }
        Collection<CallableMemberDescriptor> collectionM35247t = m35247t(classDescriptor, collection);
        boolean zIsEmpty = collectionM35247t.isEmpty();
        if (!zIsEmpty) {
            collection = collectionM35247t;
        }
        CallableMemberDescriptor callableMemberDescriptorMo1396C0 = ((CallableMemberDescriptor) m35229L(collection, new d())).mo1397H0(classDescriptor, m35242n(collection, classDescriptor), zIsEmpty ? DescriptorVisibilities.f5892h : DescriptorVisibilities.f5891g, CallableMemberDescriptor.a.FAKE_OVERRIDE, false);
        overridingStrategy2.mo11635d(callableMemberDescriptorMo1396C0, collection);
        overridingStrategy2.mo8055a(callableMemberDescriptorMo1396C0);
    }

    /* JADX INFO: renamed from: k */
    public static void m35240k(ClassDescriptor classDescriptor, Collection<CallableMemberDescriptor> collection, OverridingStrategy2 overridingStrategy2) {
        if (classDescriptor == null) {
            m35230a(64);
        }
        if (collection == null) {
            m35230a(65);
        }
        if (overridingStrategy2 == null) {
            m35230a(66);
        }
        if (m35231b(collection)) {
            Iterator<CallableMemberDescriptor> it = collection.iterator();
            while (it.hasNext()) {
                m35239j(Collections.singleton(it.next()), classDescriptor, overridingStrategy2);
            }
        } else {
            LinkedList linkedList = new LinkedList(collection);
            while (!linkedList.isEmpty()) {
                m35239j(m35243p(VisibilityUtil.m35278a(linkedList), linkedList, overridingStrategy2), classDescriptor, overridingStrategy2);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static OverridingUtil m35241m(KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m35230a(0);
        }
        return new OverridingUtil(f37451g, kotlinTypeRefiner, KotlinTypePreparator.a.f561a, null);
    }

    /* JADX INFO: renamed from: n */
    public static Modality m35242n(Collection<CallableMemberDescriptor> collection, ClassDescriptor classDescriptor) {
        if (collection == null) {
            m35230a(88);
        }
        if (classDescriptor == null) {
            m35230a(89);
        }
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        for (CallableMemberDescriptor callableMemberDescriptor : collection) {
            int i10 = h.f37462c[callableMemberDescriptor.mo1448k().ordinal()];
            if (i10 == 1) {
                Modality modality = Modality.FINAL;
                if (modality == null) {
                    m35230a(90);
                }
                return modality;
            }
            if (i10 == 2) {
                throw new IllegalStateException("Member cannot have SEALED modality: " + callableMemberDescriptor);
            }
            if (i10 == 3) {
                z10 = true;
            } else if (i10 == 4) {
                z11 = true;
            }
        }
        if (classDescriptor.mo1436J() && classDescriptor.mo1448k() != Modality.ABSTRACT && classDescriptor.mo1448k() != Modality.SEALED) {
            z9 = true;
        }
        if (z10 && !z11) {
            Modality modality2 = Modality.OPEN;
            if (modality2 == null) {
                m35230a(91);
            }
            return modality2;
        }
        if (!z10 && z11) {
            Modality modalityMo1448k = z9 ? classDescriptor.mo1448k() : Modality.ABSTRACT;
            if (modalityMo1448k == null) {
                m35230a(92);
            }
            return modalityMo1448k;
        }
        HashSet hashSet = new HashSet();
        Iterator<CallableMemberDescriptor> it = collection.iterator();
        while (it.hasNext()) {
            hashSet.addAll(m35252z(it.next()));
        }
        return m35251y(m35245r(hashSet), z9, classDescriptor.mo1448k());
    }

    /* JADX INFO: renamed from: p */
    public static Collection<CallableMemberDescriptor> m35243p(CallableMemberDescriptor callableMemberDescriptor, Queue<CallableMemberDescriptor> queue, OverridingStrategy2 overridingStrategy2) {
        if (callableMemberDescriptor == null) {
            m35230a(104);
        }
        if (queue == null) {
            m35230a(105);
        }
        if (overridingStrategy2 == null) {
            m35230a(106);
        }
        return m35244q(callableMemberDescriptor, queue, new f(), new g(overridingStrategy2, callableMemberDescriptor));
    }

    /* JADX INFO: renamed from: q */
    public static <H> Collection<H> m35244q(H h10, Collection<H> collection, Function1<H, CallableDescriptor> function1, Function1<H, Unit> function2) {
        if (h10 == null) {
            m35230a(99);
        }
        if (collection == null) {
            m35230a(100);
        }
        if (function1 == null) {
            m35230a(TypedValues.TYPE_TARGET);
        }
        if (function2 == null) {
            m35230a(LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(h10);
        CallableDescriptor callableDescriptorInvoke = function1.invoke(h10);
        Iterator<H> it = collection.iterator();
        while (it.hasNext()) {
            H next = it.next();
            CallableDescriptor callableDescriptorInvoke2 = function1.invoke(next);
            if (h10 == next) {
                it.remove();
            } else {
                i.a aVarM35250x = m35250x(callableDescriptorInvoke, callableDescriptorInvoke2);
                if (aVarM35250x == i.a.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (aVarM35250x == i.a.CONFLICT) {
                    function2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    public static <D extends CallableDescriptor> Set<D> m35245r(Set<D> set) {
        if (set == null) {
            m35230a(8);
        }
        return m35246s(set, !set.isEmpty() && DescriptorUtils2.m37649v(DescriptorUtils2.m37643p(set.iterator().next())), null, new b());
    }

    /* JADX INFO: renamed from: s */
    public static <D> Set<D> m35246s(Set<D> set, boolean z9, InterfaceC10177a<?> interfaceC10177a, Function2<? super D, ? super D, Tuples<CallableDescriptor, CallableDescriptor>> function2) {
        if (set == null) {
            m35230a(9);
        }
        if (function2 == null) {
            m35230a(10);
        }
        if (set.size() <= 1) {
            return set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : set) {
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
            }
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedHashSet.add(obj);
                    break;
                }
                Tuples<CallableDescriptor, CallableDescriptor> tuplesMo40893invoke = function2.mo40893invoke(obj, (Object) it.next());
                CallableDescriptor callableDescriptorM27664a = tuplesMo40893invoke.m27664a();
                CallableDescriptor callableDescriptorM27665b = tuplesMo40893invoke.m27665b();
                if (!m35227J(callableDescriptorM27664a, callableDescriptorM27665b, z9, true)) {
                    if (m35227J(callableDescriptorM27665b, callableDescriptorM27664a, z9, true)) {
                        break;
                    }
                } else {
                    it.remove();
                }
            }
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: t */
    public static Collection<CallableMemberDescriptor> m35247t(ClassDescriptor classDescriptor, Collection<CallableMemberDescriptor> collection) {
        if (classDescriptor == null) {
            m35230a(96);
        }
        if (collection == null) {
            m35230a(97);
        }
        List listM28209h0 = _Collections.m28209h0(collection, new e(classDescriptor));
        if (listM28209h0 == null) {
            m35230a(98);
        }
        return listM28209h0;
    }

    /* JADX INFO: renamed from: u */
    public static DescriptorVisibility2 m35248u(Collection<? extends CallableMemberDescriptor> collection) {
        DescriptorVisibility2 descriptorVisibility2;
        if (collection == null) {
            m35230a(AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY);
        }
        if (collection.isEmpty()) {
            return DescriptorVisibilities.f5896l;
        }
        Iterator<? extends CallableMemberDescriptor> it = collection.iterator();
        loop0: while (true) {
            descriptorVisibility2 = null;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                DescriptorVisibility2 visibility = it.next().getVisibility();
                if (descriptorVisibility2 != null) {
                    Integer numM6966d = DescriptorVisibilities.m6966d(visibility, descriptorVisibility2);
                    if (numM6966d == null) {
                        break;
                    }
                    if (numM6966d.intValue() > 0) {
                    }
                }
                descriptorVisibility2 = visibility;
            }
        }
        if (descriptorVisibility2 == null) {
            return null;
        }
        Iterator<? extends CallableMemberDescriptor> it2 = collection.iterator();
        while (it2.hasNext()) {
            Integer numM6966d2 = DescriptorVisibilities.m6966d(descriptorVisibility2, it2.next().getVisibility());
            if (numM6966d2 == null || numM6966d2.intValue() < 0) {
                return null;
            }
        }
        return descriptorVisibility2;
    }

    /* JADX INFO: renamed from: w */
    public static i m35249w(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        boolean z9;
        if (callableDescriptor == null) {
            m35230a(40);
        }
        if (callableDescriptor2 == null) {
            m35230a(41);
        }
        boolean z10 = callableDescriptor instanceof FunctionDescriptor;
        if ((z10 && !(callableDescriptor2 instanceof FunctionDescriptor)) || (((z9 = callableDescriptor instanceof PropertyDescriptor2)) && !(callableDescriptor2 instanceof PropertyDescriptor2))) {
            return i.m35268d("Member kind mismatch");
        }
        if (!z10 && !z9) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + callableDescriptor);
        }
        if (!callableDescriptor.getName().equals(callableDescriptor2.getName())) {
            return i.m35268d("Name mismatch");
        }
        i iVarM35234e = m35234e(callableDescriptor, callableDescriptor2);
        if (iVarM35234e != null) {
            return iVarM35234e;
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public static i.a m35250x(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        OverridingUtil overridingUtil = f37450f;
        i.a aVarM35270c = overridingUtil.m35253D(callableDescriptor2, callableDescriptor, null).m35270c();
        i.a aVarM35270c2 = overridingUtil.m35253D(callableDescriptor, callableDescriptor2, null).m35270c();
        i.a aVar = i.a.OVERRIDABLE;
        if (aVarM35270c == aVar && aVarM35270c2 == aVar) {
            return aVar;
        }
        i.a aVar2 = i.a.CONFLICT;
        return (aVarM35270c == aVar2 || aVarM35270c2 == aVar2) ? aVar2 : i.a.INCOMPATIBLE;
    }

    /* JADX INFO: renamed from: y */
    public static Modality m35251y(Collection<CallableMemberDescriptor> collection, boolean z9, Modality modality) {
        if (collection == null) {
            m35230a(93);
        }
        if (modality == null) {
            m35230a(94);
        }
        Modality modality2 = Modality.ABSTRACT;
        for (CallableMemberDescriptor callableMemberDescriptor : collection) {
            Modality modalityMo1448k = (z9 && callableMemberDescriptor.mo1448k() == Modality.ABSTRACT) ? modality : callableMemberDescriptor.mo1448k();
            if (modalityMo1448k.compareTo(modality2) < 0) {
                modality2 = modalityMo1448k;
            }
        }
        if (modality2 == null) {
            m35230a(95);
        }
        return modality2;
    }

    /* JADX INFO: renamed from: z */
    public static Set<CallableMemberDescriptor> m35252z(CallableMemberDescriptor callableMemberDescriptor) {
        if (callableMemberDescriptor == null) {
            m35230a(15);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m35235f(callableMemberDescriptor, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: D */
    public i m35253D(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor) {
        if (callableDescriptor == null) {
            m35230a(19);
        }
        if (callableDescriptor2 == null) {
            m35230a(20);
        }
        i iVarM35254E = m35254E(callableDescriptor, callableDescriptor2, classDescriptor, false);
        if (iVarM35254E == null) {
            m35230a(21);
        }
        return iVarM35254E;
    }

    /* JADX INFO: renamed from: E */
    public i m35254E(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor, boolean z9) {
        if (callableDescriptor == null) {
            m35230a(22);
        }
        if (callableDescriptor2 == null) {
            m35230a(23);
        }
        i iVarM35255F = m35255F(callableDescriptor, callableDescriptor2, z9);
        boolean z10 = iVarM35255F.m35270c() == i.a.OVERRIDABLE;
        for (ExternalOverridabilityCondition externalOverridabilityCondition : f37449e) {
            if (externalOverridabilityCondition.mo10976a() != ExternalOverridabilityCondition.a.CONFLICTS_ONLY && (!z10 || externalOverridabilityCondition.mo10976a() != ExternalOverridabilityCondition.a.SUCCESS_ONLY)) {
                int i10 = h.f37460a[externalOverridabilityCondition.mo10977b(callableDescriptor, callableDescriptor2, classDescriptor).ordinal()];
                if (i10 == 1) {
                    z10 = true;
                } else {
                    if (i10 == 2) {
                        i iVarM35267b = i.m35267b("External condition failed");
                        if (iVarM35267b == null) {
                            m35230a(24);
                        }
                        return iVarM35267b;
                    }
                    if (i10 == 3) {
                        i iVarM35268d = i.m35268d("External condition");
                        if (iVarM35268d == null) {
                            m35230a(25);
                        }
                        return iVarM35268d;
                    }
                }
            }
        }
        if (!z10) {
            return iVarM35255F;
        }
        for (ExternalOverridabilityCondition externalOverridabilityCondition2 : f37449e) {
            if (externalOverridabilityCondition2.mo10976a() == ExternalOverridabilityCondition.a.CONFLICTS_ONLY) {
                int i11 = h.f37460a[externalOverridabilityCondition2.mo10977b(callableDescriptor, callableDescriptor2, classDescriptor).ordinal()];
                if (i11 == 1) {
                    throw new IllegalStateException("Contract violation in " + externalOverridabilityCondition2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (i11 == 2) {
                    i iVarM35267b2 = i.m35267b("External condition failed");
                    if (iVarM35267b2 == null) {
                        m35230a(27);
                    }
                    return iVarM35267b2;
                }
                if (i11 == 3) {
                    i iVarM35268d2 = i.m35268d("External condition");
                    if (iVarM35268d2 == null) {
                        m35230a(28);
                    }
                    return iVarM35268d2;
                }
            }
        }
        i iVarM35269e = i.m35269e();
        if (iVarM35269e == null) {
            m35230a(29);
        }
        return iVarM35269e;
    }

    /* JADX INFO: renamed from: F */
    public i m35255F(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, boolean z9) {
        if (callableDescriptor == null) {
            m35230a(30);
        }
        if (callableDescriptor2 == null) {
            m35230a(31);
        }
        i iVarM35249w = m35249w(callableDescriptor, callableDescriptor2);
        if (iVarM35249w != null) {
            return iVarM35249w;
        }
        List<KotlinType2> listM35236g = m35236g(callableDescriptor);
        List<KotlinType2> listM35236g2 = m35236g(callableDescriptor2);
        List<TypeParameterDescriptor> typeParameters = callableDescriptor.getTypeParameters();
        List<TypeParameterDescriptor> typeParameters2 = callableDescriptor2.getTypeParameters();
        int i10 = 0;
        if (typeParameters.size() != typeParameters2.size()) {
            while (i10 < listM35236g.size()) {
                if (!KotlinTypeChecker.f560a.mo859c(listM35236g.get(i10), listM35236g2.get(i10))) {
                    i iVarM35268d = i.m35268d("Type parameter number mismatch");
                    if (iVarM35268d == null) {
                        m35230a(33);
                    }
                    return iVarM35268d;
                }
                i10++;
            }
            i iVarM35267b = i.m35267b("Type parameter number mismatch");
            if (iVarM35267b == null) {
                m35230a(34);
            }
            return iVarM35267b;
        }
        AbstractTypeChecker3 abstractTypeChecker3M35256l = m35256l(typeParameters, typeParameters2);
        for (int i11 = 0; i11 < typeParameters.size(); i11++) {
            if (!m35232c(typeParameters.get(i11), typeParameters2.get(i11), abstractTypeChecker3M35256l)) {
                i iVarM35268d2 = i.m35268d("Type parameter bounds mismatch");
                if (iVarM35268d2 == null) {
                    m35230a(35);
                }
                return iVarM35268d2;
            }
        }
        while (i10 < listM35236g.size()) {
            if (!m35233d(listM35236g.get(i10), listM35236g2.get(i10), abstractTypeChecker3M35256l)) {
                i iVarM35268d3 = i.m35268d("Value parameter type mismatch");
                if (iVarM35268d3 == null) {
                    m35230a(36);
                }
                return iVarM35268d3;
            }
            i10++;
        }
        if ((callableDescriptor instanceof FunctionDescriptor) && (callableDescriptor2 instanceof FunctionDescriptor) && ((FunctionDescriptor) callableDescriptor).isSuspend() != ((FunctionDescriptor) callableDescriptor2).isSuspend()) {
            i iVarM35267b2 = i.m35267b("Incompatible suspendability");
            if (iVarM35267b2 == null) {
                m35230a(37);
            }
            return iVarM35267b2;
        }
        if (z9) {
            KotlinType2 returnType = callableDescriptor.getReturnType();
            KotlinType2 returnType2 = callableDescriptor2.getReturnType();
            if (returnType != null && returnType2 != null && ((!KotlinType3.m314a(returnType2) || !KotlinType3.m314a(returnType)) && !AbstractTypeChecker2.f341a.m434r(abstractTypeChecker3M35256l, returnType2.mo296M0(), returnType.mo296M0()))) {
                i iVarM35267b3 = i.m35267b("Return type mismatch");
                if (iVarM35267b3 == null) {
                    m35230a(38);
                }
                return iVarM35267b3;
            }
        }
        i iVarM35269e = i.m35269e();
        if (iVarM35269e == null) {
            m35230a(39);
        }
        return iVarM35269e;
    }

    /* JADX INFO: renamed from: l */
    public final AbstractTypeChecker3 m35256l(List<TypeParameterDescriptor> list, List<TypeParameterDescriptor> list2) {
        if (list == null) {
            m35230a(42);
        }
        if (list2 == null) {
            m35230a(43);
        }
        if (list.isEmpty()) {
            AbstractTypeChecker3 abstractTypeChecker3M35273I0 = new OverridingUtilTypeSystemContext(null, this.f37454c, this.f37452a, this.f37453b, this.f37455d).m35273I0(true, true);
            if (abstractTypeChecker3M35273I0 == null) {
                m35230a(44);
            }
            return abstractTypeChecker3M35273I0;
        }
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            map.put(list.get(i10).mo4437h(), list2.get(i10).mo4437h());
        }
        AbstractTypeChecker3 abstractTypeChecker3M35273I1 = new OverridingUtilTypeSystemContext(map, this.f37454c, this.f37452a, this.f37453b, this.f37455d).m35273I0(true, true);
        if (abstractTypeChecker3M35273I1 == null) {
            m35230a(45);
        }
        return abstractTypeChecker3M35273I1;
    }

    /* JADX INFO: renamed from: o */
    public final Collection<CallableMemberDescriptor> m35257o(CallableMemberDescriptor callableMemberDescriptor, Collection<? extends CallableMemberDescriptor> collection, ClassDescriptor classDescriptor, OverridingStrategy2 overridingStrategy2) {
        if (callableMemberDescriptor == null) {
            m35230a(59);
        }
        if (collection == null) {
            m35230a(60);
        }
        if (classDescriptor == null) {
            m35230a(61);
        }
        if (overridingStrategy2 == null) {
            m35230a(62);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        SmartSet smartSetM7261a = SmartSet.m7261a();
        for (CallableMemberDescriptor callableMemberDescriptor2 : collection) {
            i.a aVarM35270c = m35253D(callableMemberDescriptor2, callableMemberDescriptor, classDescriptor).m35270c();
            boolean zM35226I = m35226I(callableMemberDescriptor, callableMemberDescriptor2, false);
            int i10 = h.f37461b[aVarM35270c.ordinal()];
            if (i10 == 1) {
                if (zM35226I) {
                    smartSetM7261a.add(callableMemberDescriptor2);
                }
                arrayList.add(callableMemberDescriptor2);
            } else if (i10 == 2) {
                if (zM35226I) {
                    overridingStrategy2.mo35220c(callableMemberDescriptor2, callableMemberDescriptor);
                }
                arrayList.add(callableMemberDescriptor2);
            }
        }
        overridingStrategy2.mo11635d(callableMemberDescriptor, smartSetM7261a);
        return arrayList;
    }

    /* JADX INFO: renamed from: v */
    public void m35258v(Name2 name2, Collection<? extends CallableMemberDescriptor> collection, Collection<? extends CallableMemberDescriptor> collection2, ClassDescriptor classDescriptor, OverridingStrategy2 overridingStrategy2) {
        if (name2 == null) {
            m35230a(52);
        }
        if (collection == null) {
            m35230a(53);
        }
        if (collection2 == null) {
            m35230a(54);
        }
        if (classDescriptor == null) {
            m35230a(55);
        }
        if (overridingStrategy2 == null) {
            m35230a(56);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator<? extends CallableMemberDescriptor> it = collection2.iterator();
        while (it.hasNext()) {
            linkedHashSet.removeAll(m35257o(it.next(), collection, classDescriptor, overridingStrategy2));
        }
        m35240k(classDescriptor, linkedHashSet, overridingStrategy2);
    }

    /* JADX INFO: renamed from: m8.l$d */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class d implements Function1<CallableMemberDescriptor, CallableDescriptor> {
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CallableMemberDescriptor invoke(CallableMemberDescriptor callableMemberDescriptor) {
            return callableMemberDescriptor;
        }
    }

    /* JADX INFO: renamed from: m8.l$f */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class f implements Function1<CallableMemberDescriptor, CallableDescriptor> {
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CallableDescriptor invoke(CallableMemberDescriptor callableMemberDescriptor) {
            return callableMemberDescriptor;
        }
    }
}
