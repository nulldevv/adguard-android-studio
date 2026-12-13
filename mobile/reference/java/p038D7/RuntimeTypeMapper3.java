package p038D7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;
import p158P7.reflectClassUtil;
import p334f7._Arrays;
import p334f7._Collections;
import p357h8.JvmMemberSignature;
import p367i7.Comparisons;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: D7.h, reason: use source file name */
/* JADX INFO: compiled from: RuntimeTypeMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0005\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0005\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m34209d2 = {"LD7/h;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "LD7/h$a;", "LD7/h$b;", "LD7/h$c;", "LD7/h$d;", "LD7/h$e;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class RuntimeTypeMapper3 {

    /* JADX INFO: renamed from: D7.h$a */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000bR%\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, m34209d2 = {"LD7/h$a;", "LD7/h;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "", "a", "()Ljava/lang/String;", "Ljava/lang/Class;", "getJClass", "()Ljava/lang/Class;", "", "Ljava/lang/reflect/Method;", "kotlin.jvm.PlatformType", "b", "Ljava/util/List;", "()Ljava/util/List;", "methods", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends RuntimeTypeMapper3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Class<?> jClass;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final List<Method> methods;

        /* JADX INFO: renamed from: D7.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Ljava/lang/reflect/Method;", "kotlin.jvm.PlatformType", "it", "", "a", "(Ljava/lang/reflect/Method;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10849a extends Lambda implements Function1<Method, CharSequence> {

            /* JADX INFO: renamed from: e */
            public static final C10849a f1210e = new C10849a();

            public C10849a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Method method) {
                Class<?> returnType = method.getReturnType();
                Intrinsics3.m34266f(returnType, "getReturnType(...)");
                return reflectClassUtil.m9731b(returnType);
            }
        }

        /* JADX INFO: renamed from: D7.h$a$b */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Comparisons.m29845d(((Method) t10).getName(), ((Method) t11).getName());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class<?> jClass) {
            super(null);
            Intrinsics3.m34267g(jClass, "jClass");
            this.jClass = jClass;
            Method[] declaredMethods = jClass.getDeclaredMethods();
            Intrinsics3.m34266f(declaredMethods, "getDeclaredMethods(...)");
            this.methods = _Arrays.m28506n0(declaredMethods, new b());
        }

        @Override // p038D7.RuntimeTypeMapper3
        /* JADX INFO: renamed from: a */
        public String get_signature() {
            return _Collections.m28223u0(this.methods, "", "<init>(", ")V", 0, null, C10849a.f1210e, 24, null);
        }

        /* JADX INFO: renamed from: b */
        public final List<Method> m1968b() {
            return this.methods;
        }
    }

    /* JADX INFO: renamed from: D7.h$b */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"LD7/h$b;", "LD7/h;", "Ljava/lang/reflect/Constructor;", "constructor", "<init>", "(Ljava/lang/reflect/Constructor;)V", "", "a", "()Ljava/lang/String;", "Ljava/lang/reflect/Constructor;", "b", "()Ljava/lang/reflect/Constructor;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends RuntimeTypeMapper3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Constructor<?> constructor;

        /* JADX INFO: renamed from: D7.h$b$a */
        /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\u0010\u0002\u001a\u0012\u0012\u0002\b\u0003 \u0001*\b\u0012\u0002\b\u0003\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Ljava/lang/Class;", "kotlin.jvm.PlatformType", "it", "", "a", "(Ljava/lang/Class;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Class<?>, CharSequence> {

            /* JADX INFO: renamed from: e */
            public static final a f1212e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Class<?> cls) {
                Intrinsics3.m34264d(cls);
                return reflectClassUtil.m9731b(cls);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Constructor<?> constructor) {
            super(null);
            Intrinsics3.m34267g(constructor, "constructor");
            this.constructor = constructor;
        }

        @Override // p038D7.RuntimeTypeMapper3
        /* JADX INFO: renamed from: a */
        public String get_signature() {
            Class<?>[] parameterTypes = this.constructor.getParameterTypes();
            Intrinsics3.m34266f(parameterTypes, "getParameterTypes(...)");
            return _Arrays.m28497e0(parameterTypes, "", "<init>(", ")V", 0, null, a.f1212e, 24, null);
        }

        /* JADX INFO: renamed from: b */
        public final Constructor<?> m1970b() {
            return this.constructor;
        }
    }

    /* JADX INFO: renamed from: D7.h$c */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"LD7/h$c;", "LD7/h;", "Ljava/lang/reflect/Method;", "method", "<init>", "(Ljava/lang/reflect/Method;)V", "", "a", "()Ljava/lang/String;", "Ljava/lang/reflect/Method;", "b", "()Ljava/lang/reflect/Method;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends RuntimeTypeMapper3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Method method;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Method method) {
            super(null);
            Intrinsics3.m34267g(method, "method");
            this.method = method;
        }

        @Override // p038D7.RuntimeTypeMapper3
        /* JADX INFO: renamed from: a */
        public String get_signature() {
            return RuntimeTypeMapper2.m1916b(this.method);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Method getMethod() {
            return this.method;
        }
    }

    /* JADX INFO: renamed from: D7.h$d */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\u000f\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\f\u0010\b¨\u0006\u0010"}, m34209d2 = {"LD7/h$d;", "LD7/h;", "Lh8/d$b;", "signature", "<init>", "(Lorg/jetbrains/kotlin/metadata/jvm/deserialization/JvmMemberSignature$Method;)V", "", "a", "()Ljava/lang/String;", "Lh8/d$b;", "getSignature", "()Lorg/jetbrains/kotlin/metadata/jvm/deserialization/JvmMemberSignature$Method;", "b", "Ljava/lang/String;", "_signature", "constructorDesc", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d extends RuntimeTypeMapper3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final JvmMemberSignature.b signature;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String _signature;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(JvmMemberSignature.b signature) {
            super(null);
            Intrinsics3.m34267g(signature, "signature");
            this.signature = signature;
            this._signature = signature.mo29607a();
        }

        @Override // p038D7.RuntimeTypeMapper3
        /* JADX INFO: renamed from: a, reason: from getter */
        public String get_signature() {
            return this._signature;
        }

        /* JADX INFO: renamed from: b */
        public final String m1973b() {
            return this.signature.mo29608b();
        }
    }

    /* JADX INFO: renamed from: D7.h$e */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\bR\u0011\u0010\u0011\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\f\u0010\b¨\u0006\u0012"}, m34209d2 = {"LD7/h$e;", "LD7/h;", "Lh8/d$b;", "signature", "<init>", "(Lorg/jetbrains/kotlin/metadata/jvm/deserialization/JvmMemberSignature$Method;)V", "", "a", "()Ljava/lang/String;", "Lh8/d$b;", "getSignature", "()Lorg/jetbrains/kotlin/metadata/jvm/deserialization/JvmMemberSignature$Method;", "b", "Ljava/lang/String;", "_signature", "c", "methodName", "methodDesc", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e extends RuntimeTypeMapper3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final JvmMemberSignature.b signature;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String _signature;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(JvmMemberSignature.b signature) {
            super(null);
            Intrinsics3.m34267g(signature, "signature");
            this.signature = signature;
            this._signature = signature.mo29607a();
        }

        @Override // p038D7.RuntimeTypeMapper3
        /* JADX INFO: renamed from: a, reason: from getter */
        public String get_signature() {
            return this._signature;
        }

        /* JADX INFO: renamed from: b */
        public final String m1974b() {
            return this.signature.mo29608b();
        }

        /* JADX INFO: renamed from: c */
        public final String m1975c() {
            return this.signature.mo29609c();
        }
    }

    public RuntimeTypeMapper3() {
    }

    /* JADX INFO: renamed from: a */
    public abstract String get_signature();

    public /* synthetic */ RuntimeTypeMapper3(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
