package p457u7;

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
import p016B6.InterfaceC0107a;
import p080I7.AbstractTypeChecker2;
import p080I7.AbstractTypeChecker3;
import p080I7.KotlinType2;
import p080I7.KotlinType3;
import p080I7.TypeConstructor;
import p080I7.flexibleTypes2;
import p089J7.KotlinTypeChecker;
import p089J7.KotlinTypePreparator;
import p089J7.KotlinTypeRefiner;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorWithVisibility;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.FunctionDescriptor;
import p160R6.MemberDescriptor;
import p160R6.Modality;
import p160R6.PropertyAccessorDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.ReceiverParameterDescriptor;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p170S7.SmartSet;
import p187U6.FunctionDescriptorImpl;
import p187U6.PropertyAccessorDescriptorImpl;
import p187U6.PropertyDescriptorImpl;
import p376m6.Tuples;
import p376m6.Unit;
import p386n6._Collections;
import p417q7.Name2;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: u7.l, reason: use source file name */
/* JADX INFO: compiled from: OverridingUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class OverridingUtil {

    /* JADX INFO: renamed from: e */
    public static final List<ExternalOverridabilityCondition> f21023e = _Collections.m21902Z0(ServiceLoader.load(ExternalOverridabilityCondition.class, ExternalOverridabilityCondition.class.getClassLoader()));

    /* JADX INFO: renamed from: f */
    public static final OverridingUtil f21024f;

    /* JADX INFO: renamed from: g */
    public static final KotlinTypeChecker.a f21025g;

    /* JADX INFO: renamed from: a */
    public final KotlinTypeRefiner f21026a;

    /* JADX INFO: renamed from: b */
    public final KotlinTypePreparator f21027b;

    /* JADX INFO: renamed from: c */
    public final KotlinTypeChecker.a f21028c;

    /* JADX INFO: renamed from: d */
    public final Function2<KotlinType2, KotlinType2, Boolean> f21029d;

    /* JADX INFO: renamed from: u7.l$a */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class a implements KotlinTypeChecker.a {
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m25386b(int i9) {
            Object[] objArr = new Object[3];
            if (i9 != 1) {
                objArr[0] = "a";
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            objArr[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p089J7.KotlinTypeChecker.a
        /* JADX INFO: renamed from: a */
        public boolean mo3046a(TypeConstructor typeConstructor, TypeConstructor typeConstructor2) {
            if (typeConstructor == null) {
                m25386b(0);
            }
            if (typeConstructor2 == null) {
                m25386b(1);
            }
            return typeConstructor.equals(typeConstructor2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* JADX INFO: renamed from: u7.l$b */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class b<D> implements Function2<D, D, Tuples<CallableDescriptor, CallableDescriptor>> {
        /* JADX WARN: Incorrect types in method signature: (TD;TD;)Lm6/n<LR6/a;LR6/a;>; */
        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Tuples mo26418invoke(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
            return new Tuples(callableDescriptor, callableDescriptor2);
        }
    }

    /* JADX INFO: renamed from: u7.l$c */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class c implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DeclarationDescriptor f21030e;

        public c(DeclarationDescriptor declarationDescriptor) {
            this.f21030e = declarationDescriptor;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
            return Boolean.valueOf(callableMemberDescriptor.mo1806b() == this.f21030e);
        }
    }

    /* JADX INFO: renamed from: u7.l$e */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class e implements Function1<CallableMemberDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ClassDescriptor f21031e;

        public e(ClassDescriptor classDescriptor) {
            this.f21031e = classDescriptor;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
            boolean z9 = false;
            if (!DescriptorVisibilities.m5848g(callableMemberDescriptor.getVisibility()) && DescriptorVisibilities.m5849h(callableMemberDescriptor, this.f21031e, false)) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: u7.l$g */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class g implements Function1<CallableMemberDescriptor, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OverridingStrategy2 f21032e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CallableMemberDescriptor f21033i;

        public g(OverridingStrategy2 overridingStrategy2, CallableMemberDescriptor callableMemberDescriptor) {
            this.f21032e = overridingStrategy2;
            this.f21033i = callableMemberDescriptor;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(CallableMemberDescriptor callableMemberDescriptor) {
            this.f21032e.mo25346b(this.f21033i, callableMemberDescriptor);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: u7.l$h */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static /* synthetic */ class h {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f21034a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f21035b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f21036c;

        static {
            int[] iArr = new int[Modality.values().length];
            f21036c = iArr;
            try {
                iArr[Modality.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21036c[Modality.SEALED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21036c[Modality.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21036c[Modality.ABSTRACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[i.a.values().length];
            f21035b = iArr2;
            try {
                iArr2[i.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21035b[i.a.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21035b[i.a.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[ExternalOverridabilityCondition.b.values().length];
            f21034a = iArr3;
            try {
                iArr3[ExternalOverridabilityCondition.b.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21034a[ExternalOverridabilityCondition.b.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21034a[ExternalOverridabilityCondition.b.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21034a[ExternalOverridabilityCondition.b.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* JADX INFO: renamed from: u7.l$i */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class i {

        /* JADX INFO: renamed from: c */
        public static final i f21037c = new i(a.OVERRIDABLE, "SUCCESS");

        /* JADX INFO: renamed from: a */
        public final a f21038a;

        /* JADX INFO: renamed from: b */
        public final String f21039b;

        /* JADX INFO: renamed from: u7.l$i$a */
        /* JADX INFO: compiled from: OverridingUtil.java */
        public enum a {
            OVERRIDABLE,
            INCOMPATIBLE,
            CONFLICT
        }

        public i(a aVar, String str) {
            if (aVar == null) {
                m25393a(3);
            }
            if (str == null) {
                m25393a(4);
            }
            this.f21038a = aVar;
            this.f21039b = str;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0031  */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m25393a(int i9) {
            String str = (i9 == 1 || i9 == 2 || i9 == 3 || i9 == 4) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i9 == 1 || i9 == 2 || i9 == 3 || i9 == 4) ? 3 : 2];
            if (i9 == 1 || i9 == 2) {
                objArr[0] = "debugMessage";
            } else if (i9 == 3) {
                objArr[0] = "success";
            } else if (i9 != 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
            } else {
                objArr[0] = "debugMessage";
            }
            switch (i9) {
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
            if (i9 == 1) {
                objArr[2] = "incompatible";
            } else if (i9 == 2) {
                objArr[2] = "conflict";
            } else if (i9 == 3 || i9 == 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i9 != 1 && i9 != 2 && i9 != 3 && i9 != 4) {
                throw new IllegalStateException(str2);
            }
            throw new IllegalArgumentException(str2);
        }

        /* JADX INFO: renamed from: b */
        public static i m25394b(String str) {
            if (str == null) {
                m25393a(2);
            }
            return new i(a.CONFLICT, str);
        }

        /* JADX INFO: renamed from: d */
        public static i m25395d(String str) {
            if (str == null) {
                m25393a(1);
            }
            return new i(a.INCOMPATIBLE, str);
        }

        /* JADX INFO: renamed from: e */
        public static i m25396e() {
            i iVar = f21037c;
            if (iVar == null) {
                m25393a(0);
            }
            return iVar;
        }

        /* JADX INFO: renamed from: c */
        public a m25397c() {
            a aVar = this.f21038a;
            if (aVar == null) {
                m25393a(5);
            }
            return aVar;
        }
    }

    static {
        a aVar = new a();
        f21025g = aVar;
        f21024f = new OverridingUtil(aVar, KotlinTypeRefiner.a.f2460a, KotlinTypePreparator.a.f2459a, null);
    }

    public OverridingUtil(KotlinTypeChecker.a aVar, KotlinTypeRefiner kotlinTypeRefiner, KotlinTypePreparator kotlinTypePreparator, Function2<KotlinType2, KotlinType2, Boolean> function2) {
        if (aVar == null) {
            m25357a(5);
        }
        if (kotlinTypeRefiner == null) {
            m25357a(6);
        }
        if (kotlinTypePreparator == null) {
            m25357a(7);
        }
        this.f21028c = aVar;
        this.f21026a = kotlinTypeRefiner;
        this.f21027b = kotlinTypePreparator;
        this.f21029d = function2;
    }

    /* JADX INFO: renamed from: A */
    public static boolean m25348A(PropertyAccessorDescriptor propertyAccessorDescriptor, PropertyAccessorDescriptor propertyAccessorDescriptor2) {
        if (propertyAccessorDescriptor == null || propertyAccessorDescriptor2 == null) {
            return true;
        }
        return m25352H(propertyAccessorDescriptor, propertyAccessorDescriptor2);
    }

    /* JADX INFO: renamed from: B */
    public static boolean m25349B(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        if (callableDescriptor == null) {
            m25357a(67);
        }
        if (callableDescriptor2 == null) {
            m25357a(68);
        }
        KotlinType2 returnType = callableDescriptor.getReturnType();
        KotlinType2 returnType2 = callableDescriptor2.getReturnType();
        if (!m25352H(callableDescriptor, callableDescriptor2)) {
            return false;
        }
        AbstractTypeChecker3 abstractTypeChecker3M25383l = f21024f.m25383l(callableDescriptor.getTypeParameters(), callableDescriptor2.getTypeParameters());
        if (callableDescriptor instanceof FunctionDescriptor) {
            return m25351G(callableDescriptor, returnType, callableDescriptor2, returnType2, abstractTypeChecker3M25383l);
        }
        if (!(callableDescriptor instanceof PropertyDescriptor2)) {
            throw new IllegalArgumentException("Unexpected callable: " + callableDescriptor.getClass());
        }
        PropertyDescriptor2 propertyDescriptor2 = (PropertyDescriptor2) callableDescriptor;
        PropertyDescriptor2 propertyDescriptor3 = (PropertyDescriptor2) callableDescriptor2;
        if (!m25348A(propertyDescriptor2.getSetter(), propertyDescriptor3.getSetter())) {
            return false;
        }
        if (propertyDescriptor2.mo3435f0() && propertyDescriptor3.mo3435f0()) {
            return AbstractTypeChecker2.f2258a.m2656k(abstractTypeChecker3M25383l, returnType.mo2526M0(), returnType2.mo2526M0());
        }
        return (propertyDescriptor2.mo3435f0() || !propertyDescriptor3.mo3435f0()) && m25351G(callableDescriptor, returnType, callableDescriptor2, returnType2, abstractTypeChecker3M25383l);
    }

    /* JADX INFO: renamed from: C */
    public static boolean m25350C(CallableDescriptor callableDescriptor, Collection<CallableDescriptor> collection) {
        if (callableDescriptor == null) {
            m25357a(71);
        }
        if (collection == null) {
            m25357a(72);
        }
        Iterator<CallableDescriptor> it = collection.iterator();
        while (it.hasNext()) {
            if (!m25349B(callableDescriptor, it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: G */
    public static boolean m25351G(CallableDescriptor callableDescriptor, KotlinType2 kotlinType2, CallableDescriptor callableDescriptor2, KotlinType2 kotlinType3, AbstractTypeChecker3 abstractTypeChecker3) {
        if (callableDescriptor == null) {
            m25357a(73);
        }
        if (kotlinType2 == null) {
            m25357a(74);
        }
        if (callableDescriptor2 == null) {
            m25357a(75);
        }
        if (kotlinType3 == null) {
            m25357a(76);
        }
        if (abstractTypeChecker3 == null) {
            m25357a(77);
        }
        return AbstractTypeChecker2.f2258a.m2663r(abstractTypeChecker3, kotlinType2.mo2526M0(), kotlinType3.mo2526M0());
    }

    /* JADX INFO: renamed from: H */
    public static boolean m25352H(DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility2) {
        if (declarationDescriptorWithVisibility == null) {
            m25357a(69);
        }
        if (declarationDescriptorWithVisibility2 == null) {
            m25357a(70);
        }
        Integer numM5845d = DescriptorVisibilities.m5845d(declarationDescriptorWithVisibility.getVisibility(), declarationDescriptorWithVisibility2.getVisibility());
        return numM5845d == null || numM5845d.intValue() >= 0;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m25353I(MemberDescriptor memberDescriptor, MemberDescriptor memberDescriptor2, boolean z9) {
        if (memberDescriptor == null) {
            m25357a(57);
        }
        if (memberDescriptor2 == null) {
            m25357a(58);
        }
        return !DescriptorVisibilities.m5848g(memberDescriptor2.getVisibility()) && DescriptorVisibilities.m5849h(memberDescriptor2, memberDescriptor, z9);
    }

    /* JADX INFO: renamed from: J */
    public static <D extends CallableDescriptor> boolean m25354J(D d9, D d10, boolean z9, boolean z10) {
        if (d9 == null) {
            m25357a(13);
        }
        if (d10 == null) {
            m25357a(14);
        }
        if (!d9.equals(d10) && DescriptorEquivalenceForOverrides.f21014a.m25267f(d9.mo3423a(), d10.mo3423a(), z9, z10)) {
            return true;
        }
        CallableDescriptor callableDescriptorMo3423a = d10.mo3423a();
        Iterator it = DescriptorUtils.m25309d(d9).iterator();
        while (it.hasNext()) {
            if (DescriptorEquivalenceForOverrides.f21014a.m25267f(callableDescriptorMo3423a, (CallableDescriptor) it.next(), z9, z10)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public static void m25355K(CallableMemberDescriptor callableMemberDescriptor, Function1<CallableMemberDescriptor, Unit> function1) {
        DescriptorVisibility2 descriptorVisibility2;
        if (callableMemberDescriptor == null) {
            m25357a(107);
        }
        for (CallableMemberDescriptor callableMemberDescriptor2 : callableMemberDescriptor.mo3434e()) {
            if (callableMemberDescriptor2.getVisibility() == DescriptorVisibilities.f5128g) {
                m25355K(callableMemberDescriptor2, function1);
            }
        }
        if (callableMemberDescriptor.getVisibility() != DescriptorVisibilities.f5128g) {
            return;
        }
        DescriptorVisibility2 descriptorVisibility2M25364h = m25364h(callableMemberDescriptor);
        if (descriptorVisibility2M25364h == null) {
            if (function1 != null) {
                function1.invoke(callableMemberDescriptor);
            }
            descriptorVisibility2 = DescriptorVisibilities.f5126e;
        } else {
            descriptorVisibility2 = descriptorVisibility2M25364h;
        }
        if (callableMemberDescriptor instanceof PropertyDescriptorImpl) {
            ((PropertyDescriptorImpl) callableMemberDescriptor).m6621Z0(descriptorVisibility2);
            Iterator<PropertyAccessorDescriptor> it = ((PropertyDescriptor2) callableMemberDescriptor).mo3443u().iterator();
            while (it.hasNext()) {
                m25355K(it.next(), descriptorVisibility2M25364h == null ? null : function1);
            }
            return;
        }
        if (callableMemberDescriptor instanceof FunctionDescriptorImpl) {
            ((FunctionDescriptorImpl) callableMemberDescriptor).m6772g1(descriptorVisibility2);
            return;
        }
        PropertyAccessorDescriptorImpl propertyAccessorDescriptorImpl = (PropertyAccessorDescriptorImpl) callableMemberDescriptor;
        propertyAccessorDescriptorImpl.m6601L0(descriptorVisibility2);
        if (descriptorVisibility2 != propertyAccessorDescriptorImpl.mo5781z0().getVisibility()) {
            propertyAccessorDescriptorImpl.m6599J0(false);
        }
    }

    /* JADX INFO: renamed from: L */
    public static <H> H m25356L(Collection<H> collection, Function1<H, CallableDescriptor> function1) {
        H h9;
        if (collection == null) {
            m25357a(78);
        }
        if (function1 == null) {
            m25357a(79);
        }
        if (collection.size() == 1) {
            H h10 = (H) _Collections.m21922l0(collection);
            if (h10 == null) {
                m25357a(80);
            }
            return h10;
        }
        ArrayList arrayList = new ArrayList(2);
        List listM21875A0 = _Collections.m21875A0(collection, function1);
        H h11 = (H) _Collections.m21922l0(collection);
        CallableDescriptor callableDescriptorInvoke = function1.invoke(h11);
        for (H h12 : collection) {
            CallableDescriptor callableDescriptorInvoke2 = function1.invoke(h12);
            if (m25350C(callableDescriptorInvoke2, listM21875A0)) {
                arrayList.add(h12);
            }
            if (m25349B(callableDescriptorInvoke2, callableDescriptorInvoke) && !m25349B(callableDescriptorInvoke, callableDescriptorInvoke2)) {
                h11 = h12;
            }
        }
        if (arrayList.isEmpty()) {
            if (h11 == null) {
                m25357a(81);
            }
            return h11;
        }
        if (arrayList.size() == 1) {
            H h13 = (H) _Collections.m21922l0(arrayList);
            if (h13 == null) {
                m25357a(82);
            }
            return h13;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                h9 = null;
                break;
            }
            h9 = (H) it.next();
        } while (flexibleTypes2.m2504b(function1.invoke(h9).getReturnType()));
        if (h9 != null) {
            return h9;
        }
        H h14 = (H) _Collections.m21922l0(arrayList);
        if (h14 == null) {
            m25357a(84);
        }
        return h14;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m25357a(int i9) {
        String str;
        int i10;
        if (i9 != 11 && i9 != 12 && i9 != 16 && i9 != 21 && i9 != 95 && i9 != 98 && i9 != 103 && i9 != 44 && i9 != 45) {
            switch (i9) {
                default:
                    switch (i9) {
                        default:
                            switch (i9) {
                                default:
                                    switch (i9) {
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
        if (i9 != 11 && i9 != 12 && i9 != 16 && i9 != 21 && i9 != 95 && i9 != 98 && i9 != 103 && i9 != 44 && i9 != 45) {
            switch (i9) {
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    i10 = 2;
                    break;
                default:
                    switch (i9) {
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            i10 = 2;
                            break;
                        default:
                            switch (i9) {
                                case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    i10 = 2;
                                    break;
                                default:
                                    switch (i9) {
                                        case 90:
                                        case 91:
                                        case 92:
                                            i10 = 2;
                                            break;
                                        default:
                                            i10 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i10 = 2;
        }
        Object[] objArr = new Object[i10];
        switch (i9) {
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
        if (i9 == 11 || i9 == 12) {
            objArr[1] = "filterOverrides";
        } else if (i9 == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i9 == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i9 == 95) {
            objArr[1] = "getMinimalModality";
        } else if (i9 == 98) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i9 == 103) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i9 != 44 && i9 != 45) {
            switch (i9) {
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    objArr[1] = "isOverridableBy";
                    break;
                default:
                    switch (i9) {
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
                            switch (i9) {
                                case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i9) {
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
        switch (i9) {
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
        if (i9 != 11 && i9 != 12 && i9 != 16 && i9 != 21 && i9 != 95 && i9 != 98 && i9 != 103 && i9 != 44 && i9 != 45) {
            switch (i9) {
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    break;
                default:
                    switch (i9) {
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
                            switch (i9) {
                                case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    break;
                                default:
                                    switch (i9) {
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
    public static boolean m25358b(Collection<CallableMemberDescriptor> collection) {
        if (collection == null) {
            m25357a(63);
        }
        if (collection.size() < 2) {
            return true;
        }
        return _Collections.m21899Y(collection, new c(collection.iterator().next().mo1806b()));
    }

    /* JADX INFO: renamed from: c */
    public static boolean m25359c(TypeParameterDescriptor typeParameterDescriptor, TypeParameterDescriptor typeParameterDescriptor2, AbstractTypeChecker3 abstractTypeChecker3) {
        if (typeParameterDescriptor == null) {
            m25357a(49);
        }
        if (typeParameterDescriptor2 == null) {
            m25357a(50);
        }
        if (abstractTypeChecker3 == null) {
            m25357a(51);
        }
        List<KotlinType2> upperBounds = typeParameterDescriptor.getUpperBounds();
        ArrayList arrayList = new ArrayList(typeParameterDescriptor2.getUpperBounds());
        if (upperBounds.size() != arrayList.size()) {
            return false;
        }
        for (KotlinType2 kotlinType2 : upperBounds) {
            ListIterator listIterator = arrayList.listIterator();
            while (listIterator.hasNext()) {
                if (m25360d(kotlinType2, (KotlinType2) listIterator.next(), abstractTypeChecker3)) {
                    listIterator.remove();
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m25360d(KotlinType2 kotlinType2, KotlinType2 kotlinType3, AbstractTypeChecker3 abstractTypeChecker3) {
        if (kotlinType2 == null) {
            m25357a(46);
        }
        if (kotlinType3 == null) {
            m25357a(47);
        }
        if (abstractTypeChecker3 == null) {
            m25357a(48);
        }
        if (KotlinType3.m2544a(kotlinType2) && KotlinType3.m2544a(kotlinType3)) {
            return true;
        }
        return AbstractTypeChecker2.f2258a.m2656k(abstractTypeChecker3, kotlinType2.mo2526M0(), kotlinType3.mo2526M0());
    }

    /* JADX INFO: renamed from: e */
    public static i m25361e(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        if ((callableDescriptor.mo3436h0() == null) != (callableDescriptor2.mo3436h0() == null)) {
            return i.m25395d("Receiver presence mismatch");
        }
        if (callableDescriptor.mo3437i().size() != callableDescriptor2.mo3437i().size()) {
            return i.m25395d("Value parameter number mismatch");
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static void m25362f(CallableMemberDescriptor callableMemberDescriptor, Set<CallableMemberDescriptor> set) {
        if (callableMemberDescriptor == null) {
            m25357a(17);
        }
        if (set == null) {
            m25357a(18);
        }
        if (callableMemberDescriptor.mo3439j().isReal()) {
            set.add(callableMemberDescriptor);
            return;
        }
        if (callableMemberDescriptor.mo3434e().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + callableMemberDescriptor);
        }
        Iterator<? extends CallableMemberDescriptor> it = callableMemberDescriptor.mo3434e().iterator();
        while (it.hasNext()) {
            m25362f(it.next(), set);
        }
    }

    /* JADX INFO: renamed from: g */
    public static List<KotlinType2> m25363g(CallableDescriptor callableDescriptor) {
        ReceiverParameterDescriptor receiverParameterDescriptorMo3436h0 = callableDescriptor.mo3436h0();
        ArrayList arrayList = new ArrayList();
        if (receiverParameterDescriptorMo3436h0 != null) {
            arrayList.add(receiverParameterDescriptorMo3436h0.getType());
        }
        Iterator<ValueParameterDescriptor> it = callableDescriptor.mo3437i().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getType());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static DescriptorVisibility2 m25364h(CallableMemberDescriptor callableMemberDescriptor) {
        if (callableMemberDescriptor == null) {
            m25357a(AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR);
        }
        Collection<? extends CallableMemberDescriptor> collectionMo3434e = callableMemberDescriptor.mo3434e();
        DescriptorVisibility2 descriptorVisibility2M25375u = m25375u(collectionMo3434e);
        if (descriptorVisibility2M25375u == null) {
            return null;
        }
        if (callableMemberDescriptor.mo3439j() != CallableMemberDescriptor.a.FAKE_OVERRIDE) {
            return descriptorVisibility2M25375u.mo5837f();
        }
        for (CallableMemberDescriptor callableMemberDescriptor2 : collectionMo3434e) {
            if (callableMemberDescriptor2.mo1813k() != Modality.ABSTRACT && !callableMemberDescriptor2.getVisibility().equals(descriptorVisibility2M25375u)) {
                return null;
            }
        }
        return descriptorVisibility2M25375u;
    }

    /* JADX INFO: renamed from: i */
    public static OverridingUtil m25365i(KotlinTypeRefiner kotlinTypeRefiner, KotlinTypeChecker.a aVar) {
        if (kotlinTypeRefiner == null) {
            m25357a(3);
        }
        if (aVar == null) {
            m25357a(4);
        }
        return new OverridingUtil(aVar, kotlinTypeRefiner, KotlinTypePreparator.a.f2459a, null);
    }

    /* JADX INFO: renamed from: j */
    public static void m25366j(Collection<CallableMemberDescriptor> collection, ClassDescriptor classDescriptor, OverridingStrategy2 overridingStrategy2) {
        if (collection == null) {
            m25357a(85);
        }
        if (classDescriptor == null) {
            m25357a(86);
        }
        if (overridingStrategy2 == null) {
            m25357a(87);
        }
        Collection<CallableMemberDescriptor> collectionM25374t = m25374t(classDescriptor, collection);
        boolean zIsEmpty = collectionM25374t.isEmpty();
        if (!zIsEmpty) {
            collection = collectionM25374t;
        }
        CallableMemberDescriptor callableMemberDescriptorMo3397t0 = ((CallableMemberDescriptor) m25356L(collection, new d())).mo3397t0(classDescriptor, m25369n(collection, classDescriptor), zIsEmpty ? DescriptorVisibilities.f5129h : DescriptorVisibilities.f5128g, CallableMemberDescriptor.a.FAKE_OVERRIDE, false);
        overridingStrategy2.mo10034d(callableMemberDescriptorMo3397t0, collection);
        overridingStrategy2.mo426a(callableMemberDescriptorMo3397t0);
    }

    /* JADX INFO: renamed from: k */
    public static void m25367k(ClassDescriptor classDescriptor, Collection<CallableMemberDescriptor> collection, OverridingStrategy2 overridingStrategy2) {
        if (classDescriptor == null) {
            m25357a(64);
        }
        if (collection == null) {
            m25357a(65);
        }
        if (overridingStrategy2 == null) {
            m25357a(66);
        }
        if (m25358b(collection)) {
            Iterator<CallableMemberDescriptor> it = collection.iterator();
            while (it.hasNext()) {
                m25366j(Collections.singleton(it.next()), classDescriptor, overridingStrategy2);
            }
        } else {
            LinkedList linkedList = new LinkedList(collection);
            while (!linkedList.isEmpty()) {
                m25366j(m25370p(VisibilityUtil.m25405a(linkedList), linkedList, overridingStrategy2), classDescriptor, overridingStrategy2);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static OverridingUtil m25368m(KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m25357a(0);
        }
        return new OverridingUtil(f21025g, kotlinTypeRefiner, KotlinTypePreparator.a.f2459a, null);
    }

    /* JADX INFO: renamed from: n */
    public static Modality m25369n(Collection<CallableMemberDescriptor> collection, ClassDescriptor classDescriptor) {
        if (collection == null) {
            m25357a(88);
        }
        if (classDescriptor == null) {
            m25357a(89);
        }
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        for (CallableMemberDescriptor callableMemberDescriptor : collection) {
            int i9 = h.f21036c[callableMemberDescriptor.mo1813k().ordinal()];
            if (i9 == 1) {
                Modality modality = Modality.FINAL;
                if (modality == null) {
                    m25357a(90);
                }
                return modality;
            }
            if (i9 == 2) {
                throw new IllegalStateException("Member cannot have SEALED modality: " + callableMemberDescriptor);
            }
            if (i9 == 3) {
                z10 = true;
            } else if (i9 == 4) {
                z11 = true;
            }
        }
        if (classDescriptor.mo1790I() && classDescriptor.mo1813k() != Modality.ABSTRACT && classDescriptor.mo1813k() != Modality.SEALED) {
            z9 = true;
        }
        if (z10 && !z11) {
            Modality modality2 = Modality.OPEN;
            if (modality2 == null) {
                m25357a(91);
            }
            return modality2;
        }
        if (!z10 && z11) {
            Modality modalityMo1813k = z9 ? classDescriptor.mo1813k() : Modality.ABSTRACT;
            if (modalityMo1813k == null) {
                m25357a(92);
            }
            return modalityMo1813k;
        }
        HashSet hashSet = new HashSet();
        Iterator<CallableMemberDescriptor> it = collection.iterator();
        while (it.hasNext()) {
            hashSet.addAll(m25379z(it.next()));
        }
        return m25378y(m25372r(hashSet), z9, classDescriptor.mo1813k());
    }

    /* JADX INFO: renamed from: p */
    public static Collection<CallableMemberDescriptor> m25370p(CallableMemberDescriptor callableMemberDescriptor, Queue<CallableMemberDescriptor> queue, OverridingStrategy2 overridingStrategy2) {
        if (callableMemberDescriptor == null) {
            m25357a(104);
        }
        if (queue == null) {
            m25357a(105);
        }
        if (overridingStrategy2 == null) {
            m25357a(106);
        }
        return m25371q(callableMemberDescriptor, queue, new f(), new g(overridingStrategy2, callableMemberDescriptor));
    }

    /* JADX INFO: renamed from: q */
    public static <H> Collection<H> m25371q(H h9, Collection<H> collection, Function1<H, CallableDescriptor> function1, Function1<H, Unit> function2) {
        if (h9 == null) {
            m25357a(99);
        }
        if (collection == null) {
            m25357a(100);
        }
        if (function1 == null) {
            m25357a(TypedValues.TYPE_TARGET);
        }
        if (function2 == null) {
            m25357a(LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(h9);
        CallableDescriptor callableDescriptorInvoke = function1.invoke(h9);
        Iterator<H> it = collection.iterator();
        while (it.hasNext()) {
            H next = it.next();
            CallableDescriptor callableDescriptorInvoke2 = function1.invoke(next);
            if (h9 == next) {
                it.remove();
            } else {
                i.a aVarM25377x = m25377x(callableDescriptorInvoke, callableDescriptorInvoke2);
                if (aVarM25377x == i.a.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (aVarM25377x == i.a.CONFLICT) {
                    function2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    public static <D extends CallableDescriptor> Set<D> m25372r(Set<D> set) {
        if (set == null) {
            m25357a(8);
        }
        return m25373s(set, !set.isEmpty() && DescriptorUtils2.m26274v(DescriptorUtils2.m26268p(set.iterator().next())), null, new b());
    }

    /* JADX INFO: renamed from: s */
    public static <D> Set<D> m25373s(Set<D> set, boolean z9, InterfaceC0107a<?> interfaceC0107a, Function2<? super D, ? super D, Tuples<CallableDescriptor, CallableDescriptor>> function2) {
        if (set == null) {
            m25357a(9);
        }
        if (function2 == null) {
            m25357a(10);
        }
        if (set.size() <= 1) {
            return set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : set) {
            if (interfaceC0107a != null) {
                interfaceC0107a.invoke();
            }
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedHashSet.add(obj);
                    break;
                }
                Tuples<CallableDescriptor, CallableDescriptor> tuplesMo26418invoke = function2.mo26418invoke(obj, (Object) it.next());
                CallableDescriptor callableDescriptorM21608a = tuplesMo26418invoke.m21608a();
                CallableDescriptor callableDescriptorM21609b = tuplesMo26418invoke.m21609b();
                if (!m25354J(callableDescriptorM21608a, callableDescriptorM21609b, z9, true)) {
                    if (m25354J(callableDescriptorM21609b, callableDescriptorM21608a, z9, true)) {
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
    public static Collection<CallableMemberDescriptor> m25374t(ClassDescriptor classDescriptor, Collection<CallableMemberDescriptor> collection) {
        if (classDescriptor == null) {
            m25357a(96);
        }
        if (collection == null) {
            m25357a(97);
        }
        List listM21919i0 = _Collections.m21919i0(collection, new e(classDescriptor));
        if (listM21919i0 == null) {
            m25357a(98);
        }
        return listM21919i0;
    }

    /* JADX INFO: renamed from: u */
    public static DescriptorVisibility2 m25375u(Collection<? extends CallableMemberDescriptor> collection) {
        DescriptorVisibility2 descriptorVisibility2;
        if (collection == null) {
            m25357a(AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY);
        }
        if (collection.isEmpty()) {
            return DescriptorVisibilities.f5133l;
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
                    Integer numM5845d = DescriptorVisibilities.m5845d(visibility, descriptorVisibility2);
                    if (numM5845d == null) {
                        break;
                    }
                    if (numM5845d.intValue() > 0) {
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
            Integer numM5845d2 = DescriptorVisibilities.m5845d(descriptorVisibility2, it2.next().getVisibility());
            if (numM5845d2 == null || numM5845d2.intValue() < 0) {
                return null;
            }
        }
        return descriptorVisibility2;
    }

    /* JADX INFO: renamed from: w */
    public static i m25376w(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        boolean z9;
        if (callableDescriptor == null) {
            m25357a(40);
        }
        if (callableDescriptor2 == null) {
            m25357a(41);
        }
        boolean z10 = callableDescriptor instanceof FunctionDescriptor;
        if ((z10 && !(callableDescriptor2 instanceof FunctionDescriptor)) || (((z9 = callableDescriptor instanceof PropertyDescriptor2)) && !(callableDescriptor2 instanceof PropertyDescriptor2))) {
            return i.m25395d("Member kind mismatch");
        }
        if (!z10 && !z9) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + callableDescriptor);
        }
        if (!callableDescriptor.getName().equals(callableDescriptor2.getName())) {
            return i.m25395d("Name mismatch");
        }
        i iVarM25361e = m25361e(callableDescriptor, callableDescriptor2);
        if (iVarM25361e != null) {
            return iVarM25361e;
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public static i.a m25377x(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        OverridingUtil overridingUtil = f21024f;
        i.a aVarM25397c = overridingUtil.m25380D(callableDescriptor2, callableDescriptor, null).m25397c();
        i.a aVarM25397c2 = overridingUtil.m25380D(callableDescriptor, callableDescriptor2, null).m25397c();
        i.a aVar = i.a.OVERRIDABLE;
        if (aVarM25397c == aVar && aVarM25397c2 == aVar) {
            return aVar;
        }
        i.a aVar2 = i.a.CONFLICT;
        return (aVarM25397c == aVar2 || aVarM25397c2 == aVar2) ? aVar2 : i.a.INCOMPATIBLE;
    }

    /* JADX INFO: renamed from: y */
    public static Modality m25378y(Collection<CallableMemberDescriptor> collection, boolean z9, Modality modality) {
        if (collection == null) {
            m25357a(93);
        }
        if (modality == null) {
            m25357a(94);
        }
        Modality modality2 = Modality.ABSTRACT;
        for (CallableMemberDescriptor callableMemberDescriptor : collection) {
            Modality modalityMo1813k = (z9 && callableMemberDescriptor.mo1813k() == Modality.ABSTRACT) ? modality : callableMemberDescriptor.mo1813k();
            if (modalityMo1813k.compareTo(modality2) < 0) {
                modality2 = modalityMo1813k;
            }
        }
        if (modality2 == null) {
            m25357a(95);
        }
        return modality2;
    }

    /* JADX INFO: renamed from: z */
    public static Set<CallableMemberDescriptor> m25379z(CallableMemberDescriptor callableMemberDescriptor) {
        if (callableMemberDescriptor == null) {
            m25357a(15);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m25362f(callableMemberDescriptor, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: D */
    public i m25380D(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor) {
        if (callableDescriptor == null) {
            m25357a(19);
        }
        if (callableDescriptor2 == null) {
            m25357a(20);
        }
        i iVarM25381E = m25381E(callableDescriptor, callableDescriptor2, classDescriptor, false);
        if (iVarM25381E == null) {
            m25357a(21);
        }
        return iVarM25381E;
    }

    /* JADX INFO: renamed from: E */
    public i m25381E(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor, boolean z9) {
        if (callableDescriptor == null) {
            m25357a(22);
        }
        if (callableDescriptor2 == null) {
            m25357a(23);
        }
        i iVarM25382F = m25382F(callableDescriptor, callableDescriptor2, z9);
        boolean z10 = iVarM25382F.m25397c() == i.a.OVERRIDABLE;
        for (ExternalOverridabilityCondition externalOverridabilityCondition : f21023e) {
            if (externalOverridabilityCondition.mo8848b() != ExternalOverridabilityCondition.a.CONFLICTS_ONLY && (!z10 || externalOverridabilityCondition.mo8848b() != ExternalOverridabilityCondition.a.SUCCESS_ONLY)) {
                int i9 = h.f21034a[externalOverridabilityCondition.mo8847a(callableDescriptor, callableDescriptor2, classDescriptor).ordinal()];
                if (i9 == 1) {
                    z10 = true;
                } else {
                    if (i9 == 2) {
                        i iVarM25394b = i.m25394b("External condition failed");
                        if (iVarM25394b == null) {
                            m25357a(24);
                        }
                        return iVarM25394b;
                    }
                    if (i9 == 3) {
                        i iVarM25395d = i.m25395d("External condition");
                        if (iVarM25395d == null) {
                            m25357a(25);
                        }
                        return iVarM25395d;
                    }
                }
            }
        }
        if (!z10) {
            return iVarM25382F;
        }
        for (ExternalOverridabilityCondition externalOverridabilityCondition2 : f21023e) {
            if (externalOverridabilityCondition2.mo8848b() == ExternalOverridabilityCondition.a.CONFLICTS_ONLY) {
                int i10 = h.f21034a[externalOverridabilityCondition2.mo8847a(callableDescriptor, callableDescriptor2, classDescriptor).ordinal()];
                if (i10 == 1) {
                    throw new IllegalStateException("Contract violation in " + externalOverridabilityCondition2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (i10 == 2) {
                    i iVarM25394b2 = i.m25394b("External condition failed");
                    if (iVarM25394b2 == null) {
                        m25357a(27);
                    }
                    return iVarM25394b2;
                }
                if (i10 == 3) {
                    i iVarM25395d2 = i.m25395d("External condition");
                    if (iVarM25395d2 == null) {
                        m25357a(28);
                    }
                    return iVarM25395d2;
                }
            }
        }
        i iVarM25396e = i.m25396e();
        if (iVarM25396e == null) {
            m25357a(29);
        }
        return iVarM25396e;
    }

    /* JADX INFO: renamed from: F */
    public i m25382F(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, boolean z9) {
        if (callableDescriptor == null) {
            m25357a(30);
        }
        if (callableDescriptor2 == null) {
            m25357a(31);
        }
        i iVarM25376w = m25376w(callableDescriptor, callableDescriptor2);
        if (iVarM25376w != null) {
            return iVarM25376w;
        }
        List<KotlinType2> listM25363g = m25363g(callableDescriptor);
        List<KotlinType2> listM25363g2 = m25363g(callableDescriptor2);
        List<TypeParameterDescriptor> typeParameters = callableDescriptor.getTypeParameters();
        List<TypeParameterDescriptor> typeParameters2 = callableDescriptor2.getTypeParameters();
        int i9 = 0;
        if (typeParameters.size() != typeParameters2.size()) {
            while (i9 < listM25363g.size()) {
                if (!KotlinTypeChecker.f2458a.mo3044b(listM25363g.get(i9), listM25363g2.get(i9))) {
                    i iVarM25395d = i.m25395d("Type parameter number mismatch");
                    if (iVarM25395d == null) {
                        m25357a(33);
                    }
                    return iVarM25395d;
                }
                i9++;
            }
            i iVarM25394b = i.m25394b("Type parameter number mismatch");
            if (iVarM25394b == null) {
                m25357a(34);
            }
            return iVarM25394b;
        }
        AbstractTypeChecker3 abstractTypeChecker3M25383l = m25383l(typeParameters, typeParameters2);
        for (int i10 = 0; i10 < typeParameters.size(); i10++) {
            if (!m25359c(typeParameters.get(i10), typeParameters2.get(i10), abstractTypeChecker3M25383l)) {
                i iVarM25395d2 = i.m25395d("Type parameter bounds mismatch");
                if (iVarM25395d2 == null) {
                    m25357a(35);
                }
                return iVarM25395d2;
            }
        }
        while (i9 < listM25363g.size()) {
            if (!m25360d(listM25363g.get(i9), listM25363g2.get(i9), abstractTypeChecker3M25383l)) {
                i iVarM25395d3 = i.m25395d("Value parameter type mismatch");
                if (iVarM25395d3 == null) {
                    m25357a(36);
                }
                return iVarM25395d3;
            }
            i9++;
        }
        if ((callableDescriptor instanceof FunctionDescriptor) && (callableDescriptor2 instanceof FunctionDescriptor) && ((FunctionDescriptor) callableDescriptor).isSuspend() != ((FunctionDescriptor) callableDescriptor2).isSuspend()) {
            i iVarM25394b2 = i.m25394b("Incompatible suspendability");
            if (iVarM25394b2 == null) {
                m25357a(37);
            }
            return iVarM25394b2;
        }
        if (z9) {
            KotlinType2 returnType = callableDescriptor.getReturnType();
            KotlinType2 returnType2 = callableDescriptor2.getReturnType();
            if (returnType != null && returnType2 != null && ((!KotlinType3.m2544a(returnType2) || !KotlinType3.m2544a(returnType)) && !AbstractTypeChecker2.f2258a.m2663r(abstractTypeChecker3M25383l, returnType2.mo2526M0(), returnType.mo2526M0()))) {
                i iVarM25394b3 = i.m25394b("Return type mismatch");
                if (iVarM25394b3 == null) {
                    m25357a(38);
                }
                return iVarM25394b3;
            }
        }
        i iVarM25396e = i.m25396e();
        if (iVarM25396e == null) {
            m25357a(39);
        }
        return iVarM25396e;
    }

    /* JADX INFO: renamed from: l */
    public final AbstractTypeChecker3 m25383l(List<TypeParameterDescriptor> list, List<TypeParameterDescriptor> list2) {
        if (list == null) {
            m25357a(42);
        }
        if (list2 == null) {
            m25357a(43);
        }
        if (list.isEmpty()) {
            AbstractTypeChecker3 abstractTypeChecker3M25400I0 = new OverridingUtilTypeSystemContext(null, this.f21028c, this.f21026a, this.f21027b, this.f21029d).m25400I0(true, true);
            if (abstractTypeChecker3M25400I0 == null) {
                m25357a(44);
            }
            return abstractTypeChecker3M25400I0;
        }
        HashMap map = new HashMap();
        for (int i9 = 0; i9 < list.size(); i9++) {
            map.put(list.get(i9).mo1811h(), list2.get(i9).mo1811h());
        }
        AbstractTypeChecker3 abstractTypeChecker3M25400I1 = new OverridingUtilTypeSystemContext(map, this.f21028c, this.f21026a, this.f21027b, this.f21029d).m25400I0(true, true);
        if (abstractTypeChecker3M25400I1 == null) {
            m25357a(45);
        }
        return abstractTypeChecker3M25400I1;
    }

    /* JADX INFO: renamed from: o */
    public final Collection<CallableMemberDescriptor> m25384o(CallableMemberDescriptor callableMemberDescriptor, Collection<? extends CallableMemberDescriptor> collection, ClassDescriptor classDescriptor, OverridingStrategy2 overridingStrategy2) {
        if (callableMemberDescriptor == null) {
            m25357a(59);
        }
        if (collection == null) {
            m25357a(60);
        }
        if (classDescriptor == null) {
            m25357a(61);
        }
        if (overridingStrategy2 == null) {
            m25357a(62);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        SmartSet smartSetM6187a = SmartSet.m6187a();
        for (CallableMemberDescriptor callableMemberDescriptor2 : collection) {
            i.a aVarM25397c = m25380D(callableMemberDescriptor2, callableMemberDescriptor, classDescriptor).m25397c();
            boolean zM25353I = m25353I(callableMemberDescriptor, callableMemberDescriptor2, false);
            int i9 = h.f21035b[aVarM25397c.ordinal()];
            if (i9 == 1) {
                if (zM25353I) {
                    smartSetM6187a.add(callableMemberDescriptor2);
                }
                arrayList.add(callableMemberDescriptor2);
            } else if (i9 == 2) {
                if (zM25353I) {
                    overridingStrategy2.mo25347c(callableMemberDescriptor2, callableMemberDescriptor);
                }
                arrayList.add(callableMemberDescriptor2);
            }
        }
        overridingStrategy2.mo10034d(callableMemberDescriptor, smartSetM6187a);
        return arrayList;
    }

    /* JADX INFO: renamed from: v */
    public void m25385v(Name2 name2, Collection<? extends CallableMemberDescriptor> collection, Collection<? extends CallableMemberDescriptor> collection2, ClassDescriptor classDescriptor, OverridingStrategy2 overridingStrategy2) {
        if (name2 == null) {
            m25357a(52);
        }
        if (collection == null) {
            m25357a(53);
        }
        if (collection2 == null) {
            m25357a(54);
        }
        if (classDescriptor == null) {
            m25357a(55);
        }
        if (overridingStrategy2 == null) {
            m25357a(56);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator<? extends CallableMemberDescriptor> it = collection2.iterator();
        while (it.hasNext()) {
            linkedHashSet.removeAll(m25384o(it.next(), collection, classDescriptor, overridingStrategy2));
        }
        m25367k(classDescriptor, linkedHashSet, overridingStrategy2);
    }

    /* JADX INFO: renamed from: u7.l$d */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class d implements Function1<CallableMemberDescriptor, CallableDescriptor> {
        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CallableMemberDescriptor invoke(CallableMemberDescriptor callableMemberDescriptor) {
            return callableMemberDescriptor;
        }
    }

    /* JADX INFO: renamed from: u7.l$f */
    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class f implements Function1<CallableMemberDescriptor, CallableDescriptor> {
        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CallableDescriptor invoke(CallableMemberDescriptor callableMemberDescriptor) {
            return callableMemberDescriptor;
        }
    }
}
