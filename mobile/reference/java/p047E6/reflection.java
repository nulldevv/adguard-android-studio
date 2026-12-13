package p047E6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.squareup.wire.KotlinConstructorBuilder;
import com.squareup.wire.Message2;
import com.squareup.wire.OneOf;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p323e7.Result2;
import p323e7.Result3;
import p477s7.JvmClassMapping;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: E6.j, reason: use source file name */
/* JADX INFO: compiled from: reflection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a{\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010\u001aM\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u0013\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001aO\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "Ljava/lang/Class;", "messageType", "", "typeUrl", "Lcom/squareup/wire/y;", "syntax", "Ljava/lang/ClassLoader;", "classLoader", "", "writeIdentityValues", "LE6/k;", "a", "(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/ClassLoader;Z)LE6/k;", "Ljava/lang/reflect/Field;", "messageField", "", "Lcom/squareup/wire/o$a;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/reflect/Field;)Ljava/util/Set;", "c", "(Ljava/lang/Class;)Ljava/lang/Class;", "wire-runtime"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class reflection {

    /* JADX INFO: Add missing generic type declarations: [B] */
    /* JADX INFO: renamed from: E6.j$a */
    /* JADX INFO: compiled from: reflection.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00028\u0001\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "a", "()Lcom/squareup/wire/m$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a<B> extends Lambda implements InterfaceC10177a<B> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Class<B> f1891e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Class<M> f1892i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class<B> cls, Class<M> cls2) {
            super(0);
            this.f1891e = cls;
            this.f1892i = cls2;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TB; */
        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Message2.a invoke() throws IllegalAccessException, InstantiationException {
            if (this.f1891e.isAssignableFrom(KotlinConstructorBuilder.class)) {
                return new KotlinConstructorBuilder(this.f1892i);
            }
            B bNewInstance = this.f1891e.newInstance();
            Intrinsics3.m34264d(bNewInstance);
            return (Message2.a) bNewInstance;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <M extends Message2<M, B>, B extends Message2.a<M, B>> RuntimeMessageAdapter<M, B> m2982a(Class<M> messageType, String str, Syntax syntax, ClassLoader classLoader, boolean z9) {
        Intrinsics3.m34267g(messageType, "messageType");
        Intrinsics3.m34267g(syntax, "syntax");
        Class clsM2984c = m2984c(messageType);
        a aVar = new a(clsM2984c, messageType);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Field[] declaredFields = messageType.getDeclaredFields();
        Intrinsics3.m34266f(declaredFields, "getDeclaredFields(...)");
        for (Field field : declaredFields) {
            WireField wireField = (WireField) field.getAnnotation(WireField.class);
            if (wireField != null) {
                Integer numValueOf = Integer.valueOf(wireField.tag());
                Intrinsics3.m34264d(field);
                linkedHashMap.put(numValueOf, new FieldBinding(wireField, messageType, field, clsM2984c, z9, classLoader));
            } else if (Intrinsics3.m34262b(field.getType(), OneOf.class)) {
                Intrinsics3.m34264d(field);
                for (OneOf.a<?> aVar2 : m2985d(field)) {
                    linkedHashMap.put(Integer.valueOf(aVar2.getTag()), new OneOfBinding(field, clsM2984c, aVar2, z9));
                }
            }
        }
        KClass kClassM37986e = JvmClassMapping.m37986e(messageType);
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics3.m34266f(mapUnmodifiableMap, "unmodifiableMap(...)");
        return new RuntimeMessageAdapter<>(new reflection2(kClassM37986e, clsM2984c, aVar, mapUnmodifiableMap, str, syntax));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ RuntimeMessageAdapter m2983b(Class cls, String str, Syntax syntax, ClassLoader classLoader, boolean z9, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            classLoader = cls.getClassLoader();
        }
        if ((i10 & 16) != 0) {
            z9 = false;
        }
        return m2982a(cls, str, syntax, classLoader, z9);
    }

    /* JADX INFO: renamed from: c */
    public static final <M extends Message2<M, B>, B extends Message2.a<M, B>> Class<B> m2984c(Class<M> cls) {
        Object objM27668a;
        try {
            Result2.Companion companion = Result2.INSTANCE;
            Class<?> cls2 = Class.forName(cls.getName() + "$Builder");
            Intrinsics3.m34265e(cls2, "null cannot be cast to non-null type java.lang.Class<B of com.squareup.wire.internal.ReflectionKt.getBuilderType$lambda$0>");
            objM27668a = Result2.m27668a(cls2);
        } catch (Throwable th) {
            Result2.Companion companion2 = Result2.INSTANCE;
            objM27668a = Result2.m27668a(Result3.m27672a(th));
        }
        if (Result2.m27670c(objM27668a)) {
            objM27668a = null;
        }
        Class<B> cls3 = (Class) objM27668a;
        return cls3 == null ? KotlinConstructorBuilder.class : cls3;
    }

    /* JADX INFO: renamed from: d */
    public static final <M extends Message2<M, B>, B extends Message2.a<M, B>> Set<OneOf.a<?>> m2985d(Field field) throws IllegalAccessException, NoSuchFieldException {
        Class<?> declaringClass = field.getDeclaringClass();
        String name = field.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        Field declaredField = declaringClass.getDeclaredField(C0482d.m2950b(name));
        declaredField.setAccessible(true);
        Object obj = declaredField.get(null);
        Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlin.collections.Set<com.squareup.wire.OneOf.Key<*>>");
        return (Set) obj;
    }
}
