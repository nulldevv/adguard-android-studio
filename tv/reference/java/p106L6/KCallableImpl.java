package p106L6;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p007A6.JvmClassMapping;
import p016B6.InterfaceC0107a;
import p079I6.KCallable;
import p079I6.KParameter;
import p079I6.KType;
import p079I6.KTypeParameter;
import p079I6.KVisibility;
import p080I7.KotlinType2;
import p080I7.TypeSubstitution4;
import p088J6.exceptions;
import p097K6.KTypesJvm;
import p097K6.ReflectJvmMapping;
import p115M6.Caller2;
import p115M6.ValueClassAwareCaller2;
import p160R6.CallableMemberDescriptor;
import p160R6.DescriptorVisibility2;
import p160R6.Modality;
import p160R6.ParameterDescriptor;
import p160R6.ReceiverParameterDescriptor;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p266c7.JavaCallableMemberDescriptor;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.MutableCollectionsJVM;
import p386n6._Arrays;
import p386n6._Collections;
import p416q6.Comparisons3;
import p426r6.Continuation;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: L6.j, reason: use source file name */
/* JADX INFO: compiled from: KCallableImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\t\u001a\u00028\u00002\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\u00028\u00002\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0011\u001a\u00028\u00002\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b2\f\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u00028\u00002\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 R.\u0010'\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020# $*\n\u0012\u0004\u0012\u00020#\u0018\u00010\"0\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&RD\u0010+\u001a2\u0012.\u0012,\u0012\u0004\u0012\u00020\f $*\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010(j\n\u0012\u0004\u0012\u00020\f\u0018\u0001`)0(j\b\u0012\u0004\u0012\u00020\f`)0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010&R\"\u0010.\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010,0,0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010&R.\u00101\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020/ $*\n\u0012\u0004\u0012\u00020/\u0018\u00010\"0\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010&R2\u00103\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0007 $*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010&R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000205048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0006\u0012\u0002\b\u0003098&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u001a\u0010>\u001a\b\u0012\u0002\b\u0003\u0018\u0001098&X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010;R\u0014\u0010B\u001a\u00020?8&X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010E\u001a\u0002058&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020#0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\f0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010GR\u0014\u0010M\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020N0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010GR\u0016\u0010T\u001a\u0004\u0018\u00010Q8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0014\u0010U\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010DR\u0014\u0010V\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010DR\u0014\u0010W\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010DR\u0014\u0010Y\u001a\u0002058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bX\u0010DR\u0014\u0010]\u001a\u00020Z8&X¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\¨\u0006^"}, m19802d2 = {"LL6/j;", "R", "LI6/c;", "LL6/E;", "<init>", "()V", "", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "", "LI6/j;", "callBy", "(Ljava/util/Map;)Ljava/lang/Object;", "Lr6/d;", "continuationArgument", "y", "(Ljava/util/Map;Lr6/d;)Ljava/lang/Object;", "B", "()[Ljava/lang/Object;", "parameter", "", "G", "(LI6/j;)I", "x", "LI6/n;", "type", "z", "(LI6/n;)Ljava/lang/Object;", "Ljava/lang/reflect/Type;", "A", "()Ljava/lang/reflect/Type;", "LL6/H$a;", "", "", "kotlin.jvm.PlatformType", "e", "LL6/H$a;", "_annotations", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", IntegerTokenConverter.CONVERTER_KEY, "_parameters", "LL6/C;", "j", "_returnType", "LL6/D;", "k", "_typeParameters", "l", "_absentArguments", "Lm6/g;", "", "m", "Lm6/g;", "parametersNeedMFVCFlattening", "LM6/e;", "C", "()LM6/e;", "caller", "E", "defaultCaller", "LL6/n;", "D", "()LL6/n;", "container", "I", "()Z", "isBound", "getAnnotations", "()Ljava/util/List;", "annotations", "getParameters", "parameters", "getReturnType", "()LI6/n;", "returnType", "LI6/o;", "getTypeParameters", "typeParameters", "LI6/r;", "getVisibility", "()LI6/r;", "visibility", "isFinal", "isOpen", "isAbstract", "H", "isAnnotationConstructor", "LR6/b;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;", "descriptor", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class KCallableImpl<R> implements KCallable<R>, KTypeParameterOwnerImpl {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ReflectProperties.a<List<Annotation>> _annotations;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ReflectProperties.a<ArrayList<KParameter>> _parameters;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ReflectProperties.a<KTypeImpl> _returnType;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ReflectProperties.a<List<KTypeParameterImpl>> _typeParameters;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final ReflectProperties.a<Object[]> _absentArguments;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5<Boolean> parametersNeedMFVCFlattening;

    /* JADX INFO: renamed from: L6.j$a */
    /* JADX INFO: compiled from: KCallableImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0000\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0002 \u0003*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00010\u0001\"\u0006\b\u0000\u0010\u0004 \u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "R", "invoke", "()[Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a extends Lambda implements InterfaceC0107a<Object[]> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KCallableImpl<R> f3123e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(KCallableImpl<? extends R> kCallableImpl) {
            super(0);
            this.f3123e = kCallableImpl;
        }

        @Override // p016B6.InterfaceC0107a
        public final Object[] invoke() {
            int iM3838G;
            List<KParameter> parameters = this.f3123e.getParameters();
            int size = parameters.size() + (this.f3123e.isSuspend() ? 1 : 0);
            if (((Boolean) this.f3123e.parametersNeedMFVCFlattening.getValue()).booleanValue()) {
                KCallableImpl<R> kCallableImpl = this.f3123e;
                iM3838G = 0;
                for (KParameter kParameter : parameters) {
                    iM3838G += kParameter.getKind() == KParameter.a.VALUE ? kCallableImpl.m3838G(kParameter) : 0;
                }
            } else if (parameters.isEmpty()) {
                iM3838G = 0;
            } else {
                Iterator<T> it = parameters.iterator();
                iM3838G = 0;
                while (it.hasNext()) {
                    if (((KParameter) it.next()).getKind() == KParameter.a.VALUE && (iM3838G = iM3838G + 1) < 0) {
                        Collections5.m22334v();
                    }
                }
            }
            int i9 = (iM3838G + 31) / 32;
            Object[] objArr = new Object[size + i9 + 1];
            KCallableImpl<R> kCallableImpl2 = this.f3123e;
            for (KParameter kParameter2 : parameters) {
                if (kParameter2.mo2458s() && !C7932N.m3776n(kParameter2.getType())) {
                    objArr[kParameter2.getIndex()] = C7932N.m3769g(ReflectJvmMapping.m3384h(kParameter2.getType()));
                } else if (kParameter2.mo2456h()) {
                    objArr[kParameter2.getIndex()] = kCallableImpl2.m3842z(kParameter2.getType());
                }
            }
            for (int i10 = 0; i10 < i9; i10++) {
                objArr[size + i10] = 0;
            }
            return objArr;
        }
    }

    /* JADX INFO: renamed from: L6.j$b */
    /* JADX INFO: compiled from: KCallableImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0001\"\u0006\b\u0000\u0010\u0004 \u0001H\n¢\u0006\u0002\b\u0005"}, m19802d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "R", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b extends Lambda implements InterfaceC0107a<List<? extends Annotation>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KCallableImpl<R> f3124e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(KCallableImpl<? extends R> kCallableImpl) {
            super(0);
            this.f3124e = kCallableImpl;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends Annotation> invoke() {
            return C7932N.m3767e(this.f3124e.mo3695J());
        }
    }

    /* JADX INFO: renamed from: L6.j$c */
    /* JADX INFO: compiled from: KCallableImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a,\u0012\u0004\u0012\u00020\u0002 \u0004*\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00030\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"R", "Ljava/util/ArrayList;", "LI6/j;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/ArrayList;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<ArrayList<KParameter>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KCallableImpl<R> f3125e;

        /* JADX INFO: renamed from: L6.j$c$a */
        /* JADX INFO: compiled from: KCallableImpl.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"R", "LR6/S;", "a", "()LR6/S;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<ParameterDescriptor> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ReceiverParameterDescriptor f3126e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ReceiverParameterDescriptor receiverParameterDescriptor) {
                super(0);
                this.f3126e = receiverParameterDescriptor;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ParameterDescriptor invoke() {
                return this.f3126e;
            }
        }

        /* JADX INFO: renamed from: L6.j$c$b */
        /* JADX INFO: compiled from: KCallableImpl.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"R", "LR6/S;", "a", "()LR6/S;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC0107a<ParameterDescriptor> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ReceiverParameterDescriptor f3127e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ReceiverParameterDescriptor receiverParameterDescriptor) {
                super(0);
                this.f3127e = receiverParameterDescriptor;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ParameterDescriptor invoke() {
                return this.f3127e;
            }
        }

        /* JADX INFO: renamed from: L6.j$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KCallableImpl.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"R", "LR6/S;", "a", "()LR6/S;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7695c extends Lambda implements InterfaceC0107a<ParameterDescriptor> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CallableMemberDescriptor f3128e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f3129i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7695c(CallableMemberDescriptor callableMemberDescriptor, int i9) {
                super(0);
                this.f3128e = callableMemberDescriptor;
                this.f3129i = i9;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ParameterDescriptor invoke() {
                ValueParameterDescriptor valueParameterDescriptor = this.f3128e.mo3437i().get(this.f3129i);
                Intrinsics.m19858e(valueParameterDescriptor, "get(...)");
                return valueParameterDescriptor;
            }
        }

        /* JADX INFO: renamed from: L6.j$c$d */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d<T> implements Comparator {
            @Override // java.util.Comparator
            public final int compare(T t9, T t10) {
                return Comparisons3.m23542d(((KParameter) t9).getName(), ((KParameter) t10).getName());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(KCallableImpl<? extends R> kCallableImpl) {
            super(0);
            this.f3125e = kCallableImpl;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrayList<KParameter> invoke() {
            int i9;
            CallableMemberDescriptor callableMemberDescriptorMo3695J = this.f3125e.mo3695J();
            ArrayList<KParameter> arrayList = new ArrayList<>();
            int i10 = 0;
            if (this.f3125e.mo3687I()) {
                i9 = 0;
            } else {
                ReceiverParameterDescriptor receiverParameterDescriptorM3773k = C7932N.m3773k(callableMemberDescriptorMo3695J);
                if (receiverParameterDescriptorM3773k != null) {
                    arrayList.add(new KParameterImpl(this.f3125e, 0, KParameter.a.INSTANCE, new a(receiverParameterDescriptorM3773k)));
                    i9 = 1;
                } else {
                    i9 = 0;
                }
                ReceiverParameterDescriptor receiverParameterDescriptorMo3436h0 = callableMemberDescriptorMo3695J.mo3436h0();
                if (receiverParameterDescriptorMo3436h0 != null) {
                    arrayList.add(new KParameterImpl(this.f3125e, i9, KParameter.a.EXTENSION_RECEIVER, new b(receiverParameterDescriptorMo3436h0)));
                    i9++;
                }
            }
            int size = callableMemberDescriptorMo3695J.mo3437i().size();
            while (i10 < size) {
                arrayList.add(new KParameterImpl(this.f3125e, i9, KParameter.a.VALUE, new C7695c(callableMemberDescriptorMo3695J, i10)));
                i10++;
                i9++;
            }
            if (this.f3125e.m3839H() && (callableMemberDescriptorMo3695J instanceof JavaCallableMemberDescriptor) && arrayList.size() > 1) {
                MutableCollectionsJVM.m22340B(arrayList, new d());
            }
            arrayList.trimToSize();
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: L6.j$d */
    /* JADX INFO: compiled from: KCallableImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"R", "LL6/C;", "kotlin.jvm.PlatformType", "a", "()LL6/C;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<KTypeImpl> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KCallableImpl<R> f3130e;

        /* JADX INFO: renamed from: L6.j$d$a */
        /* JADX INFO: compiled from: KCallableImpl.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"R", "Ljava/lang/reflect/Type;", "a", "()Ljava/lang/reflect/Type;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Type> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KCallableImpl<R> f3131e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(KCallableImpl<? extends R> kCallableImpl) {
                super(0);
                this.f3131e = kCallableImpl;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Type invoke() {
                Type typeM3836A = this.f3131e.m3836A();
                return typeM3836A == null ? this.f3131e.mo3683C().getReturnType() : typeM3836A;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(KCallableImpl<? extends R> kCallableImpl) {
            super(0);
            this.f3130e = kCallableImpl;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KTypeImpl invoke() {
            KotlinType2 returnType = this.f3130e.mo3695J().getReturnType();
            Intrinsics.m19856c(returnType);
            return new KTypeImpl(returnType, new a(this.f3130e));
        }
    }

    /* JADX INFO: renamed from: L6.j$e */
    /* JADX INFO: compiled from: KCallableImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"R", "", "LL6/D;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<List<? extends KTypeParameterImpl>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KCallableImpl<R> f3132e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(KCallableImpl<? extends R> kCallableImpl) {
            super(0);
            this.f3132e = kCallableImpl;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends KTypeParameterImpl> invoke() {
            List<TypeParameterDescriptor> typeParameters = this.f3132e.mo3695J().getTypeParameters();
            Intrinsics.m19858e(typeParameters, "getTypeParameters(...)");
            KCallableImpl<R> kCallableImpl = this.f3132e;
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(typeParameters, 10));
            for (TypeParameterDescriptor typeParameterDescriptor : typeParameters) {
                Intrinsics.m19856c(typeParameterDescriptor);
                arrayList.add(new KTypeParameterImpl(kCallableImpl, typeParameterDescriptor));
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: L6.j$f */
    /* JADX INFO: compiled from: KCallableImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002 \u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"<anonymous>", "", "R", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class f extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KCallableImpl<R> f3133e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(KCallableImpl<? extends R> kCallableImpl) {
            super(0);
            this.f3133e = kCallableImpl;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            List<KParameter> parameters = this.f3133e.getParameters();
            boolean z9 = false;
            if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    if (C7932N.m3775m(((KParameter) it.next()).getType())) {
                        z9 = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    public KCallableImpl() {
        ReflectProperties.a<List<Annotation>> aVarM3726b = ReflectProperties.m3726b(new b(this));
        Intrinsics.m19858e(aVarM3726b, "lazySoft(...)");
        this._annotations = aVarM3726b;
        ReflectProperties.a<ArrayList<KParameter>> aVarM3726b2 = ReflectProperties.m3726b(new c(this));
        Intrinsics.m19858e(aVarM3726b2, "lazySoft(...)");
        this._parameters = aVarM3726b2;
        ReflectProperties.a<KTypeImpl> aVarM3726b3 = ReflectProperties.m3726b(new d(this));
        Intrinsics.m19858e(aVarM3726b3, "lazySoft(...)");
        this._returnType = aVarM3726b3;
        ReflectProperties.a<List<KTypeParameterImpl>> aVarM3726b4 = ReflectProperties.m3726b(new e(this));
        Intrinsics.m19858e(aVarM3726b4, "lazySoft(...)");
        this._typeParameters = aVarM3726b4;
        ReflectProperties.a<Object[]> aVarM3726b5 = ReflectProperties.m3726b(new a(this));
        Intrinsics.m19858e(aVarM3726b5, "lazySoft(...)");
        this._absentArguments = aVarM3726b5;
        this.parametersNeedMFVCFlattening = LazyJVM.m21606b(Lazy7.PUBLICATION, new f(this));
    }

    /* JADX INFO: renamed from: A */
    public final Type m3836A() {
        Type[] lowerBounds;
        if (!isSuspend()) {
            return null;
        }
        Object objM21936z0 = _Collections.m21936z0(mo3683C().mo4199a());
        ParameterizedType parameterizedType = objM21936z0 instanceof ParameterizedType ? (ParameterizedType) objM21936z0 : null;
        if (!Intrinsics.m19854a(parameterizedType != null ? parameterizedType.getRawType() : null, Continuation.class)) {
            return null;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics.m19858e(actualTypeArguments, "getActualTypeArguments(...)");
        Object objM22201h0 = _Arrays.m22201h0(actualTypeArguments);
        WildcardType wildcardType = objM22201h0 instanceof WildcardType ? (WildcardType) objM22201h0 : null;
        if (wildcardType == null || (lowerBounds = wildcardType.getLowerBounds()) == null) {
            return null;
        }
        return (Type) _Arrays.m22174I(lowerBounds);
    }

    /* JADX INFO: renamed from: B */
    public final Object[] m3837B() {
        return (Object[]) this._absentArguments.invoke().clone();
    }

    /* JADX INFO: renamed from: C */
    public abstract Caller2<?> mo3683C();

    /* JADX INFO: renamed from: D */
    public abstract KDeclarationContainerImpl getContainer();

    /* JADX INFO: renamed from: E */
    public abstract Caller2<?> mo3685E();

    /* JADX INFO: renamed from: F */
    public abstract CallableMemberDescriptor mo3695J();

    /* JADX INFO: renamed from: G */
    public final int m3838G(KParameter parameter) {
        if (!this.parametersNeedMFVCFlattening.getValue().booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before".toString());
        }
        if (!C7932N.m3775m(parameter.getType())) {
            return 1;
        }
        KType type = parameter.getType();
        Intrinsics.m19857d(type, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
        List<Method> listM4248m = ValueClassAwareCaller2.m4248m(TypeSubstitution4.m2755a(((KTypeImpl) type).getType()));
        Intrinsics.m19856c(listM4248m);
        return listM4248m.size();
    }

    /* JADX INFO: renamed from: H */
    public final boolean m3839H() {
        return Intrinsics.m19854a(getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), "<init>") && getContainer().mo3804i().isAnnotation();
    }

    /* JADX INFO: renamed from: I */
    public abstract boolean mo3687I();

    @Override // p079I6.KCallable
    public R call(Object... args) throws exceptions {
        Intrinsics.m19859f(args, "args");
        try {
            return (R) mo3683C().call(args);
        } catch (IllegalAccessException e9) {
            throw new exceptions(e9);
        }
    }

    @Override // p079I6.KCallable
    public R callBy(Map<KParameter, ? extends Object> args) {
        Intrinsics.m19859f(args, "args");
        return m3839H() ? m3840x(args) : m3841y(args, null);
    }

    @Override // p079I6.KAnnotatedElement
    public List<Annotation> getAnnotations() {
        List<Annotation> listInvoke = this._annotations.invoke();
        Intrinsics.m19858e(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // p079I6.KCallable
    public List<KParameter> getParameters() {
        ArrayList<KParameter> arrayListInvoke = this._parameters.invoke();
        Intrinsics.m19858e(arrayListInvoke, "invoke(...)");
        return arrayListInvoke;
    }

    @Override // p079I6.KCallable
    public KType getReturnType() {
        KTypeImpl kTypeImplInvoke = this._returnType.invoke();
        Intrinsics.m19858e(kTypeImplInvoke, "invoke(...)");
        return kTypeImplInvoke;
    }

    @Override // p079I6.KCallable
    public List<KTypeParameter> getTypeParameters() {
        List<KTypeParameterImpl> listInvoke = this._typeParameters.invoke();
        Intrinsics.m19858e(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // p079I6.KCallable
    public KVisibility getVisibility() {
        DescriptorVisibility2 visibility = mo3695J().getVisibility();
        Intrinsics.m19858e(visibility, "getVisibility(...)");
        return C7932N.m3782t(visibility);
    }

    @Override // p079I6.KCallable
    public boolean isAbstract() {
        return mo3695J().mo1813k() == Modality.ABSTRACT;
    }

    @Override // p079I6.KCallable
    public boolean isFinal() {
        return mo3695J().mo1813k() == Modality.FINAL;
    }

    @Override // p079I6.KCallable
    public boolean isOpen() {
        return mo3695J().mo1813k() == Modality.OPEN;
    }

    /* JADX INFO: renamed from: x */
    public final R m3840x(Map<KParameter, ? extends Object> args) throws exceptions {
        Object objM3842z;
        List<KParameter> parameters = getParameters();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(parameters, 10));
        for (KParameter kParameter : parameters) {
            if (args.containsKey(kParameter)) {
                objM3842z = args.get(kParameter);
                if (objM3842z == null) {
                    throw new IllegalArgumentException("Annotation argument value cannot be null (" + kParameter + CoreConstants.RIGHT_PARENTHESIS_CHAR);
                }
            } else if (kParameter.mo2458s()) {
                objM3842z = null;
            } else {
                if (!kParameter.mo2456h()) {
                    throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter);
                }
                objM3842z = m3842z(kParameter.getType());
            }
            arrayList.add(objM3842z);
        }
        Caller2<?> caller2Mo3685E = mo3685E();
        if (caller2Mo3685E != null) {
            try {
                return (R) caller2Mo3685E.call(arrayList.toArray(new Object[0]));
            } catch (IllegalAccessException e9) {
                throw new exceptions(e9);
            }
        }
        throw new KotlinReflectionInternalError("This callable does not support a default call: " + mo3695J());
    }

    /* JADX INFO: renamed from: y */
    public final R m3841y(Map<KParameter, ? extends Object> args, Continuation<?> continuationArgument) throws exceptions {
        Intrinsics.m19859f(args, "args");
        List<KParameter> parameters = getParameters();
        boolean z9 = false;
        if (parameters.isEmpty()) {
            try {
                return (R) mo3683C().call(isSuspend() ? new Continuation[]{continuationArgument} : new Continuation[0]);
            } catch (IllegalAccessException e9) {
                throw new exceptions(e9);
            }
        }
        int size = parameters.size() + (isSuspend() ? 1 : 0);
        Object[] objArrM3837B = m3837B();
        if (isSuspend()) {
            objArrM3837B[parameters.size()] = continuationArgument;
        }
        boolean zBooleanValue = this.parametersNeedMFVCFlattening.getValue().booleanValue();
        int i9 = 0;
        for (KParameter kParameter : parameters) {
            int iM3838G = zBooleanValue ? m3838G(kParameter) : 1;
            if (args.containsKey(kParameter)) {
                objArrM3837B[kParameter.getIndex()] = args.get(kParameter);
            } else if (kParameter.mo2458s()) {
                if (zBooleanValue) {
                    int i10 = i9 + iM3838G;
                    for (int i11 = i9; i11 < i10; i11++) {
                        int i12 = (i11 / 32) + size;
                        Object obj = objArrM3837B[i12];
                        Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlin.Int");
                        objArrM3837B[i12] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i11 % 32)));
                    }
                } else {
                    int i13 = (i9 / 32) + size;
                    Object obj2 = objArrM3837B[i13];
                    Intrinsics.m19857d(obj2, "null cannot be cast to non-null type kotlin.Int");
                    objArrM3837B[i13] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i9 % 32)));
                }
                z9 = true;
            } else if (!kParameter.mo2456h()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter);
            }
            if (kParameter.getKind() == KParameter.a.VALUE) {
                i9 += iM3838G;
            }
        }
        if (!z9) {
            try {
                Caller2<?> caller2Mo3683C = mo3683C();
                Object[] objArrCopyOf = Arrays.copyOf(objArrM3837B, size);
                Intrinsics.m19858e(objArrCopyOf, "copyOf(...)");
                return (R) caller2Mo3683C.call(objArrCopyOf);
            } catch (IllegalAccessException e10) {
                throw new exceptions(e10);
            }
        }
        Caller2<?> caller2Mo3685E = mo3685E();
        if (caller2Mo3685E != null) {
            try {
                return (R) caller2Mo3685E.call(objArrM3837B);
            } catch (IllegalAccessException e11) {
                throw new exceptions(e11);
            }
        }
        throw new KotlinReflectionInternalError("This callable does not support a default call: " + mo3695J());
    }

    /* JADX INFO: renamed from: z */
    public final Object m3842z(KType type) {
        Class clsM219b = JvmClassMapping.m219b(KTypesJvm.m3376b(type));
        if (clsM219b.isArray()) {
            Object objNewInstance = Array.newInstance(clsM219b.getComponentType(), 0);
            Intrinsics.m19858e(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new KotlinReflectionInternalError("Cannot instantiate the default empty array of type " + clsM219b.getSimpleName() + ", because it is not an array type");
    }
}
