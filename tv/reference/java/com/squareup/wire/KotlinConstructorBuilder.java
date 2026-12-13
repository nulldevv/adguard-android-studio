package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.squareup.wire.Message2;
import com.squareup.wire.Message2.a;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p070H6.PrimitiveRanges2;
import p328h8.ByteString2;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.ArrayDeque;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.PrimitiveIterators;
import p386n6._Collections;
import p416q6.Comparisons3;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.SpreadBuilder;
import p522kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: com.squareup.wire.h, reason: use source file name */
/* JADX INFO: compiled from: KotlinConstructorBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0014\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001*\u0014\b\u0001\u0010\u0004*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003:\u0001%B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR.\u0010!\u001a\u001c\u0012\u0004\u0012\u00020\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001e0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R0\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\u001d\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\"0\u001e0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R4\u0010$\u001a\"\u0012\u0004\u0012\u00020\u001d\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001c0\u001e0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010 ¨\u0006&"}, m19802d2 = {"Lcom/squareup/wire/h;", "Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "Ljava/lang/Class;", "messageType", "<init>", "(Ljava/lang/Class;)V", "Lcom/squareup/wire/A;", "field", "", "value", "Lm6/E;", IntegerTokenConverter.CONVERTER_KEY, "(Lcom/squareup/wire/A;Ljava/lang/Object;)V", "h", "(Lcom/squareup/wire/A;)Ljava/lang/Object;", "b", "()Lcom/squareup/wire/m;", "f", "(Lcom/squareup/wire/A;)V", "", "Lcom/squareup/wire/h$a;", "g", "(Ljava/lang/Class;)Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Class;", "", "", "Lm6/n;", "e", "Ljava/util/Map;", "fieldValueMap", "", "repeatedFieldValueMap", "mapFieldKeyValueMap", "a", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class KotlinConstructorBuilder<M extends Message2<M, B>, B extends Message2.a<M, B>> extends Message2.a<M, B> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Class<M> messageType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Map<Integer, Tuples<WireField, Object>> fieldValueMap;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Map<Integer, Tuples<WireField, List<?>>> repeatedFieldValueMap;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Map<Integer, Tuples<WireField, Map<?, ?>>> mapFieldKeyValueMap;

    /* JADX INFO: renamed from: com.squareup.wire.h$a */
    /* JADX INFO: compiled from: KotlinConstructorBuilder.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m19802d2 = {"Lcom/squareup/wire/h$a;", "", "Ljava/lang/Class;", "type", "Lcom/squareup/wire/A;", "wireField", "<init>", "(Ljava/lang/Class;Lcom/squareup/wire/A;)V", "a", "Ljava/lang/Class;", "()Ljava/lang/Class;", "b", "Lcom/squareup/wire/A;", "()Lcom/squareup/wire/A;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Class<?> type;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final WireField wireField;

        public a(Class<?> type, WireField wireField) {
            Intrinsics.m19859f(type, "type");
            Intrinsics.m19859f(wireField, "wireField");
            this.type = type;
            this.wireField = wireField;
        }

        /* JADX INFO: renamed from: a */
        public final Class<?> m14012a() {
            return this.type;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final WireField getWireField() {
            return this.wireField;
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.h$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return Comparisons3.m23542d(Integer.valueOf(((a) t9).getWireField().schemaIndex()), Integer.valueOf(((a) t10).getWireField().schemaIndex()));
        }
    }

    public KotlinConstructorBuilder(Class<M> messageType) {
        Intrinsics.m19859f(messageType, "messageType");
        this.messageType = messageType;
        int length = messageType.getDeclaredFields().length;
        this.fieldValueMap = new LinkedHashMap(length);
        this.repeatedFieldValueMap = new LinkedHashMap(length);
        this.mapFieldKeyValueMap = new LinkedHashMap(length);
    }

    @Override // com.squareup.wire.Message2.a
    /* JADX INFO: renamed from: b */
    public M mo14007b() throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        List<a> listM14009g = m14009g(this.messageType);
        ArrayDeque arrayDeque = new ArrayDeque();
        Iterator<a> it = listM14009g.iterator();
        while (it.hasNext()) {
            arrayDeque.add(it.next());
        }
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM14009g, 10));
        Iterator<T> it2 = listM14009g.iterator();
        while (it2.hasNext()) {
            arrayList.add(((a) it2.next()).m14012a());
        }
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class<M> cls = this.messageType;
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.m19819b(clsArr);
        spreadBuilder.m19818a(ByteString2.class);
        Constructor<M> declaredConstructor = cls.getDeclaredConstructor((Class[]) spreadBuilder.m19821d(new Class[spreadBuilder.m19820c()]));
        PrimitiveRanges2 primitiveRanges2 = new PrimitiveRanges2(0, clsArr.length);
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(primitiveRanges2, 10));
        Iterator<Integer> it3 = primitiveRanges2.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((PrimitiveIterators) it3).nextInt() == listM14009g.size() ? m14040c() : m14010h(((a) arrayDeque.removeFirst()).getWireField()));
        }
        Object[] array = arrayList2.toArray(new Object[0]);
        M mNewInstance = declaredConstructor.newInstance(Arrays.copyOf(array, array.length));
        Intrinsics.m19857d(mNewInstance, "null cannot be cast to non-null type M of com.squareup.wire.KotlinConstructorBuilder");
        return mNewInstance;
    }

    /* JADX INFO: renamed from: f */
    public final void m14008f(WireField field) {
        Collection<Tuples<WireField, Object>> collectionValues = this.fieldValueMap.values();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(collectionValues, 10));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add((WireField) ((Tuples) it.next()).m21610c());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            WireField wireField = (WireField) obj;
            if (Intrinsics.m19854a(wireField.oneofName(), field.oneofName()) && wireField.tag() != field.tag()) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            this.fieldValueMap.remove(Integer.valueOf(((WireField) it2.next()).tag()));
        }
    }

    /* JADX INFO: renamed from: g */
    public final List<a> m14009g(Class<M> cls) {
        a aVar;
        Field[] declaredFields = cls.getDeclaredFields();
        Intrinsics.m19858e(declaredFields, "getDeclaredFields(...)");
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            Annotation[] declaredAnnotations = field.getDeclaredAnnotations();
            Intrinsics.m19858e(declaredAnnotations, "getDeclaredAnnotations(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Annotation annotation : declaredAnnotations) {
                if (annotation instanceof WireField) {
                    arrayList2.add(annotation);
                }
            }
            WireField wireField = (WireField) _Collections.m21925o0(arrayList2);
            if (wireField != null) {
                Class<?> type = field.getType();
                Intrinsics.m19858e(type, "getType(...)");
                aVar = new a(type, wireField);
            } else {
                aVar = null;
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return _Collections.m21893S0(arrayList, new b());
    }

    /* JADX INFO: renamed from: h */
    public final Object m14010h(WireField field) {
        List<?> listM21611d;
        Map<?, ?> mapM21611d;
        Intrinsics.m19859f(field, "field");
        if (KotlinConstructorBuilder2.m14015b(field)) {
            Tuples<WireField, Map<?, ?>> tuples = this.mapFieldKeyValueMap.get(Integer.valueOf(field.tag()));
            return (tuples == null || (mapM21611d = tuples.m21611d()) == null) ? Maps2.m21986h() : mapM21611d;
        }
        if (field.label().isRepeated()) {
            Tuples<WireField, List<?>> tuples2 = this.repeatedFieldValueMap.get(Integer.valueOf(field.tag()));
            return (tuples2 == null || (listM21611d = tuples2.m21611d()) == null) ? Collections5.m22325m() : listM21611d;
        }
        Tuples<WireField, Object> tuples3 = this.fieldValueMap.get(Integer.valueOf(field.tag()));
        Object objM21611d = tuples3 != null ? tuples3.m21611d() : null;
        return (objM21611d == null && field.label() == WireField.a.OMIT_IDENTITY) ? AbstractC5259q.INSTANCE.m14059c(field.adapter()).getIdentity() : objM21611d;
    }

    /* JADX INFO: renamed from: i */
    public final void m14011i(WireField field, Object value) {
        Intrinsics.m19859f(field, "field");
        if (KotlinConstructorBuilder2.m14015b(field)) {
            Map<Integer, Tuples<WireField, Map<?, ?>>> map = this.mapFieldKeyValueMap;
            Integer numValueOf = Integer.valueOf(field.tag());
            Intrinsics.m19857d(value, "null cannot be cast to non-null type kotlin.collections.MutableMap<*, *>");
            map.put(numValueOf, Tuples3.m21624a(field, TypeIntrinsics.m19825d(value)));
            return;
        }
        if (field.label().isRepeated()) {
            Map<Integer, Tuples<WireField, List<?>>> map2 = this.repeatedFieldValueMap;
            Integer numValueOf2 = Integer.valueOf(field.tag());
            Intrinsics.m19857d(value, "null cannot be cast to non-null type kotlin.collections.MutableList<*>");
            map2.put(numValueOf2, Tuples3.m21624a(field, TypeIntrinsics.m19824c(value)));
            return;
        }
        this.fieldValueMap.put(Integer.valueOf(field.tag()), Tuples3.m21624a(field, value));
        if (value == null || !field.label().isOneOf()) {
            return;
        }
        m14008f(field);
    }
}
