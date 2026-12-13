package p097K6;

import p044E7.MemberDeserializer;
import p079I6.KDeclarationContainer;
import p079I6.KFunction;
import p106L6.C7932N;
import p106L6.EmptyContainerForLocal;
import p106L6.KFunctionImpl;
import p160R6.SimpleFunctionDescriptor;
import p367l7.C6535i;
import p367l7.C6546t;
import p376m6.Tuples;
import p387n7.TypeTable;
import p407p7.JvmMetadataVersion;
import p407p7.JvmNameResolver;
import p407p7.JvmProtoBufUtil;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: K6.d, reason: use source file name */
/* JADX INFO: compiled from: reflectLambda.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"R", "Lkotlin/Function;", "LI6/f;", "a", "(Lkotlin/Function;)LI6/f;", "kotlin-reflection"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class reflectLambda {

    /* JADX INFO: renamed from: K6.d$a */
    /* JADX INFO: compiled from: reflectLambda.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReference implements Function2<MemberDeserializer, C6535i, SimpleFunctionDescriptor> {

        /* JADX INFO: renamed from: e */
        public static final a f2781e = new a();

        public a() {
            super(2);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "loadFunction";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(MemberDeserializer.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;";
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final SimpleFunctionDescriptor mo26418invoke(MemberDeserializer p9, C6535i p10) {
            Intrinsics.m19859f(p9, "p0");
            Intrinsics.m19859f(p10, "p1");
            return p9.m1346j(p10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <R> KFunction<R> m3389a(Function<? extends R> function) {
        Intrinsics.m19859f(function, "<this>");
        Metadata metadata = (Metadata) function.getClass().getAnnotation(Metadata.class);
        if (metadata == null) {
            return null;
        }
        String[] strArrM19801d1 = metadata.m19801d1();
        if (strArrM19801d1.length == 0) {
            strArrM19801d1 = null;
        }
        if (strArrM19801d1 == null) {
            return null;
        }
        Tuples<JvmNameResolver, C6535i> tuplesM23225j = JvmProtoBufUtil.m23225j(strArrM19801d1, metadata.m19802d2());
        JvmNameResolver jvmNameResolverM21608a = tuplesM23225j.m21608a();
        C6535i c6535iM21609b = tuplesM23225j.m21609b();
        JvmMetadataVersion jvmMetadataVersion = new JvmMetadataVersion(metadata.m19804mv(), (metadata.m19806xi() & 8) != 0);
        Class<?> cls = function.getClass();
        C6546t c6546tM20520n0 = c6535iM21609b.m20520n0();
        Intrinsics.m19858e(c6546tM20520n0, "getTypeTable(...)");
        return new KFunctionImpl(EmptyContainerForLocal.f3095k, (SimpleFunctionDescriptor) C7932N.m3770h(cls, c6535iM21609b, jvmNameResolverM21608a, new TypeTable(c6546tM20520n0), jvmMetadataVersion, a.f2781e));
    }
}
