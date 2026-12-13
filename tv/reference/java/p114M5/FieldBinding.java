package p114M5;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.squareup.wire.AbstractC5259q;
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
import p007A6.JvmClassMapping;
import p197V7.Regex4;
import p376m6.Unit;
import p386n6.Maps2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.TypeIntrinsics;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: M5.a, reason: use source file name */
/* JADX INFO: compiled from: FieldBinding.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 V*\u0014\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001*\u0014\b\u0001\u0010\u0004*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005:\u0001WBI\b\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00028\u00012\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00028\u00012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001a\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010 \u001a\u0016\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00160\u001f2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J1\u0010#\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\"2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$J+\u0010%\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00140\"2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00104\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u00109\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00106\u001a\u0004\b7\u00108R\u001a\u0010;\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00106\u001a\u0004\b:\u00108R\u001a\u0010=\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u00106\u001a\u0004\b)\u00108R\u001a\u0010C\u001a\u00020>8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0014\u0010D\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00106R\u0014\u0010E\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00106R\u001a\u0010G\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bF\u0010*\u001a\u0004\b<\u0010,R(\u0010J\u001a\u0016\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00160\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\"\u0010M\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\"\u0010O\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00140\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010LR\u0018\u0010R\u001a\u0006\u0012\u0002\b\u00030P8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010QR\u0018\u0010S\u001a\u0006\u0012\u0002\b\u00030P8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010QR\u0014\u0010T\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010,R\u0014\u0010U\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010,¨\u0006X"}, m19802d2 = {"LM5/a;", "Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "LM5/b;", "Lcom/squareup/wire/A;", "wireField", "Ljava/lang/Class;", "messageType", "Ljava/lang/reflect/Field;", "messageField", "builderType", "", "writeIdentityValues", "Ljava/lang/ClassLoader;", "classLoader", "<init>", "(Lcom/squareup/wire/A;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/Class;ZLjava/lang/ClassLoader;)V", "builder", "", "value", "Lm6/E;", "w", "(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V", "v", "message", "q", "(Lcom/squareup/wire/m;)Ljava/lang/Object;", "t", "(Lcom/squareup/wire/m$a;)Ljava/lang/Object;", "Lkotlin/Function2;", "s", "(Ljava/lang/Class;Lcom/squareup/wire/A;)Lkotlin/jvm/functions/Function2;", "Lkotlin/Function1;", "r", "(Ljava/lang/Class;Lcom/squareup/wire/A;)Lkotlin/jvm/functions/Function1;", "u", "(Ljava/lang/Class;)Lkotlin/jvm/functions/Function1;", "b", "Ljava/lang/reflect/Field;", "c", "Z", "getWriteIdentityValues", "()Z", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/ClassLoader;", "Lcom/squareup/wire/A$a;", "e", "Lcom/squareup/wire/A$a;", "f", "()Lcom/squareup/wire/A$a;", "label", "", "Ljava/lang/String;", "g", "()Ljava/lang/String;", Action.NAME_ATTRIBUTE, "k", "wireFieldJsonName", "h", "declaredName", "", IntegerTokenConverter.CONVERTER_KEY, "I", "j", "()I", "tag", "keyAdapterString", "adapterString", "l", "redacted", "m", "Lkotlin/jvm/functions/Function2;", "builderSetter", "n", "Lkotlin/jvm/functions/Function1;", "builderGetter", "o", "instanceGetter", "Lcom/squareup/wire/q;", "()Lcom/squareup/wire/q;", "keyAdapter", "singleAdapter", "isMap", "isMessage", "p", "a", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FieldBinding<M extends Message2<M, B>, B extends Message2.a<M, B>> extends FieldOrOneOfBinding<M, B> {

    /* JADX INFO: renamed from: q */
    public static final Regex4 f3419q = new Regex4("^is[^a-z].*$");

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

    /* JADX INFO: renamed from: M5.a$b */
    /* JADX INFO: compiled from: FieldBinding.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0004\u001a\u00028\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "builder", "", "a", "(Lcom/squareup/wire/m$a;)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<B, Object> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ WireField f3434e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(WireField wireField) {
            super(1);
            this.f3434e = wireField;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(B builder) {
            Intrinsics.m19859f(builder, "builder");
            return ((KotlinConstructorBuilder) builder).m14010h(this.f3434e);
        }
    }

    /* JADX INFO: renamed from: M5.a$c */
    /* JADX INFO: compiled from: FieldBinding.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0004\u001a\u00028\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "builder", "", "a", "(Lcom/squareup/wire/m$a;)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<B, Object> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Field f3435e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Field field) {
            super(1);
            this.f3435e = field;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(B builder) {
            Intrinsics.m19859f(builder, "builder");
            return this.f3435e.get(builder);
        }
    }

    /* JADX INFO: renamed from: M5.a$d */
    /* JADX INFO: compiled from: FieldBinding.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0004\u001a\u00028\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "builder", "", "value", "Lm6/E;", "a", "(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function2<B, Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ WireField f3436e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(WireField wireField) {
            super(2);
            this.f3436e = wireField;
        }

        /* JADX INFO: renamed from: a */
        public final void m4142a(B builder, Object obj) {
            Intrinsics.m19859f(builder, "builder");
            ((KotlinConstructorBuilder) builder).m14011i(this.f3436e, obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(Object obj, Object obj2) {
            m4142a((Message2.a) obj, obj2);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: M5.a$e */
    /* JADX INFO: compiled from: FieldBinding.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0004\u001a\u00028\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "builder", "", "value", "Lm6/E;", "a", "(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<B, Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Method f3437e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Method method) {
            super(2);
            this.f3437e = method;
        }

        /* JADX INFO: renamed from: a */
        public final void m4143a(B builder, Object obj) throws IllegalAccessException, InvocationTargetException {
            Intrinsics.m19859f(builder, "builder");
            this.f3437e.invoke(builder, obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
            m4143a((Message2.a) obj, obj2);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: M5.a$f */
    /* JADX INFO: compiled from: FieldBinding.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0004\u001a\u00028\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "builder", "", "value", "Lm6/E;", "a", "(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function2<B, Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Field f3438e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Field field) {
            super(2);
            this.f3438e = field;
        }

        /* JADX INFO: renamed from: a */
        public final void m4144a(B builder, Object obj) throws IllegalAccessException {
            Intrinsics.m19859f(builder, "builder");
            this.f3438e.set(builder, obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(Object obj, Object obj2) throws IllegalAccessException {
            m4144a((Message2.a) obj, obj2);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: M5.a$g */
    /* JADX INFO: compiled from: FieldBinding.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "instance", "", "kotlin.jvm.PlatformType", "a", "(Lcom/squareup/wire/m;)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<M, Object> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Method f3439e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Method method) {
            super(1);
            this.f3439e = method;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(M instance) {
            Intrinsics.m19859f(instance, "instance");
            return this.f3439e.invoke(instance, null);
        }
    }

    /* JADX INFO: renamed from: M5.a$h */
    /* JADX INFO: compiled from: FieldBinding.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "instance", "", "kotlin.jvm.PlatformType", "a", "(Lcom/squareup/wire/m;)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<M, Object> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FieldBinding<M, B> f3440e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(FieldBinding<M, B> fieldBinding) {
            super(1);
            this.f3440e = fieldBinding;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(M instance) {
            Intrinsics.m19859f(instance, "instance");
            return this.f3440e.messageField.get(instance);
        }
    }

    public FieldBinding(WireField wireField, Class<M> messageType, Field messageField, Class<B> builderType, boolean z9, ClassLoader classLoader) {
        String strDeclaredName;
        Intrinsics.m19859f(wireField, "wireField");
        Intrinsics.m19859f(messageType, "messageType");
        Intrinsics.m19859f(messageField, "messageField");
        Intrinsics.m19859f(builderType, "builderType");
        this.messageField = messageField;
        this.writeIdentityValues = z9;
        this.classLoader = classLoader;
        this.label = wireField.label();
        String name = messageField.getName();
        Intrinsics.m19858e(name, "getName(...)");
        this.name = name;
        this.wireFieldJsonName = wireField.jsonName();
        if (wireField.declaredName().length() == 0) {
            strDeclaredName = messageField.getName();
            Intrinsics.m19858e(strDeclaredName, "getName(...)");
        } else {
            strDeclaredName = wireField.declaredName();
        }
        this.declaredName = strDeclaredName;
        this.tag = wireField.tag();
        this.keyAdapterString = wireField.keyAdapter();
        this.adapterString = wireField.adapter();
        this.redacted = wireField.redacted();
        this.builderSetter = m4135s(builderType, wireField);
        this.builderGetter = m4134r(builderType, wireField);
        this.instanceGetter = m4137u(messageType);
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getDeclaredName() {
        return this.declaredName;
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: e */
    public AbstractC5259q<?> mo4122e() {
        return AbstractC5259q.INSTANCE.m14060d(this.keyAdapterString, this.classLoader);
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: f, reason: from getter */
    public WireField.a getLabel() {
        return this.label;
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: g, reason: from getter */
    public String getName() {
        return this.name;
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: h, reason: from getter */
    public boolean getRedacted() {
        return this.redacted;
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: i */
    public AbstractC5259q<?> mo4126i() {
        return AbstractC5259q.INSTANCE.m14060d(this.adapterString, this.classLoader);
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: j, reason: from getter */
    public int getTag() {
        return this.tag;
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: k, reason: from getter */
    public String getWireFieldJsonName() {
        return this.wireFieldJsonName;
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: l */
    public boolean mo4129l() {
        return this.keyAdapterString.length() > 0;
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: m */
    public boolean mo4130m() {
        KClass<?> type = mo4126i().getType();
        Class clsM220c = type != null ? JvmClassMapping.m220c(type) : null;
        Intrinsics.m19856c(clsM220c);
        return Message2.class.isAssignableFrom(clsM220c);
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Object mo4119a(M message) {
        Intrinsics.m19859f(message, "message");
        return this.instanceGetter.invoke(message);
    }

    /* JADX INFO: renamed from: r */
    public final Function1<B, Object> m4134r(Class<?> builderType, WireField wireField) {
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
    public final Function2<B, Object, Unit> m4135s(Class<?> builderType, WireField wireField) {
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

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Object mo4121d(B builder) {
        Intrinsics.m19859f(builder, "builder");
        return this.builderGetter.invoke(builder);
    }

    /* JADX INFO: renamed from: u */
    public final Function1<M, Object> m4137u(Class<M> messageType) {
        if (!Modifier.isPrivate(this.messageField.getModifiers())) {
            return new h(this);
        }
        String name = this.messageField.getName();
        Regex4 regex4 = f3419q;
        Intrinsics.m19856c(name);
        if (!regex4.m7021e(name)) {
            StringBuilder sb = new StringBuilder();
            sb.append("get");
            if (name.length() > 0) {
                StringBuilder sb2 = new StringBuilder();
                String strValueOf = String.valueOf(name.charAt(0));
                Intrinsics.m19857d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                Intrinsics.m19858e(upperCase, "toUpperCase(...)");
                sb2.append((Object) upperCase);
                String strSubstring = name.substring(1);
                Intrinsics.m19858e(strSubstring, "substring(...)");
                sb2.append(strSubstring);
                name = sb2.toString();
            }
            sb.append(name);
            name = sb.toString();
        }
        return new g(messageType.getMethod(name, null));
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo4131n(B builder, Object value) {
        Intrinsics.m19859f(builder, "builder");
        this.builderSetter.mo26418invoke(builder, value);
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo4132o(B builder, Object value) {
        Intrinsics.m19859f(builder, "builder");
        Intrinsics.m19859f(value, "value");
        if (getLabel().isRepeated()) {
            Object objMo4121d = mo4121d(builder);
            if (TypeIntrinsics.m19835n(objMo4121d)) {
                Intrinsics.m19857d(objMo4121d, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any>");
                TypeIntrinsics.m19824c(objMo4121d).add(value);
                return;
            } else if (objMo4121d instanceof List) {
                List listM21906b1 = _Collections.m21906b1((Collection) objMo4121d);
                listM21906b1.add(value);
                mo4131n(builder, listM21906b1);
                return;
            } else {
                throw new ClassCastException("Expected a list type, got " + (objMo4121d != null ? objMo4121d.getClass() : null) + CoreConstants.DOT);
            }
        }
        if (this.keyAdapterString.length() <= 0) {
            mo4131n(builder, value);
            return;
        }
        Object objMo4121d2 = mo4121d(builder);
        if (TypeIntrinsics.m19836o(objMo4121d2)) {
            ((Map) objMo4121d2).putAll((Map) value);
            return;
        }
        if (objMo4121d2 instanceof Map) {
            Map mapM22001w = Maps2.m22001w((Map) objMo4121d2);
            mapM22001w.putAll((Map) value);
            mo4131n(builder, mapM22001w);
        } else {
            throw new ClassCastException("Expected a map type, got " + (objMo4121d2 != null ? objMo4121d2.getClass() : null) + CoreConstants.DOT);
        }
    }
}
