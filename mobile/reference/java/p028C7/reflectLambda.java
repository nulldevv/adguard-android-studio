package p028C7;

import p008A7.KDeclarationContainer;
import p008A7.KFunction;
import p038D7.C11746N;
import p038D7.EmptyContainerForLocal;
import p038D7.KFunctionImpl;
import p098J7.SimpleFunctionDescriptor;
import p313d8.C7965i;
import p313d8.C7976t;
import p323e7.Tuples;
import p335f8.TypeTable;
import p357h8.JvmMetadataVersion;
import p357h8.JvmNameResolver;
import p357h8.JvmProtoBufUtil;
import p522w8.MemberDeserializer;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C7.d, reason: use source file name */
/* JADX INFO: compiled from: reflectLambda.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"R", "Lkotlin/Function;", "LA7/f;", "a", "(Lkotlin/Function;)LA7/f;", "kotlin-reflection"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class reflectLambda {

    /* JADX INFO: renamed from: C7.d$a */
    /* JADX INFO: compiled from: reflectLambda.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReference implements Function2<MemberDeserializer, C7965i, SimpleFunctionDescriptor> {

        /* JADX INFO: renamed from: e */
        public static final a f868e = new a();

        public a() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SimpleFunctionDescriptor mo40893invoke(MemberDeserializer p10, C7965i p11) {
            Intrinsics3.m34267g(p10, "p0");
            Intrinsics3.m34267g(p11, "p1");
            return p10.m39705j(p11);
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "loadFunction";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(MemberDeserializer.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;";
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <R> KFunction<R> m1391a(Function<? extends R> function) {
        Intrinsics3.m34267g(function, "<this>");
        Metadata metadata = (Metadata) function.getClass().getAnnotation(Metadata.class);
        if (metadata == null) {
            return null;
        }
        String[] strArrM34208d1 = metadata.m34208d1();
        if (strArrM34208d1.length == 0) {
            strArrM34208d1 = null;
        }
        if (strArrM34208d1 == null) {
            return null;
        }
        Tuples<JvmNameResolver, C7965i> tuplesM29625j = JvmProtoBufUtil.m29625j(strArrM34208d1, metadata.m34209d2());
        JvmNameResolver jvmNameResolverM27664a = tuplesM29625j.m27664a();
        C7965i c7965iM27665b = tuplesM29625j.m27665b();
        JvmMetadataVersion jvmMetadataVersion = new JvmMetadataVersion(metadata.m34211mv(), (metadata.m34213xi() & 8) != 0);
        Class<?> cls = function.getClass();
        C7976t c7976tM26907n0 = c7965iM27665b.m26907n0();
        Intrinsics3.m34266f(c7976tM26907n0, "getTypeTable(...)");
        return new KFunctionImpl(EmptyContainerForLocal.f1207k, (SimpleFunctionDescriptor) C11746N.m1926h(cls, c7965iM27665b, jvmNameResolverM27664a, new TypeTable(c7976tM26907n0), jvmMetadataVersion, a.f868e));
    }
}
