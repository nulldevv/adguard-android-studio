package p048E7;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7._ArraysJvm;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E7.h, reason: use source file name */
/* JADX INFO: compiled from: InternalUnderlyingValOfInlineClass.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0002\u000f\rB\u001f\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0004¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u000f\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\u0082\u0001\u0002\u001b\u001c¨\u0006\u001d"}, m34209d2 = {"LE7/h;", "LE7/e;", "Ljava/lang/reflect/Method;", "unboxMethod", "", "Ljava/lang/reflect/Type;", "parameterTypes", "<init>", "(Ljava/lang/reflect/Method;Ljava/util/List;)V", "", "instance", "", "args", "b", "(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;", "a", "Ljava/lang/reflect/Method;", "Ljava/util/List;", "()Ljava/util/List;", "c", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "returnType", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/reflect/Method;", "member", "LE7/h$a;", "LE7/h$b;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class InternalUnderlyingValOfInlineClass implements Caller2<Method> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Method unboxMethod;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<Type> parameterTypes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Type returnType;

    /* JADX INFO: renamed from: E7.h$a */
    /* JADX INFO: compiled from: InternalUnderlyingValOfInlineClass.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LE7/h$a;", "LE7/h;", "LE7/d;", "Ljava/lang/reflect/Method;", "unboxMethod", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/Object;)V", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends InternalUnderlyingValOfInlineClass implements Caller {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Object boundReceiver;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Method unboxMethod, Object obj) {
            super(unboxMethod, Collections4.m28624m(), null);
            Intrinsics3.m34267g(unboxMethod, "unboxMethod");
            this.boundReceiver = obj;
        }

        @Override // p048E7.Caller2
        public Object call(Object[] args) {
            Intrinsics3.m34267g(args, "args");
            m3024c(args);
            return m3023b(this.boundReceiver, args);
        }
    }

    /* JADX INFO: renamed from: E7.h$b */
    /* JADX INFO: compiled from: InternalUnderlyingValOfInlineClass.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LE7/h$b;", "LE7/h;", "Ljava/lang/reflect/Method;", "unboxMethod", "<init>", "(Ljava/lang/reflect/Method;)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends InternalUnderlyingValOfInlineClass {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Method unboxMethod) {
            super(unboxMethod, CollectionsJVM.m28616e(unboxMethod.getDeclaringClass()), null);
            Intrinsics3.m34267g(unboxMethod, "unboxMethod");
        }

        @Override // p048E7.Caller2
        public Object call(Object[] args) {
            Intrinsics3.m34267g(args, "args");
            m3024c(args);
            Object obj = args[0];
            CallerImpl.Companion companion = CallerImpl.INSTANCE;
            return m3023b(obj, args.length <= 1 ? new Object[0] : _ArraysJvm.m28436l(args, 1, args.length));
        }
    }

    public /* synthetic */ InternalUnderlyingValOfInlineClass(Method method, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(method, list);
    }

    @Override // p048E7.Caller2
    /* JADX INFO: renamed from: a */
    public final List<Type> mo2998a() {
        return this.parameterTypes;
    }

    /* JADX INFO: renamed from: b */
    public final Object m3023b(Object instance, Object[] args) {
        Intrinsics3.m34267g(args, "args");
        return this.unboxMethod.invoke(instance, Arrays.copyOf(args, args.length));
    }

    /* JADX INFO: renamed from: c */
    public void m3024c(Object[] objArr) {
        Caller2.a.m3014a(this, objArr);
    }

    @Override // p048E7.Caller2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Method getMember() {
        return null;
    }

    @Override // p048E7.Caller2
    public final Type getReturnType() {
        return this.returnType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InternalUnderlyingValOfInlineClass(Method method, List<? extends Type> list) {
        this.unboxMethod = method;
        this.parameterTypes = list;
        Class<?> returnType = method.getReturnType();
        Intrinsics3.m34266f(returnType, "getReturnType(...)");
        this.returnType = returnType;
    }
}
