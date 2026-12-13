package p038D7;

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
import p008A7.KCallable;
import p008A7.KDeclarationContainer;
import p008A7.KFunction;
import p008A7.KProperty4;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p068G7.CompanionObjectMapping;
import p068G7.CompanionObjectMappingUtils;
import p068G7.KotlinBuiltIns;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.ClassifierDescriptor;
import p098J7.ConstructorDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.Modality;
import p098J7.ModuleDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.SourceElement;
import p098J7.TypeParameterDescriptor;
import p098J7.findClassInModule;
import p109K8.collections;
import p128M7.ClassDescriptorImpl;
import p128M7.EmptyPackageFragmentDesciptor;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p148O7.ReflectKotlinClass2;
import p148O7.RuntimeModuleData;
import p178R7.LookupLocation3;
import p295c8.KotlinClassHeader;
import p313d8.C7959c;
import p313d8.C7970n;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.Sets2;
import p334f7._Arrays;
import p334f7._Collections;
import p335f8.ProtoBufUtil;
import p346g8.JvmProtoBuf;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p390k8.GeneratedMessageLite2;
import p412m8.DescriptorUtils;
import p456q8.DescriptorUtils2;
import p477s7.JvmClassMapping;
import p488t7.InterfaceC10177a;
import p489t8.GivenFunctionsMemberScope;
import p489t8.MemberScope3;
import p489t8.ResolutionScope;
import p522w8.MemberDeserializer;
import p543y8.DeserializedClassDescriptor;
import p553z8.StorageManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: D7.k, reason: use source file name */
/* JADX INFO: compiled from: KClassImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u00052\u00020\u0006:\u00013B\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001bH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R'\u00101\u001a\u0012\u0012\u000e\u0012\f0,R\b\u0012\u0004\u0012\u00028\u00000\u00000+8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001e\u00105\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002060\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00104R\u0016\u0010:\u001a\u0004\u0018\u00010%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010'R\u0016\u0010<\u001a\u0004\u0018\u00010%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010'R \u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000=0\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u00104R\u001e\u0010A\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u00104R\u0016\u0010D\u001a\u0004\u0018\u00018\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\"\u0010H\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00040E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010JR\u0014\u0010\f\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020S8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bW\u0010U¨\u0006Y"}, m34209d2 = {"LD7/k;", "", "T", "LD7/n;", "Lkotlin/reflect/KClass;", "LD7/l;", "LD7/E;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "Li8/b;", "classId", "LO7/k;", "moduleData", "LJ7/e;", "S", "(Li8/b;LO7/k;)LJ7/e;", "R", "Li8/f;", Action.NAME_ATTRIBUTE, "", "LJ7/V;", "I", "(Li8/f;)Ljava/util/Collection;", "LJ7/y;", "E", "", "index", "F", "(I)LJ7/V;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "k", "Ljava/lang/Class;", "()Ljava/lang/Class;", "Le7/g;", "LD7/k$a;", "l", "Le7/g;", "U", "()Le7/g;", "data", "LA7/c;", "a", "()Ljava/util/Collection;", "members", "LJ7/l;", "D", "constructorDescriptors", "o", "simpleName", DateTokenConverter.CONVERTER_KEY, "qualifiedName", "LA7/f;", "g", "constructors", IntegerTokenConverter.CONVERTER_KEY, "nestedClasses", "p", "()Ljava/lang/Object;", "objectInstance", "", "m", "()Ljava/util/List;", "sealedSubclasses", "c", "()Z", "isSealed", "r", "isCompanion", "getClassId", "()Lorg/jetbrains/kotlin/name/ClassId;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "Lt8/h;", "getMemberScope$kotlin_reflection", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "memberScope", "getStaticScope$kotlin_reflection", "staticScope", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class KClassImpl<T> extends KDeclarationContainerImpl implements KClass<T>, KClassifierImpl, KTypeParameterOwnerImpl {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Class<T> jClass;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5<KClassImpl<T>.a> data;

    /* JADX INFO: renamed from: D7.k$a */
    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(m34208d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0002¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u0017R-\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d0\u001c8FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\f\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R%\u0010'\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030$0\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\f\u001a\u0004\b&\u0010 R#\u0010,\u001a\u0004\u0018\u00018\u00008FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010(\u0012\u0004\b+\u0010\"\u001a\u0004\b)\u0010*R!\u00100\u001a\b\u0012\u0004\u0012\u00020-0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\f\u001a\u0004\b/\u0010\u0014R!\u00104\u001a\b\u0012\u0004\u0012\u0002010\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\f\u001a\u0004\b3\u0010\u0014R)\u00107\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000$0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\f\u001a\u0004\b6\u0010\u0014R%\u0010:\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\f\u001a\u0004\b2\u0010 R%\u0010<\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\f\u001a\u0004\b5\u0010 R%\u0010>\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\f\u001a\u0004\b;\u0010 R%\u0010?\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\f\u001a\u0004\b=\u0010 R%\u0010@\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\f\u001a\u0004\b\u001e\u0010 R%\u0010A\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b%\u0010 R%\u0010B\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\f\u001a\u0004\b.\u0010 R%\u0010C\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0019\u0010 ¨\u0006D"}, m34209d2 = {"LD7/k$a;", "LD7/n$b;", "LD7/n;", "<init>", "(LD7/k;)V", "Ljava/lang/Class;", "jClass", "", "f", "(Ljava/lang/Class;)Ljava/lang/String;", "LJ7/e;", DateTokenConverter.CONVERTER_KEY, "LD7/H$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "", "", "e", "getAnnotations", "()Ljava/util/List;", "annotations", "u", "()Ljava/lang/String;", "simpleName", "g", "s", "qualifiedName", "", "LA7/f;", "h", "j", "()Ljava/util/Collection;", "getConstructors$annotations", "()V", "constructors", "Lkotlin/reflect/KClass;", IntegerTokenConverter.CONVERTER_KEY, "q", "nestedClasses", "Le7/g;", "r", "()Ljava/lang/Object;", "getObjectInstance$annotations", "objectInstance", "LA7/o;", "k", "getTypeParameters", "typeParameters", "LA7/n;", "l", "getSupertypes", "supertypes", "m", "t", "sealedSubclasses", "LD7/j;", "n", "declaredNonStaticMembers", "o", "declaredStaticMembers", "p", "inheritedNonStaticMembers", "inheritedStaticMembers", "allNonStaticMembers", "allStaticMembers", "declaredMembers", "allMembers", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class a extends KDeclarationContainerImpl.b {

        /* JADX INFO: renamed from: w */
        public static final /* synthetic */ KProperty4<Object>[] f1248w = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "annotations", "getAnnotations()Ljava/util/List;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "simpleName", "getSimpleName()Ljava/lang/String;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "qualifiedName", "getQualifiedName()Ljava/lang/String;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "constructors", "getConstructors()Ljava/util/Collection;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "nestedClasses", "getNestedClasses()Ljava/util/Collection;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "typeParameters", "getTypeParameters()Ljava/util/List;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "supertypes", "getSupertypes()Ljava/util/List;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "allMembers", "getAllMembers()Ljava/util/Collection;"))};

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

        /* JADX INFO: renamed from: D7.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003 \u0004*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "T", "", "LD7/j;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10851a extends Lambda implements InterfaceC10177a<List<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f1268e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10851a(KClassImpl<T>.a aVar) {
                super(0);
                this.f1268e = aVar;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends KCallableImpl<?>> invoke() {
                return _Collections.m28174H0(this.f1268e.m2028h(), this.f1268e.m2029i());
            }
        }

        /* JADX INFO: renamed from: D7.k$a$b */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003 \u0004*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "T", "", "LD7/j;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<List<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f1269e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(KClassImpl<T>.a aVar) {
                super(0);
                this.f1269e = aVar;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends KCallableImpl<?>> invoke() {
                return _Collections.m28174H0(this.f1269e.m2032l(), this.f1269e.m2035o());
            }
        }

        /* JADX INFO: renamed from: D7.k$a$c */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003 \u0004*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "T", "", "LD7/j;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<List<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f1270e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(KClassImpl<T>.a aVar) {
                super(0);
                this.f1270e = aVar;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends KCallableImpl<?>> invoke() {
                return _Collections.m28174H0(this.f1270e.m2033m(), this.f1270e.m2036p());
            }
        }

        /* JADX INFO: renamed from: D7.k$a$d */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0001\"\b\b\u0000\u0010\u0004*\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, m34209d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "T", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class d extends Lambda implements InterfaceC10177a<List<? extends Annotation>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f1271e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(KClassImpl<T>.a aVar) {
                super(0);
                this.f1271e = aVar;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends Annotation> invoke() {
                return C11746N.m1923e(this.f1271e.m2034n());
            }
        }

        /* JADX INFO: renamed from: D7.k$a$e */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003 \u0004*\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "T", "", "LA7/f;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements InterfaceC10177a<List<? extends KFunction<? extends T>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T> f1272e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(KClassImpl<T> kClassImpl) {
                super(0);
                this.f1272e = kClassImpl;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<KFunction<T>> invoke() {
                Collection<ConstructorDescriptor> collectionMo1955D = this.f1272e.mo1955D();
                KClassImpl<T> kClassImpl = this.f1272e;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(collectionMo1955D, 10));
                Iterator<T> it = collectionMo1955D.iterator();
                while (it.hasNext()) {
                    arrayList.add(new KFunctionImpl(kClassImpl, (ConstructorDescriptor) it.next()));
                }
                return arrayList;
            }
        }

        /* JADX INFO: renamed from: D7.k$a$f */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003 \u0004*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "T", "", "LD7/j;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements InterfaceC10177a<List<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f1273e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(KClassImpl<T>.a aVar) {
                super(0);
                this.f1273e = aVar;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends KCallableImpl<?>> invoke() {
                return _Collections.m28174H0(this.f1273e.m2032l(), this.f1273e.m2033m());
            }
        }

        /* JADX INFO: renamed from: D7.k$a$g */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003 \u0004*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "T", "", "LD7/j;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/Collection;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g extends Lambda implements InterfaceC10177a<Collection<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T> f1274e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(KClassImpl<T> kClassImpl) {
                super(0);
                this.f1274e = kClassImpl;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<KCallableImpl<?>> invoke() {
                KClassImpl<T> kClassImpl = this.f1274e;
                return kClassImpl.m2057G(kClassImpl.m2012W(), KDeclarationContainerImpl.c.DECLARED);
            }
        }

        /* JADX INFO: renamed from: D7.k$a$h */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003 \u0004*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "T", "", "LD7/j;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/Collection;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class h extends Lambda implements InterfaceC10177a<Collection<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T> f1275e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(KClassImpl<T> kClassImpl) {
                super(0);
                this.f1275e = kClassImpl;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<KCallableImpl<?>> invoke() {
                KClassImpl<T> kClassImpl = this.f1275e;
                return kClassImpl.m2057G(kClassImpl.m2013X(), KDeclarationContainerImpl.c.DECLARED);
            }
        }

        /* JADX INFO: renamed from: D7.k$a$i */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "T", "LJ7/e;", "kotlin.jvm.PlatformType", "a", "()LJ7/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class i extends Lambda implements InterfaceC10177a<ClassDescriptor> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T> f1276e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(KClassImpl<T> kClassImpl) {
                super(0);
                this.f1276e = kClassImpl;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ClassDescriptor invoke() {
                ClassId classIdM2009T = this.f1276e.m2009T();
                RuntimeModuleData runtimeModuleDataM2071a = this.f1276e.m2010U().getValue().m2071a();
                ClassDescriptor classDescriptorM39647b = (classIdM2009T.m29861k() && this.f1276e.mo1960k().isAnnotationPresent(Metadata.class)) ? runtimeModuleDataM2071a.m9320a().m39647b(classIdM2009T) : findClassInModule.m6987a(runtimeModuleDataM2071a.m9321b(), classIdM2009T);
                return classDescriptorM39647b == null ? this.f1276e.m2008S(classIdM2009T, runtimeModuleDataM2071a) : classDescriptorM39647b;
            }
        }

        /* JADX INFO: renamed from: D7.k$a$j */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003 \u0004*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "T", "", "LD7/j;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/Collection;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class j extends Lambda implements InterfaceC10177a<Collection<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T> f1277e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(KClassImpl<T> kClassImpl) {
                super(0);
                this.f1277e = kClassImpl;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<KCallableImpl<?>> invoke() {
                KClassImpl<T> kClassImpl = this.f1277e;
                return kClassImpl.m2057G(kClassImpl.m2012W(), KDeclarationContainerImpl.c.INHERITED);
            }
        }

        /* JADX INFO: renamed from: D7.k$a$k */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003 \u0004*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "T", "", "LD7/j;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/Collection;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class k extends Lambda implements InterfaceC10177a<Collection<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T> f1278e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(KClassImpl<T> kClassImpl) {
                super(0);
                this.f1278e = kClassImpl;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<KCallableImpl<?>> invoke() {
                KClassImpl<T> kClassImpl = this.f1278e;
                return kClassImpl.m2057G(kClassImpl.m2013X(), KDeclarationContainerImpl.c.INHERITED);
            }
        }

        /* JADX INFO: renamed from: D7.k$a$l */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a6\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00000\u00000\u0003 \u0004*\u001a\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00000\u00000\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "T", "", "LD7/k;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class l extends Lambda implements InterfaceC10177a<List<? extends KClassImpl<? extends Object>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f1279e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(KClassImpl<T>.a aVar) {
                super(0);
                this.f1279e = aVar;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends KClassImpl<? extends Object>> invoke() {
                MemberScope3 memberScope3Mo6915s0 = this.f1279e.m2034n().mo6915s0();
                Intrinsics3.m34266f(memberScope3Mo6915s0, "getUnsubstitutedInnerClassesScope(...)");
                Collection collectionM38221a = ResolutionScope.a.m38221a(memberScope3Mo6915s0, null, null, 3, null);
                ArrayList<DeclarationDescriptor> arrayList = new ArrayList();
                for (T t10 : collectionM38221a) {
                    if (!DescriptorUtils.m35167B((DeclarationDescriptor) t10)) {
                        arrayList.add(t10);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (DeclarationDescriptor declarationDescriptor : arrayList) {
                    ClassDescriptor classDescriptor = declarationDescriptor instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptor : null;
                    Class<?> clsM1937s = classDescriptor != null ? C11746N.m1937s(classDescriptor) : null;
                    KClassImpl kClassImpl = clsM1937s != null ? new KClassImpl(clsM1937s) : null;
                    if (kClassImpl != null) {
                        arrayList2.add(kClassImpl);
                    }
                }
                return arrayList2;
            }
        }

        /* JADX INFO: renamed from: D7.k$a$m */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class m extends Lambda implements InterfaceC10177a<T> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f1280e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ KClassImpl<T> f1281i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(KClassImpl<T>.a aVar, KClassImpl<T> kClassImpl) {
                super(0);
                this.f1280e = aVar;
                this.f1281i = kClassImpl;
            }

            @Override // p488t7.InterfaceC10177a
            public final T invoke() {
                ClassDescriptor classDescriptorM2034n = this.f1280e.m2034n();
                if (classDescriptorM2034n.mo4438j() != ClassKind.OBJECT) {
                    return null;
                }
                T t10 = (T) ((!classDescriptorM2034n.mo4443w() || CompanionObjectMappingUtils.m3895a(CompanionObjectMapping.f2686a, classDescriptorM2034n)) ? this.f1281i.mo1960k().getDeclaredField("INSTANCE") : this.f1281i.mo1960k().getEnclosingClass().getDeclaredField(classDescriptorM2034n.getName().m29900d())).get(null);
                Intrinsics3.m34265e(t10, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
                return t10;
            }
        }

        /* JADX INFO: renamed from: D7.k$a$n */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "", "T", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class n extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T> f1282e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public n(KClassImpl<T> kClassImpl) {
                super(0);
                this.f1282e = kClassImpl;
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                if (this.f1282e.mo1960k().isAnonymousClass()) {
                    return null;
                }
                ClassId classIdM2009T = this.f1282e.m2009T();
                if (classIdM2009T.m29861k()) {
                    return null;
                }
                return classIdM2009T.m29854b().m29865b();
            }
        }

        /* JADX INFO: renamed from: D7.k$a$o */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a&\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0003 \u0004*\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "T", "", "LD7/k;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class o extends Lambda implements InterfaceC10177a<List<? extends KClassImpl<? extends T>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f1283e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o(KClassImpl<T>.a aVar) {
                super(0);
                this.f1283e = aVar;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<KClassImpl<? extends T>> invoke() {
                Collection<ClassDescriptor> collectionMo4439m = this.f1283e.m2034n().mo4439m();
                Intrinsics3.m34266f(collectionMo4439m, "getSealedSubclasses(...)");
                ArrayList arrayList = new ArrayList();
                for (ClassDescriptor classDescriptor : collectionMo4439m) {
                    Intrinsics3.m34265e(classDescriptor, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    Class<?> clsM1937s = C11746N.m1937s(classDescriptor);
                    KClassImpl kClassImpl = clsM1937s != null ? new KClassImpl(clsM1937s) : null;
                    if (kClassImpl != null) {
                        arrayList.add(kClassImpl);
                    }
                }
                return arrayList;
            }
        }

        /* JADX INFO: renamed from: D7.k$a$p */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "", "T", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class p extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T> f1284e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ KClassImpl<T>.a f1285i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public p(KClassImpl<T> kClassImpl, KClassImpl<T>.a aVar) {
                super(0);
                this.f1284e = kClassImpl;
                this.f1285i = aVar;
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                if (this.f1284e.mo1960k().isAnonymousClass()) {
                    return null;
                }
                ClassId classIdM2009T = this.f1284e.m2009T();
                if (classIdM2009T.m29861k()) {
                    return this.f1285i.m2026f(this.f1284e.mo1960k());
                }
                String strM29900d = classIdM2009T.m29860j().m29900d();
                Intrinsics3.m34266f(strM29900d, "asString(...)");
                return strM29900d;
            }
        }

        /* JADX INFO: renamed from: D7.k$a$q */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "T", "", "LD7/C;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class q extends Lambda implements InterfaceC10177a<List<? extends KTypeImpl>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f1286e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ KClassImpl<T> f1287i;

            /* JADX INFO: renamed from: D7.k$a$q$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: KClassImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "T", "Ljava/lang/reflect/Type;", "a", "()Ljava/lang/reflect/Type;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10852a extends Lambda implements InterfaceC10177a<Type> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ KotlinType2 f1288e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ KClassImpl<T>.a f1289i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ KClassImpl<T> f1290j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10852a(KotlinType2 kotlinType2, KClassImpl<T>.a aVar, KClassImpl<T> kClassImpl) {
                    super(0);
                    this.f1288e = kotlinType2;
                    this.f1289i = aVar;
                    this.f1290j = kClassImpl;
                }

                @Override // p488t7.InterfaceC10177a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Type invoke() {
                    ClassifierDescriptor classifierDescriptorMo290r = this.f1288e.mo253J0().mo290r();
                    if (!(classifierDescriptorMo290r instanceof ClassDescriptor)) {
                        throw new KotlinReflectionInternalError("Supertype not a class: " + classifierDescriptorMo290r);
                    }
                    Class<?> clsM1937s = C11746N.m1937s((ClassDescriptor) classifierDescriptorMo290r);
                    if (clsM1937s == null) {
                        throw new KotlinReflectionInternalError("Unsupported superclass of " + this.f1289i + ": " + classifierDescriptorMo290r);
                    }
                    if (Intrinsics3.m34262b(this.f1290j.mo1960k().getSuperclass(), clsM1937s)) {
                        Type genericSuperclass = this.f1290j.mo1960k().getGenericSuperclass();
                        Intrinsics3.m34264d(genericSuperclass);
                        return genericSuperclass;
                    }
                    Class<?>[] interfaces = this.f1290j.mo1960k().getInterfaces();
                    Intrinsics3.m34266f(interfaces, "getInterfaces(...)");
                    int iM28486T = _Arrays.m28486T(interfaces, clsM1937s);
                    if (iM28486T >= 0) {
                        Type type = this.f1290j.mo1960k().getGenericInterfaces()[iM28486T];
                        Intrinsics3.m34264d(type);
                        return type;
                    }
                    throw new KotlinReflectionInternalError("No superclass of " + this.f1289i + " in Java reflection for " + classifierDescriptorMo290r);
                }
            }

            /* JADX INFO: renamed from: D7.k$a$q$b */
            /* JADX INFO: compiled from: KClassImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "T", "Ljava/lang/reflect/Type;", "a", "()Ljava/lang/reflect/Type;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC10177a<Type> {

                /* JADX INFO: renamed from: e */
                public static final b f1291e = new b();

                public b() {
                    super(0);
                }

                @Override // p488t7.InterfaceC10177a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Type invoke() {
                    return Object.class;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public q(KClassImpl<T>.a aVar, KClassImpl<T> kClassImpl) {
                super(0);
                this.f1286e = aVar;
                this.f1287i = kClassImpl;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends KTypeImpl> invoke() {
                Collection<KotlinType2> collectionMo288p = this.f1286e.m2034n().mo4437h().mo288p();
                Intrinsics3.m34266f(collectionMo288p, "getSupertypes(...)");
                ArrayList arrayList = new ArrayList(collectionMo288p.size());
                KClassImpl<T>.a aVar = this.f1286e;
                KClassImpl<T> kClassImpl = this.f1287i;
                for (KotlinType2 kotlinType2 : collectionMo288p) {
                    Intrinsics3.m34264d(kotlinType2);
                    arrayList.add(new KTypeImpl(kotlinType2, new C10852a(kotlinType2, aVar, kClassImpl)));
                }
                if (!KotlinBuiltIns.m3953u0(this.f1286e.m2034n())) {
                    if (arrayList.isEmpty()) {
                        KotlinType4 kotlinType4M3985i = DescriptorUtils2.m37637j(this.f1286e.m2034n()).m3985i();
                        Intrinsics3.m34266f(kotlinType4M3985i, "getAnyType(...)");
                        arrayList.add(new KTypeImpl(kotlinType4M3985i, b.f1291e));
                    } else {
                        Iterator<T> it = arrayList.iterator();
                        while (it.hasNext()) {
                            ClassKind classKindMo4438j = DescriptorUtils.m35183e(((KTypeImpl) it.next()).getType()).mo4438j();
                            Intrinsics3.m34266f(classKindMo4438j, "getKind(...)");
                            if (classKindMo4438j == ClassKind.INTERFACE || classKindMo4438j == ClassKind.ANNOTATION_CLASS) {
                            }
                        }
                        KotlinType4 kotlinType4M3985i2 = DescriptorUtils2.m37637j(this.f1286e.m2034n()).m3985i();
                        Intrinsics3.m34266f(kotlinType4M3985i2, "getAnyType(...)");
                        arrayList.add(new KTypeImpl(kotlinType4M3985i2, b.f1291e));
                    }
                }
                return collections.m7230c(arrayList);
            }
        }

        /* JADX INFO: renamed from: D7.k$a$r */
        /* JADX INFO: compiled from: KClassImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "T", "", "LD7/D;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class r extends Lambda implements InterfaceC10177a<List<? extends KTypeParameterImpl>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KClassImpl<T>.a f1292e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ KClassImpl<T> f1293i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public r(KClassImpl<T>.a aVar, KClassImpl<T> kClassImpl) {
                super(0);
                this.f1292e = aVar;
                this.f1293i = kClassImpl;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends KTypeParameterImpl> invoke() {
                List<TypeParameterDescriptor> listMo4440t = this.f1292e.m2034n().mo4440t();
                Intrinsics3.m34266f(listMo4440t, "getDeclaredTypeParameters(...)");
                KClassImpl<T> kClassImpl = this.f1293i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo4440t, 10));
                for (TypeParameterDescriptor typeParameterDescriptor : listMo4440t) {
                    Intrinsics3.m34264d(typeParameterDescriptor);
                    arrayList.add(new KTypeParameterImpl(kClassImpl, typeParameterDescriptor));
                }
                return arrayList;
            }
        }

        public a() {
            super();
            this.descriptor = ReflectProperties.m1883c(new i(KClassImpl.this));
            this.annotations = ReflectProperties.m1883c(new d(this));
            this.simpleName = ReflectProperties.m1883c(new p(KClassImpl.this, this));
            this.qualifiedName = ReflectProperties.m1883c(new n(KClassImpl.this));
            this.constructors = ReflectProperties.m1883c(new e(KClassImpl.this));
            this.nestedClasses = ReflectProperties.m1883c(new l(this));
            this.objectInstance = LazyJVM.m27661a(Lazy7.PUBLICATION, new m(this, KClassImpl.this));
            this.typeParameters = ReflectProperties.m1883c(new r(this, KClassImpl.this));
            this.supertypes = ReflectProperties.m1883c(new q(this, KClassImpl.this));
            this.sealedSubclasses = ReflectProperties.m1883c(new o(this));
            this.declaredNonStaticMembers = ReflectProperties.m1883c(new g(KClassImpl.this));
            this.declaredStaticMembers = ReflectProperties.m1883c(new h(KClassImpl.this));
            this.inheritedNonStaticMembers = ReflectProperties.m1883c(new j(KClassImpl.this));
            this.inheritedStaticMembers = ReflectProperties.m1883c(new k(KClassImpl.this));
            this.allNonStaticMembers = ReflectProperties.m1883c(new b(this));
            this.allStaticMembers = ReflectProperties.m1883c(new c(this));
            this.declaredMembers = ReflectProperties.m1883c(new f(this));
            this.allMembers = ReflectProperties.m1883c(new C10851a(this));
        }

        /* JADX INFO: renamed from: f */
        public final String m2026f(Class<?> jClass) {
            String simpleName = jClass.getSimpleName();
            Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                Intrinsics3.m34264d(simpleName);
                return Strings2.m9021Q0(simpleName, enclosingMethod.getName() + CoreConstants.DOLLAR, null, 2, null);
            }
            Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                Intrinsics3.m34264d(simpleName);
                return Strings2.m9019P0(simpleName, CoreConstants.DOLLAR, null, 2, null);
            }
            Intrinsics3.m34264d(simpleName);
            return Strings2.m9021Q0(simpleName, enclosingConstructor.getName() + CoreConstants.DOLLAR, null, 2, null);
        }

        /* JADX INFO: renamed from: g */
        public final Collection<KCallableImpl<?>> m2027g() {
            T tM1886b = this.allMembers.m1886b(this, f1248w[16]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (Collection) tM1886b;
        }

        /* JADX INFO: renamed from: h */
        public final Collection<KCallableImpl<?>> m2028h() {
            T tM1886b = this.allNonStaticMembers.m1886b(this, f1248w[13]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (Collection) tM1886b;
        }

        /* JADX INFO: renamed from: i */
        public final Collection<KCallableImpl<?>> m2029i() {
            T tM1886b = this.allStaticMembers.m1886b(this, f1248w[14]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (Collection) tM1886b;
        }

        /* JADX INFO: renamed from: j */
        public final Collection<KFunction<T>> m2030j() {
            T tM1886b = this.constructors.m1886b(this, f1248w[4]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (Collection) tM1886b;
        }

        /* JADX INFO: renamed from: k */
        public final Collection<KCallableImpl<?>> m2031k() {
            T tM1886b = this.declaredMembers.m1886b(this, f1248w[15]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (Collection) tM1886b;
        }

        /* JADX INFO: renamed from: l */
        public final Collection<KCallableImpl<?>> m2032l() {
            T tM1886b = this.declaredNonStaticMembers.m1886b(this, f1248w[9]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (Collection) tM1886b;
        }

        /* JADX INFO: renamed from: m */
        public final Collection<KCallableImpl<?>> m2033m() {
            T tM1886b = this.declaredStaticMembers.m1886b(this, f1248w[10]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (Collection) tM1886b;
        }

        /* JADX INFO: renamed from: n */
        public final ClassDescriptor m2034n() {
            T tM1886b = this.descriptor.m1886b(this, f1248w[0]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (ClassDescriptor) tM1886b;
        }

        /* JADX INFO: renamed from: o */
        public final Collection<KCallableImpl<?>> m2035o() {
            T tM1886b = this.inheritedNonStaticMembers.m1886b(this, f1248w[11]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (Collection) tM1886b;
        }

        /* JADX INFO: renamed from: p */
        public final Collection<KCallableImpl<?>> m2036p() {
            T tM1886b = this.inheritedStaticMembers.m1886b(this, f1248w[12]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (Collection) tM1886b;
        }

        /* JADX INFO: renamed from: q */
        public final Collection<KClass<?>> m2037q() {
            T tM1886b = this.nestedClasses.m1886b(this, f1248w[5]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (Collection) tM1886b;
        }

        /* JADX INFO: renamed from: r */
        public final T m2038r() {
            return (T) this.objectInstance.getValue();
        }

        /* JADX INFO: renamed from: s */
        public final String m2039s() {
            return (String) this.qualifiedName.m1886b(this, f1248w[3]);
        }

        /* JADX INFO: renamed from: t */
        public final List<KClass<? extends T>> m2040t() {
            T tM1886b = this.sealedSubclasses.m1886b(this, f1248w[8]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (List) tM1886b;
        }

        /* JADX INFO: renamed from: u */
        public final String m2041u() {
            return (String) this.simpleName.m1886b(this, f1248w[2]);
        }
    }

    /* JADX INFO: renamed from: D7.k$b */
    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1294a;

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
            f1294a = iArr;
        }
    }

    /* JADX INFO: renamed from: D7.k$c */
    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"D7/k$c", "Lt8/e;", "", "LJ7/y;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends GivenFunctionsMemberScope {
        public c(ClassDescriptorImpl classDescriptorImpl, StorageManager storageManager) {
            super(storageManager, classDescriptorImpl);
        }

        @Override // p489t8.GivenFunctionsMemberScope
        /* JADX INFO: renamed from: i */
        public List<FunctionDescriptor> mo2049i() {
            return Collections4.m28624m();
        }
    }

    /* JADX INFO: renamed from: D7.k$d */
    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\f0\u0002R\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "T", "LD7/k$a;", "LD7/k;", "a", "()LD7/k$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<KClassImpl<T>.a> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KClassImpl<T> f1295e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(KClassImpl<T> kClassImpl) {
            super(0);
            this.f1295e = kClassImpl;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KClassImpl<T>.a invoke() {
            return this.f1295e.new a();
        }
    }

    /* JADX INFO: renamed from: D7.k$e */
    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e extends FunctionReference implements Function2<MemberDeserializer, C7970n, PropertyDescriptor2> {

        /* JADX INFO: renamed from: e */
        public static final e f1296e = new e();

        public e() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PropertyDescriptor2 mo40893invoke(MemberDeserializer p10, C7970n p11) {
            Intrinsics3.m34267g(p10, "p0");
            Intrinsics3.m34267g(p11, "p1");
            return p10.m39707l(p11);
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "loadProperty";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(MemberDeserializer.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
        }
    }

    public KClassImpl(Class<T> jClass) {
        Intrinsics3.m34267g(jClass, "jClass");
        this.jClass = jClass;
        this.data = LazyJVM.m27661a(Lazy7.PUBLICATION, new d(this));
    }

    @Override // p038D7.KDeclarationContainerImpl
    /* JADX INFO: renamed from: D */
    public Collection<ConstructorDescriptor> mo1955D() {
        ClassDescriptor classDescriptorMo1876b = mo1876b();
        if (classDescriptorMo1876b.mo4438j() == ClassKind.INTERFACE || classDescriptorMo1876b.mo4438j() == ClassKind.OBJECT) {
            return Collections4.m28624m();
        }
        Collection<ClassConstructorDescriptor> collectionMo4436g = classDescriptorMo1876b.mo4436g();
        Intrinsics3.m34266f(collectionMo4436g, "getConstructors(...)");
        return collectionMo4436g;
    }

    @Override // p038D7.KDeclarationContainerImpl
    /* JADX INFO: renamed from: E */
    public Collection<FunctionDescriptor> mo1956E(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        MemberScope3 memberScope3M2012W = m2012W();
        LookupLocation3 lookupLocation3 = LookupLocation3.FROM_REFLECTION;
        return _Collections.m28174H0(memberScope3M2012W.mo1454c(name, lookupLocation3), m2013X().mo1454c(name, lookupLocation3));
    }

    @Override // p038D7.KDeclarationContainerImpl
    /* JADX INFO: renamed from: F */
    public PropertyDescriptor2 mo1957F(int index) {
        Class<?> declaringClass;
        if (Intrinsics3.m34262b(mo1960k().getSimpleName(), "DefaultImpls") && (declaringClass = mo1960k().getDeclaringClass()) != null && declaringClass.isInterface()) {
            KClass kClassM37986e = JvmClassMapping.m37986e(declaringClass);
            Intrinsics3.m34265e(kClassM37986e, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            return ((KClassImpl) kClassM37986e).mo1957F(index);
        }
        ClassDescriptor classDescriptorMo1876b = mo1876b();
        DeserializedClassDescriptor deserializedClassDescriptor = classDescriptorMo1876b instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) classDescriptorMo1876b : null;
        if (deserializedClassDescriptor == null) {
            return null;
        }
        C7959c c7959cM40474X0 = deserializedClassDescriptor.m40474X0();
        GeneratedMessageLite2.f<C7959c, List<C7970n>> classLocalVariable = JvmProtoBuf.f32441j;
        Intrinsics3.m34266f(classLocalVariable, "classLocalVariable");
        C7970n c7970n = (C7970n) ProtoBufUtil.m28686b(c7959cM40474X0, classLocalVariable, index);
        if (c7970n != null) {
            return (PropertyDescriptor2) C11746N.m1926h(mo1960k(), c7970n, deserializedClassDescriptor.m40473W0().m39681g(), deserializedClassDescriptor.m40473W0().m39684j(), deserializedClassDescriptor.m40476Z0(), e.f1296e);
        }
        return null;
    }

    @Override // p038D7.KDeclarationContainerImpl
    /* JADX INFO: renamed from: I */
    public Collection<PropertyDescriptor2> mo1958I(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        MemberScope3 memberScope3M2012W = m2012W();
        LookupLocation3 lookupLocation3 = LookupLocation3.FROM_REFLECTION;
        return _Collections.m28174H0(memberScope3M2012W.mo1452a(name, lookupLocation3), m2013X().mo1452a(name, lookupLocation3));
    }

    /* JADX INFO: renamed from: R */
    public final ClassDescriptor m2007R(ClassId classId, RuntimeModuleData moduleData) {
        ModuleDescriptor moduleDescriptorM9321b = moduleData.m9321b();
        FqName fqNameM29858h = classId.m29858h();
        Intrinsics3.m34266f(fqNameM29858h, "getPackageFqName(...)");
        ClassDescriptorImpl classDescriptorImpl = new ClassDescriptorImpl(new EmptyPackageFragmentDesciptor(moduleDescriptorM9321b, fqNameM29858h), classId.m29860j(), Modality.FINAL, ClassKind.CLASS, CollectionsJVM.m28616e(moduleData.m9321b().mo1431o().m3984h().mo6912r()), SourceElement.f5860a, false, moduleData.m9320a().m39666u());
        classDescriptorImpl.m8032H0(new c(classDescriptorImpl, moduleData.m9320a().m39666u()), Sets2.m28321d(), null);
        return classDescriptorImpl;
    }

    /* JADX INFO: renamed from: S */
    public final ClassDescriptor m2008S(ClassId classId, RuntimeModuleData moduleData) {
        KotlinClassHeader kotlinClassHeaderMo9306b;
        if (mo1960k().isSynthetic()) {
            return m2007R(classId, moduleData);
        }
        ReflectKotlinClass2 reflectKotlinClass2M9310a = ReflectKotlinClass2.f7965c.m9310a(mo1960k());
        KotlinClassHeader.a aVarM16393c = (reflectKotlinClass2M9310a == null || (kotlinClassHeaderMo9306b = reflectKotlinClass2M9310a.mo9306b()) == null) ? null : kotlinClassHeaderMo9306b.m16393c();
        switch (aVarM16393c == null ? -1 : b.f1294a[aVarM16393c.ordinal()]) {
            case -1:
            case 6:
                throw new KotlinReflectionInternalError("Unresolved class: " + mo1960k() + " (kind = " + aVarM16393c + CoreConstants.RIGHT_PARENTHESIS_CHAR);
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
            case 3:
            case 4:
                return m2007R(classId, moduleData);
            case 5:
                throw new KotlinReflectionInternalError("Unknown class: " + mo1960k() + " (kind = " + aVarM16393c + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
    }

    /* JADX INFO: renamed from: T */
    public final ClassId m2009T() {
        return RuntimeTypeMapper.f1186a.m1910c(mo1960k());
    }

    /* JADX INFO: renamed from: U */
    public final Lazy5<KClassImpl<T>.a> m2010U() {
        return this.data;
    }

    @Override // p038D7.KClassifierImpl
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo1876b() {
        return this.data.getValue().m2034n();
    }

    /* JADX INFO: renamed from: W */
    public final MemberScope3 m2012W() {
        return mo1876b().mo6912r().mo259p();
    }

    /* JADX INFO: renamed from: X */
    public final MemberScope3 m2013X() {
        MemberScope3 memberScope3Mo4426O = mo1876b().mo4426O();
        Intrinsics3.m34266f(memberScope3Mo4426O, "getStaticScope(...)");
        return memberScope3Mo4426O;
    }

    @Override // p008A7.KDeclarationContainer
    /* JADX INFO: renamed from: a */
    public Collection<KCallable<?>> mo222a() {
        return this.data.getValue().m2027g();
    }

    @Override // p568kotlin.reflect.KClass
    /* JADX INFO: renamed from: c */
    public boolean mo2014c() {
        return mo1876b().mo1448k() == Modality.SEALED;
    }

    @Override // p568kotlin.reflect.KClass
    /* JADX INFO: renamed from: d */
    public String mo2015d() {
        return this.data.getValue().m2039s();
    }

    public boolean equals(Object other) {
        return (other instanceof KClassImpl) && Intrinsics3.m34262b(JvmClassMapping.m37984c(this), JvmClassMapping.m37984c((KClass) other));
    }

    @Override // p568kotlin.reflect.KClass
    /* JADX INFO: renamed from: g */
    public Collection<KFunction<T>> mo2016g() {
        return this.data.getValue().m2030j();
    }

    public int hashCode() {
        return JvmClassMapping.m37984c(this).hashCode();
    }

    @Override // p568kotlin.reflect.KClass
    /* JADX INFO: renamed from: i */
    public Collection<KClass<?>> mo2017i() {
        return this.data.getValue().m2037q();
    }

    @Override // p568kotlin.jvm.internal.ClassBasedDeclarationContainer
    /* JADX INFO: renamed from: k */
    public Class<T> mo1960k() {
        return this.jClass;
    }

    @Override // p568kotlin.reflect.KClass
    /* JADX INFO: renamed from: m */
    public List<KClass<? extends T>> mo2018m() {
        return this.data.getValue().m2040t();
    }

    @Override // p568kotlin.reflect.KClass
    /* JADX INFO: renamed from: o */
    public String mo2019o() {
        return this.data.getValue().m2041u();
    }

    @Override // p568kotlin.reflect.KClass
    /* JADX INFO: renamed from: p */
    public T mo2020p() {
        return this.data.getValue().m2038r();
    }

    @Override // p568kotlin.reflect.KClass
    /* JADX INFO: renamed from: r */
    public boolean mo2021r() {
        return mo1876b().mo4443w();
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("class ");
        ClassId classIdM2009T = m2009T();
        FqName fqNameM29858h = classIdM2009T.m29858h();
        Intrinsics3.m34266f(fqNameM29858h, "getPackageFqName(...)");
        if (fqNameM29858h.m29867d()) {
            str = "";
        } else {
            str = fqNameM29858h.m29865b() + CoreConstants.DOT;
        }
        String strM29865b = classIdM2009T.m29859i().m29865b();
        Intrinsics3.m34266f(strM29865b, "asString(...)");
        sb.append(str + StringsJVM.m8981D(strM29865b, CoreConstants.DOT, CoreConstants.DOLLAR, false, 4, null));
        return sb.toString();
    }
}
