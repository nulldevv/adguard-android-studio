package p048E7;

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
import p323e7.Unit;
import p334f7.Collections4;
import p334f7._Arrays;
import p334f7._ArraysJvm;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: renamed from: E7.f, reason: use source file name */
/* JADX INFO: compiled from: CallerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 !*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\b\u0012\u0016\u0010\u001b!\"#$B5\b\u0004\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u0012\u0010\u001f\u0082\u0001\u0007%&'()*+¨\u0006,"}, m34209d2 = {"LE7/f;", "Ljava/lang/reflect/Member;", "M", "LE7/e;", "member", "Ljava/lang/reflect/Type;", "returnType", "Ljava/lang/Class;", "instanceClass", "", "valueParameterTypes", "<init>", "(Ljava/lang/reflect/Member;Ljava/lang/reflect/Type;Ljava/lang/Class;[Ljava/lang/reflect/Type;)V", "", "obj", "Le7/E;", "c", "(Ljava/lang/Object;)V", "a", "Ljava/lang/reflect/Member;", "getMember", "()Ljava/lang/reflect/Member;", "b", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "Ljava/lang/Class;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Class;", "", "Ljava/util/List;", "()Ljava/util/List;", "parameterTypes", "e", "f", "g", "h", "LE7/f$a;", "LE7/f$b;", "LE7/f$c;", "LE7/f$e;", "LE7/f$f;", "LE7/f$g;", "LE7/f$h;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: E7.f$a */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00012\u00020\u0003B\u001d\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LE7/f$a;", "LE7/f;", "Ljava/lang/reflect/Constructor;", "LE7/d;", "constructor", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "f", "Ljava/lang/Object;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends CallerImpl<Constructor<?>> implements Caller {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Object boundReceiver;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(Constructor<?> constructor, Object obj) {
            Intrinsics3.m34267g(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            Intrinsics3.m34266f(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics3.m34266f(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 2 ? new Type[0] : _ArraysJvm.m28436l(genericParameterTypes, 1, genericParameterTypes.length - 1)), null);
            this.boundReceiver = obj;
        }

        @Override // p048E7.Caller2
        public Object call(Object[] args) {
            Intrinsics3.m34267g(args, "args");
            mo3015b(args);
            Constructor<?> member = getMember();
            SpreadBuilder spreadBuilder = new SpreadBuilder(3);
            spreadBuilder.m34225a(this.boundReceiver);
            spreadBuilder.m34226b(args);
            spreadBuilder.m34225a(null);
            return member.newInstance(spreadBuilder.m34228d(new Object[spreadBuilder.m34227c()]));
        }
    }

    /* JADX INFO: renamed from: E7.f$b */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LE7/f$b;", "LE7/f;", "Ljava/lang/reflect/Constructor;", "constructor", "<init>", "(Ljava/lang/reflect/Constructor;)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends CallerImpl<Constructor<?>> {
        /* JADX WARN: Illegal instructions before constructor call */
        public b(Constructor<?> constructor) {
            Intrinsics3.m34267g(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            Intrinsics3.m34266f(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics3.m34266f(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : _ArraysJvm.m28436l(genericParameterTypes, 0, genericParameterTypes.length - 1)), null);
        }

        @Override // p048E7.Caller2
        public Object call(Object[] args) {
            Intrinsics3.m34267g(args, "args");
            mo3015b(args);
            Constructor<?> member = getMember();
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.m34226b(args);
            spreadBuilder.m34225a(null);
            return member.newInstance(spreadBuilder.m34228d(new Object[spreadBuilder.m34227c()]));
        }
    }

    /* JADX INFO: renamed from: E7.f$c */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\u00020\u00012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002B\u001d\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LE7/f$c;", "LE7/d;", "LE7/f;", "Ljava/lang/reflect/Constructor;", "constructor", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "f", "Ljava/lang/Object;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends CallerImpl<Constructor<?>> implements Caller {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Object boundReceiver;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(Constructor<?> constructor, Object obj) {
            Intrinsics3.m34267g(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            Intrinsics3.m34266f(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics3.m34266f(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, genericParameterTypes, null);
            this.boundReceiver = obj;
        }

        @Override // p048E7.Caller2
        public Object call(Object[] args) {
            Intrinsics3.m34267g(args, "args");
            mo3015b(args);
            Constructor<?> member = getMember();
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.m34225a(this.boundReceiver);
            spreadBuilder.m34226b(args);
            return member.newInstance(spreadBuilder.m34228d(new Object[spreadBuilder.m34227c()]));
        }
    }

    /* JADX INFO: renamed from: E7.f$d, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u0006\b\u0001\u0010\u0004\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00010\u0005H\u0086\b¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u0006\b\u0001\u0010\u0004\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00010\u0005H\u0086\b¢\u0006\u0004\b\b\u0010\u0007J*\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u0006\b\u0001\u0010\u0004\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00010\u0005H\u0086\b¢\u0006\u0004\b\t\u0010\u0007¨\u0006\n"}, m34209d2 = {"LE7/f$d;", "", "<init>", "()V", "T", "", "dropFirst", "([Ljava/lang/Object;)[Ljava/lang/Object;", "dropFirstAndLast", "dropLast", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: E7.f$e */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LE7/f$e;", "LE7/f;", "Ljava/lang/reflect/Constructor;", "constructor", "<init>", "(Ljava/lang/reflect/Constructor;)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e extends CallerImpl<Constructor<?>> {
        /* JADX WARN: Illegal instructions before constructor call */
        public e(Constructor<?> constructor) {
            Intrinsics3.m34267g(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            Intrinsics3.m34266f(declaringClass, "getDeclaringClass(...)");
            Class<?> declaringClass2 = constructor.getDeclaringClass();
            Class<?> declaringClass3 = declaringClass2.getDeclaringClass();
            Class<?> cls = (declaringClass3 == null || Modifier.isStatic(declaringClass2.getModifiers())) ? null : declaringClass3;
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics3.m34266f(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, cls, genericParameterTypes, null);
        }

        @Override // p048E7.Caller2
        public Object call(Object[] args) {
            Intrinsics3.m34267g(args, "args");
            mo3015b(args);
            return getMember().newInstance(Arrays.copyOf(args, args.length));
        }
    }

    /* JADX INFO: renamed from: E7.f$f */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\r\u000e\u000f\u0010\u0011B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\u000b\u0010\f\u0082\u0001\u0005\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, m34209d2 = {"LE7/f$f;", "LE7/f;", "Ljava/lang/reflect/Field;", "field", "", "requiresInstance", "<init>", "(Ljava/lang/reflect/Field;Z)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "LE7/f$f$a;", "LE7/f$f$b;", "LE7/f$f$c;", "LE7/f$f$d;", "LE7/f$f$e;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class f extends CallerImpl<Field> {

        /* JADX INFO: renamed from: E7.f$f$a */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LE7/f$f$a;", "LE7/d;", "LE7/f$f;", "Ljava/lang/reflect/Field;", "field", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Field;Ljava/lang/Object;)V", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "f", "Ljava/lang/Object;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends f implements Caller {

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            public final Object boundReceiver;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Field field, Object obj) {
                super(field, false, null);
                Intrinsics3.m34267g(field, "field");
                this.boundReceiver = obj;
            }

            @Override // p048E7.CallerImpl.f, p048E7.Caller2
            public Object call(Object[] args) {
                Intrinsics3.m34267g(args, "args");
                mo3015b(args);
                return getMember().get(this.boundReceiver);
            }
        }

        /* JADX INFO: renamed from: E7.f$f$b */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LE7/f$f$b;", "LE7/d;", "LE7/f$f;", "Ljava/lang/reflect/Field;", "field", "<init>", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends f implements Caller {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Field field) {
                super(field, false, null);
                Intrinsics3.m34267g(field, "field");
            }
        }

        /* JADX INFO: renamed from: E7.f$f$c */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LE7/f$f$c;", "LE7/f$f;", "Ljava/lang/reflect/Field;", "field", "<init>", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Field field) {
                super(field, true, null);
                Intrinsics3.m34267g(field, "field");
            }
        }

        /* JADX INFO: renamed from: E7.f$f$d */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LE7/f$f$d;", "LE7/f$f;", "Ljava/lang/reflect/Field;", "field", "<init>", "(Ljava/lang/reflect/Field;)V", "", "args", "Le7/E;", "b", "([Ljava/lang/Object;)V", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Field field) {
                super(field, true, null);
                Intrinsics3.m34267g(field, "field");
            }

            @Override // p048E7.CallerImpl
            /* JADX INFO: renamed from: b */
            public void mo3015b(Object[] args) {
                Intrinsics3.m34267g(args, "args");
                super.mo3015b(args);
                m3016c(_Arrays.m28470J(args));
            }
        }

        /* JADX INFO: renamed from: E7.f$f$e */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LE7/f$f$e;", "LE7/f$f;", "Ljava/lang/reflect/Field;", "field", "<init>", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Field field) {
                super(field, false, null);
                Intrinsics3.m34267g(field, "field");
            }
        }

        public /* synthetic */ f(Field field, boolean z9, DefaultConstructorMarker defaultConstructorMarker) {
            this(field, z9);
        }

        @Override // p048E7.Caller2
        public Object call(Object[] args) {
            Intrinsics3.m34267g(args, "args");
            mo3015b(args);
            return getMember().get(m3017d() != null ? _Arrays.m28468I(args) : null);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public f(Field field, boolean z9) {
            Type genericType = field.getGenericType();
            Intrinsics3.m34266f(genericType, "getGenericType(...)");
            super(field, genericType, z9 ? field.getDeclaringClass() : null, new Type[0], null);
        }
    }

    /* JADX INFO: renamed from: E7.f$g */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\u0013\f\u0014\u0015\u0016B!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0082\u0001\u0005\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, m34209d2 = {"LE7/f$g;", "LE7/f;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "requiresInstance", "<init>", "(Ljava/lang/reflect/Field;ZZ)V", "", "args", "Le7/E;", "b", "([Ljava/lang/Object;)V", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "f", "Z", "a", "c", DateTokenConverter.CONVERTER_KEY, "e", "LE7/f$g$a;", "LE7/f$g$b;", "LE7/f$g$c;", "LE7/f$g$d;", "LE7/f$g$e;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class g extends CallerImpl<Field> {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final boolean notNull;

        /* JADX INFO: renamed from: E7.f$g$a */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\u00072\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"LE7/f$g$a;", "LE7/d;", "LE7/f$g;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Field;ZLjava/lang/Object;)V", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "g", "Ljava/lang/Object;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends g implements Caller {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final Object boundReceiver;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Field field, boolean z9, Object obj) {
                super(field, z9, false, null);
                Intrinsics3.m34267g(field, "field");
                this.boundReceiver = obj;
            }

            @Override // p048E7.CallerImpl.g, p048E7.Caller2
            public Object call(Object[] args) throws IllegalAccessException {
                Intrinsics3.m34267g(args, "args");
                mo3015b(args);
                getMember().set(this.boundReceiver, _Arrays.m28468I(args));
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: E7.f$g$b */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"LE7/f$g$b;", "LE7/d;", "LE7/f$g;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "<init>", "(Ljava/lang/reflect/Field;Z)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends g implements Caller {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Field field, boolean z9) {
                super(field, z9, false, null);
                Intrinsics3.m34267g(field, "field");
            }

            @Override // p048E7.CallerImpl.g, p048E7.Caller2
            public Object call(Object[] args) throws IllegalAccessException {
                Intrinsics3.m34267g(args, "args");
                mo3015b(args);
                getMember().set(null, _Arrays.m28498f0(args));
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: E7.f$g$c */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LE7/f$g$c;", "LE7/f$g;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "<init>", "(Ljava/lang/reflect/Field;Z)V", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Field field, boolean z9) {
                super(field, z9, true, null);
                Intrinsics3.m34267g(field, "field");
            }
        }

        /* JADX INFO: renamed from: E7.f$g$d */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\n2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LE7/f$g$d;", "LE7/f$g;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "<init>", "(Ljava/lang/reflect/Field;Z)V", "", "args", "Le7/E;", "b", "([Ljava/lang/Object;)V", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Field field, boolean z9) {
                super(field, z9, true, null);
                Intrinsics3.m34267g(field, "field");
            }

            @Override // p048E7.CallerImpl.g, p048E7.CallerImpl
            /* JADX INFO: renamed from: b */
            public void mo3015b(Object[] args) {
                Intrinsics3.m34267g(args, "args");
                super.mo3015b(args);
                m3016c(_Arrays.m28470J(args));
            }
        }

        /* JADX INFO: renamed from: E7.f$g$e */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LE7/f$g$e;", "LE7/f$g;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "<init>", "(Ljava/lang/reflect/Field;Z)V", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Field field, boolean z9) {
                super(field, z9, false, null);
                Intrinsics3.m34267g(field, "field");
            }
        }

        public /* synthetic */ g(Field field, boolean z9, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(field, z9, z10);
        }

        @Override // p048E7.CallerImpl
        /* JADX INFO: renamed from: b */
        public void mo3015b(Object[] args) {
            Intrinsics3.m34267g(args, "args");
            super.mo3015b(args);
            if (this.notNull && _Arrays.m28498f0(args) == null) {
                throw new IllegalArgumentException("null is not allowed as a value for this property.");
            }
        }

        @Override // p048E7.Caller2
        public Object call(Object[] args) throws IllegalAccessException {
            Intrinsics3.m34267g(args, "args");
            mo3015b(args);
            getMember().set(m3017d() != null ? _Arrays.m28468I(args) : null, _Arrays.m28498f0(args));
            return Unit.f31232a;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public g(Field field, boolean z9, boolean z10) {
            Class TYPE = Void.TYPE;
            Intrinsics3.m34266f(TYPE, "TYPE");
            Class<?> declaringClass = z10 ? field.getDeclaringClass() : null;
            Type genericType = field.getGenericType();
            Intrinsics3.m34266f(genericType, "getGenericType(...)");
            super(field, TYPE, declaringClass, new Type[]{genericType}, null);
            this.notNull = z9;
        }
    }

    /* JADX INFO: renamed from: E7.f$h */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007\u0013\u0014\u0015\u0016\u000e\u0010\u0017B+\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0082\u0001\u0007\u0018\u0019\u001a\u001b\u001c\u001d\u001e¨\u0006\u001f"}, m34209d2 = {"LE7/f$h;", "LE7/f;", "Ljava/lang/reflect/Method;", "method", "", "requiresInstance", "", "Ljava/lang/reflect/Type;", "parameterTypes", "<init>", "(Ljava/lang/reflect/Method;Z[Ljava/lang/reflect/Type;)V", "", "instance", "args", "e", "(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;", "f", "Z", "isVoidMethod", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "g", "LE7/f$h$a;", "LE7/f$h$b;", "LE7/f$h$c;", "LE7/f$h$d;", "LE7/f$h$e;", "LE7/f$h$f;", "LE7/f$h$g;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class h extends CallerImpl<Method> {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final boolean isVoidMethod;

        /* JADX INFO: renamed from: E7.f$h$a */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LE7/f$h$a;", "LE7/d;", "LE7/f$h;", "Ljava/lang/reflect/Method;", "method", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/Object;)V", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "g", "Ljava/lang/Object;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends h implements Caller {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final Object boundReceiver;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Method method, Object obj) {
                super(method, false, null, 4, null);
                Intrinsics3.m34267g(method, "method");
                this.boundReceiver = obj;
            }

            @Override // p048E7.Caller2
            public Object call(Object[] args) {
                Intrinsics3.m34267g(args, "args");
                mo3015b(args);
                return m3018e(this.boundReceiver, args);
            }
        }

        /* JADX INFO: renamed from: E7.f$h$b */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u0004\u0018\u00010\t2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"LE7/f$h$b;", "LE7/d;", "LE7/f$h;", "Ljava/lang/reflect/Method;", "method", "<init>", "(Ljava/lang/reflect/Method;)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends h implements Caller {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Method method) {
                super(method, false, null, 4, null);
                Intrinsics3.m34267g(method, "method");
            }

            @Override // p048E7.Caller2
            public Object call(Object[] args) {
                Intrinsics3.m34267g(args, "args");
                mo3015b(args);
                return m3018e(null, args);
            }
        }

        /* JADX INFO: renamed from: E7.f$h$c */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"LE7/f$h$c;", "LE7/d;", "LE7/f$h;", "Ljava/lang/reflect/Method;", "method", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/Object;)V", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "g", "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends h implements Caller {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final Object boundReceiver;

            /* JADX WARN: Illegal instructions before constructor call */
            public c(Method method, Object obj) {
                Intrinsics3.m34267g(method, "method");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                Intrinsics3.m34266f(genericParameterTypes, "getGenericParameterTypes(...)");
                super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : _ArraysJvm.m28436l(genericParameterTypes, 1, genericParameterTypes.length)), null);
                this.boundReceiver = obj;
            }

            @Override // p048E7.Caller2
            public Object call(Object[] args) {
                Intrinsics3.m34267g(args, "args");
                mo3015b(args);
                SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                spreadBuilder.m34225a(this.boundReceiver);
                spreadBuilder.m34226b(args);
                return m3018e(null, spreadBuilder.m34228d(new Object[spreadBuilder.m34227c()]));
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final Object getBoundReceiver() {
                return this.boundReceiver;
            }
        }

        /* JADX INFO: renamed from: E7.f$h$d */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"LE7/f$h$d;", "LE7/d;", "LE7/f$h;", "Ljava/lang/reflect/Method;", "method", "", "", "boundReceiverComponents", "<init>", "(Ljava/lang/reflect/Method;[Ljava/lang/Object;)V", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "g", "[Ljava/lang/Object;", "f", "()[Ljava/lang/Object;", "", "()I", "receiverComponentsCount", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends h implements Caller {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final Object[] boundReceiverComponents;

            /* JADX WARN: Illegal instructions before constructor call */
            public d(Method method, Object[] boundReceiverComponents) {
                Intrinsics3.m34267g(method, "method");
                Intrinsics3.m34267g(boundReceiverComponents, "boundReceiverComponents");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                Intrinsics3.m34266f(genericParameterTypes, "getGenericParameterTypes(...)");
                super(method, false, (Type[]) _Arrays.m28462F(genericParameterTypes, boundReceiverComponents.length).toArray(new Type[0]), null);
                this.boundReceiverComponents = boundReceiverComponents;
            }

            @Override // p048E7.Caller2
            public Object call(Object[] args) {
                Intrinsics3.m34267g(args, "args");
                mo3015b(args);
                SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                spreadBuilder.m34226b(this.boundReceiverComponents);
                spreadBuilder.m34226b(args);
                return m3018e(null, spreadBuilder.m34228d(new Object[spreadBuilder.m34227c()]));
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final Object[] getBoundReceiverComponents() {
                return this.boundReceiverComponents;
            }

            /* JADX INFO: renamed from: g */
            public final int m3021g() {
                return this.boundReceiverComponents.length;
            }
        }

        /* JADX INFO: renamed from: E7.f$h$e */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LE7/f$h$e;", "LE7/f$h;", "Ljava/lang/reflect/Method;", "method", "<init>", "(Ljava/lang/reflect/Method;)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Method method) {
                super(method, false, null, 6, null);
                Intrinsics3.m34267g(method, "method");
            }

            @Override // p048E7.Caller2
            public Object call(Object[] args) {
                Intrinsics3.m34267g(args, "args");
                mo3015b(args);
                return m3018e(args[0], args.length <= 1 ? new Object[0] : _ArraysJvm.m28436l(args, 1, args.length));
            }
        }

        /* JADX INFO: renamed from: E7.f$h$f */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LE7/f$h$f;", "LE7/f$h;", "Ljava/lang/reflect/Method;", "method", "<init>", "(Ljava/lang/reflect/Method;)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class f extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(Method method) {
                super(method, true, null, 4, null);
                Intrinsics3.m34267g(method, "method");
            }

            @Override // p048E7.Caller2
            public Object call(Object[] args) {
                Intrinsics3.m34267g(args, "args");
                mo3015b(args);
                m3016c(_Arrays.m28470J(args));
                return m3018e(null, args.length <= 1 ? new Object[0] : _ArraysJvm.m28436l(args, 1, args.length));
            }
        }

        /* JADX INFO: renamed from: E7.f$h$g */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LE7/f$h$g;", "LE7/f$h;", "Ljava/lang/reflect/Method;", "method", "<init>", "(Ljava/lang/reflect/Method;)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class g extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(Method method) {
                super(method, false, null, 6, null);
                Intrinsics3.m34267g(method, "method");
            }

            @Override // p048E7.Caller2
            public Object call(Object[] args) {
                Intrinsics3.m34267g(args, "args");
                mo3015b(args);
                return m3018e(null, args);
            }
        }

        public /* synthetic */ h(Method method, boolean z9, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
            this(method, z9, typeArr);
        }

        /* JADX INFO: renamed from: e */
        public final Object m3018e(Object instance, Object[] args) {
            Intrinsics3.m34267g(args, "args");
            return this.isVoidMethod ? Unit.f31232a : getMember().invoke(instance, Arrays.copyOf(args, args.length));
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ h(Method method, boolean z9, Type[] typeArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            z9 = (i10 & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z9;
            if ((i10 & 4) != 0) {
                typeArr = method.getGenericParameterTypes();
                Intrinsics3.m34266f(typeArr, "getGenericParameterTypes(...)");
            }
            this(method, z9, typeArr, null);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public h(Method method, boolean z9, Type[] typeArr) {
            Type genericReturnType = method.getGenericReturnType();
            Intrinsics3.m34266f(genericReturnType, "getGenericReturnType(...)");
            super(method, genericReturnType, z9 ? method.getDeclaringClass() : null, typeArr, null);
            this.isVoidMethod = Intrinsics3.m34262b(getReturnType(), Void.TYPE);
        }
    }

    public /* synthetic */ CallerImpl(Member member, Type type, Class cls, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(member, type, cls, typeArr);
    }

    @Override // p048E7.Caller2
    /* JADX INFO: renamed from: a */
    public List<Type> mo2998a() {
        return this.parameterTypes;
    }

    /* JADX INFO: renamed from: b */
    public void mo3015b(Object[] objArr) {
        Caller2.a.m3014a(this, objArr);
    }

    /* JADX INFO: renamed from: c */
    public final void m3016c(Object obj) {
        if (obj == null || !this.member.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    /* JADX INFO: renamed from: d */
    public final Class<?> m3017d() {
        return this.instanceClass;
    }

    @Override // p048E7.Caller2
    public final M getMember() {
        return this.member;
    }

    @Override // p048E7.Caller2
    public final Type getReturnType() {
        return this.returnType;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0027  */
    public CallerImpl(M m10, Type type, Class<?> cls, Type[] typeArr) {
        List<Type> listM28519y0;
        this.member = m10;
        this.returnType = type;
        this.instanceClass = cls;
        if (cls != null) {
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.m34225a(cls);
            spreadBuilder.m34226b(typeArr);
            listM28519y0 = Collections4.m28627p(spreadBuilder.m34228d(new Type[spreadBuilder.m34227c()]));
            listM28519y0 = listM28519y0 == null ? _Arrays.m28519y0(typeArr) : listM28519y0;
        }
        this.parameterTypes = listM28519y0;
    }
}
