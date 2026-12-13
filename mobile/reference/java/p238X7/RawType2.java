package p238X7;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.RawType;
import p009A8.TypeAttributes2;
import p009A8.TypeParameterUpperBoundEraser;
import p009A8.TypeProjection;
import p019B8.KotlinTypeChecker;
import p019B8.KotlinTypeRefiner;
import p059F8.TypeUtils2;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p139N8.Strings2;
import p323e7.Tuples;
import p334f7.Iterables2;
import p334f7._Collections;
import p401l8.DescriptorRenderer2;
import p401l8.DescriptorRenderer4;
import p489t8.MemberScope3;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: X7.h, reason: use source file name */
/* JADX INFO: compiled from: RawType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class RawType2 extends KotlinType implements RawType {

    /* JADX INFO: renamed from: X7.h$a */
    /* JADX INFO: compiled from: RawType.kt */
    public static final class a extends Lambda implements Function1<String, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final a f12248e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return "(raw) " + it;
        }
    }

    public RawType2(KotlinType4 kotlinType4, KotlinType4 kotlinType5, boolean z9) {
        super(kotlinType4, kotlinType5);
        if (z9) {
            return;
        }
        KotlinTypeChecker.f560a.mo858b(kotlinType4, kotlinType5);
    }

    /* JADX INFO: renamed from: W0 */
    public static final boolean m13610W0(String str, String str2) {
        return Intrinsics3.m34262b(str, Strings2.m9065s0(str2, "out ")) || Intrinsics3.m34262b(str2, "*");
    }

    /* JADX INFO: renamed from: X0 */
    public static final List<String> m13611X0(DescriptorRenderer2 descriptorRenderer2, KotlinType2 kotlinType2) {
        List<TypeProjection> listMo251H0 = kotlinType2.mo251H0();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo251H0, 10));
        Iterator<T> it = listMo251H0.iterator();
        while (it.hasNext()) {
            arrayList.add(descriptorRenderer2.mo34409x((TypeProjection) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Y0 */
    public static final String m13612Y0(String str, String str2) {
        if (!Strings2.m9016O(str, '<', false, 2, null)) {
            return str;
        }
        return Strings2.m9035X0(str, '<', null, 2, null) + '<' + str2 + '>' + Strings2.m9027T0(str, '>', null, 2, null);
    }

    @Override // p009A8.KotlinType
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo255Q0() {
        return m256R0();
    }

    @Override // p009A8.KotlinType
    /* JADX INFO: renamed from: T0 */
    public String mo258T0(DescriptorRenderer2 renderer, DescriptorRenderer4 options) {
        Tuples tuples;
        Intrinsics3.m34267g(renderer, "renderer");
        Intrinsics3.m34267g(options, "options");
        String strMo34408w = renderer.mo34408w(m256R0());
        String strMo34408w2 = renderer.mo34408w(m257S0());
        if (options.mo34543n()) {
            return "raw (" + strMo34408w + CallerDataConverter.DEFAULT_RANGE_DELIMITER + strMo34408w2 + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
        if (m257S0().mo251H0().isEmpty()) {
            return renderer.mo34405t(strMo34408w, strMo34408w2, TypeUtils2.m3302i(this));
        }
        List<String> listM13611X0 = m13611X0(renderer, m256R0());
        List<String> listM13611X1 = m13611X0(renderer, m257S0());
        String strM28223u0 = _Collections.m28223u0(listM13611X0, ", ", null, null, 0, null, a.f12248e, 30, null);
        List listM28210h1 = _Collections.m28210h1(listM13611X0, listM13611X1);
        if (!(listM28210h1 instanceof Collection) || !listM28210h1.isEmpty()) {
            Iterator it = listM28210h1.iterator();
            do {
                if (!it.hasNext()) {
                    strMo34408w2 = m13612Y0(strMo34408w2, strM28223u0);
                    break;
                }
                tuples = (Tuples) it.next();
            } while (m13610W0((String) tuples.m27666c(), (String) tuples.m27667d()));
        } else {
            strMo34408w2 = m13612Y0(strMo34408w2, strM28223u0);
            break;
        }
        String strM13612Y0 = m13612Y0(strMo34408w, strM28223u0);
        return Intrinsics3.m34262b(strM13612Y0, strMo34408w2) ? strM13612Y0 : renderer.mo34405t(strM13612Y0, strMo34408w2, TypeUtils2.m3302i(this));
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public RawType2 mo262N0(boolean z9) {
        return new RawType2(m256R0().mo262N0(z9), m257S0().mo262N0(z9));
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public KotlinType mo329T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType2 kotlinType2Mo486a = kotlinTypeRefiner.mo486a(m256R0());
        Intrinsics3.m34265e(kotlinType2Mo486a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        KotlinType2 kotlinType2Mo486a2 = kotlinTypeRefiner.mo486a(m257S0());
        Intrinsics3.m34265e(kotlinType2Mo486a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new RawType2((KotlinType4) kotlinType2Mo486a, (KotlinType4) kotlinType2Mo486a2, true);
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public RawType2 mo264P0(TypeAttributes2 newAttributes) {
        Intrinsics3.m34267g(newAttributes, "newAttributes");
        return new RawType2(m256R0().mo264P0(newAttributes), m257S0().mo264P0(newAttributes));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p009A8.KotlinType, p009A8.KotlinType2
    /* JADX INFO: renamed from: p */
    public MemberScope3 mo259p() {
        ClassifierDescriptor classifierDescriptorMo290r = mo253J0().mo290r();
        TypeParameterUpperBoundEraser typeParameterUpperBoundEraser = null;
        Object[] objArr = 0;
        ClassDescriptor classDescriptor = classifierDescriptorMo290r instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo290r : null;
        if (classDescriptor != null) {
            MemberScope3 memberScope3Mo6916x = classDescriptor.mo6916x(new RawSubstitution(typeParameterUpperBoundEraser, 1, objArr == true ? 1 : 0));
            Intrinsics3.m34266f(memberScope3Mo6916x, "getMemberScope(...)");
            return memberScope3Mo6916x;
        }
        throw new IllegalStateException(("Incorrect classifier: " + mo253J0().mo290r()).toString());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RawType2(KotlinType4 lowerBound, KotlinType4 upperBound) {
        this(lowerBound, upperBound, false);
        Intrinsics3.m34267g(lowerBound, "lowerBound");
        Intrinsics3.m34267g(upperBound, "upperBound");
    }
}
