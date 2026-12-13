package p044E7;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p062G7.DeserializedAnnotations;
import p062G7.DeserializedAnnotations2;
import p062G7.DeserializedClassDescriptor;
import p062G7.DeserializedMemberDescriptor2;
import p062G7.DeserializedMemberDescriptor4;
import p062G7.DeserializedMemberDescriptor5;
import p062G7.DeserializedMemberDescriptor6;
import p071H7.storage6;
import p080I7.KotlinType2;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibility2;
import p160R6.Modality;
import p160R6.PackageFragmentDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SimpleFunctionDescriptor;
import p160R6.SourceElement;
import p160R6.TypeAliasDescriptor;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p169S6.AnnotationDescriptor;
import p169S6.Annotations3;
import p187U6.FieldDescriptorImpl;
import p187U6.PropertyGetterDescriptorImpl;
import p187U6.PropertySetterDescriptorImpl;
import p187U6.ValueParameterDescriptorImpl;
import p367l7.C6528b;
import p367l7.C6530d;
import p367l7.C6535i;
import p367l7.C6540n;
import p367l7.C6543q;
import p367l7.C6544r;
import p367l7.C6545s;
import p367l7.C6547u;
import p367l7.EnumC6537k;
import p367l7.EnumC6550x;
import p376m6.Tuples;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6._Collections;
import p387n7.Flags2;
import p387n7.VersionRequirement;
import p387n7.protoTypeTableUtil;
import p417q7.Name2;
import p437s7.MessageLite2;
import p457u7.DescriptorFactory;
import p477w7.AbstractC7384g;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E7.x, reason: use source file name */
/* JADX INFO: compiled from: MemberDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class MemberDeserializer {

    /* JADX INFO: renamed from: a */
    public final context2 f1110a;

    /* JADX INFO: renamed from: b */
    public final AnnotationDeserializer f1111b;

    /* JADX INFO: renamed from: E7.x$a */
    /* JADX INFO: compiled from: MemberDeserializer.kt */
    public static final class a extends Lambda implements InterfaceC0107a<List<? extends AnnotationDescriptor>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ MessageLite2 f1113i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AnnotatedCallableKind f1114j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MessageLite2 messageLite2, AnnotatedCallableKind annotatedCallableKind) {
            super(0);
            this.f1113i = messageLite2;
            this.f1114j = annotatedCallableKind;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends AnnotationDescriptor> invoke() {
            List<? extends AnnotationDescriptor> listM21902Z0;
            MemberDeserializer memberDeserializer = MemberDeserializer.this;
            ProtoContainer protoContainerM1339c = memberDeserializer.m1339c(memberDeserializer.f1110a.m1315e());
            if (protoContainerM1339c != null) {
                listM21902Z0 = _Collections.m21902Z0(MemberDeserializer.this.f1110a.m1313c().m1285d().mo1252f(protoContainerM1339c, this.f1113i, this.f1114j));
            } else {
                listM21902Z0 = null;
            }
            return listM21902Z0 == null ? Collections5.m22325m() : listM21902Z0;
        }
    }

    /* JADX INFO: renamed from: E7.x$b */
    /* JADX INFO: compiled from: MemberDeserializer.kt */
    public static final class b extends Lambda implements InterfaceC0107a<List<? extends AnnotationDescriptor>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f1116i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C6540n f1117j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z9, C6540n c6540n) {
            super(0);
            this.f1116i = z9;
            this.f1117j = c6540n;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends AnnotationDescriptor> invoke() {
            List<? extends AnnotationDescriptor> listM21902Z0;
            MemberDeserializer memberDeserializer = MemberDeserializer.this;
            ProtoContainer protoContainerM1339c = memberDeserializer.m1339c(memberDeserializer.f1110a.m1315e());
            if (protoContainerM1339c != null) {
                boolean z9 = this.f1116i;
                MemberDeserializer memberDeserializer2 = MemberDeserializer.this;
                C6540n c6540n = this.f1117j;
                listM21902Z0 = z9 ? _Collections.m21902Z0(memberDeserializer2.f1110a.m1313c().m1285d().mo1256k(protoContainerM1339c, c6540n)) : _Collections.m21902Z0(memberDeserializer2.f1110a.m1313c().m1285d().mo1248a(protoContainerM1339c, c6540n));
            } else {
                listM21902Z0 = null;
            }
            return listM21902Z0 == null ? Collections5.m22325m() : listM21902Z0;
        }
    }

    /* JADX INFO: renamed from: E7.x$c */
    /* JADX INFO: compiled from: MemberDeserializer.kt */
    public static final class c extends Lambda implements InterfaceC0107a<List<? extends AnnotationDescriptor>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ MessageLite2 f1119i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AnnotatedCallableKind f1120j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MessageLite2 messageLite2, AnnotatedCallableKind annotatedCallableKind) {
            super(0);
            this.f1119i = messageLite2;
            this.f1120j = annotatedCallableKind;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends AnnotationDescriptor> invoke() {
            List<AnnotationDescriptor> listMo1255i;
            MemberDeserializer memberDeserializer = MemberDeserializer.this;
            ProtoContainer protoContainerM1339c = memberDeserializer.m1339c(memberDeserializer.f1110a.m1315e());
            if (protoContainerM1339c != null) {
                listMo1255i = MemberDeserializer.this.f1110a.m1313c().m1285d().mo1255i(protoContainerM1339c, this.f1119i, this.f1120j);
            } else {
                listMo1255i = null;
            }
            return listMo1255i == null ? Collections5.m22325m() : listMo1255i;
        }
    }

    /* JADX INFO: renamed from: E7.x$d */
    /* JADX INFO: compiled from: MemberDeserializer.kt */
    public static final class d extends Lambda implements InterfaceC0107a<storage6<? extends AbstractC7384g<?>>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C6540n f1122i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ DeserializedMemberDescriptor4 f1123j;

        /* JADX INFO: renamed from: E7.x$d$a */
        /* JADX INFO: compiled from: MemberDeserializer.kt */
        public static final class a extends Lambda implements InterfaceC0107a<AbstractC7384g<?>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ MemberDeserializer f1124e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C6540n f1125i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DeserializedMemberDescriptor4 f1126j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MemberDeserializer memberDeserializer, C6540n c6540n, DeserializedMemberDescriptor4 deserializedMemberDescriptor4) {
                super(0);
                this.f1124e = memberDeserializer;
                this.f1125i = c6540n;
                this.f1126j = deserializedMemberDescriptor4;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC7384g<?> invoke() {
                MemberDeserializer memberDeserializer = this.f1124e;
                ProtoContainer protoContainerM1339c = memberDeserializer.m1339c(memberDeserializer.f1110a.m1315e());
                Intrinsics.m19856c(protoContainerM1339c);
                AnnotationAndConstantLoader<AnnotationDescriptor, AbstractC7384g<?>> annotationAndConstantLoaderM1285d = this.f1124e.f1110a.m1313c().m1285d();
                C6540n c6540n = this.f1125i;
                KotlinType2 returnType = this.f1126j.getReturnType();
                Intrinsics.m19858e(returnType, "getReturnType(...)");
                return annotationAndConstantLoaderM1285d.mo1247j(protoContainerM1339c, c6540n, returnType);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C6540n c6540n, DeserializedMemberDescriptor4 deserializedMemberDescriptor4) {
            super(0);
            this.f1122i = c6540n;
            this.f1123j = deserializedMemberDescriptor4;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final storage6<AbstractC7384g<?>> invoke() {
            return MemberDeserializer.this.f1110a.m1318h().mo2305d(new a(MemberDeserializer.this, this.f1122i, this.f1123j));
        }
    }

    /* JADX INFO: renamed from: E7.x$e */
    /* JADX INFO: compiled from: MemberDeserializer.kt */
    public static final class e extends Lambda implements InterfaceC0107a<storage6<? extends AbstractC7384g<?>>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C6540n f1128i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ DeserializedMemberDescriptor4 f1129j;

        /* JADX INFO: renamed from: E7.x$e$a */
        /* JADX INFO: compiled from: MemberDeserializer.kt */
        public static final class a extends Lambda implements InterfaceC0107a<AbstractC7384g<?>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ MemberDeserializer f1130e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C6540n f1131i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DeserializedMemberDescriptor4 f1132j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MemberDeserializer memberDeserializer, C6540n c6540n, DeserializedMemberDescriptor4 deserializedMemberDescriptor4) {
                super(0);
                this.f1130e = memberDeserializer;
                this.f1131i = c6540n;
                this.f1132j = deserializedMemberDescriptor4;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC7384g<?> invoke() {
                MemberDeserializer memberDeserializer = this.f1130e;
                ProtoContainer protoContainerM1339c = memberDeserializer.m1339c(memberDeserializer.f1110a.m1315e());
                Intrinsics.m19856c(protoContainerM1339c);
                AnnotationAndConstantLoader<AnnotationDescriptor, AbstractC7384g<?>> annotationAndConstantLoaderM1285d = this.f1130e.f1110a.m1313c().m1285d();
                C6540n c6540n = this.f1131i;
                KotlinType2 returnType = this.f1132j.getReturnType();
                Intrinsics.m19858e(returnType, "getReturnType(...)");
                return annotationAndConstantLoaderM1285d.mo1246b(protoContainerM1339c, c6540n, returnType);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C6540n c6540n, DeserializedMemberDescriptor4 deserializedMemberDescriptor4) {
            super(0);
            this.f1128i = c6540n;
            this.f1129j = deserializedMemberDescriptor4;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final storage6<AbstractC7384g<?>> invoke() {
            return MemberDeserializer.this.f1110a.m1318h().mo2305d(new a(MemberDeserializer.this, this.f1128i, this.f1129j));
        }
    }

    /* JADX INFO: renamed from: E7.x$f */
    /* JADX INFO: compiled from: MemberDeserializer.kt */
    public static final class f extends Lambda implements InterfaceC0107a<List<? extends AnnotationDescriptor>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtoContainer f1134i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ MessageLite2 f1135j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AnnotatedCallableKind f1136k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ int f1137l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C6547u f1138m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ProtoContainer protoContainer, MessageLite2 messageLite2, AnnotatedCallableKind annotatedCallableKind, int i9, C6547u c6547u) {
            super(0);
            this.f1134i = protoContainer;
            this.f1135j = messageLite2;
            this.f1136k = annotatedCallableKind;
            this.f1137l = i9;
            this.f1138m = c6547u;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends AnnotationDescriptor> invoke() {
            return _Collections.m21902Z0(MemberDeserializer.this.f1110a.m1313c().m1285d().mo1253g(this.f1134i, this.f1135j, this.f1136k, this.f1137l, this.f1138m));
        }
    }

    public MemberDeserializer(context2 c9) {
        Intrinsics.m19859f(c9, "c");
        this.f1110a = c9;
        this.f1111b = new AnnotationDeserializer(c9.m1313c().m1298q(), c9.m1313c().m1299r());
    }

    /* JADX INFO: renamed from: c */
    public final ProtoContainer m1339c(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor instanceof PackageFragmentDescriptor) {
            return new ProtoContainer.b(((PackageFragmentDescriptor) declarationDescriptor).mo5767d(), this.f1110a.m1317g(), this.f1110a.m1320j(), this.f1110a.m1314d());
        }
        if (declarationDescriptor instanceof DeserializedClassDescriptor) {
            return ((DeserializedClassDescriptor) declarationDescriptor).m1807b1();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final Annotations3 m1340d(MessageLite2 messageLite2, int i9, AnnotatedCallableKind annotatedCallableKind) {
        return !Flags2.f18854c.mo22372d(i9).booleanValue() ? Annotations3.f5341b.m6144b() : new DeserializedAnnotations2(this.f1110a.m1318h(), new a(messageLite2, annotatedCallableKind));
    }

    /* JADX INFO: renamed from: e */
    public final ReceiverParameterDescriptor m1341e() {
        DeclarationDescriptor declarationDescriptorM1315e = this.f1110a.m1315e();
        ClassDescriptor classDescriptor = declarationDescriptorM1315e instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorM1315e : null;
        if (classDescriptor != null) {
            return classDescriptor.mo5798F0();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final Annotations3 m1342f(C6540n c6540n, boolean z9) {
        return !Flags2.f18854c.mo22372d(c6540n.m20671b0()).booleanValue() ? Annotations3.f5341b.m6144b() : new DeserializedAnnotations2(this.f1110a.m1318h(), new b(z9, c6540n));
    }

    /* JADX INFO: renamed from: g */
    public final Annotations3 m1343g(MessageLite2 messageLite2, AnnotatedCallableKind annotatedCallableKind) {
        return new DeserializedAnnotations(this.f1110a.m1318h(), new c(messageLite2, annotatedCallableKind));
    }

    /* JADX INFO: renamed from: h */
    public final void m1344h(DeserializedMemberDescriptor5 deserializedMemberDescriptor5, ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List<? extends ReceiverParameterDescriptor> list, List<? extends TypeParameterDescriptor> list2, List<? extends ValueParameterDescriptor> list3, KotlinType2 kotlinType2, Modality modality, DescriptorVisibility2 descriptorVisibility2, Map<? extends CallableDescriptor.a<?>, ?> map) {
        deserializedMemberDescriptor5.mo6658l1(receiverParameterDescriptor, receiverParameterDescriptor2, list, list2, list3, kotlinType2, modality, descriptorVisibility2, map);
    }

    /* JADX INFO: renamed from: i */
    public final ClassConstructorDescriptor m1345i(C6530d proto, boolean z9) {
        Intrinsics.m19859f(proto, "proto");
        DeclarationDescriptor declarationDescriptorM1315e = this.f1110a.m1315e();
        Intrinsics.m19857d(declarationDescriptorM1315e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptorM1315e;
        int iM20328J = proto.m20328J();
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        DeserializedMemberDescriptor2 deserializedMemberDescriptor2 = new DeserializedMemberDescriptor2(classDescriptor, null, m1340d(proto, iM20328J, annotatedCallableKind), z9, CallableMemberDescriptor.a.DECLARATION, proto, this.f1110a.m1317g(), this.f1110a.m1320j(), this.f1110a.m1321k(), this.f1110a.m1314d(), null, 1024, null);
        MemberDeserializer memberDeserializerM1316f = context2.m1311b(this.f1110a, deserializedMemberDescriptor2, Collections5.m22325m(), null, null, null, null, 60, null).m1316f();
        List<C6547u> listM20331M = proto.m20331M();
        Intrinsics.m19858e(listM20331M, "getValueParameterList(...)");
        deserializedMemberDescriptor2.m6722n1(memberDeserializerM1316f.m1351o(listM20331M, proto, annotatedCallableKind), ProtoEnumFlagsUtils.m1206a(ProtoEnumFlags.f1003a, Flags2.f18855d.mo22372d(proto.m20328J())));
        deserializedMemberDescriptor2.m6769d1(classDescriptor.mo1936r());
        deserializedMemberDescriptor2.m6760T0(classDescriptor.mo1790I());
        deserializedMemberDescriptor2.mo6762V0(!Flags2.f18866o.mo22372d(proto.m20328J()).booleanValue());
        return deserializedMemberDescriptor2;
    }

    /* JADX INFO: renamed from: j */
    public final SimpleFunctionDescriptor m1346j(C6535i proto) {
        KotlinType2 kotlinType2M1225q;
        Intrinsics.m19859f(proto, "proto");
        int iM20510d0 = proto.m20526t0() ? proto.m20510d0() : m1347k(proto.m20512f0());
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        Annotations3 annotations3M1340d = m1340d(proto, iM20510d0, annotatedCallableKind);
        Annotations3 annotations3M1343g = protoTypeTableUtil.m22394g(proto) ? m1343g(proto, annotatedCallableKind) : Annotations3.f5341b.m6144b();
        DeserializedMemberDescriptor5 deserializedMemberDescriptor5 = new DeserializedMemberDescriptor5(this.f1110a.m1315e(), null, annotations3M1340d, NameResolverUtil.m1357b(this.f1110a.m1317g(), proto.m20511e0()), ProtoEnumFlagsUtils.m1207b(ProtoEnumFlags.f1003a, Flags2.f18867p.mo22372d(iM20510d0)), proto, this.f1110a.m1317g(), this.f1110a.m1320j(), Intrinsics.m19854a(DescriptorUtils2.m26264l(this.f1110a.m1315e()).m23563c(NameResolverUtil.m1357b(this.f1110a.m1317g(), proto.m20511e0())), suspendFunctionTypeUtil.f1015a) ? VersionRequirement.f18885b.m22411b() : this.f1110a.m1321k(), this.f1110a.m1314d(), null, 1024, null);
        context2 context2Var = this.f1110a;
        List<C6545s> listM20519m0 = proto.m20519m0();
        Intrinsics.m19858e(listM20519m0, "getTypeParameterList(...)");
        context2 context2VarM1311b = context2.m1311b(context2Var, deserializedMemberDescriptor5, listM20519m0, null, null, null, null, 60, null);
        C6543q c6543qM22398k = protoTypeTableUtil.m22398k(proto, this.f1110a.m1320j());
        ReceiverParameterDescriptor receiverParameterDescriptorM25283i = (c6543qM22398k == null || (kotlinType2M1225q = context2VarM1311b.m1319i().m1225q(c6543qM22398k)) == null) ? null : DescriptorFactory.m25283i(deserializedMemberDescriptor5, kotlinType2M1225q, annotations3M1343g);
        ReceiverParameterDescriptor receiverParameterDescriptorM1341e = m1341e();
        List<C6543q> listM22390c = protoTypeTableUtil.m22390c(proto, this.f1110a.m1320j());
        List<? extends ReceiverParameterDescriptor> arrayList = new ArrayList<>();
        int i9 = 0;
        for (Object obj : listM22390c) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            ReceiverParameterDescriptor receiverParameterDescriptorM1350n = m1350n((C6543q) obj, context2VarM1311b, deserializedMemberDescriptor5, i9);
            if (receiverParameterDescriptorM1350n != null) {
                arrayList.add(receiverParameterDescriptorM1350n);
            }
            i9 = i10;
        }
        List<TypeParameterDescriptor> listM1220j = context2VarM1311b.m1319i().m1220j();
        MemberDeserializer memberDeserializerM1316f = context2VarM1311b.m1316f();
        List<C6547u> listM20523q0 = proto.m20523q0();
        Intrinsics.m19858e(listM20523q0, "getValueParameterList(...)");
        List<ValueParameterDescriptor> listM1351o = memberDeserializerM1316f.m1351o(listM20523q0, proto, AnnotatedCallableKind.FUNCTION);
        KotlinType2 kotlinType2M1225q2 = context2VarM1311b.m1319i().m1225q(protoTypeTableUtil.m22400m(proto, this.f1110a.m1320j()));
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f1003a;
        m1344h(deserializedMemberDescriptor5, receiverParameterDescriptorM25283i, receiverParameterDescriptorM1341e, arrayList, listM1220j, listM1351o, kotlinType2M1225q2, protoEnumFlags.m1203b(Flags2.f18856e.mo22372d(iM20510d0)), ProtoEnumFlagsUtils.m1206a(protoEnumFlags, Flags2.f18855d.mo22372d(iM20510d0)), Maps2.m21986h());
        Boolean boolMo22372d = Flags2.f18868q.mo22372d(iM20510d0);
        Intrinsics.m19858e(boolMo22372d, "get(...)");
        deserializedMemberDescriptor5.m6768c1(boolMo22372d.booleanValue());
        Boolean boolMo22372d2 = Flags2.f18869r.mo22372d(iM20510d0);
        Intrinsics.m19858e(boolMo22372d2, "get(...)");
        deserializedMemberDescriptor5.m6766Z0(boolMo22372d2.booleanValue());
        Boolean boolMo22372d3 = Flags2.f18872u.mo22372d(iM20510d0);
        Intrinsics.m19858e(boolMo22372d3, "get(...)");
        deserializedMemberDescriptor5.m6761U0(boolMo22372d3.booleanValue());
        Boolean boolMo22372d4 = Flags2.f18870s.mo22372d(iM20510d0);
        Intrinsics.m19858e(boolMo22372d4, "get(...)");
        deserializedMemberDescriptor5.m6767b1(boolMo22372d4.booleanValue());
        Boolean boolMo22372d5 = Flags2.f18871t.mo22372d(iM20510d0);
        Intrinsics.m19858e(boolMo22372d5, "get(...)");
        deserializedMemberDescriptor5.m6771f1(boolMo22372d5.booleanValue());
        Boolean boolMo22372d6 = Flags2.f18873v.mo22372d(iM20510d0);
        Intrinsics.m19858e(boolMo22372d6, "get(...)");
        deserializedMemberDescriptor5.m6770e1(boolMo22372d6.booleanValue());
        Boolean boolMo22372d7 = Flags2.f18874w.mo22372d(iM20510d0);
        Intrinsics.m19858e(boolMo22372d7, "get(...)");
        deserializedMemberDescriptor5.m6760T0(boolMo22372d7.booleanValue());
        deserializedMemberDescriptor5.mo6762V0(!Flags2.f18875x.mo22372d(iM20510d0).booleanValue());
        Tuples<CallableDescriptor.a<?>, Object> tuplesMo1280a = this.f1110a.m1313c().m1289h().mo1280a(proto, deserializedMemberDescriptor5, this.f1110a.m1320j(), context2VarM1311b.m1319i());
        if (tuplesMo1280a != null) {
            deserializedMemberDescriptor5.m6758R0(tuplesMo1280a.m21610c(), tuplesMo1280a.m21611d());
        }
        return deserializedMemberDescriptor5;
    }

    /* JADX INFO: renamed from: k */
    public final int m1347k(int i9) {
        return (i9 & 63) + ((i9 >> 8) << 6);
    }

    /* JADX INFO: renamed from: l */
    public final PropertyDescriptor2 m1348l(C6540n proto) {
        C6540n c6540n;
        Annotations3 annotations3M6144b;
        DeserializedMemberDescriptor4 deserializedMemberDescriptor4;
        ReceiverParameterDescriptor receiverParameterDescriptorM25283i;
        Flags2.d<EnumC6537k> dVar;
        Flags2.d<EnumC6550x> dVar2;
        DeserializedMemberDescriptor4 deserializedMemberDescriptor5;
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl;
        PropertySetterDescriptorImpl propertySetterDescriptorImplM25279e;
        MemberDeserializer memberDeserializer;
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl2;
        KotlinType2 kotlinType2M1225q;
        Intrinsics.m19859f(proto, "proto");
        int iM20671b0 = proto.m20685p0() ? proto.m20671b0() : m1347k(proto.m20674e0());
        DeclarationDescriptor declarationDescriptorM1315e = this.f1110a.m1315e();
        Annotations3 annotations3M1340d = m1340d(proto, iM20671b0, AnnotatedCallableKind.PROPERTY);
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f1003a;
        Modality modalityM1203b = protoEnumFlags.m1203b(Flags2.f18856e.mo22372d(iM20671b0));
        DescriptorVisibility2 descriptorVisibility2M1206a = ProtoEnumFlagsUtils.m1206a(protoEnumFlags, Flags2.f18855d.mo22372d(iM20671b0));
        Boolean boolMo22372d = Flags2.f18876y.mo22372d(iM20671b0);
        Intrinsics.m19858e(boolMo22372d, "get(...)");
        boolean zBooleanValue = boolMo22372d.booleanValue();
        Name2 name2M1357b = NameResolverUtil.m1357b(this.f1110a.m1317g(), proto.m20673d0());
        CallableMemberDescriptor.a aVarM1207b = ProtoEnumFlagsUtils.m1207b(protoEnumFlags, Flags2.f18867p.mo22372d(iM20671b0));
        Boolean boolMo22372d2 = Flags2.f18838C.mo22372d(iM20671b0);
        Intrinsics.m19858e(boolMo22372d2, "get(...)");
        boolean zBooleanValue2 = boolMo22372d2.booleanValue();
        Boolean boolMo22372d3 = Flags2.f18837B.mo22372d(iM20671b0);
        Intrinsics.m19858e(boolMo22372d3, "get(...)");
        boolean zBooleanValue3 = boolMo22372d3.booleanValue();
        Boolean boolMo22372d4 = Flags2.f18840E.mo22372d(iM20671b0);
        Intrinsics.m19858e(boolMo22372d4, "get(...)");
        boolean zBooleanValue4 = boolMo22372d4.booleanValue();
        Boolean boolMo22372d5 = Flags2.f18841F.mo22372d(iM20671b0);
        Intrinsics.m19858e(boolMo22372d5, "get(...)");
        boolean zBooleanValue5 = boolMo22372d5.booleanValue();
        Boolean boolMo22372d6 = Flags2.f18842G.mo22372d(iM20671b0);
        Intrinsics.m19858e(boolMo22372d6, "get(...)");
        DeserializedMemberDescriptor4 deserializedMemberDescriptor6 = new DeserializedMemberDescriptor4(declarationDescriptorM1315e, null, annotations3M1340d, modalityM1203b, descriptorVisibility2M1206a, zBooleanValue, name2M1357b, aVarM1207b, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, boolMo22372d6.booleanValue(), proto, this.f1110a.m1317g(), this.f1110a.m1320j(), this.f1110a.m1321k(), this.f1110a.m1314d());
        context2 context2Var = this.f1110a;
        List<C6545s> listM20683n0 = proto.m20683n0();
        Intrinsics.m19858e(listM20683n0, "getTypeParameterList(...)");
        context2 context2VarM1311b = context2.m1311b(context2Var, deserializedMemberDescriptor6, listM20683n0, null, null, null, null, 60, null);
        Boolean boolMo22372d7 = Flags2.f18877z.mo22372d(iM20671b0);
        Intrinsics.m19858e(boolMo22372d7, "get(...)");
        boolean zBooleanValue6 = boolMo22372d7.booleanValue();
        if (zBooleanValue6 && protoTypeTableUtil.m22395h(proto)) {
            c6540n = proto;
            annotations3M6144b = m1343g(c6540n, AnnotatedCallableKind.PROPERTY_GETTER);
        } else {
            c6540n = proto;
            annotations3M6144b = Annotations3.f5341b.m6144b();
        }
        KotlinType2 kotlinType2M1225q2 = context2VarM1311b.m1319i().m1225q(protoTypeTableUtil.m22401n(c6540n, this.f1110a.m1320j()));
        List<TypeParameterDescriptor> listM1220j = context2VarM1311b.m1319i().m1220j();
        ReceiverParameterDescriptor receiverParameterDescriptorM1341e = m1341e();
        C6543q c6543qM22399l = protoTypeTableUtil.m22399l(c6540n, this.f1110a.m1320j());
        if (c6543qM22399l == null || (kotlinType2M1225q = context2VarM1311b.m1319i().m1225q(c6543qM22399l)) == null) {
            deserializedMemberDescriptor4 = deserializedMemberDescriptor6;
            receiverParameterDescriptorM25283i = null;
        } else {
            deserializedMemberDescriptor4 = deserializedMemberDescriptor6;
            receiverParameterDescriptorM25283i = DescriptorFactory.m25283i(deserializedMemberDescriptor4, kotlinType2M1225q, annotations3M6144b);
        }
        List<C6543q> listM22391d = protoTypeTableUtil.m22391d(c6540n, this.f1110a.m1320j());
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22391d, 10));
        int i9 = 0;
        for (Object obj : listM22391d) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            arrayList.add(m1350n((C6543q) obj, context2VarM1311b, deserializedMemberDescriptor4, i9));
            i9 = i10;
        }
        deserializedMemberDescriptor4.m6620Y0(kotlinType2M1225q2, listM1220j, receiverParameterDescriptorM1341e, receiverParameterDescriptorM25283i, arrayList);
        Boolean boolMo22372d8 = Flags2.f18854c.mo22372d(iM20671b0);
        Intrinsics.m19858e(boolMo22372d8, "get(...)");
        boolean zBooleanValue7 = boolMo22372d8.booleanValue();
        Flags2.d<EnumC6550x> dVar3 = Flags2.f18855d;
        EnumC6550x enumC6550xMo22372d = dVar3.mo22372d(iM20671b0);
        Flags2.d<EnumC6537k> dVar4 = Flags2.f18856e;
        int iM22371b = Flags2.m22371b(zBooleanValue7, enumC6550xMo22372d, dVar4.mo22372d(iM20671b0), false, false, false);
        if (zBooleanValue6) {
            int iM20672c0 = proto.m20686q0() ? proto.m20672c0() : iM22371b;
            Boolean boolMo22372d9 = Flags2.f18846K.mo22372d(iM20672c0);
            Intrinsics.m19858e(boolMo22372d9, "get(...)");
            boolean zBooleanValue8 = boolMo22372d9.booleanValue();
            Boolean boolMo22372d10 = Flags2.f18847L.mo22372d(iM20672c0);
            Intrinsics.m19858e(boolMo22372d10, "get(...)");
            boolean zBooleanValue9 = boolMo22372d10.booleanValue();
            Boolean boolMo22372d11 = Flags2.f18848M.mo22372d(iM20672c0);
            Intrinsics.m19858e(boolMo22372d11, "get(...)");
            boolean zBooleanValue10 = boolMo22372d11.booleanValue();
            Annotations3 annotations3M1340d2 = m1340d(c6540n, iM20672c0, AnnotatedCallableKind.PROPERTY_GETTER);
            if (zBooleanValue8) {
                ProtoEnumFlags protoEnumFlags2 = ProtoEnumFlags.f1003a;
                dVar = dVar4;
                deserializedMemberDescriptor5 = deserializedMemberDescriptor4;
                dVar2 = dVar3;
                propertyGetterDescriptorImpl2 = new PropertyGetterDescriptorImpl(deserializedMemberDescriptor4, annotations3M1340d2, protoEnumFlags2.m1203b(dVar4.mo22372d(iM20672c0)), ProtoEnumFlagsUtils.m1206a(protoEnumFlags2, dVar3.mo22372d(iM20672c0)), !zBooleanValue8, zBooleanValue9, zBooleanValue10, deserializedMemberDescriptor4.mo3439j(), null, SourceElement.f5097a);
            } else {
                dVar = dVar4;
                dVar2 = dVar3;
                deserializedMemberDescriptor5 = deserializedMemberDescriptor4;
                PropertyGetterDescriptorImpl propertyGetterDescriptorImplM25278d = DescriptorFactory.m25278d(deserializedMemberDescriptor5, annotations3M1340d2);
                Intrinsics.m19856c(propertyGetterDescriptorImplM25278d);
                propertyGetterDescriptorImpl2 = propertyGetterDescriptorImplM25278d;
            }
            propertyGetterDescriptorImpl2.m6647N0(deserializedMemberDescriptor5.getReturnType());
            propertyGetterDescriptorImpl = propertyGetterDescriptorImpl2;
        } else {
            context2VarM1311b = context2VarM1311b;
            dVar = dVar4;
            dVar2 = dVar3;
            deserializedMemberDescriptor5 = deserializedMemberDescriptor4;
            c6540n = c6540n;
            propertyGetterDescriptorImpl = null;
        }
        Boolean boolMo22372d12 = Flags2.f18836A.mo22372d(iM20671b0);
        Intrinsics.m19858e(boolMo22372d12, "get(...)");
        if (boolMo22372d12.booleanValue()) {
            if (proto.m20693x0()) {
                iM22371b = proto.m20679j0();
            }
            int i11 = iM22371b;
            Boolean boolMo22372d13 = Flags2.f18846K.mo22372d(i11);
            Intrinsics.m19858e(boolMo22372d13, "get(...)");
            boolean zBooleanValue11 = boolMo22372d13.booleanValue();
            Boolean boolMo22372d14 = Flags2.f18847L.mo22372d(i11);
            Intrinsics.m19858e(boolMo22372d14, "get(...)");
            boolean zBooleanValue12 = boolMo22372d14.booleanValue();
            Boolean boolMo22372d15 = Flags2.f18848M.mo22372d(i11);
            Intrinsics.m19858e(boolMo22372d15, "get(...)");
            boolean zBooleanValue13 = boolMo22372d15.booleanValue();
            AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.PROPERTY_SETTER;
            Annotations3 annotations3M1340d3 = m1340d(c6540n, i11, annotatedCallableKind);
            if (zBooleanValue11) {
                ProtoEnumFlags protoEnumFlags3 = ProtoEnumFlags.f1003a;
                PropertySetterDescriptorImpl propertySetterDescriptorImpl = new PropertySetterDescriptorImpl(deserializedMemberDescriptor5, annotations3M1340d3, protoEnumFlags3.m1203b(dVar.mo22372d(i11)), ProtoEnumFlagsUtils.m1206a(protoEnumFlags3, dVar2.mo22372d(i11)), !zBooleanValue11, zBooleanValue12, zBooleanValue13, deserializedMemberDescriptor5.mo3439j(), null, SourceElement.f5097a);
                propertySetterDescriptorImpl.m6651O0((ValueParameterDescriptor) _Collections.m21887M0(context2.m1311b(context2VarM1311b, propertySetterDescriptorImpl, Collections5.m22325m(), null, null, null, null, 60, null).m1316f().m1351o(CollectionsJVM.m22317e(proto.m20680k0()), c6540n, annotatedCallableKind)));
                propertySetterDescriptorImplM25279e = propertySetterDescriptorImpl;
            } else {
                propertySetterDescriptorImplM25279e = DescriptorFactory.m25279e(deserializedMemberDescriptor5, annotations3M1340d3, Annotations3.f5341b.m6144b());
                Intrinsics.m19856c(propertySetterDescriptorImplM25279e);
            }
        } else {
            propertySetterDescriptorImplM25279e = null;
        }
        Boolean boolMo22372d16 = Flags2.f18839D.mo22372d(iM20671b0);
        Intrinsics.m19858e(boolMo22372d16, "get(...)");
        if (boolMo22372d16.booleanValue()) {
            memberDeserializer = this;
            deserializedMemberDescriptor5.m6692I0(memberDeserializer.new d(c6540n, deserializedMemberDescriptor5));
        } else {
            memberDeserializer = this;
        }
        DeclarationDescriptor declarationDescriptorM1315e2 = memberDeserializer.f1110a.m1315e();
        ClassDescriptor classDescriptor = declarationDescriptorM1315e2 instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorM1315e2 : null;
        if ((classDescriptor != null ? classDescriptor.mo1812j() : null) == ClassKind.ANNOTATION_CLASS) {
            deserializedMemberDescriptor5.m6692I0(memberDeserializer.new e(c6540n, deserializedMemberDescriptor5));
        }
        deserializedMemberDescriptor5.m6615S0(propertyGetterDescriptorImpl, propertySetterDescriptorImplM25279e, new FieldDescriptorImpl(memberDeserializer.m1342f(c6540n, false), deserializedMemberDescriptor5), new FieldDescriptorImpl(memberDeserializer.m1342f(c6540n, true), deserializedMemberDescriptor5));
        return deserializedMemberDescriptor5;
    }

    /* JADX INFO: renamed from: m */
    public final TypeAliasDescriptor m1349m(C6544r proto) {
        Intrinsics.m19859f(proto, "proto");
        Annotations3.a aVar = Annotations3.f5341b;
        List<C6528b> listM20917Q = proto.m20917Q();
        Intrinsics.m19858e(listM20917Q, "getAnnotationList(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM20917Q, 10));
        for (C6528b c6528b : listM20917Q) {
            AnnotationDeserializer annotationDeserializer = this.f1111b;
            Intrinsics.m19856c(c6528b);
            arrayList.add(annotationDeserializer.m1259a(c6528b, this.f1110a.m1317g()));
        }
        DeserializedMemberDescriptor6 deserializedMemberDescriptor6 = new DeserializedMemberDescriptor6(this.f1110a.m1318h(), this.f1110a.m1315e(), aVar.m6143a(arrayList), NameResolverUtil.m1357b(this.f1110a.m1317g(), proto.m20922X()), ProtoEnumFlagsUtils.m1206a(ProtoEnumFlags.f1003a, Flags2.f18855d.mo22372d(proto.m20921V())), proto, this.f1110a.m1317g(), this.f1110a.m1320j(), this.f1110a.m1321k(), this.f1110a.m1314d());
        context2 context2Var = this.f1110a;
        List<C6545s> listM20925a0 = proto.m20925a0();
        Intrinsics.m19858e(listM20925a0, "getTypeParameterList(...)");
        context2 context2VarM1311b = context2.m1311b(context2Var, deserializedMemberDescriptor6, listM20925a0, null, null, null, null, 60, null);
        deserializedMemberDescriptor6.m1930N0(context2VarM1311b.m1319i().m1220j(), context2VarM1311b.m1319i().m1222l(protoTypeTableUtil.m22405r(proto, this.f1110a.m1320j()), false), context2VarM1311b.m1319i().m1222l(protoTypeTableUtil.m22392e(proto, this.f1110a.m1320j()), false));
        return deserializedMemberDescriptor6;
    }

    /* JADX INFO: renamed from: n */
    public final ReceiverParameterDescriptor m1350n(C6543q c6543q, context2 context2Var, CallableDescriptor callableDescriptor, int i9) {
        return DescriptorFactory.m25276b(callableDescriptor, context2Var.m1319i().m1225q(c6543q), null, Annotations3.f5341b.m6144b(), i9);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0084  */
    /* JADX INFO: renamed from: o */
    public final List<ValueParameterDescriptor> m1351o(List<C6547u> list, MessageLite2 messageLite2, AnnotatedCallableKind annotatedCallableKind) {
        Annotations3 annotations3M6144b;
        DeclarationDescriptor declarationDescriptorM1315e = this.f1110a.m1315e();
        Intrinsics.m19857d(declarationDescriptorM1315e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        CallableDescriptor callableDescriptor = (CallableDescriptor) declarationDescriptorM1315e;
        DeclarationDescriptor declarationDescriptorMo1806b = callableDescriptor.mo1806b();
        Intrinsics.m19858e(declarationDescriptorMo1806b, "getContainingDeclaration(...)");
        ProtoContainer protoContainerM1339c = m1339c(declarationDescriptorMo1806b);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
        int i9 = 0;
        for (Object obj : list) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            C6547u c6547u = (C6547u) obj;
            int iM21040K = c6547u.m21046Q() ? c6547u.m21040K() : 0;
            if (protoContainerM1339c != null) {
                Boolean boolMo22372d = Flags2.f18854c.mo22372d(iM21040K);
                Intrinsics.m19858e(boolMo22372d, "get(...)");
                if (boolMo22372d.booleanValue()) {
                    annotations3M6144b = new DeserializedAnnotations2(this.f1110a.m1318h(), new f(protoContainerM1339c, messageLite2, annotatedCallableKind, i9, c6547u));
                } else {
                    annotations3M6144b = Annotations3.f5341b.m6144b();
                }
            } else {
                annotations3M6144b = Annotations3.f5341b.m6144b();
            }
            Name2 name2M1357b = NameResolverUtil.m1357b(this.f1110a.m1317g(), c6547u.m21041L());
            KotlinType2 kotlinType2M1225q = this.f1110a.m1319i().m1225q(protoTypeTableUtil.m22404q(c6547u, this.f1110a.m1320j()));
            Boolean boolMo22372d2 = Flags2.f18843H.mo22372d(iM21040K);
            Intrinsics.m19858e(boolMo22372d2, "get(...)");
            boolean zBooleanValue = boolMo22372d2.booleanValue();
            Boolean boolMo22372d3 = Flags2.f18844I.mo22372d(iM21040K);
            Intrinsics.m19858e(boolMo22372d3, "get(...)");
            boolean zBooleanValue2 = boolMo22372d3.booleanValue();
            Boolean boolMo22372d4 = Flags2.f18845J.mo22372d(iM21040K);
            Intrinsics.m19858e(boolMo22372d4, "get(...)");
            boolean zBooleanValue3 = boolMo22372d4.booleanValue();
            C6543q c6543qM22407t = protoTypeTableUtil.m22407t(c6547u, this.f1110a.m1320j());
            KotlinType2 kotlinType2M1225q2 = c6543qM22407t != null ? this.f1110a.m1319i().m1225q(c6543qM22407t) : null;
            SourceElement NO_SOURCE = SourceElement.f5097a;
            Intrinsics.m19858e(NO_SOURCE, "NO_SOURCE");
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new ValueParameterDescriptorImpl(callableDescriptor, null, i9, annotations3M6144b, name2M1357b, kotlinType2M1225q, zBooleanValue, zBooleanValue2, zBooleanValue3, kotlinType2M1225q2, NO_SOURCE));
            arrayList = arrayList2;
            i9 = i10;
        }
        return _Collections.m21902Z0(arrayList);
    }
}
