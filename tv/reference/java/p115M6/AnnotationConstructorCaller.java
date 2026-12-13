package p115M6;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p214X6.reflectClassUtil;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6._Collections;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M6.a, reason: use source file name */
/* JADX INFO: compiled from: AnnotationConstructorCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0002\u0015\u0017BA\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u0015\u0010\u001eR\u001e\u0010!\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0018R\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0018R\u0016\u0010%\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010$R\u0014\u0010(\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, m19802d2 = {"LM6/a;", "LM6/e;", "", "Ljava/lang/Class;", "jClass", "", "", "parameterNames", "LM6/a$a;", "callMode", "LM6/a$b;", "origin", "Ljava/lang/reflect/Method;", "methods", "<init>", "(Ljava/lang/Class;Ljava/util/List;LM6/a$a;LM6/a$b;Ljava/util/List;)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "a", "Ljava/lang/Class;", "b", "Ljava/util/List;", "c", "LM6/a$a;", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/reflect/Type;", "e", "()Ljava/util/List;", "parameterTypes", "f", "erasedParameterTypes", "g", "defaultValues", "()Ljava/lang/Void;", "member", "getReturnType", "()Ljava/lang/reflect/Type;", "returnType", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AnnotationConstructorCaller implements Caller2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Class<?> jClass;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<String> parameterNames;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final a callMode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List<Method> methods;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<Type> parameterTypes;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final List<Class<?>> erasedParameterTypes;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final List<Object> defaultValues;

    /* JADX INFO: renamed from: M6.a$a */
    /* JADX INFO: compiled from: AnnotationConstructorCaller.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m19802d2 = {"LM6/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "CALL_BY_NAME", "POSITIONAL_CALL", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum a {
        CALL_BY_NAME,
        POSITIONAL_CALL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    }

    /* JADX INFO: renamed from: M6.a$b */
    /* JADX INFO: compiled from: AnnotationConstructorCaller.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m19802d2 = {"LM6/a$b;", "", "<init>", "(Ljava/lang/String;I)V", "JAVA", "KOTLIN", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum b {
        JAVA,
        KOTLIN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    }

    public AnnotationConstructorCaller(Class<?> jClass, List<String> parameterNames, a callMode, b origin, List<Method> methods) {
        Intrinsics.m19859f(jClass, "jClass");
        Intrinsics.m19859f(parameterNames, "parameterNames");
        Intrinsics.m19859f(callMode, "callMode");
        Intrinsics.m19859f(origin, "origin");
        Intrinsics.m19859f(methods, "methods");
        this.jClass = jClass;
        this.parameterNames = parameterNames;
        this.callMode = callMode;
        this.methods = methods;
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(methods, 10));
        Iterator<T> it = methods.iterator();
        while (it.hasNext()) {
            arrayList.add(((Method) it.next()).getGenericReturnType());
        }
        this.parameterTypes = arrayList;
        List<Method> list = this.methods;
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            Class<?> returnType = ((Method) it2.next()).getReturnType();
            Intrinsics.m19856c(returnType);
            Class<?> clsM7724f = reflectClassUtil.m7724f(returnType);
            if (clsM7724f != null) {
                returnType = clsM7724f;
            }
            arrayList2.add(returnType);
        }
        this.erasedParameterTypes = arrayList2;
        List<Method> list2 = this.methods;
        ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(list2, 10));
        Iterator<T> it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((Method) it3.next()).getDefaultValue());
        }
        this.defaultValues = arrayList3;
        if (this.callMode == a.POSITIONAL_CALL && origin == b.JAVA && (!_Collections.m21879E0(this.parameterNames, "value").isEmpty())) {
            throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
        }
    }

    @Override // p115M6.Caller2
    /* JADX INFO: renamed from: a */
    public List<Type> mo4199a() {
        return this.parameterTypes;
    }

    /* JADX INFO: renamed from: b */
    public void m4200b(Object[] objArr) {
        Caller2.a.m4215a(this, objArr);
    }

    /* JADX INFO: renamed from: c */
    public Void m4201c() {
        return null;
    }

    @Override // p115M6.Caller2
    public Object call(Object[] args) {
        Intrinsics.m19859f(args, "args");
        m4200b(args);
        ArrayList arrayList = new ArrayList(args.length);
        int length = args.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length) {
            Object obj = args[i9];
            int i11 = i10 + 1;
            Object objM4212k = (obj == null && this.callMode == a.CALL_BY_NAME) ? this.defaultValues.get(i10) : AnnotationConstructorCaller2.m4212k(obj, this.erasedParameterTypes.get(i10));
            if (objM4212k == null) {
                AnnotationConstructorCaller2.m4211j(i10, this.parameterNames.get(i10), this.erasedParameterTypes.get(i10));
                throw null;
            }
            arrayList.add(objM4212k);
            i9++;
            i10 = i11;
        }
        return AnnotationConstructorCaller2.m4205d(this.jClass, Maps2.m21997s(_Collections.m21918h1(this.parameterNames, arrayList)), this.methods);
    }

    @Override // p115M6.Caller2
    public /* bridge */ /* synthetic */ Member getMember() {
        return (Member) m4201c();
    }

    @Override // p115M6.Caller2
    public Type getReturnType() {
        return this.jClass;
    }

    public /* synthetic */ AnnotationConstructorCaller(Class cls, List list, a aVar, b bVar, List list2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i9 & 16) != 0) {
            list2 = new ArrayList(Iterables2.m22336x(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                list2.add(cls.getDeclaredMethod((String) it.next(), null));
            }
        }
        this(cls, list, aVar, bVar, list2);
    }
}
