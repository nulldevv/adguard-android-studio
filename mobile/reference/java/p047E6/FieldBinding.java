package p047E6;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.squareup.wire.AbstractC7871q;
import com.squareup.wire.KotlinConstructorBuilder;
import com.squareup.wire.Message2;
import com.squareup.wire.Message2.a;
import com.squareup.wire.WireField;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p139N8.Regex4;
import p323e7.Unit;
import p334f7.Maps2;
import p334f7._Collections;
import p477s7.JvmClassMapping;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.TypeIntrinsics;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: E6.a, reason: use source file name */
/* JADX INFO: compiled from: FieldBinding.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 V*\u0014\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001*\u0014\b\u0001\u0010\u0004*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005:\u0001WBI\b\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00028\u00012\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00028\u00012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001a\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010 \u001a\u0016\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00160\u001f2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J1\u0010#\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\"2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$J+\u0010%\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00140\"2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00104\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u00109\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00106\u001a\u0004\b7\u00108R\u001a\u0010;\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00106\u001a\u0004\b:\u00108R\u001a\u0010=\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u00106\u001a\u0004\b)\u00108R\u001a\u0010C\u001a\u00020>8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0014\u0010D\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00106R\u0014\u0010E\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00106R\u001a\u0010G\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bF\u0010*\u001a\u0004\b<\u0010,R(\u0010J\u001a\u0016\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00160\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\"\u0010M\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\"\u0010O\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00140\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010LR\u0018\u0010R\u001a\u0006\u0012\u0002\b\u00030P8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010QR\u0018\u0010S\u001a\u0006\u0012\u0002\b\u00030P8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010QR\u0014\u0010T\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010,R\u0014\u0010U\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010,¨\u0006X"}, m34209d2 = {"LE6/a;", "Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "LE6/b;", "Lcom/squareup/wire/A;", "wireField", "Ljava/lang/Class;", "messageType", "Ljava/lang/reflect/Field;", "messageField", "builderType", "", "writeIdentityValues", "Ljava/lang/ClassLoader;", "classLoader", "<init>", "(Lcom/squareup/wire/A;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/Class;ZLjava/lang/ClassLoader;)V", "builder", "", "value", "Le7/E;", "w", "(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V", "v", "message", "q", "(Lcom/squareup/wire/m;)Ljava/lang/Object;", "t", "(Lcom/squareup/wire/m$a;)Ljava/lang/Object;", "Lkotlin/Function2;", "s", "(Ljava/lang/Class;Lcom/squareup/wire/A;)Lkotlin/jvm/functions/Function2;", "Lkotlin/Function1;", "r", "(Ljava/lang/Class;Lcom/squareup/wire/A;)Lkotlin/jvm/functions/Function1;", "u", "(Ljava/lang/Class;)Lkotlin/jvm/functions/Function1;", "b", "Ljava/lang/reflect/Field;", "c", "Z", "getWriteIdentityValues", "()Z", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/ClassLoader;", "Lcom/squareup/wire/A$a;", "e", "Lcom/squareup/wire/A$a;", "f", "()Lcom/squareup/wire/A$a;", "label", "", "Ljava/lang/String;", "g", "()Ljava/lang/String;", Action.NAME_ATTRIBUTE, "k", "wireFieldJsonName", "h", "declaredName", "", IntegerTokenConverter.CONVERTER_KEY, "I", "j", "()I", "tag", "keyAdapterString", "adapterString", "l", "redacted", "m", "Lkotlin/jvm/functions/Function2;", "builderSetter", "n", "Lkotlin/jvm/functions/Function1;", "builderGetter", "o", "instanceGetter", "Lcom/squareup/wire/q;", "()Lcom/squareup/wire/q;", "keyAdapter", "singleAdapter", "isMap", "isMessage", "p", "a", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FieldBinding<M extends Message2<M, B>, B extends Message2.a<M, B>> extends FieldOrOneOfBinding<M, B> {

    /* JADX INFO: renamed from: q */
    public static final Regex4 f1859q = new Regex4("^is[^a-z].*$");

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field messageField;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean writeIdentityValues;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ClassLoader classLoader;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final WireField.a label;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String wireFieldJsonName;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final String declaredName;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int tag;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String keyAdapterString;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final String adapterString;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final boolean redacted;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Function2<B, Object, Unit> builderSetter;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Function1<B, Object> builderGetter;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Function1<M, Object> instanceGetter;

    /* JADX INFO: renamed from: E6.a$b */
    /* JADX INFO: compiled from: FieldBinding.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0004\u001a\u00028\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "builder", "", "a", "(Lcom/squareup/wire/m$a;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<B, Object> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ WireField f1874e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(WireField wireField) {
            super(1);
            this.f1874e = wireField;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(B builder) {
            Intrinsics3.m34267g(builder, "builder");
            return ((KotlinConstructorBuilder) builder).m26085h(this.f1874e);
        }
    }

    /* JADX INFO: renamed from: E6.a$c */
    /* JADX INFO: compiled from: FieldBinding.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0004\u001a\u00028\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "builder", "", "a", "(Lcom/squareup/wire/m$a;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<B, Object> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Field f1875e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Field field) {
            super(1);
            this.f1875e = field;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(B builder) {
            Intrinsics3.m34267g(builder, "builder");
            return this.f1875e.get(builder);
        }
    }

    /* JADX INFO: renamed from: E6.a$d */
    /* JADX INFO: compiled from: FieldBinding.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0004\u001a\u00028\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "builder", "", "value", "Le7/E;", "a", "(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function2<B, Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ WireField f1876e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(WireField wireField) {
            super(2);
            this.f1876e = wireField;
        }

        /* JADX INFO: renamed from: a */
        public final void m2941a(B builder, Object obj) {
            Intrinsics3.m34267g(builder, "builder");
            ((KotlinConstructorBuilder) builder).m26086i(this.f1876e, obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Object obj, Object obj2) {
            m2941a((Message2.a) obj, obj2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: E6.a$e */
    /* JADX INFO: compiled from: FieldBinding.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0004\u001a\u00028\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "builder", "", "value", "Le7/E;", "a", "(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<B, Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Method f1877e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Method method) {
            super(2);
            this.f1877e = method;
        }

        /* JADX INFO: renamed from: a */
        public final void m2942a(B builder, Object obj) throws IllegalAccessException, InvocationTargetException {
            Intrinsics3.m34267g(builder, "builder");
            this.f1877e.invoke(builder, obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
            m2942a((Message2.a) obj, obj2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: E6.a$f */
    /* JADX INFO: compiled from: FieldBinding.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0004\u001a\u00028\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "builder", "", "value", "Le7/E;", "a", "(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function2<B, Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Field f1878e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Field field) {
            super(2);
            this.f1878e = field;
        }

        /* JADX INFO: renamed from: a */
        public final void m2943a(B builder, Object obj) throws IllegalAccessException {
            Intrinsics3.m34267g(builder, "builder");
            this.f1878e.set(builder, obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Object obj, Object obj2) throws IllegalAccessException {
            m2943a((Message2.a) obj, obj2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: E6.a$g */
    /* JADX INFO: compiled from: FieldBinding.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "instance", "", "kotlin.jvm.PlatformType", "a", "(Lcom/squareup/wire/m;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<M, Object> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Method f1879e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Method method) {
            super(1);
            this.f1879e = method;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(M instance) {
            Intrinsics3.m34267g(instance, "instance");
            return this.f1879e.invoke(instance, null);
        }
    }

    /* JADX INFO: renamed from: E6.a$h */
    /* JADX INFO: compiled from: FieldBinding.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "instance", "", "kotlin.jvm.PlatformType", "a", "(Lcom/squareup/wire/m;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<M, Object> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FieldBinding<M, B> f1880e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(FieldBinding<M, B> fieldBinding) {
            super(1);
            this.f1880e = fieldBinding;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(M instance) {
            Intrinsics3.m34267g(instance, "instance");
            return this.f1880e.messageField.get(instance);
        }
    }

    public FieldBinding(WireField wireField, Class<M> messageType, Field messageField, Class<B> builderType, boolean z9, ClassLoader classLoader) {
        String strDeclaredName;
        Intrinsics3.m34267g(wireField, "wireField");
        Intrinsics3.m34267g(messageType, "messageType");
        Intrinsics3.m34267g(messageField, "messageField");
        Intrinsics3.m34267g(builderType, "builderType");
        this.messageField = messageField;
        this.writeIdentityValues = z9;
        this.classLoader = classLoader;
        this.label = wireField.label();
        String name = messageField.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        this.name = name;
        this.wireFieldJsonName = wireField.jsonName();
        if (wireField.declaredName().length() == 0) {
            strDeclaredName = messageField.getName();
            Intrinsics3.m34266f(strDeclaredName, "getName(...)");
        } else {
            strDeclaredName = wireField.declaredName();
        }
        this.declaredName = strDeclaredName;
        this.tag = wireField.tag();
        this.keyAdapterString = wireField.keyAdapter();
        this.adapterString = wireField.adapter();
        this.redacted = wireField.redacted();
        this.builderSetter = m2934s(builderType, wireField);
        this.builderGetter = m2933r(builderType, wireField);
        this.instanceGetter = m2936u(messageType);
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getDeclaredName() {
        return this.declaredName;
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: e */
    public AbstractC7871q<?> mo2921e() {
        return AbstractC7871q.INSTANCE.m26135d(this.keyAdapterString, this.classLoader);
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: f, reason: from getter */
    public WireField.a getLabel() {
        return this.label;
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: g, reason: from getter */
    public String getName() {
        return this.name;
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: h, reason: from getter */
    public boolean getRedacted() {
        return this.redacted;
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: i */
    public AbstractC7871q<?> mo2925i() {
        return AbstractC7871q.INSTANCE.m26135d(this.adapterString, this.classLoader);
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: j, reason: from getter */
    public int getTag() {
        return this.tag;
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: k, reason: from getter */
    public String getWireFieldJsonName() {
        return this.wireFieldJsonName;
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: l */
    public boolean mo2928l() {
        return this.keyAdapterString.length() > 0;
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: m */
    public boolean mo2929m() {
        KClass<?> type = mo2925i().getType();
        Class clsM37984c = type != null ? JvmClassMapping.m37984c(type) : null;
        Intrinsics3.m34264d(clsM37984c);
        return Message2.class.isAssignableFrom(clsM37984c);
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Object mo2918a(M message) {
        Intrinsics3.m34267g(message, "message");
        return this.instanceGetter.invoke(message);
    }

    /* JADX INFO: renamed from: r */
    public final Function1<B, Object> m2933r(Class<?> builderType, WireField wireField) {
        if (builderType.isAssignableFrom(KotlinConstructorBuilder.class)) {
            return new b(wireField);
        }
        try {
            return new c(builderType.getField(getName()));
        } catch (NoSuchFieldException unused) {
            throw new AssertionError("No builder field " + builderType.getName() + CoreConstants.DOT + getName());
        }
    }

    /* JADX INFO: renamed from: s */
    public final Function2<B, Object, Unit> m2934s(Class<?> builderType, WireField wireField) {
        Function2<B, Object, Unit> fVar;
        if (builderType.isAssignableFrom(KotlinConstructorBuilder.class)) {
            return new d(wireField);
        }
        if (wireField.label().isOneOf()) {
            Class<?> type = this.messageField.getType();
            try {
                fVar = new e(builderType.getMethod(getName(), type));
            } catch (NoSuchMethodException unused) {
                throw new AssertionError("No builder method " + builderType.getName() + CoreConstants.DOT + getName() + CoreConstants.LEFT_PARENTHESIS_CHAR + type.getName() + CoreConstants.RIGHT_PARENTHESIS_CHAR);
            }
        } else {
            try {
                fVar = new f(builderType.getField(getName()));
            } catch (NoSuchFieldException unused2) {
                throw new AssertionError("No builder field " + builderType.getName() + CoreConstants.DOT + getName());
            }
        }
        return fVar;
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Object mo2920d(B builder) {
        Intrinsics3.m34267g(builder, "builder");
        return this.builderGetter.invoke(builder);
    }

    /* JADX INFO: renamed from: u */
    public final Function1<M, Object> m2936u(Class<M> messageType) {
        if (!Modifier.isPrivate(this.messageField.getModifiers())) {
            return new h(this);
        }
        String name = this.messageField.getName();
        Regex4 regex4 = f1859q;
        Intrinsics3.m34264d(name);
        if (!regex4.m8871e(name)) {
            StringBuilder sb = new StringBuilder();
            sb.append("get");
            if (name.length() > 0) {
                StringBuilder sb2 = new StringBuilder();
                String strValueOf = String.valueOf(name.charAt(0));
                Intrinsics3.m34265e(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                Intrinsics3.m34266f(upperCase, "toUpperCase(...)");
                sb2.append((Object) upperCase);
                String strSubstring = name.substring(1);
                Intrinsics3.m34266f(strSubstring, "substring(...)");
                sb2.append(strSubstring);
                name = sb2.toString();
            }
            sb.append(name);
            name = sb.toString();
        }
        return new g(messageType.getMethod(name, null));
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo2930n(B builder, Object value) {
        Intrinsics3.m34267g(builder, "builder");
        this.builderSetter.mo40893invoke(builder, value);
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo2931o(B builder, Object value) {
        Intrinsics3.m34267g(builder, "builder");
        Intrinsics3.m34267g(value, "value");
        if (getLabel().isRepeated()) {
            Object objMo2920d = mo2920d(builder);
            if (TypeIntrinsics.m34242n(objMo2920d)) {
                Intrinsics3.m34265e(objMo2920d, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any>");
                TypeIntrinsics.m34231c(objMo2920d).add(value);
                return;
            } else if (objMo2920d instanceof List) {
                List listM28198b1 = _Collections.m28198b1((Collection) objMo2920d);
                listM28198b1.add(value);
                mo2930n(builder, listM28198b1);
                return;
            } else {
                throw new ClassCastException("Expected a list type, got " + (objMo2920d != null ? objMo2920d.getClass() : null) + CoreConstants.DOT);
            }
        }
        if (this.keyAdapterString.length() <= 0) {
            mo2930n(builder, value);
            return;
        }
        Object objMo2920d2 = mo2920d(builder);
        if (TypeIntrinsics.m34243o(objMo2920d2)) {
            ((Map) objMo2920d2).putAll((Map) value);
            return;
        }
        if (objMo2920d2 instanceof Map) {
            Map mapM28293w = Maps2.m28293w((Map) objMo2920d2);
            mapM28293w.putAll((Map) value);
            mo2930n(builder, mapM28293w);
        } else {
            throw new ClassCastException("Expected a map type, got " + (objMo2920d2 != null ? objMo2920d2.getClass() : null) + CoreConstants.DOT);
        }
    }
}
