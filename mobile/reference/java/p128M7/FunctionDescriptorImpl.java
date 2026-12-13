package p128M7;

import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p009A8.DescriptorSubstitutor;
import p009A8.KotlinType2;
import p009A8.TypeSubstitution3;
import p009A8.TypeSubstitutor;
import p009A8.Variance;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.FunctionDescriptor;
import p098J7.Modality;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SourceElement;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p098J7.VariableDescriptor;
import p108K7.Annotations3;
import p108K7.Annotations4;
import p109K8.SmartList;
import p334f7._Collections;
import p368i8.Name2;
import p412m8.DescriptorFactory;
import p488t7.InterfaceC10177a;
import p500u8.ExtensionReceiver;
import p500u8.ImplicitReceiver;

/* JADX INFO: renamed from: M7.p, reason: use source file name */
/* JADX INFO: compiled from: FunctionDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class FunctionDescriptorImpl extends DeclarationDescriptorNonRootImpl implements FunctionDescriptor {

    /* JADX INFO: renamed from: A */
    public boolean f6960A;

    /* JADX INFO: renamed from: B */
    public boolean f6961B;

    /* JADX INFO: renamed from: C */
    public boolean f6962C;

    /* JADX INFO: renamed from: D */
    public boolean f6963D;

    /* JADX INFO: renamed from: E */
    public boolean f6964E;

    /* JADX INFO: renamed from: F */
    public Collection<? extends FunctionDescriptor> f6965F;

    /* JADX INFO: renamed from: G */
    public volatile InterfaceC10177a<Collection<FunctionDescriptor>> f6966G;

    /* JADX INFO: renamed from: H */
    public final FunctionDescriptor f6967H;

    /* JADX INFO: renamed from: I */
    public final CallableMemberDescriptor.a f6968I;

    /* JADX INFO: renamed from: J */
    public FunctionDescriptor f6969J;

    /* JADX INFO: renamed from: K */
    public Map<CallableDescriptor.a<?>, Object> f6970K;

    /* JADX INFO: renamed from: l */
    public List<TypeParameterDescriptor> f6971l;

    /* JADX INFO: renamed from: m */
    public List<ValueParameterDescriptor> f6972m;

    /* JADX INFO: renamed from: n */
    public KotlinType2 f6973n;

    /* JADX INFO: renamed from: o */
    public List<ReceiverParameterDescriptor> f6974o;

    /* JADX INFO: renamed from: p */
    public ReceiverParameterDescriptor f6975p;

    /* JADX INFO: renamed from: q */
    public ReceiverParameterDescriptor f6976q;

    /* JADX INFO: renamed from: r */
    public Modality f6977r;

    /* JADX INFO: renamed from: s */
    public DescriptorVisibility2 f6978s;

    /* JADX INFO: renamed from: t */
    public boolean f6979t;

    /* JADX INFO: renamed from: u */
    public boolean f6980u;

    /* JADX INFO: renamed from: v */
    public boolean f6981v;

    /* JADX INFO: renamed from: w */
    public boolean f6982w;

    /* JADX INFO: renamed from: x */
    public boolean f6983x;

    /* JADX INFO: renamed from: y */
    public boolean f6984y;

    /* JADX INFO: renamed from: z */
    public boolean f6985z;

    /* JADX INFO: renamed from: M7.p$a */
    /* JADX INFO: compiled from: FunctionDescriptorImpl.java */
    public class a implements InterfaceC10177a<Collection<FunctionDescriptor>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TypeSubstitutor f6986e;

        public a(TypeSubstitutor typeSubstitutor) {
            this.f6986e = typeSubstitutor;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<FunctionDescriptor> invoke() {
            SmartList smartList = new SmartList();
            Iterator<? extends FunctionDescriptor> it = FunctionDescriptorImpl.this.mo1441e().iterator();
            while (it.hasNext()) {
                smartList.add(it.next().mo1395c(this.f6986e));
            }
            return smartList;
        }
    }

    /* JADX INFO: renamed from: M7.p$b */
    /* JADX INFO: compiled from: FunctionDescriptorImpl.java */
    public static class b implements InterfaceC10177a<List<VariableDescriptor>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List f6988e;

        public b(List list) {
            this.f6988e = list;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<VariableDescriptor> invoke() {
            return this.f6988e;
        }
    }

    /* JADX INFO: renamed from: M7.p$c */
    /* JADX INFO: compiled from: FunctionDescriptorImpl.java */
    public class c implements FunctionDescriptor.a<FunctionDescriptor> {

        /* JADX INFO: renamed from: a */
        public TypeSubstitution3 f6989a;

        /* JADX INFO: renamed from: b */
        public DeclarationDescriptor f6990b;

        /* JADX INFO: renamed from: c */
        public Modality f6991c;

        /* JADX INFO: renamed from: d */
        public DescriptorVisibility2 f6992d;

        /* JADX INFO: renamed from: e */
        public FunctionDescriptor f6993e;

        /* JADX INFO: renamed from: f */
        public CallableMemberDescriptor.a f6994f;

        /* JADX INFO: renamed from: g */
        public List<ValueParameterDescriptor> f6995g;

        /* JADX INFO: renamed from: h */
        public List<ReceiverParameterDescriptor> f6996h;

        /* JADX INFO: renamed from: i */
        public ReceiverParameterDescriptor f6997i;

        /* JADX INFO: renamed from: j */
        public ReceiverParameterDescriptor f6998j;

        /* JADX INFO: renamed from: k */
        public KotlinType2 f6999k;

        /* JADX INFO: renamed from: l */
        public Name2 f7000l;

        /* JADX INFO: renamed from: m */
        public boolean f7001m;

        /* JADX INFO: renamed from: n */
        public boolean f7002n;

        /* JADX INFO: renamed from: o */
        public boolean f7003o;

        /* JADX INFO: renamed from: p */
        public boolean f7004p;

        /* JADX INFO: renamed from: q */
        public boolean f7005q;

        /* JADX INFO: renamed from: r */
        public List<TypeParameterDescriptor> f7006r;

        /* JADX INFO: renamed from: s */
        public Annotations3 f7007s;

        /* JADX INFO: renamed from: t */
        public boolean f7008t;

        /* JADX INFO: renamed from: u */
        public Map<CallableDescriptor.a<?>, Object> f7009u;

        /* JADX INFO: renamed from: v */
        public Boolean f7010v;

        /* JADX INFO: renamed from: w */
        public boolean f7011w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ FunctionDescriptorImpl f7012x;

        public c(FunctionDescriptorImpl functionDescriptorImpl, TypeSubstitution3 typeSubstitution3, DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, CallableMemberDescriptor.a aVar, List<ValueParameterDescriptor> list, List<ReceiverParameterDescriptor> list2, ReceiverParameterDescriptor receiverParameterDescriptor, KotlinType2 kotlinType2, Name2 name2) {
            if (typeSubstitution3 == null) {
                m8084u(0);
            }
            if (declarationDescriptor == null) {
                m8084u(1);
            }
            if (modality == null) {
                m8084u(2);
            }
            if (descriptorVisibility2 == null) {
                m8084u(3);
            }
            if (aVar == null) {
                m8084u(4);
            }
            if (list == null) {
                m8084u(5);
            }
            if (list2 == null) {
                m8084u(6);
            }
            if (kotlinType2 == null) {
                m8084u(7);
            }
            this.f7012x = functionDescriptorImpl;
            this.f6993e = null;
            this.f6998j = functionDescriptorImpl.f6976q;
            this.f7001m = true;
            this.f7002n = false;
            this.f7003o = false;
            this.f7004p = false;
            this.f7005q = functionDescriptorImpl.mo6994q0();
            this.f7006r = null;
            this.f7007s = null;
            this.f7008t = functionDescriptorImpl.mo6995w0();
            this.f7009u = new LinkedHashMap();
            this.f7010v = null;
            this.f7011w = false;
            this.f6989a = typeSubstitution3;
            this.f6990b = declarationDescriptor;
            this.f6991c = modality;
            this.f6992d = descriptorVisibility2;
            this.f6994f = aVar;
            this.f6995g = list;
            this.f6996h = list2;
            this.f6997i = receiverParameterDescriptor;
            this.f6999k = kotlinType2;
            this.f7000l = name2;
        }

        /* JADX INFO: renamed from: u */
        public static /* synthetic */ void m8084u(int i10) {
            String str;
            int i11;
            switch (i10) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
            switch (i10) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    i11 = 2;
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    i11 = 3;
                    break;
            }
            Object[] objArr = new Object[i11];
            switch (i10) {
                case 1:
                    objArr[0] = "newOwner";
                    break;
                case 2:
                    objArr[0] = "newModality";
                    break;
                case 3:
                    objArr[0] = "newVisibility";
                    break;
                case 4:
                case 14:
                    objArr[0] = "kind";
                    break;
                case 5:
                    objArr[0] = "newValueParameterDescriptors";
                    break;
                case 6:
                    objArr[0] = "newContextReceiverParameters";
                    break;
                case 7:
                    objArr[0] = "newReturnType";
                    break;
                case 8:
                    objArr[0] = "owner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 10:
                    objArr[0] = "modality";
                    break;
                case 12:
                    objArr[0] = "visibility";
                    break;
                case 17:
                    objArr[0] = Action.NAME_ATTRIBUTE;
                    break;
                case 19:
                case 21:
                    objArr[0] = "parameters";
                    break;
                case 23:
                    objArr[0] = "type";
                    break;
                case 25:
                    objArr[0] = "contextReceiverParameters";
                    break;
                case 35:
                    objArr[0] = "additionalAnnotations";
                    break;
                case 37:
                default:
                    objArr[0] = "substitution";
                    break;
                case 39:
                    objArr[0] = "userDataKey";
                    break;
            }
            switch (i10) {
                case 9:
                    objArr[1] = "setOwner";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 11:
                    objArr[1] = "setModality";
                    break;
                case 13:
                    objArr[1] = "setVisibility";
                    break;
                case 15:
                    objArr[1] = "setKind";
                    break;
                case 16:
                    objArr[1] = "setCopyOverrides";
                    break;
                case 18:
                    objArr[1] = "setName";
                    break;
                case 20:
                    objArr[1] = "setValueParameters";
                    break;
                case 22:
                    objArr[1] = "setTypeParameters";
                    break;
                case 24:
                    objArr[1] = "setReturnType";
                    break;
                case 26:
                    objArr[1] = "setContextReceiverParameters";
                    break;
                case 27:
                    objArr[1] = "setExtensionReceiverParameter";
                    break;
                case 28:
                    objArr[1] = "setDispatchReceiverParameter";
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    objArr[1] = "setOriginal";
                    break;
                case 30:
                    objArr[1] = "setSignatureChange";
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    objArr[1] = "setPreserveSourceElement";
                    break;
                case 32:
                    objArr[1] = "setDropOriginalInContainingParts";
                    break;
                case 33:
                    objArr[1] = "setHiddenToOvercomeSignatureClash";
                    break;
                case 34:
                    objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                    break;
                case 36:
                    objArr[1] = "setAdditionalAnnotations";
                    break;
                case 38:
                    objArr[1] = "setSubstitution";
                    break;
                case 40:
                    objArr[1] = "putUserData";
                    break;
                case 41:
                    objArr[1] = "getSubstitution";
                    break;
                case 42:
                    objArr[1] = "setJustForTypeSubstitution";
                    break;
            }
            switch (i10) {
                case 8:
                    objArr[2] = "setOwner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    break;
                case 10:
                    objArr[2] = "setModality";
                    break;
                case 12:
                    objArr[2] = "setVisibility";
                    break;
                case 14:
                    objArr[2] = "setKind";
                    break;
                case 17:
                    objArr[2] = "setName";
                    break;
                case 19:
                    objArr[2] = "setValueParameters";
                    break;
                case 21:
                    objArr[2] = "setTypeParameters";
                    break;
                case 23:
                    objArr[2] = "setReturnType";
                    break;
                case 25:
                    objArr[2] = "setContextReceiverParameters";
                    break;
                case 35:
                    objArr[2] = "setAdditionalAnnotations";
                    break;
                case 37:
                    objArr[2] = "setSubstitution";
                    break;
                case 39:
                    objArr[2] = "putUserData";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            switch (i10) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    throw new IllegalStateException(str2);
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    throw new IllegalArgumentException(str2);
            }
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public c mo1416n(Annotations3 annotations3) {
            if (annotations3 == null) {
                m8084u(35);
            }
            this.f7007s = annotations3;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public c mo1411i(boolean z9) {
            this.f7001m = z9;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public c mo1406d(ReceiverParameterDescriptor receiverParameterDescriptor) {
            this.f6998j = receiverParameterDescriptor;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public c mo1403a() {
            this.f7004p = true;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public c mo1415m(ReceiverParameterDescriptor receiverParameterDescriptor) {
            this.f6997i = receiverParameterDescriptor;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public c m8095G(boolean z9) {
            this.f7010v = Boolean.valueOf(z9);
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public c mo1410h() {
            this.f7008t = true;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public c mo1417o() {
            this.f7005q = true;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public c m8098J(boolean z9) {
            this.f7011w = z9;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public c mo1409g(CallableMemberDescriptor.a aVar) {
            if (aVar == null) {
                m8084u(14);
            }
            this.f6994f = aVar;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public c mo1419q(Modality modality) {
            if (modality == null) {
                m8084u(10);
            }
            this.f6991c = modality;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public c mo1418p(Name2 name2) {
            if (name2 == null) {
                m8084u(17);
            }
            this.f7000l = name2;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public c mo1420r(CallableMemberDescriptor callableMemberDescriptor) {
            this.f6993e = (FunctionDescriptor) callableMemberDescriptor;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public c mo1412j(DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor == null) {
                m8084u(8);
            }
            this.f6990b = declarationDescriptor;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public c mo1407e() {
            this.f7003o = true;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public c mo1421s(KotlinType2 kotlinType2) {
            if (kotlinType2 == null) {
                m8084u(23);
            }
            this.f6999k = kotlinType2;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public c mo1422t() {
            this.f7002n = true;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public c mo1404b(TypeSubstitution3 typeSubstitution3) {
            if (typeSubstitution3 == null) {
                m8084u(37);
            }
            this.f6989a = typeSubstitution3;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public c mo1414l(List<TypeParameterDescriptor> list) {
            if (list == null) {
                m8084u(21);
            }
            this.f7006r = list;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public c mo1405c(List<ValueParameterDescriptor> list) {
            if (list == null) {
                m8084u(19);
            }
            this.f6995g = list;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public c mo1413k(DescriptorVisibility2 descriptorVisibility2) {
            if (descriptorVisibility2 == null) {
                m8084u(12);
            }
            this.f6992d = descriptorVisibility2;
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        public FunctionDescriptor build() {
            return this.f7012x.mo4446J0(this);
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: f */
        public <V> FunctionDescriptor.a<FunctionDescriptor> mo1408f(CallableDescriptor.a<V> aVar, V v10) {
            if (aVar == null) {
                m8084u(39);
            }
            this.f7009u.put(aVar, v10);
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionDescriptorImpl(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, Annotations3 annotations3, Name2 name2, CallableMemberDescriptor.a aVar, SourceElement sourceElement) {
        super(declarationDescriptor, annotations3, name2, sourceElement);
        if (declarationDescriptor == null) {
            m8057G(0);
        }
        if (annotations3 == null) {
            m8057G(1);
        }
        if (name2 == null) {
            m8057G(2);
        }
        if (aVar == null) {
            m8057G(3);
        }
        if (sourceElement == null) {
            m8057G(4);
        }
        this.f6978s = DescriptorVisibilities.f5893i;
        this.f6979t = false;
        this.f6980u = false;
        this.f6981v = false;
        this.f6982w = false;
        this.f6983x = false;
        this.f6984y = false;
        this.f6985z = false;
        this.f6960A = false;
        this.f6961B = false;
        this.f6962C = false;
        this.f6963D = true;
        this.f6964E = false;
        this.f6965F = null;
        this.f6966G = null;
        this.f6969J = null;
        this.f6970K = null;
        this.f6967H = functionDescriptor == null ? this : functionDescriptor;
        this.f6968I = aVar;
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m8057G(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i11 = 2;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case 5:
                objArr[0] = "contextReceiverParameters";
                break;
            case 6:
                objArr[0] = "typeParameters";
                break;
            case 7:
            case 28:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case 10:
                objArr[0] = "visibility";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 9:
                objArr[1] = "initialize";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case 10:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                throw new IllegalStateException(str2);
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: L0 */
    public static List<ValueParameterDescriptor> m8059L0(FunctionDescriptor functionDescriptor, List<ValueParameterDescriptor> list, TypeSubstitutor typeSubstitutor) {
        if (list == null) {
            m8057G(28);
        }
        if (typeSubstitutor == null) {
            m8057G(29);
        }
        return m8060M0(functionDescriptor, list, typeSubstitutor, false, false, null);
    }

    /* JADX INFO: renamed from: M0 */
    public static List<ValueParameterDescriptor> m8060M0(FunctionDescriptor functionDescriptor, List<ValueParameterDescriptor> list, TypeSubstitutor typeSubstitutor, boolean z9, boolean z10, boolean[] zArr) {
        if (list == null) {
            m8057G(30);
        }
        if (typeSubstitutor == null) {
            m8057G(31);
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (ValueParameterDescriptor valueParameterDescriptor : list) {
            KotlinType2 type = valueParameterDescriptor.getType();
            Variance variance = Variance.IN_VARIANCE;
            KotlinType2 kotlinType2M549p = typeSubstitutor.m549p(type, variance);
            KotlinType2 kotlinType2Mo6935d0 = valueParameterDescriptor.mo6935d0();
            KotlinType2 kotlinType2M549p2 = kotlinType2Mo6935d0 == null ? null : typeSubstitutor.m549p(kotlinType2Mo6935d0, variance);
            if (kotlinType2M549p == null) {
                return null;
            }
            if ((kotlinType2M549p != valueParameterDescriptor.getType() || kotlinType2Mo6935d0 != kotlinType2M549p2) && zArr != null) {
                zArr[0] = true;
            }
            arrayList.add(ValueParameterDescriptorImpl.m7987H0(functionDescriptor, z9 ? null : valueParameterDescriptor, valueParameterDescriptor.mo6936f(), valueParameterDescriptor.getAnnotations(), valueParameterDescriptor.getName(), kotlinType2M549p, valueParameterDescriptor.mo6937m0(), valueParameterDescriptor.mo6934W(), valueParameterDescriptor.mo6933U(), kotlinType2M549p2, z10 ? valueParameterDescriptor.getSource() : SourceElement.f5860a, valueParameterDescriptor instanceof ValueParameterDescriptorImpl.b ? new b(((ValueParameterDescriptorImpl.b) valueParameterDescriptor).m7991K0()) : null));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a1 */
    private void m8061a1(FunctionDescriptor functionDescriptor) {
        this.f6969J = functionDescriptor;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: E */
    public boolean mo1435E() {
        return this.f6964E;
    }

    @Override // p098J7.CallableMemberDescriptor
    /* JADX INFO: renamed from: H0 */
    public FunctionDescriptor mo1397H0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, CallableMemberDescriptor.a aVar, boolean z9) {
        FunctionDescriptor functionDescriptorBuild = mo1401s().mo1412j(declarationDescriptor).mo1419q(modality).mo1413k(descriptorVisibility2).mo1409g(aVar).mo1411i(z9).build();
        if (functionDescriptorBuild == null) {
            m8057G(26);
        }
        return functionDescriptorBuild;
    }

    /* JADX INFO: renamed from: I0 */
    public abstract FunctionDescriptorImpl mo1398I0(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a aVar, Name2 name2, Annotations3 annotations3, SourceElement sourceElement);

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: J */
    public boolean mo1436J() {
        return this.f6984y;
    }

    /* JADX INFO: renamed from: J0 */
    public FunctionDescriptor mo4446J0(c cVar) {
        ReceiverParameterDescriptorImpl receiverParameterDescriptorImpl;
        ReceiverParameterDescriptor receiverParameterDescriptor;
        KotlinType2 kotlinType2M549p;
        if (cVar == null) {
            m8057G(25);
        }
        boolean[] zArr = new boolean[1];
        Annotations3 annotations3M7222a = cVar.f7007s != null ? Annotations4.m7222a(getAnnotations(), cVar.f7007s) : getAnnotations();
        DeclarationDescriptor declarationDescriptor = cVar.f6990b;
        FunctionDescriptor functionDescriptor = cVar.f6993e;
        FunctionDescriptorImpl functionDescriptorImplMo1398I0 = mo1398I0(declarationDescriptor, functionDescriptor, cVar.f6994f, cVar.f7000l, annotations3M7222a, m8062K0(cVar.f7003o, functionDescriptor));
        List<TypeParameterDescriptor> typeParameters = cVar.f7006r == null ? getTypeParameters() : cVar.f7006r;
        zArr[0] = zArr[0] | (!typeParameters.isEmpty());
        ArrayList arrayList = new ArrayList(typeParameters.size());
        TypeSubstitutor typeSubstitutorM568c = DescriptorSubstitutor.m568c(typeParameters, cVar.f6989a, functionDescriptorImplMo1398I0, arrayList, zArr);
        if (typeSubstitutorM568c == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!cVar.f6996h.isEmpty()) {
            int i10 = 0;
            for (ReceiverParameterDescriptor receiverParameterDescriptor2 : cVar.f6996h) {
                KotlinType2 kotlinType2M549p2 = typeSubstitutorM568c.m549p(receiverParameterDescriptor2.getType(), Variance.IN_VARIANCE);
                if (kotlinType2M549p2 == null) {
                    return null;
                }
                int i11 = i10 + 1;
                arrayList2.add(DescriptorFactory.m35149b(functionDescriptorImplMo1398I0, kotlinType2M549p2, ((ImplicitReceiver) receiverParameterDescriptor2.getValue()).mo38470a(), receiverParameterDescriptor2.getAnnotations(), i10));
                zArr[0] = zArr[0] | (kotlinType2M549p2 != receiverParameterDescriptor2.getType());
                i10 = i11;
            }
        }
        ReceiverParameterDescriptor receiverParameterDescriptor3 = cVar.f6997i;
        if (receiverParameterDescriptor3 != null) {
            KotlinType2 kotlinType2M549p3 = typeSubstitutorM568c.m549p(receiverParameterDescriptor3.getType(), Variance.IN_VARIANCE);
            if (kotlinType2M549p3 == null) {
                return null;
            }
            ReceiverParameterDescriptorImpl receiverParameterDescriptorImpl2 = new ReceiverParameterDescriptorImpl(functionDescriptorImplMo1398I0, new ExtensionReceiver(functionDescriptorImplMo1398I0, kotlinType2M549p3, cVar.f6997i.getValue()), cVar.f6997i.getAnnotations());
            zArr[0] = (kotlinType2M549p3 != cVar.f6997i.getType()) | zArr[0];
            receiverParameterDescriptorImpl = receiverParameterDescriptorImpl2;
        } else {
            receiverParameterDescriptorImpl = null;
        }
        ReceiverParameterDescriptor receiverParameterDescriptor4 = cVar.f6998j;
        if (receiverParameterDescriptor4 != null) {
            ReceiverParameterDescriptor receiverParameterDescriptorMo1395c = receiverParameterDescriptor4.mo1395c(typeSubstitutorM568c);
            if (receiverParameterDescriptorMo1395c == null) {
                return null;
            }
            zArr[0] = zArr[0] | (receiverParameterDescriptorMo1395c != cVar.f6998j);
            receiverParameterDescriptor = receiverParameterDescriptorMo1395c;
        } else {
            receiverParameterDescriptor = null;
        }
        List<ValueParameterDescriptor> listM8060M0 = m8060M0(functionDescriptorImplMo1398I0, cVar.f6995g, typeSubstitutorM568c, cVar.f7004p, cVar.f7003o, zArr);
        if (listM8060M0 == null || (kotlinType2M549p = typeSubstitutorM568c.m549p(cVar.f6999k, Variance.OUT_VARIANCE)) == null) {
            return null;
        }
        boolean z9 = zArr[0] | (kotlinType2M549p != cVar.f6999k);
        zArr[0] = z9;
        if (!z9 && cVar.f7011w) {
            return this;
        }
        functionDescriptorImplMo1398I0.mo7957O0(receiverParameterDescriptorImpl, receiverParameterDescriptor, arrayList2, arrayList, listM8060M0, kotlinType2M549p, cVar.f6991c, cVar.f6992d);
        functionDescriptorImplMo1398I0.m8076c1(this.f6979t);
        functionDescriptorImplMo1398I0.m8074Z0(this.f6980u);
        functionDescriptorImplMo1398I0.m8069U0(this.f6981v);
        functionDescriptorImplMo1398I0.m8075b1(this.f6982w);
        functionDescriptorImplMo1398I0.m8079f1(this.f6983x);
        functionDescriptorImplMo1398I0.m8078e1(this.f6962C);
        functionDescriptorImplMo1398I0.m8068T0(this.f6984y);
        functionDescriptorImplMo1398I0.m8067S0(this.f6985z);
        functionDescriptorImplMo1398I0.mo8070V0(this.f6963D);
        functionDescriptorImplMo1398I0.m8073Y0(cVar.f7005q);
        functionDescriptorImplMo1398I0.m8072X0(cVar.f7008t);
        functionDescriptorImplMo1398I0.mo8071W0(cVar.f7010v != null ? cVar.f7010v.booleanValue() : this.f6964E);
        if (!cVar.f7009u.isEmpty() || this.f6970K != null) {
            Map<CallableDescriptor.a<?>, Object> map = cVar.f7009u;
            Map<CallableDescriptor.a<?>, Object> map2 = this.f6970K;
            if (map2 != null) {
                for (Map.Entry<CallableDescriptor.a<?>, Object> entry : map2.entrySet()) {
                    if (!map.containsKey(entry.getKey())) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (map.size() == 1) {
                functionDescriptorImplMo1398I0.f6970K = Collections.singletonMap(map.keySet().iterator().next(), map.values().iterator().next());
            } else {
                functionDescriptorImplMo1398I0.f6970K = map;
            }
        }
        if (cVar.f7002n || mo6993Y() != null) {
            functionDescriptorImplMo1398I0.m8061a1((mo6993Y() != null ? mo6993Y() : this).mo1395c(typeSubstitutorM568c));
        }
        if (cVar.f7001m && !mo1426a().mo1441e().isEmpty()) {
            if (cVar.f6989a.mo277f()) {
                InterfaceC10177a<Collection<FunctionDescriptor>> interfaceC10177a = this.f6966G;
                if (interfaceC10177a != null) {
                    functionDescriptorImplMo1398I0.f6966G = interfaceC10177a;
                } else {
                    functionDescriptorImplMo1398I0.mo1400r0(mo1441e());
                }
            } else {
                functionDescriptorImplMo1398I0.f6966G = new a(typeSubstitutorM568c);
            }
        }
        return functionDescriptorImplMo1398I0;
    }

    /* JADX INFO: renamed from: K0 */
    public final SourceElement m8062K0(boolean z9, FunctionDescriptor functionDescriptor) {
        SourceElement source;
        if (z9) {
            if (functionDescriptor == null) {
                functionDescriptor = mo1426a();
            }
            source = functionDescriptor.getSource();
        } else {
            source = SourceElement.f5860a;
        }
        if (source == null) {
            m8057G(27);
        }
        return source;
    }

    /* JADX INFO: renamed from: M */
    public boolean mo4447M() {
        return this.f6983x;
    }

    /* JADX INFO: renamed from: N0 */
    public boolean mo8063N0() {
        return this.f6963D;
    }

    /* JADX INFO: renamed from: O0 */
    public FunctionDescriptorImpl mo7957O0(ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List<ReceiverParameterDescriptor> list, List<? extends TypeParameterDescriptor> list2, List<ValueParameterDescriptor> list3, KotlinType2 kotlinType2, Modality modality, DescriptorVisibility2 descriptorVisibility2) {
        if (list == null) {
            m8057G(5);
        }
        if (list2 == null) {
            m8057G(6);
        }
        if (list3 == null) {
            m8057G(7);
        }
        if (descriptorVisibility2 == null) {
            m8057G(8);
        }
        this.f6971l = _Collections.m28194Z0(list2);
        this.f6972m = _Collections.m28194Z0(list3);
        this.f6973n = kotlinType2;
        this.f6977r = modality;
        this.f6978s = descriptorVisibility2;
        this.f6975p = receiverParameterDescriptor;
        this.f6976q = receiverParameterDescriptor2;
        this.f6974o = list;
        for (int i10 = 0; i10 < list2.size(); i10++) {
            TypeParameterDescriptor typeParameterDescriptor = list2.get(i10);
            if (typeParameterDescriptor.mo6909f() != i10) {
                throw new IllegalStateException(typeParameterDescriptor + " index is " + typeParameterDescriptor.mo6909f() + " but position is " + i10);
            }
        }
        for (int i11 = 0; i11 < list3.size(); i11++) {
            ValueParameterDescriptor valueParameterDescriptor = list3.get(i11);
            if (valueParameterDescriptor.mo6936f() != i11) {
                throw new IllegalStateException(valueParameterDescriptor + "index is " + valueParameterDescriptor.mo6936f() + " but position is " + i11);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: P0 */
    public c m8064P0(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m8057G(24);
        }
        return new c(this, typeSubstitutor.m545j(), mo1427b(), mo1448k(), getVisibility(), mo1446j(), mo1444i(), mo1447j0(), mo1442e0(), getReturnType(), null);
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m8065Q0() {
        InterfaceC10177a<Collection<FunctionDescriptor>> interfaceC10177a = this.f6966G;
        if (interfaceC10177a != null) {
            this.f6965F = interfaceC10177a.invoke();
            this.f6966G = null;
        }
    }

    /* JADX INFO: renamed from: R0 */
    public <V> void m8066R0(CallableDescriptor.a<V> aVar, Object obj) {
        if (this.f6970K == null) {
            this.f6970K = new LinkedHashMap();
        }
        this.f6970K.put(aVar, obj);
    }

    /* JADX INFO: renamed from: S0 */
    public void m8067S0(boolean z9) {
        this.f6985z = z9;
    }

    /* JADX INFO: renamed from: T0 */
    public void m8068T0(boolean z9) {
        this.f6984y = z9;
    }

    /* JADX INFO: renamed from: U0 */
    public void m8069U0(boolean z9) {
        this.f6981v = z9;
    }

    /* JADX INFO: renamed from: V0 */
    public void mo8070V0(boolean z9) {
        this.f6963D = z9;
    }

    /* JADX INFO: renamed from: W0 */
    public void mo8071W0(boolean z9) {
        this.f6964E = z9;
    }

    /* JADX INFO: renamed from: X0 */
    public final void m8072X0(boolean z9) {
        this.f6961B = z9;
    }

    @Override // p098J7.FunctionDescriptor
    /* JADX INFO: renamed from: Y */
    public FunctionDescriptor mo6993Y() {
        return this.f6969J;
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m8073Y0(boolean z9) {
        this.f6960A = z9;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: Z */
    public ReceiverParameterDescriptor mo1439Z() {
        return this.f6976q;
    }

    /* JADX INFO: renamed from: Z0 */
    public void m8074Z0(boolean z9) {
        this.f6980u = z9;
    }

    /* JADX INFO: renamed from: b1 */
    public void m8075b1(boolean z9) {
        this.f6982w = z9;
    }

    /* JADX INFO: renamed from: c1 */
    public void m8076c1(boolean z9) {
        this.f6979t = z9;
    }

    /* JADX INFO: renamed from: d1 */
    public void m8077d1(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m8057G(11);
        }
        this.f6973n = kotlinType2;
    }

    /* JADX INFO: renamed from: e */
    public Collection<? extends FunctionDescriptor> mo1441e() {
        m8065Q0();
        Collection<? extends FunctionDescriptor> collectionEmptyList = this.f6965F;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList == null) {
            m8057G(14);
        }
        return collectionEmptyList;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: e0 */
    public ReceiverParameterDescriptor mo1442e0() {
        return this.f6975p;
    }

    /* JADX INFO: renamed from: e1 */
    public void m8078e1(boolean z9) {
        this.f6962C = z9;
    }

    /* JADX INFO: renamed from: f1 */
    public void m8079f1(boolean z9) {
        this.f6983x = z9;
    }

    /* JADX INFO: renamed from: g1 */
    public void m8080g1(DescriptorVisibility2 descriptorVisibility2) {
        if (descriptorVisibility2 == null) {
            m8057G(10);
        }
        this.f6978s = descriptorVisibility2;
    }

    public KotlinType2 getReturnType() {
        return this.f6973n;
    }

    @Override // p098J7.CallableDescriptor
    public List<TypeParameterDescriptor> getTypeParameters() {
        List<TypeParameterDescriptor> list = this.f6971l;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // p098J7.DeclarationDescriptorWithVisibility, p098J7.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 descriptorVisibility2 = this.f6978s;
        if (descriptorVisibility2 == null) {
            m8057G(16);
        }
        return descriptorVisibility2;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: i */
    public List<ValueParameterDescriptor> mo1444i() {
        List<ValueParameterDescriptor> list = this.f6972m;
        if (list == null) {
            m8057G(19);
        }
        return list;
    }

    public boolean isExternal() {
        return this.f6981v;
    }

    @Override // p098J7.FunctionDescriptor
    public boolean isInfix() {
        if (this.f6980u) {
            return true;
        }
        Iterator<? extends FunctionDescriptor> it = mo1426a().mo1441e().iterator();
        while (it.hasNext()) {
            if (it.next().isInfix()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInline() {
        return this.f6982w;
    }

    @Override // p098J7.FunctionDescriptor
    public boolean isOperator() {
        if (this.f6979t) {
            return true;
        }
        Iterator<? extends FunctionDescriptor> it = mo1426a().mo1441e().iterator();
        while (it.hasNext()) {
            if (it.next().isOperator()) {
                return true;
            }
        }
        return false;
    }

    public boolean isSuspend() {
        return this.f6962C;
    }

    @Override // p098J7.CallableMemberDescriptor
    /* JADX INFO: renamed from: j */
    public CallableMemberDescriptor.a mo1446j() {
        CallableMemberDescriptor.a aVar = this.f6968I;
        if (aVar == null) {
            m8057G(21);
        }
        return aVar;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: j0 */
    public List<ReceiverParameterDescriptor> mo1447j0() {
        List<ReceiverParameterDescriptor> list = this.f6974o;
        if (list == null) {
            m8057G(13);
        }
        return list;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1448k() {
        Modality modality = this.f6977r;
        if (modality == null) {
            m8057G(15);
        }
        return modality;
    }

    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d10) {
        return declarationDescriptorVisitor.mo1952l(this, d10);
    }

    @Override // p098J7.FunctionDescriptor
    /* JADX INFO: renamed from: q0 */
    public boolean mo6994q0() {
        return this.f6960A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r0 */
    public void mo1400r0(Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == 0) {
            m8057G(17);
        }
        this.f6965F = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((FunctionDescriptor) it.next()).mo6995w0()) {
                this.f6961B = true;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public FunctionDescriptor.a<? extends FunctionDescriptor> mo1401s() {
        c cVarM8064P0 = m8064P0(TypeSubstitutor.f415b);
        if (cVarM8064P0 == null) {
            m8057G(23);
        }
        return cVarM8064P0;
    }

    /* JADX INFO: renamed from: v */
    public <V> V mo1402v(CallableDescriptor.a<V> aVar) {
        Map<CallableDescriptor.a<?>, Object> map = this.f6970K;
        if (map == null) {
            return null;
        }
        return (V) map.get(aVar);
    }

    @Override // p098J7.FunctionDescriptor
    /* JADX INFO: renamed from: w0 */
    public boolean mo6995w0() {
        return this.f6961B;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: y0 */
    public boolean mo1451y0() {
        return this.f6985z;
    }

    @Override // p098J7.FunctionDescriptor, p098J7.Substitutable
    /* JADX INFO: renamed from: c */
    public FunctionDescriptor mo1395c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m8057G(22);
        }
        return typeSubstitutor.m546k() ? this : m8064P0(typeSubstitutor).mo1420r(mo1426a()).mo1407e().m8098J(true).build();
    }

    @Override // p128M7.DeclarationDescriptorNonRootImpl, p128M7.DeclarationDescriptorImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public FunctionDescriptor mo1426a() {
        FunctionDescriptor functionDescriptor = this.f6967H;
        FunctionDescriptor functionDescriptorMo1426a = functionDescriptor == this ? this : functionDescriptor.mo1426a();
        if (functionDescriptorMo1426a == null) {
            m8057G(20);
        }
        return functionDescriptorMo1426a;
    }
}
