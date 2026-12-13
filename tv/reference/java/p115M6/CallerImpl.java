package p115M6;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6._Arrays;
import p386n6._ArraysJvm;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: renamed from: M6.f, reason: use source file name */
/* JADX INFO: compiled from: CallerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 !*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\b\u0012\u0016\u0010\u001b!\"#$B5\b\u0004\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u0012\u0010\u001f\u0082\u0001\u0007%&'()*+¨\u0006,"}, m19802d2 = {"LM6/f;", "Ljava/lang/reflect/Member;", "M", "LM6/e;", "member", "Ljava/lang/reflect/Type;", "returnType", "Ljava/lang/Class;", "instanceClass", "", "valueParameterTypes", "<init>", "(Ljava/lang/reflect/Member;Ljava/lang/reflect/Type;Ljava/lang/Class;[Ljava/lang/reflect/Type;)V", "", "obj", "Lm6/E;", "c", "(Ljava/lang/Object;)V", "a", "Ljava/lang/reflect/Member;", "getMember", "()Ljava/lang/reflect/Member;", "b", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "Ljava/lang/Class;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Class;", "", "Ljava/util/List;", "()Ljava/util/List;", "parameterTypes", "e", "f", "g", "h", "LM6/f$a;", "LM6/f$b;", "LM6/f$c;", "LM6/f$e;", "LM6/f$f;", "LM6/f$g;", "LM6/f$h;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class CallerImpl<M extends Member> implements Caller2<M> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final M member;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Type returnType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Class<?> instanceClass;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List<Type> parameterTypes;

    /* JADX INFO: renamed from: M6.f$a */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00012\u00020\u0003B\u001d\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LM6/f$a;", "LM6/f;", "Ljava/lang/reflect/Constructor;", "LM6/d;", "constructor", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "f", "Ljava/lang/Object;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends CallerImpl<Constructor<?>> implements Caller {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Object boundReceiver;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(Constructor<?> constructor, Object obj) {
            Intrinsics.m19859f(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            Intrinsics.m19858e(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.m19858e(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 2 ? new Type[0] : _ArraysJvm.m22142l(genericParameterTypes, 1, genericParameterTypes.length - 1)), null);
            this.boundReceiver = obj;
        }

        @Override // p115M6.Caller2
        public Object call(Object[] args) {
            Intrinsics.m19859f(args, "args");
            mo4216b(args);
            Constructor<?> member = getMember();
            SpreadBuilder spreadBuilder = new SpreadBuilder(3);
            spreadBuilder.m19818a(this.boundReceiver);
            spreadBuilder.m19819b(args);
            spreadBuilder.m19818a(null);
            return member.newInstance(spreadBuilder.m19821d(new Object[spreadBuilder.m19820c()]));
        }
    }

    /* JADX INFO: renamed from: M6.f$b */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LM6/f$b;", "LM6/f;", "Ljava/lang/reflect/Constructor;", "constructor", "<init>", "(Ljava/lang/reflect/Constructor;)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends CallerImpl<Constructor<?>> {
        /* JADX WARN: Illegal instructions before constructor call */
        public b(Constructor<?> constructor) {
            Intrinsics.m19859f(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            Intrinsics.m19858e(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.m19858e(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : _ArraysJvm.m22142l(genericParameterTypes, 0, genericParameterTypes.length - 1)), null);
        }

        @Override // p115M6.Caller2
        public Object call(Object[] args) {
            Intrinsics.m19859f(args, "args");
            mo4216b(args);
            Constructor<?> member = getMember();
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.m19819b(args);
            spreadBuilder.m19818a(null);
            return member.newInstance(spreadBuilder.m19821d(new Object[spreadBuilder.m19820c()]));
        }
    }

    /* JADX INFO: renamed from: M6.f$c */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\u00020\u00012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002B\u001d\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LM6/f$c;", "LM6/d;", "LM6/f;", "Ljava/lang/reflect/Constructor;", "constructor", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "f", "Ljava/lang/Object;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c extends CallerImpl<Constructor<?>> implements Caller {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Object boundReceiver;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(Constructor<?> constructor, Object obj) {
            Intrinsics.m19859f(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            Intrinsics.m19858e(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.m19858e(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, genericParameterTypes, null);
            this.boundReceiver = obj;
        }

        @Override // p115M6.Caller2
        public Object call(Object[] args) {
            Intrinsics.m19859f(args, "args");
            mo4216b(args);
            Constructor<?> member = getMember();
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.m19818a(this.boundReceiver);
            spreadBuilder.m19819b(args);
            return member.newInstance(spreadBuilder.m19821d(new Object[spreadBuilder.m19820c()]));
        }
    }

    /* JADX INFO: renamed from: M6.f$d, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u0006\b\u0001\u0010\u0004\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00010\u0005H\u0086\b¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u0006\b\u0001\u0010\u0004\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00010\u0005H\u0086\b¢\u0006\u0004\b\b\u0010\u0007J*\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u0006\b\u0001\u0010\u0004\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00010\u0005H\u0086\b¢\u0006\u0004\b\t\u0010\u0007¨\u0006\n"}, m19802d2 = {"LM6/f$d;", "", "<init>", "()V", "T", "", "dropFirst", "([Ljava/lang/Object;)[Ljava/lang/Object;", "dropFirstAndLast", "dropLast", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: M6.f$e */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LM6/f$e;", "LM6/f;", "Ljava/lang/reflect/Constructor;", "constructor", "<init>", "(Ljava/lang/reflect/Constructor;)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class e extends CallerImpl<Constructor<?>> {
        /* JADX WARN: Illegal instructions before constructor call */
        public e(Constructor<?> constructor) {
            Intrinsics.m19859f(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            Intrinsics.m19858e(declaringClass, "getDeclaringClass(...)");
            Class<?> declaringClass2 = constructor.getDeclaringClass();
            Class<?> declaringClass3 = declaringClass2.getDeclaringClass();
            Class<?> cls = (declaringClass3 == null || Modifier.isStatic(declaringClass2.getModifiers())) ? null : declaringClass3;
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.m19858e(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, cls, genericParameterTypes, null);
        }

        @Override // p115M6.Caller2
        public Object call(Object[] args) {
            Intrinsics.m19859f(args, "args");
            mo4216b(args);
            return getMember().newInstance(Arrays.copyOf(args, args.length));
        }
    }

    /* JADX INFO: renamed from: M6.f$f */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\r\u000e\u000f\u0010\u0011B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\u000b\u0010\f\u0082\u0001\u0005\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, m19802d2 = {"LM6/f$f;", "LM6/f;", "Ljava/lang/reflect/Field;", "field", "", "requiresInstance", "<init>", "(Ljava/lang/reflect/Field;Z)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "LM6/f$f$a;", "LM6/f$f$b;", "LM6/f$f$c;", "LM6/f$f$d;", "LM6/f$f$e;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class f extends CallerImpl<Field> {

        /* JADX INFO: renamed from: M6.f$f$a */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LM6/f$f$a;", "LM6/d;", "LM6/f$f;", "Ljava/lang/reflect/Field;", "field", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Field;Ljava/lang/Object;)V", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "f", "Ljava/lang/Object;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a extends f implements Caller {

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            public final Object boundReceiver;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Field field, Object obj) {
                super(field, false, null);
                Intrinsics.m19859f(field, "field");
                this.boundReceiver = obj;
            }

            @Override // p115M6.CallerImpl.f, p115M6.Caller2
            public Object call(Object[] args) {
                Intrinsics.m19859f(args, "args");
                mo4216b(args);
                return getMember().get(this.boundReceiver);
            }
        }

        /* JADX INFO: renamed from: M6.f$f$b */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"LM6/f$f$b;", "LM6/d;", "LM6/f$f;", "Ljava/lang/reflect/Field;", "field", "<init>", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b extends f implements Caller {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Field field) {
                super(field, false, null);
                Intrinsics.m19859f(field, "field");
            }
        }

        /* JADX INFO: renamed from: M6.f$f$c */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"LM6/f$f$c;", "LM6/f$f;", "Ljava/lang/reflect/Field;", "field", "<init>", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class c extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Field field) {
                super(field, true, null);
                Intrinsics.m19859f(field, "field");
            }
        }

        /* JADX INFO: renamed from: M6.f$f$d */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LM6/f$f$d;", "LM6/f$f;", "Ljava/lang/reflect/Field;", "field", "<init>", "(Ljava/lang/reflect/Field;)V", "", "args", "Lm6/E;", "b", "([Ljava/lang/Object;)V", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class d extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Field field) {
                super(field, true, null);
                Intrinsics.m19859f(field, "field");
            }

            @Override // p115M6.CallerImpl
            /* JADX INFO: renamed from: b */
            public void mo4216b(Object[] args) {
                Intrinsics.m19859f(args, "args");
                super.mo4216b(args);
                m4217c(_Arrays.m22176J(args));
            }
        }

        /* JADX INFO: renamed from: M6.f$f$e */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"LM6/f$f$e;", "LM6/f$f;", "Ljava/lang/reflect/Field;", "field", "<init>", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class e extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Field field) {
                super(field, false, null);
                Intrinsics.m19859f(field, "field");
            }
        }

        public /* synthetic */ f(Field field, boolean z9, DefaultConstructorMarker defaultConstructorMarker) {
            this(field, z9);
        }

        @Override // p115M6.Caller2
        public Object call(Object[] args) {
            Intrinsics.m19859f(args, "args");
            mo4216b(args);
            return getMember().get(m4218d() != null ? _Arrays.m22174I(args) : null);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public f(Field field, boolean z9) {
            Type genericType = field.getGenericType();
            Intrinsics.m19858e(genericType, "getGenericType(...)");
            super(field, genericType, z9 ? field.getDeclaringClass() : null, new Type[0], null);
        }
    }

    /* JADX INFO: renamed from: M6.f$g */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\u0013\f\u0014\u0015\u0016B!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0082\u0001\u0005\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, m19802d2 = {"LM6/f$g;", "LM6/f;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "requiresInstance", "<init>", "(Ljava/lang/reflect/Field;ZZ)V", "", "args", "Lm6/E;", "b", "([Ljava/lang/Object;)V", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "f", "Z", "a", "c", DateTokenConverter.CONVERTER_KEY, "e", "LM6/f$g$a;", "LM6/f$g$b;", "LM6/f$g$c;", "LM6/f$g$d;", "LM6/f$g$e;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class g extends CallerImpl<Field> {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final boolean notNull;

        /* JADX INFO: renamed from: M6.f$g$a */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\u00072\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"LM6/f$g$a;", "LM6/d;", "LM6/f$g;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Field;ZLjava/lang/Object;)V", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "g", "Ljava/lang/Object;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a extends g implements Caller {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final Object boundReceiver;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Field field, boolean z9, Object obj) {
                super(field, z9, false, null);
                Intrinsics.m19859f(field, "field");
                this.boundReceiver = obj;
            }

            @Override // p115M6.CallerImpl.g, p115M6.Caller2
            public Object call(Object[] args) throws IllegalAccessException {
                Intrinsics.m19859f(args, "args");
                mo4216b(args);
                getMember().set(this.boundReceiver, _Arrays.m22174I(args));
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: M6.f$g$b */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"LM6/f$g$b;", "LM6/d;", "LM6/f$g;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "<init>", "(Ljava/lang/reflect/Field;Z)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b extends g implements Caller {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Field field, boolean z9) {
                super(field, z9, false, null);
                Intrinsics.m19859f(field, "field");
            }

            @Override // p115M6.CallerImpl.g, p115M6.Caller2
            public Object call(Object[] args) throws IllegalAccessException {
                Intrinsics.m19859f(args, "args");
                mo4216b(args);
                getMember().set(null, _Arrays.m22196c0(args));
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: M6.f$g$c */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"LM6/f$g$c;", "LM6/f$g;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "<init>", "(Ljava/lang/reflect/Field;Z)V", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class c extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Field field, boolean z9) {
                super(field, z9, true, null);
                Intrinsics.m19859f(field, "field");
            }
        }

        /* JADX INFO: renamed from: M6.f$g$d */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\n2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"LM6/f$g$d;", "LM6/f$g;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "<init>", "(Ljava/lang/reflect/Field;Z)V", "", "args", "Lm6/E;", "b", "([Ljava/lang/Object;)V", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class d extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Field field, boolean z9) {
                super(field, z9, true, null);
                Intrinsics.m19859f(field, "field");
            }

            @Override // p115M6.CallerImpl.g, p115M6.CallerImpl
            /* JADX INFO: renamed from: b */
            public void mo4216b(Object[] args) {
                Intrinsics.m19859f(args, "args");
                super.mo4216b(args);
                m4217c(_Arrays.m22176J(args));
            }
        }

        /* JADX INFO: renamed from: M6.f$g$e */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"LM6/f$g$e;", "LM6/f$g;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "<init>", "(Ljava/lang/reflect/Field;Z)V", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class e extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Field field, boolean z9) {
                super(field, z9, false, null);
                Intrinsics.m19859f(field, "field");
            }
        }

        public /* synthetic */ g(Field field, boolean z9, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(field, z9, z10);
        }

        @Override // p115M6.CallerImpl
        /* JADX INFO: renamed from: b */
        public void mo4216b(Object[] args) {
            Intrinsics.m19859f(args, "args");
            super.mo4216b(args);
            if (this.notNull && _Arrays.m22196c0(args) == null) {
                throw new IllegalArgumentException("null is not allowed as a value for this property.");
            }
        }

        @Override // p115M6.Caller2
        public Object call(Object[] args) throws IllegalAccessException {
            Intrinsics.m19859f(args, "args");
            mo4216b(args);
            getMember().set(m4218d() != null ? _Arrays.m22174I(args) : null, _Arrays.m22196c0(args));
            return Unit.f18551a;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public g(Field field, boolean z9, boolean z10) {
            Class TYPE = Void.TYPE;
            Intrinsics.m19858e(TYPE, "TYPE");
            Class<?> declaringClass = z10 ? field.getDeclaringClass() : null;
            Type genericType = field.getGenericType();
            Intrinsics.m19858e(genericType, "getGenericType(...)");
            super(field, TYPE, declaringClass, new Type[]{genericType}, null);
            this.notNull = z9;
        }
    }

    /* JADX INFO: renamed from: M6.f$h */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007\u0013\u0014\u0015\u0016\u000e\u0010\u0017B+\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0082\u0001\u0007\u0018\u0019\u001a\u001b\u001c\u001d\u001e¨\u0006\u001f"}, m19802d2 = {"LM6/f$h;", "LM6/f;", "Ljava/lang/reflect/Method;", "method", "", "requiresInstance", "", "Ljava/lang/reflect/Type;", "parameterTypes", "<init>", "(Ljava/lang/reflect/Method;Z[Ljava/lang/reflect/Type;)V", "", "instance", "args", "e", "(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;", "f", "Z", "isVoidMethod", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "g", "LM6/f$h$a;", "LM6/f$h$b;", "LM6/f$h$c;", "LM6/f$h$d;", "LM6/f$h$e;", "LM6/f$h$f;", "LM6/f$h$g;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class h extends CallerImpl<Method> {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final boolean isVoidMethod;

        /* JADX INFO: renamed from: M6.f$h$a */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LM6/f$h$a;", "LM6/d;", "LM6/f$h;", "Ljava/lang/reflect/Method;", "method", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/Object;)V", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "g", "Ljava/lang/Object;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a extends h implements Caller {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final Object boundReceiver;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Method method, Object obj) {
                super(method, false, null, 4, null);
                Intrinsics.m19859f(method, "method");
                this.boundReceiver = obj;
            }

            @Override // p115M6.Caller2
            public Object call(Object[] args) {
                Intrinsics.m19859f(args, "args");
                mo4216b(args);
                return m4219e(this.boundReceiver, args);
            }
        }

        /* JADX INFO: renamed from: M6.f$h$b */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u0004\u0018\u00010\t2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"LM6/f$h$b;", "LM6/d;", "LM6/f$h;", "Ljava/lang/reflect/Method;", "method", "<init>", "(Ljava/lang/reflect/Method;)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b extends h implements Caller {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Method method) {
                super(method, false, null, 4, null);
                Intrinsics.m19859f(method, "method");
            }

            @Override // p115M6.Caller2
            public Object call(Object[] args) {
                Intrinsics.m19859f(args, "args");
                mo4216b(args);
                return m4219e(null, args);
            }
        }

        /* JADX INFO: renamed from: M6.f$h$c */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"LM6/f$h$c;", "LM6/d;", "LM6/f$h;", "Ljava/lang/reflect/Method;", "method", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/Object;)V", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "g", "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class c extends h implements Caller {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final Object boundReceiver;

            /* JADX WARN: Illegal instructions before constructor call */
            public c(Method method, Object obj) {
                Intrinsics.m19859f(method, "method");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                Intrinsics.m19858e(genericParameterTypes, "getGenericParameterTypes(...)");
                super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : _ArraysJvm.m22142l(genericParameterTypes, 1, genericParameterTypes.length)), null);
                this.boundReceiver = obj;
            }

            @Override // p115M6.Caller2
            public Object call(Object[] args) {
                Intrinsics.m19859f(args, "args");
                mo4216b(args);
                SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                spreadBuilder.m19818a(this.boundReceiver);
                spreadBuilder.m19819b(args);
                return m4219e(null, spreadBuilder.m19821d(new Object[spreadBuilder.m19820c()]));
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final Object getBoundReceiver() {
                return this.boundReceiver;
            }
        }

        /* JADX INFO: renamed from: M6.f$h$d */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0012¨\u0006\u0014"}, m19802d2 = {"LM6/f$h$d;", "LM6/d;", "LM6/f$h;", "Ljava/lang/reflect/Method;", "method", "", "", "boundReceiverComponents", "<init>", "(Ljava/lang/reflect/Method;[Ljava/lang/Object;)V", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "g", "[Ljava/lang/Object;", "f", "()[Ljava/lang/Object;", "", "()I", "receiverComponentsCount", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class d extends h implements Caller {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final Object[] boundReceiverComponents;

            /* JADX WARN: Illegal instructions before constructor call */
            public d(Method method, Object[] boundReceiverComponents) {
                Intrinsics.m19859f(method, "method");
                Intrinsics.m19859f(boundReceiverComponents, "boundReceiverComponents");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                Intrinsics.m19858e(genericParameterTypes, "getGenericParameterTypes(...)");
                super(method, false, (Type[]) _Arrays.m22168F(genericParameterTypes, boundReceiverComponents.length).toArray(new Type[0]), null);
                this.boundReceiverComponents = boundReceiverComponents;
            }

            @Override // p115M6.Caller2
            public Object call(Object[] args) {
                Intrinsics.m19859f(args, "args");
                mo4216b(args);
                SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                spreadBuilder.m19819b(this.boundReceiverComponents);
                spreadBuilder.m19819b(args);
                return m4219e(null, spreadBuilder.m19821d(new Object[spreadBuilder.m19820c()]));
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final Object[] getBoundReceiverComponents() {
                return this.boundReceiverComponents;
            }

            /* JADX INFO: renamed from: g */
            public final int m4222g() {
                return this.boundReceiverComponents.length;
            }
        }

        /* JADX INFO: renamed from: M6.f$h$e */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LM6/f$h$e;", "LM6/f$h;", "Ljava/lang/reflect/Method;", "method", "<init>", "(Ljava/lang/reflect/Method;)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class e extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Method method) {
                super(method, false, null, 6, null);
                Intrinsics.m19859f(method, "method");
            }

            @Override // p115M6.Caller2
            public Object call(Object[] args) {
                Intrinsics.m19859f(args, "args");
                mo4216b(args);
                return m4219e(args[0], args.length <= 1 ? new Object[0] : _ArraysJvm.m22142l(args, 1, args.length));
            }
        }

        /* JADX INFO: renamed from: M6.f$h$f */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LM6/f$h$f;", "LM6/f$h;", "Ljava/lang/reflect/Method;", "method", "<init>", "(Ljava/lang/reflect/Method;)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class f extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(Method method) {
                super(method, true, null, 4, null);
                Intrinsics.m19859f(method, "method");
            }

            @Override // p115M6.Caller2
            public Object call(Object[] args) {
                Intrinsics.m19859f(args, "args");
                mo4216b(args);
                m4217c(_Arrays.m22176J(args));
                return m4219e(null, args.length <= 1 ? new Object[0] : _ArraysJvm.m22142l(args, 1, args.length));
            }
        }

        /* JADX INFO: renamed from: M6.f$h$g */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LM6/f$h$g;", "LM6/f$h;", "Ljava/lang/reflect/Method;", "method", "<init>", "(Ljava/lang/reflect/Method;)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class g extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(Method method) {
                super(method, false, null, 6, null);
                Intrinsics.m19859f(method, "method");
            }

            @Override // p115M6.Caller2
            public Object call(Object[] args) {
                Intrinsics.m19859f(args, "args");
                mo4216b(args);
                return m4219e(null, args);
            }
        }

        public /* synthetic */ h(Method method, boolean z9, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
            this(method, z9, typeArr);
        }

        /* JADX INFO: renamed from: e */
        public final Object m4219e(Object instance, Object[] args) {
            Intrinsics.m19859f(args, "args");
            return this.isVoidMethod ? Unit.f18551a : getMember().invoke(instance, Arrays.copyOf(args, args.length));
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ h(Method method, boolean z9, Type[] typeArr, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            z9 = (i9 & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z9;
            if ((i9 & 4) != 0) {
                typeArr = method.getGenericParameterTypes();
                Intrinsics.m19858e(typeArr, "getGenericParameterTypes(...)");
            }
            this(method, z9, typeArr, null);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public h(Method method, boolean z9, Type[] typeArr) {
            Type genericReturnType = method.getGenericReturnType();
            Intrinsics.m19858e(genericReturnType, "getGenericReturnType(...)");
            super(method, genericReturnType, z9 ? method.getDeclaringClass() : null, typeArr, null);
            this.isVoidMethod = Intrinsics.m19854a(getReturnType(), Void.TYPE);
        }
    }

    public /* synthetic */ CallerImpl(Member member, Type type, Class cls, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(member, type, cls, typeArr);
    }

    @Override // p115M6.Caller2
    /* JADX INFO: renamed from: a */
    public List<Type> mo4199a() {
        return this.parameterTypes;
    }

    /* JADX INFO: renamed from: b */
    public void mo4216b(Object[] objArr) {
        Caller2.a.m4215a(this, objArr);
    }

    /* JADX INFO: renamed from: c */
    public final void m4217c(Object obj) {
        if (obj == null || !this.member.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    /* JADX INFO: renamed from: d */
    public final Class<?> m4218d() {
        return this.instanceClass;
    }

    @Override // p115M6.Caller2
    public final M getMember() {
        return this.member;
    }

    @Override // p115M6.Caller2
    public final Type getReturnType() {
        return this.returnType;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0027  */
    public CallerImpl(M m9, Type type, Class<?> cls, Type[] typeArr) {
        List<Type> listM22214u0;
        this.member = m9;
        this.returnType = type;
        this.instanceClass = cls;
        if (cls != null) {
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.m19818a(cls);
            spreadBuilder.m19819b(typeArr);
            listM22214u0 = Collections5.m22328p(spreadBuilder.m19821d(new Type[spreadBuilder.m19820c()]));
            listM22214u0 = listM22214u0 == null ? _Arrays.m22214u0(typeArr) : listM22214u0;
        }
        this.parameterTypes = listM22214u0;
    }
}
