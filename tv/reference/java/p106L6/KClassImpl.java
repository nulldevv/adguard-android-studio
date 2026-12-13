package p106L6;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p007A6.JvmClassMapping;
import p016B6.InterfaceC0107a;
import p017B7.GivenFunctionsMemberScope;
import p017B7.MemberScope3;
import p017B7.ResolutionScope;
import p044E7.MemberDeserializer;
import p062G7.DeserializedClassDescriptor;
import p071H7.StorageManager;
import p079I6.KCallable;
import p079I6.KDeclarationContainer;
import p079I6.KFunction;
import p079I6.KProperty4;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p133O6.CompanionObjectMapping;
import p133O6.CompanionObjectMappingUtils;
import p133O6.KotlinBuiltIns;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.ClassifierDescriptor;
import p160R6.ConstructorDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.Modality;
import p160R6.ModuleDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p160R6.findClassInModule;
import p170S7.collections;
import p187U6.ClassDescriptorImpl;
import p187U6.EmptyPackageFragmentDesciptor;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p205W6.ReflectKotlinClass2;
import p205W6.RuntimeModuleData;
import p232Z6.LookupLocation3;
import p357k7.KotlinClassHeader;
import p367l7.C6529c;
import p367l7.C6540n;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.Sets2;
import p386n6._Arrays;
import p386n6._Collections;
import p387n7.ProtoBufUtil;
import p397o7.JvmProtoBuf;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p437s7.GeneratedMessageLite2;
import p457u7.DescriptorUtils;
import p497y7.DescriptorUtils2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: L6.k, reason: use source file name */
/* JADX INFO: compiled from: KClassImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u00052\u00020\u0006:\u00014B\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001bH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R'\u00102\u001a\u0012\u0012\u000e\u0012\f0-R\b\u0012\u0004\u0012\u00028\u00000\u00000,8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001e\u00106\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003030\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u001a\u00109\u001a\b\u0012\u0004\u0012\u0002070\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00105R\u0016\u0010;\u001a\u0004\u0018\u00010%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010'R\u0016\u0010=\u001a\u0004\u0018\u00010%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010'R \u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000>0\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u00105R\u001e\u0010B\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u00105R\u0016\u0010E\u001a\u0004\u0018\u00018\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\"\u0010H\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00040F8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010GR\u0014\u0010K\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010JR\u0014\u0010\f\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020S8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bW\u0010U¨\u0006Y"}, m19802d2 = {"LL6/k;", "", "T", "LL6/n;", "Lkotlin/reflect/KClass;", "LL6/l;", "LL6/E;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "Lq7/b;", "classId", "LW6/k;", "moduleData", "LR6/e;", "S", "(Lq7/b;LW6/k;)LR6/e;", "R", "Lq7/f;", Action.NAME_ATTRIBUTE, "", "LR6/V;", "I", "(Lq7/f;)Ljava/util/Collection;", "LR6/y;", "E", "", "index", "F", "(I)LR6/V;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "k", "Ljava/lang/Class;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/Class;", "Lm6/g;", "LL6/k$a;", "l", "Lm6/g;", "U", "()Lm6/g;", "data", "LI6/c;", "a", "()Ljava/util/Collection;", "members", "LR6/l;", "D", "constructorDescriptors", "o", "simpleName", "b", "qualifiedName", "LI6/f;", "g", "constructors", DateTokenConverter.CONVERTER_KEY, "nestedClasses", "p", "()Ljava/lang/Object;", "objectInstance", "", "()Ljava/util/List;", "sealedSubclasses", "c", "()Z", "isSealed", "r", "isCompanion", "getClassId", "()Lorg/jetbrains/kotlin/name/ClassId;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "LB7/h;", "getMemberScope$kotlin_reflection", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "memberScope", "getStaticScope$kotlin_reflection", "staticScope", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class KClassImpl<T> extends KDeclarationContainerImpl implements KClass<T>, KClassifierImpl, KTypeParameterOwnerImpl {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Class<T> jClass;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5<KClassImpl<T>.a> data;

    /* JADX INFO: renamed from: L6.k$a */
    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(m19801d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0002¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u0017R-\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d0\u001c8FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\f\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R%\u0010'\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030$0\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\f\u001a\u0004\b&\u0010 R#\u0010,\u001a\u0004\u0018\u00018\u00008FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010(\u0012\u0004\b+\u0010\"\u001a\u0004\b)\u0010*R!\u00100\u001a\b\u0012\u0004\u0012\u00020-0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\f\u001a\u0004\b/\u0010\u0014R!\u00104\u001a\b\u0012\u0004\u0012\u0002010\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\f\u001a\u0004\b3\u0010\u0014R)\u00107\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000$0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\f\u001a\u0004\b6\u0010\u0014R%\u0010:\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\f\u001a\u0004\b2\u0010 R%\u0010<\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\f\u001a\u0004\b5\u0010 R%\u0010>\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\f\u001a\u0004\b;\u0010 R%\u0010?\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\f\u001a\u0004\b=\u0010 R%\u0010@\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\f\u001a\u0004\b\u001e\u0010 R%\u0010A\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b%\u0010 R%\u0010B\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\f\u001a\u0004\b.\u0010 R%\u0010C\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0019\u0010 ¨\u0006D"}, m19802d2 = {"LL6/k$a;", "LL6/n$b;", "LL6/n;", "<init>", "(LL6/k;)V", "Ljava/lang/Class;", "jClass", "", "f", "(Ljava/lang/Class;)Ljava/lang/String;", "LR6/e;", DateTokenConverter.CONVERTER_KEY, "LL6/H$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "", "", "e", "getAnnotations", "()Ljava/util/List;", "annotations", "u", "()Ljava/lang/String;", "simpleName", "g", "s", "qualifiedName", "", "LI6/f;", "h", "j", "()Ljava/util/Collection;", "getConstructors$annotations", "()V", "constructors", "Lkotlin/reflect/KClass;", IntegerTokenConverter.CONVERTER_KEY, "q", "nestedClasses", "Lm6/g;", "r", "()Ljava/lang/Object;", "getObjectInstance$annotations", "objectInstance", "LI6/o;", "k", "getTypeParameters", "typeParameters", "LI6/n;", "l", "getSupertypes", "supertypes", "m", "t", "sealedSubclasses", "LL6/j;", "n", "declaredNonStaticMembers", "o", "declaredStaticMembers", "p", "inheritedNonStaticMembers", "inheritedStaticMembers", "allNonStaticMembers", "allStaticMembers", "declaredMembers", "allMembers", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class a extends KDeclarationContainerImpl.b {

        /* JADX INFO: renamed from: w */
        public static final /* synthetic */ KProperty4<Object>[] f3136w = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "annotations", "getAnnotations()Ljava/util/List;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "simpleName", "getSimpleName()Ljava/lang/String;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "qualifiedName", "getQualifiedName()Ljava/lang/String;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "constructors", "getConstructors()Ljava/util/Collection;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "nestedClasses", "getNestedClasses()Ljava/util/Collection;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "typeParameters", "getTypeParameters()Ljava/util/List;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "supertypes", "getSupertypes()Ljava/util/List;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "allMembers", "getAllMembers()Ljava/util/Collection;"))};

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final ReflectProperties.a descriptor;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final ReflectProperties.a annotations;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final ReflectProperties.a simpleName;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ReflectProperties.a qualifiedName;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final ReflectProperties.a constructors;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final ReflectProperties.a nestedClasses;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Lazy5 objectInstance;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final ReflectProperties.a typeParameters;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final ReflectProperties.a supertypes;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final ReflectProperties.a sealedSubclasses;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final ReflectProperties.a declaredNonStaticMembers;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final ReflectProperties.a declaredStaticMembers;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final ReflectProperties.a inheritedNonStaticMembers;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final ReflectProperties.a inheritedStaticMembers;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        public final ReflectProperties.a allNonStaticMembers;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        public final ReflectProperties.a allStaticMembers;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        public final ReflectProperties.a declaredMembers;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        public final ReflectProperties.a allMembers;

        /* JADX INFO: renamed from: L6.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003 \u0004*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "T", "", "LL6/j;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7696a extends Lambda implements InterfaceC0107a<List<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f3156e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7696a(KClassImpl<T>.a aVar) {
                super(0);
                this.f3156e = aVar;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends KCallableImpl<?>> invoke() {
                return _Collections.m21882H0(this.f3156e.m3872h(), this.f3156e.m3873i());
            }
        }

        /* JADX INFO: renamed from: L6.k$a$b */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003 \u0004*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "T", "", "LL6/j;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC0107a<List<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f3157e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(KClassImpl<T>.a aVar) {
                super(0);
                this.f3157e = aVar;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends KCallableImpl<?>> invoke() {
                return _Collections.m21882H0(this.f3157e.m3876l(), this.f3157e.m3879o());
            }
        }

        /* JADX INFO: renamed from: L6.k$a$c */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003 \u0004*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "T", "", "LL6/j;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC0107a<List<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f3158e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(KClassImpl<T>.a aVar) {
                super(0);
                this.f3158e = aVar;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends KCallableImpl<?>> invoke() {
                return _Collections.m21882H0(this.f3158e.m3877m(), this.f3158e.m3880p());
            }
        }

        /* JADX INFO: renamed from: L6.k$a$d */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0001\"\b\b\u0000\u0010\u0004*\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, m19802d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "T", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class d extends Lambda implements InterfaceC0107a<List<? extends Annotation>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f3159e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(KClassImpl<T>.a aVar) {
                super(0);
                this.f3159e = aVar;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends Annotation> invoke() {
                return C7932N.m3767e(this.f3159e.m3878n());
            }
        }

        /* JADX INFO: renamed from: L6.k$a$e */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003 \u0004*\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "T", "", "LI6/f;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class e extends Lambda implements InterfaceC0107a<List<? extends KFunction<? extends T>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T> f3160e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(KClassImpl<T> kClassImpl) {
                super(0);
                this.f3160e = kClassImpl;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<KFunction<T>> invoke() {
                Collection<ConstructorDescriptor> collectionMo3799D = this.f3160e.mo3799D();
                KClassImpl<T> kClassImpl = this.f3160e;
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(collectionMo3799D, 10));
                Iterator<T> it = collectionMo3799D.iterator();
                while (it.hasNext()) {
                    arrayList.add(new KFunctionImpl(kClassImpl, (ConstructorDescriptor) it.next()));
                }
                return arrayList;
            }
        }

        /* JADX INFO: renamed from: L6.k$a$f */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003 \u0004*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "T", "", "LL6/j;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class f extends Lambda implements InterfaceC0107a<List<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f3161e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(KClassImpl<T>.a aVar) {
                super(0);
                this.f3161e = aVar;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends KCallableImpl<?>> invoke() {
                return _Collections.m21882H0(this.f3161e.m3876l(), this.f3161e.m3877m());
            }
        }

        /* JADX INFO: renamed from: L6.k$a$g */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003 \u0004*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "T", "", "LL6/j;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/Collection;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class g extends Lambda implements InterfaceC0107a<Collection<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T> f3162e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(KClassImpl<T> kClassImpl) {
                super(0);
                this.f3162e = kClassImpl;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<KCallableImpl<?>> invoke() {
                KClassImpl<T> kClassImpl = this.f3162e;
                return kClassImpl.m3900G(kClassImpl.m3856W(), KDeclarationContainerImpl.c.DECLARED);
            }
        }

        /* JADX INFO: renamed from: L6.k$a$h */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003 \u0004*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "T", "", "LL6/j;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/Collection;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class h extends Lambda implements InterfaceC0107a<Collection<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T> f3163e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(KClassImpl<T> kClassImpl) {
                super(0);
                this.f3163e = kClassImpl;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<KCallableImpl<?>> invoke() {
                KClassImpl<T> kClassImpl = this.f3163e;
                return kClassImpl.m3900G(kClassImpl.m3857X(), KDeclarationContainerImpl.c.DECLARED);
            }
        }

        /* JADX INFO: renamed from: L6.k$a$i */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "T", "LR6/e;", "kotlin.jvm.PlatformType", "a", "()LR6/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class i extends Lambda implements InterfaceC0107a<ClassDescriptor> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T> f3164e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(KClassImpl<T> kClassImpl) {
                super(0);
                this.f3164e = kClassImpl;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ClassDescriptor invoke() {
                ClassId classIdM3853T = this.f3164e.m3853T();
                RuntimeModuleData runtimeModuleDataM3914a = this.f3164e.m3854U().getValue().m3914a();
                ClassDescriptor classDescriptorM1283b = (classIdM3853T.m23558k() && this.f3164e.mo3804i().isAnnotationPresent(Metadata.class)) ? runtimeModuleDataM3914a.m7386a().m1283b(classIdM3853T) : findClassInModule.m5866a(runtimeModuleDataM3914a.m7387b(), classIdM3853T);
                return classDescriptorM1283b == null ? this.f3164e.m3852S(classIdM3853T, runtimeModuleDataM3914a) : classDescriptorM1283b;
            }
        }

        /* JADX INFO: renamed from: L6.k$a$j */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003 \u0004*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "T", "", "LL6/j;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/Collection;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class j extends Lambda implements InterfaceC0107a<Collection<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T> f3165e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(KClassImpl<T> kClassImpl) {
                super(0);
                this.f3165e = kClassImpl;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<KCallableImpl<?>> invoke() {
                KClassImpl<T> kClassImpl = this.f3165e;
                return kClassImpl.m3900G(kClassImpl.m3856W(), KDeclarationContainerImpl.c.INHERITED);
            }
        }

        /* JADX INFO: renamed from: L6.k$a$k */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003 \u0004*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "T", "", "LL6/j;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/Collection;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class k extends Lambda implements InterfaceC0107a<Collection<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T> f3166e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(KClassImpl<T> kClassImpl) {
                super(0);
                this.f3166e = kClassImpl;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<KCallableImpl<?>> invoke() {
                KClassImpl<T> kClassImpl = this.f3166e;
                return kClassImpl.m3900G(kClassImpl.m3857X(), KDeclarationContainerImpl.c.INHERITED);
            }
        }

        /* JADX INFO: renamed from: L6.k$a$l */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a6\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00000\u00000\u0003 \u0004*\u001a\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00000\u00000\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "T", "", "LL6/k;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class l extends Lambda implements InterfaceC0107a<List<? extends KClassImpl<? extends Object>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f3167e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(KClassImpl<T>.a aVar) {
                super(0);
                this.f3167e = aVar;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends KClassImpl<? extends Object>> invoke() {
                MemberScope3 memberScope3Mo5799w0 = this.f3167e.m3878n().mo5799w0();
                Intrinsics.m19858e(memberScope3Mo5799w0, "getUnsubstitutedInnerClassesScope(...)");
                Collection collectionM433a = ResolutionScope.a.m433a(memberScope3Mo5799w0, null, null, 3, null);
                ArrayList<DeclarationDescriptor> arrayList = new ArrayList();
                for (T t9 : collectionM433a) {
                    if (!DescriptorUtils.m25294B((DeclarationDescriptor) t9)) {
                        arrayList.add(t9);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (DeclarationDescriptor declarationDescriptor : arrayList) {
                    ClassDescriptor classDescriptor = declarationDescriptor instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptor : null;
                    Class<?> clsM3781s = classDescriptor != null ? C7932N.m3781s(classDescriptor) : null;
                    KClassImpl kClassImpl = clsM3781s != null ? new KClassImpl(clsM3781s) : null;
                    if (kClassImpl != null) {
                        arrayList2.add(kClassImpl);
                    }
                }
                return arrayList2;
            }
        }

        /* JADX INFO: renamed from: L6.k$a$m */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class m extends Lambda implements InterfaceC0107a<T> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f3168e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ KClassImpl<T> f3169i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(KClassImpl<T>.a aVar, KClassImpl<T> kClassImpl) {
                super(0);
                this.f3168e = aVar;
                this.f3169i = kClassImpl;
            }

            @Override // p016B6.InterfaceC0107a
            public final T invoke() {
                ClassDescriptor classDescriptorM3878n = this.f3168e.m3878n();
                if (classDescriptorM3878n.mo1812j() != ClassKind.OBJECT) {
                    return null;
                }
                T t9 = (T) ((!classDescriptorM3878n.mo1817v() || CompanionObjectMappingUtils.m4836a(CompanionObjectMapping.f4020a, classDescriptorM3878n)) ? this.f3169i.mo3804i().getDeclaredField("INSTANCE") : this.f3169i.mo3804i().getEnclosingClass().getDeclaredField(classDescriptorM3878n.getName().m23597e())).get(null);
                Intrinsics.m19857d(t9, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
                return t9;
            }
        }

        /* JADX INFO: renamed from: L6.k$a$n */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "", "T", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class n extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T> f3170e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public n(KClassImpl<T> kClassImpl) {
                super(0);
                this.f3170e = kClassImpl;
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                if (this.f3170e.mo3804i().isAnonymousClass()) {
                    return null;
                }
                ClassId classIdM3853T = this.f3170e.m3853T();
                if (classIdM3853T.m23558k()) {
                    return null;
                }
                return classIdM3853T.m23551b().m23562b();
            }
        }

        /* JADX INFO: renamed from: L6.k$a$o */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a&\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0003 \u0004*\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "T", "", "LL6/k;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class o extends Lambda implements InterfaceC0107a<List<? extends KClassImpl<? extends T>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f3171e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o(KClassImpl<T>.a aVar) {
                super(0);
                this.f3171e = aVar;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<KClassImpl<? extends T>> invoke() {
                Collection<ClassDescriptor> collectionMo1814l = this.f3171e.m3878n().mo1814l();
                Intrinsics.m19858e(collectionMo1814l, "getSealedSubclasses(...)");
                ArrayList arrayList = new ArrayList();
                for (ClassDescriptor classDescriptor : collectionMo1814l) {
                    Intrinsics.m19857d(classDescriptor, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    Class<?> clsM3781s = C7932N.m3781s(classDescriptor);
                    KClassImpl kClassImpl = clsM3781s != null ? new KClassImpl(clsM3781s) : null;
                    if (kClassImpl != null) {
                        arrayList.add(kClassImpl);
                    }
                }
                return arrayList;
            }
        }

        /* JADX INFO: renamed from: L6.k$a$p */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "", "T", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class p extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T> f3172e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ KClassImpl<T>.a f3173i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public p(KClassImpl<T> kClassImpl, KClassImpl<T>.a aVar) {
                super(0);
                this.f3172e = kClassImpl;
                this.f3173i = aVar;
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                if (this.f3172e.mo3804i().isAnonymousClass()) {
                    return null;
                }
                ClassId classIdM3853T = this.f3172e.m3853T();
                if (classIdM3853T.m23558k()) {
                    return this.f3173i.m3870f(this.f3172e.mo3804i());
                }
                String strM23597e = classIdM3853T.m23557j().m23597e();
                Intrinsics.m19858e(strM23597e, "asString(...)");
                return strM23597e;
            }
        }

        /* JADX INFO: renamed from: L6.k$a$q */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "T", "", "LL6/C;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class q extends Lambda implements InterfaceC0107a<List<? extends KTypeImpl>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f3174e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ KClassImpl<T> f3175i;

            /* JADX INFO: renamed from: L6.k$a$q$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: KClassImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "T", "Ljava/lang/reflect/Type;", "a", "()Ljava/lang/reflect/Type;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7697a extends Lambda implements InterfaceC0107a<Type> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ KotlinType2 f3176e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ KClassImpl<T>.a f3177i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ KClassImpl<T> f3178j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7697a(KotlinType2 kotlinType2, KClassImpl<T>.a aVar, KClassImpl<T> kClassImpl) {
                    super(0);
                    this.f3176e = kotlinType2;
                    this.f3177i = aVar;
                    this.f3178j = kClassImpl;
                }

                @Override // p016B6.InterfaceC0107a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Type invoke() {
                    ClassifierDescriptor classifierDescriptorMo1839w = this.f3176e.mo2485J0().mo1839w();
                    if (!(classifierDescriptorMo1839w instanceof ClassDescriptor)) {
                        throw new KotlinReflectionInternalError("Supertype not a class: " + classifierDescriptorMo1839w);
                    }
                    Class<?> clsM3781s = C7932N.m3781s((ClassDescriptor) classifierDescriptorMo1839w);
                    if (clsM3781s == null) {
                        throw new KotlinReflectionInternalError("Unsupported superclass of " + this.f3177i + ": " + classifierDescriptorMo1839w);
                    }
                    if (Intrinsics.m19854a(this.f3178j.mo3804i().getSuperclass(), clsM3781s)) {
                        Type genericSuperclass = this.f3178j.mo3804i().getGenericSuperclass();
                        Intrinsics.m19856c(genericSuperclass);
                        return genericSuperclass;
                    }
                    Class<?>[] interfaces = this.f3178j.mo3804i().getInterfaces();
                    Intrinsics.m19858e(interfaces, "getInterfaces(...)");
                    int iM22187T = _Arrays.m22187T(interfaces, clsM3781s);
                    if (iM22187T >= 0) {
                        Type type = this.f3178j.mo3804i().getGenericInterfaces()[iM22187T];
                        Intrinsics.m19856c(type);
                        return type;
                    }
                    throw new KotlinReflectionInternalError("No superclass of " + this.f3177i + " in Java reflection for " + classifierDescriptorMo1839w);
                }
            }

            /* JADX INFO: renamed from: L6.k$a$q$b */
            /* JADX INFO: compiled from: KClassImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "T", "Ljava/lang/reflect/Type;", "a", "()Ljava/lang/reflect/Type;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC0107a<Type> {

                /* JADX INFO: renamed from: e */
                public static final b f3179e = new b();

                public b() {
                    super(0);
                }

                @Override // p016B6.InterfaceC0107a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Type invoke() {
                    return Object.class;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public q(KClassImpl<T>.a aVar, KClassImpl<T> kClassImpl) {
                super(0);
                this.f3174e = aVar;
                this.f3175i = kClassImpl;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends KTypeImpl> invoke() {
                Collection<KotlinType2> collectionMo2520o = this.f3174e.m3878n().mo1811h().mo2520o();
                Intrinsics.m19858e(collectionMo2520o, "getSupertypes(...)");
                ArrayList arrayList = new ArrayList(collectionMo2520o.size());
                KClassImpl<T>.a aVar = this.f3174e;
                KClassImpl<T> kClassImpl = this.f3175i;
                for (KotlinType2 kotlinType2 : collectionMo2520o) {
                    Intrinsics.m19856c(kotlinType2);
                    arrayList.add(new KTypeImpl(kotlinType2, new C7697a(kotlinType2, aVar, kClassImpl)));
                }
                if (!KotlinBuiltIns.m4894u0(this.f3174e.m3878n())) {
                    if (arrayList.isEmpty()) {
                        KotlinType4 kotlinType4M4926i = DescriptorUtils2.m26262j(this.f3174e.m3878n()).m4926i();
                        Intrinsics.m19858e(kotlinType4M4926i, "getAnyType(...)");
                        arrayList.add(new KTypeImpl(kotlinType4M4926i, b.f3179e));
                    } else {
                        Iterator<T> it = arrayList.iterator();
                        while (it.hasNext()) {
                            ClassKind classKindMo1812j = DescriptorUtils.m25310e(((KTypeImpl) it.next()).getType()).mo1812j();
                            Intrinsics.m19858e(classKindMo1812j, "getKind(...)");
                            if (classKindMo1812j == ClassKind.INTERFACE || classKindMo1812j == ClassKind.ANNOTATION_CLASS) {
                            }
                        }
                        KotlinType4 kotlinType4M4926i2 = DescriptorUtils2.m26262j(this.f3174e.m3878n()).m4926i();
                        Intrinsics.m19858e(kotlinType4M4926i2, "getAnyType(...)");
                        arrayList.add(new KTypeImpl(kotlinType4M4926i2, b.f3179e));
                    }
                }
                return collections.m6156c(arrayList);
            }
        }

        /* JADX INFO: renamed from: L6.k$a$r */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "T", "", "LL6/D;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class r extends Lambda implements InterfaceC0107a<List<? extends KTypeParameterImpl>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f3180e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ KClassImpl<T> f3181i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public r(KClassImpl<T>.a aVar, KClassImpl<T> kClassImpl) {
                super(0);
                this.f3180e = aVar;
                this.f3181i = kClassImpl;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends KTypeParameterImpl> invoke() {
                List<TypeParameterDescriptor> listMo1816t = this.f3180e.m3878n().mo1816t();
                Intrinsics.m19858e(listMo1816t, "getDeclaredTypeParameters(...)");
                KClassImpl<T> kClassImpl = this.f3181i;
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo1816t, 10));
                for (TypeParameterDescriptor typeParameterDescriptor : listMo1816t) {
                    Intrinsics.m19856c(typeParameterDescriptor);
                    arrayList.add(new KTypeParameterImpl(kClassImpl, typeParameterDescriptor));
                }
                return arrayList;
            }
        }

        public a() {
            super();
            this.descriptor = ReflectProperties.m3726b(new i(KClassImpl.this));
            this.annotations = ReflectProperties.m3726b(new d(this));
            this.simpleName = ReflectProperties.m3726b(new p(KClassImpl.this, this));
            this.qualifiedName = ReflectProperties.m3726b(new n(KClassImpl.this));
            this.constructors = ReflectProperties.m3726b(new e(KClassImpl.this));
            this.nestedClasses = ReflectProperties.m3726b(new l(this));
            this.objectInstance = LazyJVM.m21606b(Lazy7.PUBLICATION, new m(this, KClassImpl.this));
            this.typeParameters = ReflectProperties.m3726b(new r(this, KClassImpl.this));
            this.supertypes = ReflectProperties.m3726b(new q(this, KClassImpl.this));
            this.sealedSubclasses = ReflectProperties.m3726b(new o(this));
            this.declaredNonStaticMembers = ReflectProperties.m3726b(new g(KClassImpl.this));
            this.declaredStaticMembers = ReflectProperties.m3726b(new h(KClassImpl.this));
            this.inheritedNonStaticMembers = ReflectProperties.m3726b(new j(KClassImpl.this));
            this.inheritedStaticMembers = ReflectProperties.m3726b(new k(KClassImpl.this));
            this.allNonStaticMembers = ReflectProperties.m3726b(new b(this));
            this.allStaticMembers = ReflectProperties.m3726b(new c(this));
            this.declaredMembers = ReflectProperties.m3726b(new f(this));
            this.allMembers = ReflectProperties.m3726b(new C7696a(this));
        }

        /* JADX INFO: renamed from: f */
        public final String m3870f(Class<?> jClass) {
            String simpleName = jClass.getSimpleName();
            Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                Intrinsics.m19856c(simpleName);
                return Strings2.m7167Q0(simpleName, enclosingMethod.getName() + CoreConstants.DOLLAR, null, 2, null);
            }
            Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                Intrinsics.m19856c(simpleName);
                return Strings2.m7165P0(simpleName, CoreConstants.DOLLAR, null, 2, null);
            }
            Intrinsics.m19856c(simpleName);
            return Strings2.m7167Q0(simpleName, enclosingConstructor.getName() + CoreConstants.DOLLAR, null, 2, null);
        }

        /* JADX INFO: renamed from: g */
        public final Collection<KCallableImpl<?>> m3871g() {
            T tM3730b = this.allMembers.m3730b(this, f3136w[16]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (Collection) tM3730b;
        }

        /* JADX INFO: renamed from: h */
        public final Collection<KCallableImpl<?>> m3872h() {
            T tM3730b = this.allNonStaticMembers.m3730b(this, f3136w[13]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (Collection) tM3730b;
        }

        /* JADX INFO: renamed from: i */
        public final Collection<KCallableImpl<?>> m3873i() {
            T tM3730b = this.allStaticMembers.m3730b(this, f3136w[14]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (Collection) tM3730b;
        }

        /* JADX INFO: renamed from: j */
        public final Collection<KFunction<T>> m3874j() {
            T tM3730b = this.constructors.m3730b(this, f3136w[4]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (Collection) tM3730b;
        }

        /* JADX INFO: renamed from: k */
        public final Collection<KCallableImpl<?>> m3875k() {
            T tM3730b = this.declaredMembers.m3730b(this, f3136w[15]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (Collection) tM3730b;
        }

        /* JADX INFO: renamed from: l */
        public final Collection<KCallableImpl<?>> m3876l() {
            T tM3730b = this.declaredNonStaticMembers.m3730b(this, f3136w[9]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (Collection) tM3730b;
        }

        /* JADX INFO: renamed from: m */
        public final Collection<KCallableImpl<?>> m3877m() {
            T tM3730b = this.declaredStaticMembers.m3730b(this, f3136w[10]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (Collection) tM3730b;
        }

        /* JADX INFO: renamed from: n */
        public final ClassDescriptor m3878n() {
            T tM3730b = this.descriptor.m3730b(this, f3136w[0]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (ClassDescriptor) tM3730b;
        }

        /* JADX INFO: renamed from: o */
        public final Collection<KCallableImpl<?>> m3879o() {
            T tM3730b = this.inheritedNonStaticMembers.m3730b(this, f3136w[11]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (Collection) tM3730b;
        }

        /* JADX INFO: renamed from: p */
        public final Collection<KCallableImpl<?>> m3880p() {
            T tM3730b = this.inheritedStaticMembers.m3730b(this, f3136w[12]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (Collection) tM3730b;
        }

        /* JADX INFO: renamed from: q */
        public final Collection<KClass<?>> m3881q() {
            T tM3730b = this.nestedClasses.m3730b(this, f3136w[5]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (Collection) tM3730b;
        }

        /* JADX INFO: renamed from: r */
        public final T m3882r() {
            return (T) this.objectInstance.getValue();
        }

        /* JADX INFO: renamed from: s */
        public final String m3883s() {
            return (String) this.qualifiedName.m3730b(this, f3136w[3]);
        }

        /* JADX INFO: renamed from: t */
        public final List<KClass<? extends T>> m3884t() {
            T tM3730b = this.sealedSubclasses.m3730b(this, f3136w[8]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (List) tM3730b;
        }

        /* JADX INFO: renamed from: u */
        public final String m3885u() {
            return (String) this.simpleName.m3730b(this, f3136w[2]);
        }
    }

    /* JADX INFO: renamed from: L6.k$b */
    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3182a;

        static {
            int[] iArr = new int[KotlinClassHeader.a.values().length];
            try {
                iArr[KotlinClassHeader.a.FILE_FACADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KotlinClassHeader.a.MULTIFILE_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KotlinClassHeader.a.MULTIFILE_CLASS_PART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[KotlinClassHeader.a.SYNTHETIC_CLASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[KotlinClassHeader.a.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[KotlinClassHeader.a.CLASS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f3182a = iArr;
        }
    }

    /* JADX INFO: renamed from: L6.k$c */
    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"L6/k$c", "LB7/e;", "", "LR6/y;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c extends GivenFunctionsMemberScope {
        public c(ClassDescriptorImpl classDescriptorImpl, StorageManager storageManager) {
            super(storageManager, classDescriptorImpl);
        }

        @Override // p017B7.GivenFunctionsMemberScope
        /* JADX INFO: renamed from: i */
        public List<FunctionDescriptor> mo422i() {
            return Collections5.m22325m();
        }
    }

    /* JADX INFO: renamed from: L6.k$d */
    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\f0\u0002R\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "T", "LL6/k$a;", "LL6/k;", "a", "()LL6/k$a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<KClassImpl<T>.a> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KClassImpl<T> f3183e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(KClassImpl<T> kClassImpl) {
            super(0);
            this.f3183e = kClassImpl;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KClassImpl<T>.a invoke() {
            return this.f3183e.new a();
        }
    }

    /* JADX INFO: renamed from: L6.k$e */
    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class e extends FunctionReference implements Function2<MemberDeserializer, C6540n, PropertyDescriptor2> {

        /* JADX INFO: renamed from: e */
        public static final e f3184e = new e();

        public e() {
            super(2);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "loadProperty";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(MemberDeserializer.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final PropertyDescriptor2 mo26418invoke(MemberDeserializer p9, C6540n p10) {
            Intrinsics.m19859f(p9, "p0");
            Intrinsics.m19859f(p10, "p1");
            return p9.m1348l(p10);
        }
    }

    public KClassImpl(Class<T> jClass) {
        Intrinsics.m19859f(jClass, "jClass");
        this.jClass = jClass;
        this.data = LazyJVM.m21606b(Lazy7.PUBLICATION, new d(this));
    }

    @Override // p106L6.KDeclarationContainerImpl
    /* JADX INFO: renamed from: D */
    public Collection<ConstructorDescriptor> mo3799D() {
        ClassDescriptor classDescriptorMo3723n = mo3723n();
        if (classDescriptorMo3723n.mo1812j() == ClassKind.INTERFACE || classDescriptorMo3723n.mo1812j() == ClassKind.OBJECT) {
            return Collections5.m22325m();
        }
        Collection<ClassConstructorDescriptor> collectionMo1810g = classDescriptorMo3723n.mo1810g();
        Intrinsics.m19858e(collectionMo1810g, "getConstructors(...)");
        return collectionMo1810g;
    }

    @Override // p106L6.KDeclarationContainerImpl
    /* JADX INFO: renamed from: E */
    public Collection<FunctionDescriptor> mo3800E(Name2 name) {
        Intrinsics.m19859f(name, "name");
        MemberScope3 memberScope3M3856W = m3856W();
        LookupLocation3 lookupLocation3 = LookupLocation3.FROM_REFLECTION;
        return _Collections.m21882H0(memberScope3M3856W.mo382a(name, lookupLocation3), m3857X().mo382a(name, lookupLocation3));
    }

    @Override // p106L6.KDeclarationContainerImpl
    /* JADX INFO: renamed from: F */
    public PropertyDescriptor2 mo3801F(int index) {
        Class<?> declaringClass;
        if (Intrinsics.m19854a(mo3804i().getSimpleName(), "DefaultImpls") && (declaringClass = mo3804i().getDeclaringClass()) != null && declaringClass.isInterface()) {
            KClass kClassM222e = JvmClassMapping.m222e(declaringClass);
            Intrinsics.m19857d(kClassM222e, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            return ((KClassImpl) kClassM222e).mo3801F(index);
        }
        ClassDescriptor classDescriptorMo3723n = mo3723n();
        DeserializedClassDescriptor deserializedClassDescriptor = classDescriptorMo3723n instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) classDescriptorMo3723n : null;
        if (deserializedClassDescriptor == null) {
            return null;
        }
        C6529c c6529cM1802X0 = deserializedClassDescriptor.m1802X0();
        GeneratedMessageLite2.f<C6529c, List<C6540n>> classLocalVariable = JvmProtoBuf.f19183j;
        Intrinsics.m19858e(classLocalVariable, "classLocalVariable");
        C6540n c6540n = (C6540n) ProtoBufUtil.m22387b(c6529cM1802X0, classLocalVariable, index);
        if (c6540n != null) {
            return (PropertyDescriptor2) C7932N.m3770h(mo3804i(), c6540n, deserializedClassDescriptor.m1801W0().m1317g(), deserializedClassDescriptor.m1801W0().m1320j(), deserializedClassDescriptor.m1804Z0(), e.f3184e);
        }
        return null;
    }

    @Override // p106L6.KDeclarationContainerImpl
    /* JADX INFO: renamed from: I */
    public Collection<PropertyDescriptor2> mo3802I(Name2 name) {
        Intrinsics.m19859f(name, "name");
        MemberScope3 memberScope3M3856W = m3856W();
        LookupLocation3 lookupLocation3 = LookupLocation3.FROM_REFLECTION;
        return _Collections.m21882H0(memberScope3M3856W.mo384c(name, lookupLocation3), m3857X().mo384c(name, lookupLocation3));
    }

    /* JADX INFO: renamed from: R */
    public final ClassDescriptor m3851R(ClassId classId, RuntimeModuleData moduleData) {
        ModuleDescriptor moduleDescriptorM7387b = moduleData.m7387b();
        FqName fqNameM23555h = classId.m23555h();
        Intrinsics.m19858e(fqNameM23555h, "getPackageFqName(...)");
        ClassDescriptorImpl classDescriptorImpl = new ClassDescriptorImpl(new EmptyPackageFragmentDesciptor(moduleDescriptorM7387b, fqNameM23555h), classId.m23557j(), Modality.FINAL, ClassKind.CLASS, CollectionsJVM.m22317e(moduleData.m7387b().mo3424n().m4925h().mo1936r()), SourceElement.f5097a, false, moduleData.m7386a().m1302u());
        classDescriptorImpl.m6726H0(new c(classDescriptorImpl, moduleData.m7386a().m1302u()), Sets2.m22029d(), null);
        return classDescriptorImpl;
    }

    /* JADX INFO: renamed from: S */
    public final ClassDescriptor m3852S(ClassId classId, RuntimeModuleData moduleData) {
        KotlinClassHeader kotlinClassHeaderMo7375b;
        if (mo3804i().isSynthetic()) {
            return m3851R(classId, moduleData);
        }
        ReflectKotlinClass2 reflectKotlinClass2M7379a = ReflectKotlinClass2.f6135c.m7379a(mo3804i());
        KotlinClassHeader.a aVarM19763c = (reflectKotlinClass2M7379a == null || (kotlinClassHeaderMo7375b = reflectKotlinClass2M7379a.mo7375b()) == null) ? null : kotlinClassHeaderMo7375b.m19763c();
        switch (aVarM19763c == null ? -1 : b.f3182a[aVarM19763c.ordinal()]) {
            case -1:
            case 6:
                throw new KotlinReflectionInternalError("Unresolved class: " + mo3804i() + " (kind = " + aVarM19763c + CoreConstants.RIGHT_PARENTHESIS_CHAR);
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
            case 3:
            case 4:
                return m3851R(classId, moduleData);
            case 5:
                throw new KotlinReflectionInternalError("Unknown class: " + mo3804i() + " (kind = " + aVarM19763c + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
    }

    /* JADX INFO: renamed from: T */
    public final ClassId m3853T() {
        return RuntimeTypeMapper.f3074a.m3754c(mo3804i());
    }

    /* JADX INFO: renamed from: U */
    public final Lazy5<KClassImpl<T>.a> m3854U() {
        return this.data;
    }

    @Override // p106L6.KClassifierImpl
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo3723n() {
        return this.data.getValue().m3878n();
    }

    /* JADX INFO: renamed from: W */
    public final MemberScope3 m3856W() {
        return mo3723n().mo1936r().mo2491o();
    }

    /* JADX INFO: renamed from: X */
    public final MemberScope3 m3857X() {
        MemberScope3 memberScope3Mo1793P = mo3723n().mo1793P();
        Intrinsics.m19858e(memberScope3Mo1793P, "getStaticScope(...)");
        return memberScope3Mo1793P;
    }

    @Override // p079I6.KDeclarationContainer
    /* JADX INFO: renamed from: a */
    public Collection<KCallable<?>> mo2454a() {
        return this.data.getValue().m3871g();
    }

    @Override // p522kotlin.reflect.KClass
    /* JADX INFO: renamed from: b */
    public String mo3858b() {
        return this.data.getValue().m3883s();
    }

    @Override // p522kotlin.reflect.KClass
    /* JADX INFO: renamed from: c */
    public boolean mo3859c() {
        return mo3723n().mo1813k() == Modality.SEALED;
    }

    @Override // p522kotlin.reflect.KClass
    /* JADX INFO: renamed from: d */
    public Collection<KClass<?>> mo3860d() {
        return this.data.getValue().m3881q();
    }

    public boolean equals(Object other) {
        return (other instanceof KClassImpl) && Intrinsics.m19854a(JvmClassMapping.m220c(this), JvmClassMapping.m220c((KClass) other));
    }

    @Override // p522kotlin.reflect.KClass
    /* JADX INFO: renamed from: g */
    public Collection<KFunction<T>> mo3861g() {
        return this.data.getValue().m3874j();
    }

    public int hashCode() {
        return JvmClassMapping.m220c(this).hashCode();
    }

    @Override // p522kotlin.jvm.internal.ClassBasedDeclarationContainer
    /* JADX INFO: renamed from: i */
    public Class<T> mo3804i() {
        return this.jClass;
    }

    @Override // p522kotlin.reflect.KClass
    /* JADX INFO: renamed from: l */
    public List<KClass<? extends T>> mo3862l() {
        return this.data.getValue().m3884t();
    }

    @Override // p522kotlin.reflect.KClass
    /* JADX INFO: renamed from: o */
    public String mo3863o() {
        return this.data.getValue().m3885u();
    }

    @Override // p522kotlin.reflect.KClass
    /* JADX INFO: renamed from: p */
    public T mo3864p() {
        return this.data.getValue().m3882r();
    }

    @Override // p522kotlin.reflect.KClass
    /* JADX INFO: renamed from: r */
    public boolean mo3865r() {
        return mo3723n().mo1817v();
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("class ");
        ClassId classIdM3853T = m3853T();
        FqName fqNameM23555h = classIdM3853T.m23555h();
        Intrinsics.m19858e(fqNameM23555h, "getPackageFqName(...)");
        if (fqNameM23555h.m23564d()) {
            str = "";
        } else {
            str = fqNameM23555h.m23562b() + CoreConstants.DOT;
        }
        String strM23562b = classIdM3853T.m23556i().m23562b();
        Intrinsics.m19858e(strM23562b, "asString(...)");
        sb.append(str + StringsJVM.m7127D(strM23562b, CoreConstants.DOT, CoreConstants.DOLLAR, false, 4, null));
        return sb.toString();
    }
}
