package p048E7;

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
import p009A8.KotlinType2;
import p009A8.TypeSubstitution4;
import p038D7.C11746N;
import p038D7.KDeclarationContainerImpl;
import p068G7.KotlinBuiltIns;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.ConstructorDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.ParameterDescriptor;
import p098J7.ReceiverParameterDescriptor;
import p139N8.Strings2;
import p158P7.reflectClassUtil;
import p323e7.Tuples;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MutableCollections;
import p334f7.PrimitiveIterators;
import p334f7._Arrays;
import p334f7._Collections;
import p389k7.Intrinsics2;
import p412m8.inlineClassesUtils;
import p552z7.PrimitiveRanges2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E7.j, reason: use source file name */
/* JADX INFO: compiled from: ValueClassAwareCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0002 \u0001*\u0004\u0018\u00010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0002\u0015\u0017B%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0016R\u0014\u0010*\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020'0+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010,¨\u0006."}, m34209d2 = {"LE7/j;", "Ljava/lang/reflect/Member;", "M", "LE7/e;", "LJ7/b;", "descriptor", "oldCaller", "", "isDefault", "<init>", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;LE7/e;Z)V", "", "index", "Lz7/h;", "c", "(I)Lz7/h;", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "a", "Z", "b", "LE7/e;", "caller", "Ljava/lang/reflect/Member;", "getMember", "()Ljava/lang/reflect/Member;", "member", "LE7/j$a;", DateTokenConverter.CONVERTER_KEY, "LE7/j$a;", "data", "e", "[Lz7/h;", "slices", "f", "hasMfvcParameters", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "returnType", "", "()Ljava/util/List;", "parameterTypes", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: E7.j$a */
    /* JADX INFO: compiled from: ValueClassAwareCaller.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LE7/j$a;", "", "Lz7/h;", "argumentRange", "", "", "Ljava/lang/reflect/Method;", "unboxParameters", "box", "<init>", "(Lz7/h;[Ljava/util/List;Ljava/lang/reflect/Method;)V", "a", "Lz7/h;", "()Lz7/h;", "b", "[Ljava/util/List;", "c", "()[Ljava/util/List;", "Ljava/lang/reflect/Method;", "()Ljava/lang/reflect/Method;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final PrimitiveRanges2 argumentRange;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final List<Method>[] unboxParameters;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Method box;

        public a(PrimitiveRanges2 argumentRange, List<Method>[] unboxParameters, Method method) {
            Intrinsics3.m34267g(argumentRange, "argumentRange");
            Intrinsics3.m34267g(unboxParameters, "unboxParameters");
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
        public final List<Method>[] m3031c() {
            return this.unboxParameters;
        }
    }

    /* JADX INFO: renamed from: E7.j$b */
    /* JADX INFO: compiled from: ValueClassAwareCaller.kt */
    @Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\"\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR'\u0010\u001f\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c0\t0\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u0019\u0010\u001eR \u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\u0014\u0010\u001eR\u0016\u0010$\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010#R\u0014\u0010'\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m34209d2 = {"LE7/j$b;", "LE7/e;", "", "LJ7/y;", "descriptor", "LD7/n;", "container", "", "constructorDesc", "", "LJ7/S;", "originalParameters", "<init>", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;LD7/n;Ljava/lang/String;Ljava/util/List;)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/lang/reflect/Method;", "a", "Ljava/lang/reflect/Method;", "constructorImpl", "b", "boxMethod", "c", "Ljava/util/List;", "parameterUnboxMethods", "Ljava/lang/Class;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "originalParametersGroups", "Ljava/lang/reflect/Type;", "e", "parameterTypes", "()Ljava/lang/Void;", "member", "getReturnType", "()Ljava/lang/reflect/Type;", "returnType", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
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
            Collection collectionM28616e;
            Intrinsics3.m34267g(descriptor, "descriptor");
            Intrinsics3.m34267g(container, "container");
            Intrinsics3.m34267g(constructorDesc, "constructorDesc");
            Intrinsics3.m34267g(originalParameters, "originalParameters");
            Method methodM2055A = container.m2055A("constructor-impl", constructorDesc);
            Intrinsics3.m34264d(methodM2055A);
            this.constructorImpl = methodM2055A;
            Method methodM2055A2 = container.m2055A("box-impl", Strings2.m9067u0(constructorDesc, "V") + reflectClassUtil.m9731b(container.mo1960k()));
            Intrinsics3.m34264d(methodM2055A2);
            this.boxMethod = methodM2055A2;
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(originalParameters, 10));
            Iterator<T> it = originalParameters.iterator();
            while (it.hasNext()) {
                KotlinType2 type = ((ParameterDescriptor) it.next()).getType();
                Intrinsics3.m34266f(type, "getType(...)");
                arrayList.add(ValueClassAwareCaller2.m3049o(TypeSubstitution4.m528a(type), descriptor));
            }
            this.parameterUnboxMethods = arrayList;
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(originalParameters, 10));
            int i10 = 0;
            for (Object obj : originalParameters) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    Collections4.m28634w();
                }
                ClassifierDescriptor classifierDescriptorMo290r = ((ParameterDescriptor) obj).getType().mo253J0().mo290r();
                Intrinsics3.m34265e(classifierDescriptorMo290r, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                ClassDescriptor classDescriptor = (ClassDescriptor) classifierDescriptorMo290r;
                List<Method> list = this.parameterUnboxMethods.get(i10);
                if (list != null) {
                    collectionM28616e = new ArrayList(Iterables2.m28635x(list, 10));
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        collectionM28616e.add(((Method) it2.next()).getReturnType());
                    }
                } else {
                    Class<?> clsM1937s = C11746N.m1937s(classDescriptor);
                    Intrinsics3.m34264d(clsM1937s);
                    collectionM28616e = CollectionsJVM.m28616e(clsM1937s);
                }
                arrayList2.add(collectionM28616e);
                i10 = i11;
            }
            this.originalParametersGroups = arrayList2;
            this.parameterTypes = Iterables2.m28637z(arrayList2);
        }

        @Override // p048E7.Caller2
        /* JADX INFO: renamed from: a */
        public List<Type> mo2998a() {
            return this.parameterTypes;
        }

        /* JADX INFO: renamed from: b */
        public Void m3032b() {
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final List<List<Class<?>>> m3033c() {
            return this.originalParametersGroups;
        }

        @Override // p048E7.Caller2
        public Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
            Collection collectionM28616e;
            Intrinsics3.m34267g(args, "args");
            List<Tuples> listM28479N0 = _Arrays.m28479N0(args, this.parameterUnboxMethods);
            ArrayList arrayList = new ArrayList();
            for (Tuples tuples : listM28479N0) {
                Object objM27664a = tuples.m27664a();
                List list = (List) tuples.m27665b();
                if (list != null) {
                    collectionM28616e = new ArrayList(Iterables2.m28635x(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        collectionM28616e.add(((Method) it.next()).invoke(objM27664a, null));
                    }
                } else {
                    collectionM28616e = CollectionsJVM.m28616e(objM27664a);
                }
                MutableCollections.m28640C(arrayList, collectionM28616e);
            }
            Object[] array = arrayList.toArray(new Object[0]);
            this.constructorImpl.invoke(null, Arrays.copyOf(array, array.length));
            return this.boxMethod.invoke(null, Arrays.copyOf(array, array.length));
        }

        @Override // p048E7.Caller2
        public /* bridge */ /* synthetic */ Member getMember() {
            return (Member) m3032b();
        }

        @Override // p048E7.Caller2
        public Type getReturnType() {
            Class<?> returnType = this.boxMethod.getReturnType();
            Intrinsics3.m34266f(returnType, "getReturnType(...)");
            return returnType;
        }
    }

    /* JADX INFO: renamed from: E7.j$c */
    /* JADX INFO: compiled from: ValueClassAwareCaller.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0001 \u0001*\u0004\u0018\u00010\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Ljava/lang/reflect/Member;", "M", "LJ7/e;", "", "invoke", "(Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;)Ljava/lang/Boolean;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<ClassDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f1955e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(ClassDescriptor makeKotlinParameterTypes) {
            Intrinsics3.m34267g(makeKotlinParameterTypes, "$this$makeKotlinParameterTypes");
            return Boolean.valueOf(inlineClassesUtils.m35211g(makeKotlinParameterTypes));
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d5  */
    public ValueClassAwareCaller(CallableMemberDescriptor descriptor, Caller2<? extends M> oldCaller, boolean z9) {
        Class clsM3052r;
        int i10;
        a aVar;
        KotlinType2 kotlinType2M35214j;
        Intrinsics3.m34267g(descriptor, "descriptor");
        Intrinsics3.m34267g(oldCaller, "oldCaller");
        this.isDefault = z9;
        boolean z10 = false;
        if (oldCaller instanceof CallerImpl.h.c) {
            ReceiverParameterDescriptor receiverParameterDescriptorMo1442e0 = descriptor.mo1442e0();
            receiverParameterDescriptorMo1442e0 = receiverParameterDescriptorMo1442e0 == null ? descriptor.mo1439Z() : receiverParameterDescriptorMo1442e0;
            KotlinType2 type = receiverParameterDescriptorMo1442e0 != null ? receiverParameterDescriptorMo1442e0.getType() : null;
            if (type != null && inlineClassesUtils.m35213i(type)) {
                List<Method> listM3047m = ValueClassAwareCaller2.m3047m(TypeSubstitution4.m528a(type));
                Intrinsics3.m34264d(listM3047m);
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM3047m, 10));
                Iterator<T> it = listM3047m.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Method) it.next()).invoke(((CallerImpl.h.c) oldCaller).getBoundReceiver(), null));
                }
                oldCaller = new CallerImpl.h.d(((CallerImpl.h.c) oldCaller).getMember(), arrayList.toArray(new Object[0]));
            }
        }
        this.caller = (Caller2<M>) oldCaller;
        this.member = (M) oldCaller.getMember();
        KotlinType2 returnType = descriptor.getReturnType();
        Intrinsics3.m34264d(returnType);
        boolean z11 = descriptor instanceof FunctionDescriptor;
        Method methodM3044j = ((z11 && ((FunctionDescriptor) descriptor).isSuspend() && (kotlinType2M35214j = inlineClassesUtils.m35214j(returnType)) != null && KotlinBuiltIns.m3951s0(kotlinType2M35214j)) || (clsM3052r = ValueClassAwareCaller2.m3052r(returnType)) == null) ? null : ValueClassAwareCaller2.m3044j(clsM3052r, descriptor);
        if (inlineClassesUtils.m35205a(descriptor)) {
            aVar = new a(PrimitiveRanges2.INSTANCE.m40790a(), new List[0], methodM3044j);
        } else {
            int i11 = -1;
            if (!(oldCaller instanceof CallerImpl.h.c) && !(oldCaller instanceof CallerImpl.h.d)) {
                if (descriptor instanceof ConstructorDescriptor) {
                    if (!(oldCaller instanceof Caller)) {
                        i11 = 0;
                    }
                } else if (descriptor.mo1439Z() == null || (oldCaller instanceof Caller)) {
                    i11 = 0;
                } else {
                    DeclarationDescriptor declarationDescriptorMo1427b = descriptor.mo1427b();
                    Intrinsics3.m34266f(declarationDescriptorMo1427b, "getContainingDeclaration(...)");
                    if (inlineClassesUtils.m35211g(declarationDescriptorMo1427b)) {
                        i11 = 0;
                    } else {
                        i11 = 1;
                    }
                }
            }
            int i12 = oldCaller instanceof CallerImpl.h.d ? -((CallerImpl.h.d) oldCaller).m3021g() : i11;
            List listM3051q = ValueClassAwareCaller2.m3051q(descriptor, c.f1955e);
            if (this.isDefault) {
                Iterator it2 = listM3051q.iterator();
                int iM3027b = 0;
                while (it2.hasNext()) {
                    iM3027b += m3027b((KotlinType2) it2.next());
                }
                i10 = ((iM3027b + 31) / 32) + 1;
            } else {
                i10 = 0;
            }
            int i13 = i10 + ((z11 && ((FunctionDescriptor) descriptor).isSuspend()) ? 1 : 0);
            Iterator it3 = listM3051q.iterator();
            int iM3027b2 = 0;
            while (it3.hasNext()) {
                iM3027b2 += m3027b((KotlinType2) it3.next());
            }
            int i14 = iM3027b2 + i12 + i13;
            ValueClassAwareCaller2.m3040f(this, i14, descriptor, this.isDefault);
            PrimitiveRanges2 primitiveRanges2M40833q = _Ranges.m40833q(Math.max(i11, 0), listM3051q.size() + i11);
            List[] listArr = new List[i14];
            int i15 = 0;
            while (i15 < i14) {
                listArr[i15] = (i15 > primitiveRanges2M40833q.getLast() || primitiveRanges2M40833q.getFirst() > i15) ? null : ValueClassAwareCaller2.m3049o(TypeSubstitution4.m528a((KotlinType2) listM3051q.get(i15 - i11)), descriptor);
                i15++;
            }
            aVar = new a(primitiveRanges2M40833q, listArr, methodM3044j);
        }
        this.data = aVar;
        List listM28614c = CollectionsJVM.m28614c();
        Caller2<M> caller2 = this.caller;
        int length = caller2 instanceof CallerImpl.h.d ? ((CallerImpl.h.d) caller2).getBoundReceiverComponents().length : caller2 instanceof CallerImpl.h.c ? 1 : 0;
        if (length > 0) {
            listM28614c.add(_Ranges.m40833q(0, length));
        }
        List<Method>[] listArrM3031c = aVar.m3031c();
        int length2 = listArrM3031c.length;
        int i16 = 0;
        while (i16 < length2) {
            List<Method> list = listArrM3031c[i16];
            int size = (list != null ? list.size() : 1) + length;
            listM28614c.add(_Ranges.m40833q(length, size));
            i16++;
            length = size;
        }
        this.slices = (PrimitiveRanges2[]) CollectionsJVM.m28612a(listM28614c).toArray(new PrimitiveRanges2[0]);
        Iterable argumentRange = this.data.getArgumentRange();
        if (!(argumentRange instanceof Collection) || !((Collection) argumentRange).isEmpty()) {
            Iterator it4 = argumentRange.iterator();
            while (it4.hasNext()) {
                List<Method> list2 = this.data.m3031c()[((PrimitiveIterators) it4).nextInt()];
                if (list2 != null && list2.size() > 1) {
                    z10 = true;
                    break;
                }
            }
        }
        this.hasMfvcParameters = z10;
    }

    /* JADX INFO: renamed from: b */
    public static final int m3027b(KotlinType2 kotlinType2) {
        List<Method> listM3047m = ValueClassAwareCaller2.m3047m(TypeSubstitution4.m528a(kotlinType2));
        if (listM3047m != null) {
            return listM3047m.size();
        }
        return 1;
    }

    @Override // p048E7.Caller2
    /* JADX INFO: renamed from: a */
    public List<Type> mo2998a() {
        return this.caller.mo2998a();
    }

    /* JADX INFO: renamed from: c */
    public final PrimitiveRanges2 m3028c(int index) {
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
            int length = (index - primitiveRanges2Arr2.length) + ((PrimitiveRanges2) _Arrays.m28498f0(primitiveRanges2Arr2)).getLast() + 1;
            primitiveRanges2 = new PrimitiveRanges2(length, length);
        }
        return primitiveRanges2;
    }

    @Override // p048E7.Caller2
    public Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke;
        Object objM1925g;
        Object objM1925g2;
        Intrinsics3.m34267g(args, "args");
        PrimitiveRanges2 argumentRange = this.data.getArgumentRange();
        List<Method>[] listArrM3031c = this.data.m3031c();
        Method box = this.data.getBox();
        if (!argumentRange.isEmpty()) {
            if (this.hasMfvcParameters) {
                List listM28615d = CollectionsJVM.m28615d(args.length);
                int first = argumentRange.getFirst();
                for (int i10 = 0; i10 < first; i10++) {
                    listM28615d.add(args[i10]);
                }
                int first2 = argumentRange.getFirst();
                int last = argumentRange.getLast();
                if (first2 <= last) {
                    while (true) {
                        List<Method> list = listArrM3031c[first2];
                        Object obj = args[first2];
                        if (list != null) {
                            for (Method method : list) {
                                if (obj != null) {
                                    objM1925g2 = method.invoke(obj, null);
                                } else {
                                    Class<?> returnType = method.getReturnType();
                                    Intrinsics3.m34266f(returnType, "getReturnType(...)");
                                    objM1925g2 = C11746N.m1925g(returnType);
                                }
                                listM28615d.add(objM1925g2);
                            }
                        } else {
                            listM28615d.add(obj);
                        }
                        if (first2 == last) {
                            break;
                        }
                        first2++;
                    }
                }
                int last2 = argumentRange.getLast() + 1;
                int iM28476M = _Arrays.m28476M(args);
                if (last2 <= iM28476M) {
                    while (true) {
                        listM28615d.add(args[last2]);
                        if (last2 == iM28476M) {
                            break;
                        }
                        last2++;
                    }
                }
                args = CollectionsJVM.m28612a(listM28615d).toArray(new Object[0]);
            } else {
                int length = args.length;
                Object[] objArr = new Object[length];
                for (int i11 = 0; i11 < length; i11++) {
                    int first3 = argumentRange.getFirst();
                    if (i11 > argumentRange.getLast() || first3 > i11) {
                        objM1925g = args[i11];
                    } else {
                        List<Method> list2 = listArrM3031c[i11];
                        Method method2 = list2 != null ? (Method) _Collections.m28179M0(list2) : null;
                        objM1925g = args[i11];
                        if (method2 != null) {
                            if (objM1925g != null) {
                                objM1925g = method2.invoke(objM1925g, null);
                            } else {
                                Class<?> returnType2 = method2.getReturnType();
                                Intrinsics3.m34266f(returnType2, "getReturnType(...)");
                                objM1925g = C11746N.m1925g(returnType2);
                            }
                        }
                    }
                    objArr[i11] = objM1925g;
                }
                args = objArr;
            }
        }
        Object objCall = this.caller.call(args);
        return (objCall == Intrinsics2.m33856d() || box == null || (objInvoke = box.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    @Override // p048E7.Caller2
    public M getMember() {
        return this.member;
    }

    @Override // p048E7.Caller2
    public Type getReturnType() {
        return this.caller.getReturnType();
    }
}
