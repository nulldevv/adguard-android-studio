package p115M6;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p070H6.PrimitiveRanges2;
import p070H6._Ranges;
import p080I7.KotlinType2;
import p080I7.TypeSubstitution4;
import p106L6.C7932N;
import p106L6.KDeclarationContainerImpl;
import p133O6.KotlinBuiltIns;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.ConstructorDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.ParameterDescriptor;
import p160R6.ReceiverParameterDescriptor;
import p197V7.Strings2;
import p214X6.reflectClassUtil;
import p376m6.Tuples;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.MutableCollections;
import p386n6.PrimitiveIterators;
import p386n6._Arrays;
import p386n6._Collections;
import p436s6.Intrinsics3;
import p457u7.inlineClassesUtils;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: M6.j, reason: use source file name */
/* JADX INFO: compiled from: ValueClassAwareCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0002 \u0001*\u0004\u0018\u00010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0002\u0015\u0017B%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0016R\u0014\u0010*\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020'0+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010,¨\u0006."}, m19802d2 = {"LM6/j;", "Ljava/lang/reflect/Member;", "M", "LM6/e;", "LR6/b;", "descriptor", "oldCaller", "", "isDefault", "<init>", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;LM6/e;Z)V", "", "index", "LH6/h;", "c", "(I)LH6/h;", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "a", "Z", "b", "LM6/e;", "caller", "Ljava/lang/reflect/Member;", "getMember", "()Ljava/lang/reflect/Member;", "member", "LM6/j$a;", DateTokenConverter.CONVERTER_KEY, "LM6/j$a;", "data", "e", "[LH6/h;", "slices", "f", "hasMfvcParameters", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "returnType", "", "()Ljava/util/List;", "parameterTypes", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ValueClassAwareCaller<M extends Member> implements Caller2<M> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean isDefault;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Caller2<M> caller;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final M member;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final a data;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final PrimitiveRanges2[] slices;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean hasMfvcParameters;

    /* JADX INFO: renamed from: M6.j$a */
    /* JADX INFO: compiled from: ValueClassAwareCaller.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"LM6/j$a;", "", "LH6/h;", "argumentRange", "", "", "Ljava/lang/reflect/Method;", "unboxParameters", "box", "<init>", "(LH6/h;[Ljava/util/List;Ljava/lang/reflect/Method;)V", "a", "LH6/h;", "()LH6/h;", "b", "[Ljava/util/List;", "c", "()[Ljava/util/List;", "Ljava/lang/reflect/Method;", "()Ljava/lang/reflect/Method;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final PrimitiveRanges2 argumentRange;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final List<Method>[] unboxParameters;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Method box;

        public a(PrimitiveRanges2 argumentRange, List<Method>[] unboxParameters, Method method) {
            Intrinsics.m19859f(argumentRange, "argumentRange");
            Intrinsics.m19859f(unboxParameters, "unboxParameters");
            this.argumentRange = argumentRange;
            this.unboxParameters = unboxParameters;
            this.box = method;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PrimitiveRanges2 getArgumentRange() {
            return this.argumentRange;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Method getBox() {
            return this.box;
        }

        /* JADX INFO: renamed from: c */
        public final List<Method>[] m4232c() {
            return this.unboxParameters;
        }
    }

    /* JADX INFO: renamed from: M6.j$b */
    /* JADX INFO: compiled from: ValueClassAwareCaller.kt */
    @Metadata(m19801d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\"\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR'\u0010\u001f\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c0\t0\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u0019\u0010\u001eR \u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\u0014\u0010\u001eR\u0016\u0010$\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010#R\u0014\u0010'\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m19802d2 = {"LM6/j$b;", "LM6/e;", "", "LR6/y;", "descriptor", "LL6/n;", "container", "", "constructorDesc", "", "LR6/S;", "originalParameters", "<init>", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;LL6/n;Ljava/lang/String;Ljava/util/List;)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/lang/reflect/Method;", "a", "Ljava/lang/reflect/Method;", "constructorImpl", "b", "boxMethod", "c", "Ljava/util/List;", "parameterUnboxMethods", "Ljava/lang/Class;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "originalParametersGroups", "Ljava/lang/reflect/Type;", "e", "parameterTypes", "()Ljava/lang/Void;", "member", "getReturnType", "()Ljava/lang/reflect/Type;", "returnType", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b implements Caller2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Method constructorImpl;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Method boxMethod;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final List<List<Method>> parameterUnboxMethods;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final List<List<Class<?>>> originalParametersGroups;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final List<Type> parameterTypes;

        public b(FunctionDescriptor descriptor, KDeclarationContainerImpl container, String constructorDesc, List<? extends ParameterDescriptor> originalParameters) {
            Collection collectionM22317e;
            Intrinsics.m19859f(descriptor, "descriptor");
            Intrinsics.m19859f(container, "container");
            Intrinsics.m19859f(constructorDesc, "constructorDesc");
            Intrinsics.m19859f(originalParameters, "originalParameters");
            Method methodM3898A = container.m3898A("constructor-impl", constructorDesc);
            Intrinsics.m19856c(methodM3898A);
            this.constructorImpl = methodM3898A;
            Method methodM3898A2 = container.m3898A("box-impl", Strings2.m7213u0(constructorDesc, "V") + reflectClassUtil.m7720b(container.mo3804i()));
            Intrinsics.m19856c(methodM3898A2);
            this.boxMethod = methodM3898A2;
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(originalParameters, 10));
            Iterator<T> it = originalParameters.iterator();
            while (it.hasNext()) {
                KotlinType2 type = ((ParameterDescriptor) it.next()).getType();
                Intrinsics.m19858e(type, "getType(...)");
                arrayList.add(ValueClassAwareCaller2.m4250o(TypeSubstitution4.m2755a(type), descriptor));
            }
            this.parameterUnboxMethods = arrayList;
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(originalParameters, 10));
            int i9 = 0;
            for (Object obj : originalParameters) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    Collections5.m22335w();
                }
                ClassifierDescriptor classifierDescriptorMo1839w = ((ParameterDescriptor) obj).getType().mo2485J0().mo1839w();
                Intrinsics.m19857d(classifierDescriptorMo1839w, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                ClassDescriptor classDescriptor = (ClassDescriptor) classifierDescriptorMo1839w;
                List<Method> list = this.parameterUnboxMethods.get(i9);
                if (list != null) {
                    collectionM22317e = new ArrayList(Iterables2.m22336x(list, 10));
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        collectionM22317e.add(((Method) it2.next()).getReturnType());
                    }
                } else {
                    Class<?> clsM3781s = C7932N.m3781s(classDescriptor);
                    Intrinsics.m19856c(clsM3781s);
                    collectionM22317e = CollectionsJVM.m22317e(clsM3781s);
                }
                arrayList2.add(collectionM22317e);
                i9 = i10;
            }
            this.originalParametersGroups = arrayList2;
            this.parameterTypes = Iterables2.m22338z(arrayList2);
        }

        @Override // p115M6.Caller2
        /* JADX INFO: renamed from: a */
        public List<Type> mo4199a() {
            return this.parameterTypes;
        }

        /* JADX INFO: renamed from: b */
        public Void m4233b() {
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final List<List<Class<?>>> m4234c() {
            return this.originalParametersGroups;
        }

        @Override // p115M6.Caller2
        public Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
            Collection collectionM22317e;
            Intrinsics.m19859f(args, "args");
            List<Tuples> listM22175I0 = _Arrays.m22175I0(args, this.parameterUnboxMethods);
            ArrayList arrayList = new ArrayList();
            for (Tuples tuples : listM22175I0) {
                Object objM21608a = tuples.m21608a();
                List list = (List) tuples.m21609b();
                if (list != null) {
                    collectionM22317e = new ArrayList(Iterables2.m22336x(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        collectionM22317e.add(((Method) it.next()).invoke(objM21608a, null));
                    }
                } else {
                    collectionM22317e = CollectionsJVM.m22317e(objM21608a);
                }
                MutableCollections.m22341C(arrayList, collectionM22317e);
            }
            Object[] array = arrayList.toArray(new Object[0]);
            this.constructorImpl.invoke(null, Arrays.copyOf(array, array.length));
            return this.boxMethod.invoke(null, Arrays.copyOf(array, array.length));
        }

        @Override // p115M6.Caller2
        public /* bridge */ /* synthetic */ Member getMember() {
            return (Member) m4233b();
        }

        @Override // p115M6.Caller2
        public Type getReturnType() {
            Class<?> returnType = this.boxMethod.getReturnType();
            Intrinsics.m19858e(returnType, "getReturnType(...)");
            return returnType;
        }
    }

    /* JADX INFO: renamed from: M6.j$c */
    /* JADX INFO: compiled from: ValueClassAwareCaller.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0001 \u0001*\u0004\u0018\u00010\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ljava/lang/reflect/Member;", "M", "LR6/e;", "", "invoke", "(Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;)Ljava/lang/Boolean;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<ClassDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f3515e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(ClassDescriptor makeKotlinParameterTypes) {
            Intrinsics.m19859f(makeKotlinParameterTypes, "$this$makeKotlinParameterTypes");
            return Boolean.valueOf(inlineClassesUtils.m25338g(makeKotlinParameterTypes));
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d5  */
    public ValueClassAwareCaller(CallableMemberDescriptor descriptor, Caller2<? extends M> oldCaller, boolean z9) {
        Class clsM4253r;
        int i9;
        a aVar;
        KotlinType2 kotlinType2M25341j;
        Intrinsics.m19859f(descriptor, "descriptor");
        Intrinsics.m19859f(oldCaller, "oldCaller");
        this.isDefault = z9;
        boolean z10 = false;
        if (oldCaller instanceof CallerImpl.h.c) {
            ReceiverParameterDescriptor receiverParameterDescriptorMo3436h0 = descriptor.mo3436h0();
            receiverParameterDescriptorMo3436h0 = receiverParameterDescriptorMo3436h0 == null ? descriptor.mo3433b0() : receiverParameterDescriptorMo3436h0;
            KotlinType2 type = receiverParameterDescriptorMo3436h0 != null ? receiverParameterDescriptorMo3436h0.getType() : null;
            if (type != null && inlineClassesUtils.m25340i(type)) {
                List<Method> listM4248m = ValueClassAwareCaller2.m4248m(TypeSubstitution4.m2755a(type));
                Intrinsics.m19856c(listM4248m);
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM4248m, 10));
                Iterator<T> it = listM4248m.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Method) it.next()).invoke(((CallerImpl.h.c) oldCaller).getBoundReceiver(), null));
                }
                oldCaller = new CallerImpl.h.d(((CallerImpl.h.c) oldCaller).getMember(), arrayList.toArray(new Object[0]));
            }
        }
        this.caller = (Caller2<M>) oldCaller;
        this.member = (M) oldCaller.getMember();
        KotlinType2 returnType = descriptor.getReturnType();
        Intrinsics.m19856c(returnType);
        boolean z11 = descriptor instanceof FunctionDescriptor;
        Method methodM4245j = ((z11 && ((FunctionDescriptor) descriptor).isSuspend() && (kotlinType2M25341j = inlineClassesUtils.m25341j(returnType)) != null && KotlinBuiltIns.m4892s0(kotlinType2M25341j)) || (clsM4253r = ValueClassAwareCaller2.m4253r(returnType)) == null) ? null : ValueClassAwareCaller2.m4245j(clsM4253r, descriptor);
        if (inlineClassesUtils.m25332a(descriptor)) {
            aVar = new a(PrimitiveRanges2.INSTANCE.m2252a(), new List[0], methodM4245j);
        } else {
            int i10 = -1;
            if (!(oldCaller instanceof CallerImpl.h.c) && !(oldCaller instanceof CallerImpl.h.d)) {
                if (descriptor instanceof ConstructorDescriptor) {
                    if (!(oldCaller instanceof Caller)) {
                        i10 = 0;
                    }
                } else if (descriptor.mo3433b0() == null || (oldCaller instanceof Caller)) {
                    i10 = 0;
                } else {
                    DeclarationDescriptor declarationDescriptorMo1806b = descriptor.mo1806b();
                    Intrinsics.m19858e(declarationDescriptorMo1806b, "getContainingDeclaration(...)");
                    if (inlineClassesUtils.m25338g(declarationDescriptorMo1806b)) {
                        i10 = 0;
                    } else {
                        i10 = 1;
                    }
                }
            }
            int i11 = oldCaller instanceof CallerImpl.h.d ? -((CallerImpl.h.d) oldCaller).m4222g() : i10;
            List listM4252q = ValueClassAwareCaller2.m4252q(descriptor, c.f3515e);
            if (this.isDefault) {
                Iterator it2 = listM4252q.iterator();
                int iM4228b = 0;
                while (it2.hasNext()) {
                    iM4228b += m4228b((KotlinType2) it2.next());
                }
                i9 = ((iM4228b + 31) / 32) + 1;
            } else {
                i9 = 0;
            }
            int i12 = i9 + ((z11 && ((FunctionDescriptor) descriptor).isSuspend()) ? 1 : 0);
            Iterator it3 = listM4252q.iterator();
            int iM4228b2 = 0;
            while (it3.hasNext()) {
                iM4228b2 += m4228b((KotlinType2) it3.next());
            }
            int i13 = iM4228b2 + i11 + i12;
            ValueClassAwareCaller2.m4241f(this, i13, descriptor, this.isDefault);
            PrimitiveRanges2 primitiveRanges2M2291o = _Ranges.m2291o(Math.max(i10, 0), listM4252q.size() + i10);
            List[] listArr = new List[i13];
            int i14 = 0;
            while (i14 < i13) {
                listArr[i14] = (i14 > primitiveRanges2M2291o.getLast() || primitiveRanges2M2291o.getFirst() > i14) ? null : ValueClassAwareCaller2.m4250o(TypeSubstitution4.m2755a((KotlinType2) listM4252q.get(i14 - i10)), descriptor);
                i14++;
            }
            aVar = new a(primitiveRanges2M2291o, listArr, methodM4245j);
        }
        this.data = aVar;
        List listM22315c = CollectionsJVM.m22315c();
        Caller2<M> caller2 = this.caller;
        int length = caller2 instanceof CallerImpl.h.d ? ((CallerImpl.h.d) caller2).getBoundReceiverComponents().length : caller2 instanceof CallerImpl.h.c ? 1 : 0;
        if (length > 0) {
            listM22315c.add(_Ranges.m2291o(0, length));
        }
        List<Method>[] listArrM4232c = aVar.m4232c();
        int length2 = listArrM4232c.length;
        int i15 = 0;
        while (i15 < length2) {
            List<Method> list = listArrM4232c[i15];
            int size = (list != null ? list.size() : 1) + length;
            listM22315c.add(_Ranges.m2291o(length, size));
            i15++;
            length = size;
        }
        this.slices = (PrimitiveRanges2[]) CollectionsJVM.m22313a(listM22315c).toArray(new PrimitiveRanges2[0]);
        Iterable argumentRange = this.data.getArgumentRange();
        if (!(argumentRange instanceof Collection) || !((Collection) argumentRange).isEmpty()) {
            Iterator it4 = argumentRange.iterator();
            while (it4.hasNext()) {
                List<Method> list2 = this.data.m4232c()[((PrimitiveIterators) it4).nextInt()];
                if (list2 != null && list2.size() > 1) {
                    z10 = true;
                    break;
                }
            }
        }
        this.hasMfvcParameters = z10;
    }

    /* JADX INFO: renamed from: b */
    public static final int m4228b(KotlinType2 kotlinType2) {
        List<Method> listM4248m = ValueClassAwareCaller2.m4248m(TypeSubstitution4.m2755a(kotlinType2));
        if (listM4248m != null) {
            return listM4248m.size();
        }
        return 1;
    }

    @Override // p115M6.Caller2
    /* JADX INFO: renamed from: a */
    public List<Type> mo4199a() {
        return this.caller.mo4199a();
    }

    /* JADX INFO: renamed from: c */
    public final PrimitiveRanges2 m4229c(int index) {
        PrimitiveRanges2 primitiveRanges2;
        if (index >= 0) {
            PrimitiveRanges2[] primitiveRanges2Arr = this.slices;
            if (index < primitiveRanges2Arr.length) {
                return primitiveRanges2Arr[index];
            }
        }
        PrimitiveRanges2[] primitiveRanges2Arr2 = this.slices;
        if (primitiveRanges2Arr2.length == 0) {
            primitiveRanges2 = new PrimitiveRanges2(index, index);
        } else {
            int length = (index - primitiveRanges2Arr2.length) + ((PrimitiveRanges2) _Arrays.m22196c0(primitiveRanges2Arr2)).getLast() + 1;
            primitiveRanges2 = new PrimitiveRanges2(length, length);
        }
        return primitiveRanges2;
    }

    @Override // p115M6.Caller2
    public Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke;
        Object objM3769g;
        Object objM3769g2;
        Intrinsics.m19859f(args, "args");
        PrimitiveRanges2 argumentRange = this.data.getArgumentRange();
        List<Method>[] listArrM4232c = this.data.m4232c();
        Method box = this.data.getBox();
        if (!argumentRange.isEmpty()) {
            if (this.hasMfvcParameters) {
                List listM22316d = CollectionsJVM.m22316d(args.length);
                int first = argumentRange.getFirst();
                for (int i9 = 0; i9 < first; i9++) {
                    listM22316d.add(args[i9]);
                }
                int first2 = argumentRange.getFirst();
                int last = argumentRange.getLast();
                if (first2 <= last) {
                    while (true) {
                        List<Method> list = listArrM4232c[first2];
                        Object obj = args[first2];
                        if (list != null) {
                            for (Method method : list) {
                                if (obj != null) {
                                    objM3769g2 = method.invoke(obj, null);
                                } else {
                                    Class<?> returnType = method.getReturnType();
                                    Intrinsics.m19858e(returnType, "getReturnType(...)");
                                    objM3769g2 = C7932N.m3769g(returnType);
                                }
                                listM22316d.add(objM3769g2);
                            }
                        } else {
                            listM22316d.add(obj);
                        }
                        if (first2 == last) {
                            break;
                        }
                        first2++;
                    }
                }
                int last2 = argumentRange.getLast() + 1;
                int iM22180M = _Arrays.m22180M(args);
                if (last2 <= iM22180M) {
                    while (true) {
                        listM22316d.add(args[last2]);
                        if (last2 == iM22180M) {
                            break;
                        }
                        last2++;
                    }
                }
                args = CollectionsJVM.m22313a(listM22316d).toArray(new Object[0]);
            } else {
                int length = args.length;
                Object[] objArr = new Object[length];
                for (int i10 = 0; i10 < length; i10++) {
                    int first3 = argumentRange.getFirst();
                    if (i10 > argumentRange.getLast() || first3 > i10) {
                        objM3769g = args[i10];
                    } else {
                        List<Method> list2 = listArrM4232c[i10];
                        Method method2 = list2 != null ? (Method) _Collections.m21887M0(list2) : null;
                        objM3769g = args[i10];
                        if (method2 != null) {
                            if (objM3769g != null) {
                                objM3769g = method2.invoke(objM3769g, null);
                            } else {
                                Class<?> returnType2 = method2.getReturnType();
                                Intrinsics.m19858e(returnType2, "getReturnType(...)");
                                objM3769g = C7932N.m3769g(returnType2);
                            }
                        }
                    }
                    objArr[i10] = objM3769g;
                }
                args = objArr;
            }
        }
        Object objCall = this.caller.call(args);
        return (objCall == Intrinsics3.m23916d() || box == null || (objInvoke = box.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    @Override // p115M6.Caller2
    public M getMember() {
        return this.member;
    }

    @Override // p115M6.Caller2
    public Type getReturnType() {
        return this.caller.getReturnType();
    }
}
