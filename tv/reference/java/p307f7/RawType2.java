package p307f7;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p017B7.MemberScope3;
import p080I7.KotlinType;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.RawType;
import p080I7.TypeAttributes2;
import p080I7.TypeParameterUpperBoundEraser;
import p080I7.TypeProjection;
import p089J7.KotlinTypeChecker;
import p089J7.KotlinTypeRefiner;
import p125N7.TypeUtils2;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p197V7.Strings2;
import p376m6.Tuples;
import p386n6.Iterables2;
import p386n6._Collections;
import p447t7.DescriptorRenderer2;
import p447t7.DescriptorRenderer4;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: f7.h, reason: use source file name */
/* JADX INFO: compiled from: RawType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class RawType2 extends KotlinType implements RawType {

    /* JADX INFO: renamed from: f7.h$a */
    /* JADX INFO: compiled from: RawType.kt */
    public static final class a extends Lambda implements Function1<String, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final a f13256e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return "(raw) " + it;
        }
    }

    public RawType2(KotlinType4 kotlinType4, KotlinType4 kotlinType5, boolean z9) {
        super(kotlinType4, kotlinType5);
        if (z9) {
            return;
        }
        KotlinTypeChecker.f2458a.mo3045c(kotlinType4, kotlinType5);
    }

    /* JADX INFO: renamed from: W0 */
    public static final boolean m14969W0(String str, String str2) {
        return Intrinsics.m19854a(str, Strings2.m7211s0(str2, "out ")) || Intrinsics.m19854a(str2, "*");
    }

    /* JADX INFO: renamed from: X0 */
    public static final List<String> m14970X0(DescriptorRenderer2 descriptorRenderer2, KotlinType2 kotlinType2) {
        List<TypeProjection> listMo2483H0 = kotlinType2.mo2483H0();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo2483H0, 10));
        Iterator<T> it = listMo2483H0.iterator();
        while (it.hasNext()) {
            arrayList.add(descriptorRenderer2.mo24808x((TypeProjection) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Y0 */
    public static final String m14971Y0(String str, String str2) {
        if (!Strings2.m7162O(str, '<', false, 2, null)) {
            return str;
        }
        return Strings2.m7181X0(str, '<', null, 2, null) + '<' + str2 + '>' + Strings2.m7173T0(str, '>', null, 2, null);
    }

    @Override // p080I7.KotlinType
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo2487Q0() {
        return m2488R0();
    }

    @Override // p080I7.KotlinType
    /* JADX INFO: renamed from: T0 */
    public String mo2490T0(DescriptorRenderer2 renderer, DescriptorRenderer4 options) {
        Tuples tuples;
        Intrinsics.m19859f(renderer, "renderer");
        Intrinsics.m19859f(options, "options");
        String strMo24807w = renderer.mo24807w(m2488R0());
        String strMo24807w2 = renderer.mo24807w(m2489S0());
        if (options.mo24942n()) {
            return "raw (" + strMo24807w + CallerDataConverter.DEFAULT_RANGE_DELIMITER + strMo24807w2 + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
        if (m2489S0().mo2483H0().isEmpty()) {
            return renderer.mo24804t(strMo24807w, strMo24807w2, TypeUtils2.m4673i(this));
        }
        List<String> listM14970X0 = m14970X0(renderer, m2488R0());
        List<String> listM14970X1 = m14970X0(renderer, m2489S0());
        String strM21932v0 = _Collections.m21932v0(listM14970X0, ", ", null, null, 0, null, a.f13256e, 30, null);
        List listM21918h1 = _Collections.m21918h1(listM14970X0, listM14970X1);
        if (!(listM21918h1 instanceof Collection) || !listM21918h1.isEmpty()) {
            Iterator it = listM21918h1.iterator();
            do {
                if (!it.hasNext()) {
                    strMo24807w2 = m14971Y0(strMo24807w2, strM21932v0);
                    break;
                }
                tuples = (Tuples) it.next();
            } while (m14969W0((String) tuples.m21610c(), (String) tuples.m21611d()));
        } else {
            strMo24807w2 = m14971Y0(strMo24807w2, strM21932v0);
            break;
        }
        String strM14971Y0 = m14971Y0(strMo24807w, strM21932v0);
        return Intrinsics.m19854a(strM14971Y0, strMo24807w2) ? strM14971Y0 : renderer.mo24804t(strM14971Y0, strMo24807w2, TypeUtils2.m4673i(this));
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public RawType2 mo2493N0(boolean z9) {
        return new RawType2(m2488R0().mo2493N0(z9), m2489S0().mo2493N0(z9));
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public KotlinType mo2559T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType2 kotlinType2Mo2713a = kotlinTypeRefiner.mo2713a(m2488R0());
        Intrinsics.m19857d(kotlinType2Mo2713a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        KotlinType2 kotlinType2Mo2713a2 = kotlinTypeRefiner.mo2713a(m2489S0());
        Intrinsics.m19857d(kotlinType2Mo2713a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new RawType2((KotlinType4) kotlinType2Mo2713a, (KotlinType4) kotlinType2Mo2713a2, true);
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public RawType2 mo2495P0(TypeAttributes2 newAttributes) {
        Intrinsics.m19859f(newAttributes, "newAttributes");
        return new RawType2(m2488R0().mo2495P0(newAttributes), m2489S0().mo2495P0(newAttributes));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p080I7.KotlinType, p080I7.KotlinType2
    /* JADX INFO: renamed from: o */
    public MemberScope3 mo2491o() {
        ClassifierDescriptor classifierDescriptorMo1839w = mo2485J0().mo1839w();
        TypeParameterUpperBoundEraser typeParameterUpperBoundEraser = null;
        Object[] objArr = 0;
        ClassDescriptor classDescriptor = classifierDescriptorMo1839w instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1839w : null;
        if (classDescriptor != null) {
            MemberScope3 memberScope3Mo5797D = classDescriptor.mo5797D(new RawSubstitution(typeParameterUpperBoundEraser, 1, objArr == true ? 1 : 0));
            Intrinsics.m19858e(memberScope3Mo5797D, "getMemberScope(...)");
            return memberScope3Mo5797D;
        }
        throw new IllegalStateException(("Incorrect classifier: " + mo2485J0().mo1839w()).toString());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RawType2(KotlinType4 lowerBound, KotlinType4 upperBound) {
        this(lowerBound, upperBound, false);
        Intrinsics.m19859f(lowerBound, "lowerBound");
        Intrinsics.m19859f(upperBound, "upperBound");
    }
}
