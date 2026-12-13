package p038D7;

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
import p008A7.KCallable;
import p008A7.KParameter;
import p008A7.KType;
import p008A7.KTypeParameter;
import p008A7.KVisibility;
import p009A8.KotlinType2;
import p009A8.TypeSubstitution4;
import p018B7.exceptions;
import p028C7.KTypesJvm;
import p028C7.ReflectJvmMapping;
import p048E7.Caller2;
import p048E7.ValueClassAwareCaller2;
import p098J7.CallableMemberDescriptor;
import p098J7.DescriptorVisibility2;
import p098J7.Modality;
import p098J7.ParameterDescriptor;
import p098J7.ReceiverParameterDescriptor;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p208U7.JavaCallableMemberDescriptor;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.MutableCollectionsJVM;
import p334f7._Arrays;
import p334f7._Collections;
import p367i7.Comparisons;
import p378j7.Continuation;
import p477s7.JvmClassMapping;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: D7.j, reason: use source file name */
/* JADX INFO: compiled from: KCallableImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\t\u001a\u00028\u00002\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\u00028\u00002\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0011\u001a\u00028\u00002\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b2\f\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u00028\u00002\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 R.\u0010'\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020# $*\n\u0012\u0004\u0012\u00020#\u0018\u00010\"0\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&RD\u0010+\u001a2\u0012.\u0012,\u0012\u0004\u0012\u00020\f $*\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010(j\n\u0012\u0004\u0012\u00020\f\u0018\u0001`)0(j\b\u0012\u0004\u0012\u00020\f`)0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010&R\"\u0010.\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010,0,0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010&R.\u00101\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020/ $*\n\u0012\u0004\u0012\u00020/\u0018\u00010\"0\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010&R2\u00103\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0007 $*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010&R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000205048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0006\u0012\u0002\b\u0003098&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u001a\u0010>\u001a\b\u0012\u0002\b\u0003\u0018\u0001098&X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010;R\u0014\u0010B\u001a\u00020?8&X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010E\u001a\u0002058&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020#0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\f0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010GR\u0014\u0010M\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020N0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010GR\u0016\u0010T\u001a\u0004\u0018\u00010Q8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0014\u0010U\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010DR\u0014\u0010V\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010DR\u0014\u0010W\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010DR\u0014\u0010Y\u001a\u0002058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bX\u0010DR\u0014\u0010]\u001a\u00020Z8&X¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\¨\u0006^"}, m34209d2 = {"LD7/j;", "R", "LA7/c;", "LD7/E;", "<init>", "()V", "", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "", "LA7/j;", "callBy", "(Ljava/util/Map;)Ljava/lang/Object;", "Lj7/d;", "continuationArgument", "y", "(Ljava/util/Map;Lj7/d;)Ljava/lang/Object;", "B", "()[Ljava/lang/Object;", "parameter", "", "G", "(LA7/j;)I", "x", "LA7/n;", "type", "z", "(LA7/n;)Ljava/lang/Object;", "Ljava/lang/reflect/Type;", "A", "()Ljava/lang/reflect/Type;", "LD7/H$a;", "", "", "kotlin.jvm.PlatformType", "e", "LD7/H$a;", "_annotations", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", IntegerTokenConverter.CONVERTER_KEY, "_parameters", "LD7/C;", "j", "_returnType", "LD7/D;", "k", "_typeParameters", "l", "_absentArguments", "Le7/g;", "", "m", "Le7/g;", "parametersNeedMFVCFlattening", "LE7/e;", "C", "()LE7/e;", "caller", "E", "defaultCaller", "LD7/n;", "D", "()LD7/n;", "container", "I", "()Z", "isBound", "getAnnotations", "()Ljava/util/List;", "annotations", "getParameters", "parameters", "getReturnType", "()LA7/n;", "returnType", "LA7/o;", "getTypeParameters", "typeParameters", "LA7/r;", "getVisibility", "()LA7/r;", "visibility", "isFinal", "isOpen", "isAbstract", "H", "isAnnotationConstructor", "LJ7/b;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;", "descriptor", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: D7.j$a */
    /* JADX INFO: compiled from: KCallableImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0000\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0002 \u0003*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00010\u0001\"\u0006\b\u0000\u0010\u0004 \u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "R", "invoke", "()[Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements InterfaceC10177a<Object[]> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KCallableImpl<R> f1235e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(KCallableImpl<? extends R> kCallableImpl) {
            super(0);
            this.f1235e = kCallableImpl;
        }

        @Override // p488t7.InterfaceC10177a
        public final Object[] invoke() {
            int iM1994G;
            List<KParameter> parameters = this.f1235e.getParameters();
            int size = parameters.size() + (this.f1235e.isSuspend() ? 1 : 0);
            if (((Boolean) this.f1235e.parametersNeedMFVCFlattening.getValue()).booleanValue()) {
                KCallableImpl<R> kCallableImpl = this.f1235e;
                iM1994G = 0;
                for (KParameter kParameter : parameters) {
                    iM1994G += kParameter.getKind() == KParameter.a.VALUE ? kCallableImpl.m1994G(kParameter) : 0;
                }
            } else if (parameters.isEmpty()) {
                iM1994G = 0;
            } else {
                Iterator<T> it = parameters.iterator();
                iM1994G = 0;
                while (it.hasNext()) {
                    if (((KParameter) it.next()).getKind() == KParameter.a.VALUE && (iM1994G = iM1994G + 1) < 0) {
                        Collections4.m28633v();
                    }
                }
            }
            int i10 = (iM1994G + 31) / 32;
            Object[] objArr = new Object[size + i10 + 1];
            KCallableImpl<R> kCallableImpl2 = this.f1235e;
            for (KParameter kParameter2 : parameters) {
                if (kParameter2.mo226t() && !C11746N.m1932n(kParameter2.getType())) {
                    objArr[kParameter2.getIndex()] = C11746N.m1925g(ReflectJvmMapping.m1386h(kParameter2.getType()));
                } else if (kParameter2.mo224h()) {
                    objArr[kParameter2.getIndex()] = kCallableImpl2.m1998z(kParameter2.getType());
                }
            }
            for (int i11 = 0; i11 < i10; i11++) {
                objArr[size + i11] = 0;
            }
            return objArr;
        }
    }

    /* JADX INFO: renamed from: D7.j$b */
    /* JADX INFO: compiled from: KCallableImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0001\"\u0006\b\u0000\u0010\u0004 \u0001H\n¢\u0006\u0002\b\u0005"}, m34209d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "R", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<List<? extends Annotation>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KCallableImpl<R> f1236e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(KCallableImpl<? extends R> kCallableImpl) {
            super(0);
            this.f1236e = kCallableImpl;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends Annotation> invoke() {
            return C11746N.m1923e(this.f1236e.mo1851J());
        }
    }

    /* JADX INFO: renamed from: D7.j$c */
    /* JADX INFO: compiled from: KCallableImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a,\u0012\u0004\u0012\u00020\u0002 \u0004*\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00030\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"R", "Ljava/util/ArrayList;", "LA7/j;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/ArrayList;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<ArrayList<KParameter>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KCallableImpl<R> f1237e;

        /* JADX INFO: renamed from: D7.j$c$a */
        /* JADX INFO: compiled from: KCallableImpl.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"R", "LJ7/S;", "a", "()LJ7/S;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<ParameterDescriptor> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ReceiverParameterDescriptor f1238e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ReceiverParameterDescriptor receiverParameterDescriptor) {
                super(0);
                this.f1238e = receiverParameterDescriptor;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ParameterDescriptor invoke() {
                return this.f1238e;
            }
        }

        /* JADX INFO: renamed from: D7.j$c$b */
        /* JADX INFO: compiled from: KCallableImpl.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"R", "LJ7/S;", "a", "()LJ7/S;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<ParameterDescriptor> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ReceiverParameterDescriptor f1239e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ReceiverParameterDescriptor receiverParameterDescriptor) {
                super(0);
                this.f1239e = receiverParameterDescriptor;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ParameterDescriptor invoke() {
                return this.f1239e;
            }
        }

        /* JADX INFO: renamed from: D7.j$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KCallableImpl.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"R", "LJ7/S;", "a", "()LJ7/S;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10850c extends Lambda implements InterfaceC10177a<ParameterDescriptor> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CallableMemberDescriptor f1240e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f1241i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10850c(CallableMemberDescriptor callableMemberDescriptor, int i10) {
                super(0);
                this.f1240e = callableMemberDescriptor;
                this.f1241i = i10;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ParameterDescriptor invoke() {
                ValueParameterDescriptor valueParameterDescriptor = this.f1240e.mo1444i().get(this.f1241i);
                Intrinsics3.m34266f(valueParameterDescriptor, "get(...)");
                return valueParameterDescriptor;
            }
        }

        /* JADX INFO: renamed from: D7.j$c$d */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d<T> implements Comparator {
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Comparisons.m29845d(((KParameter) t10).getName(), ((KParameter) t11).getName());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(KCallableImpl<? extends R> kCallableImpl) {
            super(0);
            this.f1237e = kCallableImpl;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrayList<KParameter> invoke() {
            int i10;
            CallableMemberDescriptor callableMemberDescriptorMo1851J = this.f1237e.mo1851J();
            ArrayList<KParameter> arrayList = new ArrayList<>();
            int i11 = 0;
            if (this.f1237e.mo1843I()) {
                i10 = 0;
            } else {
                ReceiverParameterDescriptor receiverParameterDescriptorM1929k = C11746N.m1929k(callableMemberDescriptorMo1851J);
                if (receiverParameterDescriptorM1929k != null) {
                    arrayList.add(new KParameterImpl(this.f1237e, 0, KParameter.a.INSTANCE, new a(receiverParameterDescriptorM1929k)));
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                ReceiverParameterDescriptor receiverParameterDescriptorMo1442e0 = callableMemberDescriptorMo1851J.mo1442e0();
                if (receiverParameterDescriptorMo1442e0 != null) {
                    arrayList.add(new KParameterImpl(this.f1237e, i10, KParameter.a.EXTENSION_RECEIVER, new b(receiverParameterDescriptorMo1442e0)));
                    i10++;
                }
            }
            int size = callableMemberDescriptorMo1851J.mo1444i().size();
            while (i11 < size) {
                arrayList.add(new KParameterImpl(this.f1237e, i10, KParameter.a.VALUE, new C10850c(callableMemberDescriptorMo1851J, i11)));
                i11++;
                i10++;
            }
            if (this.f1237e.m1995H() && (callableMemberDescriptorMo1851J instanceof JavaCallableMemberDescriptor) && arrayList.size() > 1) {
                MutableCollectionsJVM.m28639B(arrayList, new d());
            }
            arrayList.trimToSize();
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: D7.j$d */
    /* JADX INFO: compiled from: KCallableImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"R", "LD7/C;", "kotlin.jvm.PlatformType", "a", "()LD7/C;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<KTypeImpl> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KCallableImpl<R> f1242e;

        /* JADX INFO: renamed from: D7.j$d$a */
        /* JADX INFO: compiled from: KCallableImpl.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"R", "Ljava/lang/reflect/Type;", "a", "()Ljava/lang/reflect/Type;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Type> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KCallableImpl<R> f1243e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(KCallableImpl<? extends R> kCallableImpl) {
                super(0);
                this.f1243e = kCallableImpl;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Type invoke() {
                Type typeM1992A = this.f1243e.m1992A();
                return typeM1992A == null ? this.f1243e.mo1839C().getReturnType() : typeM1992A;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(KCallableImpl<? extends R> kCallableImpl) {
            super(0);
            this.f1242e = kCallableImpl;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KTypeImpl invoke() {
            KotlinType2 returnType = this.f1242e.mo1851J().getReturnType();
            Intrinsics3.m34264d(returnType);
            return new KTypeImpl(returnType, new a(this.f1242e));
        }
    }

    /* JADX INFO: renamed from: D7.j$e */
    /* JADX INFO: compiled from: KCallableImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"R", "", "LD7/D;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<List<? extends KTypeParameterImpl>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KCallableImpl<R> f1244e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(KCallableImpl<? extends R> kCallableImpl) {
            super(0);
            this.f1244e = kCallableImpl;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends KTypeParameterImpl> invoke() {
            List<TypeParameterDescriptor> typeParameters = this.f1244e.mo1851J().getTypeParameters();
            Intrinsics3.m34266f(typeParameters, "getTypeParameters(...)");
            KCallableImpl<R> kCallableImpl = this.f1244e;
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(typeParameters, 10));
            for (TypeParameterDescriptor typeParameterDescriptor : typeParameters) {
                Intrinsics3.m34264d(typeParameterDescriptor);
                arrayList.add(new KTypeParameterImpl(kCallableImpl, typeParameterDescriptor));
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: D7.j$f */
    /* JADX INFO: compiled from: KCallableImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002 \u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"<anonymous>", "", "R", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class f extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KCallableImpl<R> f1245e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(KCallableImpl<? extends R> kCallableImpl) {
            super(0);
            this.f1245e = kCallableImpl;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            List<KParameter> parameters = this.f1245e.getParameters();
            boolean z9 = false;
            if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    if (C11746N.m1931m(((KParameter) it.next()).getType())) {
                        z9 = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    public KCallableImpl() {
        ReflectProperties.a<List<Annotation>> aVarM1883c = ReflectProperties.m1883c(new b(this));
        Intrinsics3.m34266f(aVarM1883c, "lazySoft(...)");
        this._annotations = aVarM1883c;
        ReflectProperties.a<ArrayList<KParameter>> aVarM1883c2 = ReflectProperties.m1883c(new c(this));
        Intrinsics3.m34266f(aVarM1883c2, "lazySoft(...)");
        this._parameters = aVarM1883c2;
        ReflectProperties.a<KTypeImpl> aVarM1883c3 = ReflectProperties.m1883c(new d(this));
        Intrinsics3.m34266f(aVarM1883c3, "lazySoft(...)");
        this._returnType = aVarM1883c3;
        ReflectProperties.a<List<KTypeParameterImpl>> aVarM1883c4 = ReflectProperties.m1883c(new e(this));
        Intrinsics3.m34266f(aVarM1883c4, "lazySoft(...)");
        this._typeParameters = aVarM1883c4;
        ReflectProperties.a<Object[]> aVarM1883c5 = ReflectProperties.m1883c(new a(this));
        Intrinsics3.m34266f(aVarM1883c5, "lazySoft(...)");
        this._absentArguments = aVarM1883c5;
        this.parametersNeedMFVCFlattening = LazyJVM.m27661a(Lazy7.PUBLICATION, new f(this));
    }

    /* JADX INFO: renamed from: A */
    public final Type m1992A() {
        Type[] lowerBounds;
        if (!isSuspend()) {
            return null;
        }
        Object objM28227y0 = _Collections.m28227y0(mo1839C().mo2998a());
        ParameterizedType parameterizedType = objM28227y0 instanceof ParameterizedType ? (ParameterizedType) objM28227y0 : null;
        if (!Intrinsics3.m34262b(parameterizedType != null ? parameterizedType.getRawType() : null, Continuation.class)) {
            return null;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics3.m34266f(actualTypeArguments, "getActualTypeArguments(...)");
        Object objM28503k0 = _Arrays.m28503k0(actualTypeArguments);
        WildcardType wildcardType = objM28503k0 instanceof WildcardType ? (WildcardType) objM28503k0 : null;
        if (wildcardType == null || (lowerBounds = wildcardType.getLowerBounds()) == null) {
            return null;
        }
        return (Type) _Arrays.m28468I(lowerBounds);
    }

    /* JADX INFO: renamed from: B */
    public final Object[] m1993B() {
        return (Object[]) this._absentArguments.invoke().clone();
    }

    /* JADX INFO: renamed from: C */
    public abstract Caller2<?> mo1839C();

    /* JADX INFO: renamed from: D */
    public abstract KDeclarationContainerImpl getContainer();

    /* JADX INFO: renamed from: E */
    public abstract Caller2<?> mo1841E();

    /* JADX INFO: renamed from: F */
    public abstract CallableMemberDescriptor mo1851J();

    /* JADX INFO: renamed from: G */
    public final int m1994G(KParameter parameter) {
        if (!this.parametersNeedMFVCFlattening.getValue().booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before".toString());
        }
        if (!C11746N.m1931m(parameter.getType())) {
            return 1;
        }
        KType type = parameter.getType();
        Intrinsics3.m34265e(type, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
        List<Method> listM3047m = ValueClassAwareCaller2.m3047m(TypeSubstitution4.m528a(((KTypeImpl) type).getType()));
        Intrinsics3.m34264d(listM3047m);
        return listM3047m.size();
    }

    /* JADX INFO: renamed from: H */
    public final boolean m1995H() {
        return Intrinsics3.m34262b(getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), "<init>") && getContainer().mo1960k().isAnnotation();
    }

    /* JADX INFO: renamed from: I */
    public abstract boolean mo1843I();

    @Override // p008A7.KCallable
    public R call(Object... args) throws exceptions {
        Intrinsics3.m34267g(args, "args");
        try {
            return (R) mo1839C().call(args);
        } catch (IllegalAccessException e10) {
            throw new exceptions(e10);
        }
    }

    @Override // p008A7.KCallable
    public R callBy(Map<KParameter, ? extends Object> args) {
        Intrinsics3.m34267g(args, "args");
        return m1995H() ? m1996x(args) : m1997y(args, null);
    }

    @Override // p008A7.KAnnotatedElement
    public List<Annotation> getAnnotations() {
        List<Annotation> listInvoke = this._annotations.invoke();
        Intrinsics3.m34266f(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // p008A7.KCallable
    public List<KParameter> getParameters() {
        ArrayList<KParameter> arrayListInvoke = this._parameters.invoke();
        Intrinsics3.m34266f(arrayListInvoke, "invoke(...)");
        return arrayListInvoke;
    }

    @Override // p008A7.KCallable
    public KType getReturnType() {
        KTypeImpl kTypeImplInvoke = this._returnType.invoke();
        Intrinsics3.m34266f(kTypeImplInvoke, "invoke(...)");
        return kTypeImplInvoke;
    }

    @Override // p008A7.KCallable
    public List<KTypeParameter> getTypeParameters() {
        List<KTypeParameterImpl> listInvoke = this._typeParameters.invoke();
        Intrinsics3.m34266f(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // p008A7.KCallable
    public KVisibility getVisibility() {
        DescriptorVisibility2 visibility = mo1851J().getVisibility();
        Intrinsics3.m34266f(visibility, "getVisibility(...)");
        return C11746N.m1938t(visibility);
    }

    @Override // p008A7.KCallable
    public boolean isAbstract() {
        return mo1851J().mo1448k() == Modality.ABSTRACT;
    }

    @Override // p008A7.KCallable
    public boolean isFinal() {
        return mo1851J().mo1448k() == Modality.FINAL;
    }

    @Override // p008A7.KCallable
    public boolean isOpen() {
        return mo1851J().mo1448k() == Modality.OPEN;
    }

    /* JADX INFO: renamed from: x */
    public final R m1996x(Map<KParameter, ? extends Object> args) throws exceptions {
        Object objM1998z;
        List<KParameter> parameters = getParameters();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(parameters, 10));
        for (KParameter kParameter : parameters) {
            if (args.containsKey(kParameter)) {
                objM1998z = args.get(kParameter);
                if (objM1998z == null) {
                    throw new IllegalArgumentException("Annotation argument value cannot be null (" + kParameter + CoreConstants.RIGHT_PARENTHESIS_CHAR);
                }
            } else if (kParameter.mo226t()) {
                objM1998z = null;
            } else {
                if (!kParameter.mo224h()) {
                    throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter);
                }
                objM1998z = m1998z(kParameter.getType());
            }
            arrayList.add(objM1998z);
        }
        Caller2<?> caller2Mo1841E = mo1841E();
        if (caller2Mo1841E != null) {
            try {
                return (R) caller2Mo1841E.call(arrayList.toArray(new Object[0]));
            } catch (IllegalAccessException e10) {
                throw new exceptions(e10);
            }
        }
        throw new KotlinReflectionInternalError("This callable does not support a default call: " + mo1851J());
    }

    /* JADX INFO: renamed from: y */
    public final R m1997y(Map<KParameter, ? extends Object> args, Continuation<?> continuationArgument) throws exceptions {
        Intrinsics3.m34267g(args, "args");
        List<KParameter> parameters = getParameters();
        boolean z9 = false;
        if (parameters.isEmpty()) {
            try {
                return (R) mo1839C().call(isSuspend() ? new Continuation[]{continuationArgument} : new Continuation[0]);
            } catch (IllegalAccessException e10) {
                throw new exceptions(e10);
            }
        }
        int size = parameters.size() + (isSuspend() ? 1 : 0);
        Object[] objArrM1993B = m1993B();
        if (isSuspend()) {
            objArrM1993B[parameters.size()] = continuationArgument;
        }
        boolean zBooleanValue = this.parametersNeedMFVCFlattening.getValue().booleanValue();
        int i10 = 0;
        for (KParameter kParameter : parameters) {
            int iM1994G = zBooleanValue ? m1994G(kParameter) : 1;
            if (args.containsKey(kParameter)) {
                objArrM1993B[kParameter.getIndex()] = args.get(kParameter);
            } else if (kParameter.mo226t()) {
                if (zBooleanValue) {
                    int i11 = i10 + iM1994G;
                    for (int i12 = i10; i12 < i11; i12++) {
                        int i13 = (i12 / 32) + size;
                        Object obj = objArrM1993B[i13];
                        Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlin.Int");
                        objArrM1993B[i13] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i12 % 32)));
                    }
                } else {
                    int i14 = (i10 / 32) + size;
                    Object obj2 = objArrM1993B[i14];
                    Intrinsics3.m34265e(obj2, "null cannot be cast to non-null type kotlin.Int");
                    objArrM1993B[i14] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i10 % 32)));
                }
                z9 = true;
            } else if (!kParameter.mo224h()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter);
            }
            if (kParameter.getKind() == KParameter.a.VALUE) {
                i10 += iM1994G;
            }
        }
        if (!z9) {
            try {
                Caller2<?> caller2Mo1839C = mo1839C();
                Object[] objArrCopyOf = Arrays.copyOf(objArrM1993B, size);
                Intrinsics3.m34266f(objArrCopyOf, "copyOf(...)");
                return (R) caller2Mo1839C.call(objArrCopyOf);
            } catch (IllegalAccessException e11) {
                throw new exceptions(e11);
            }
        }
        Caller2<?> caller2Mo1841E = mo1841E();
        if (caller2Mo1841E != null) {
            try {
                return (R) caller2Mo1841E.call(objArrM1993B);
            } catch (IllegalAccessException e12) {
                throw new exceptions(e12);
            }
        }
        throw new KotlinReflectionInternalError("This callable does not support a default call: " + mo1851J());
    }

    /* JADX INFO: renamed from: z */
    public final Object m1998z(KType type) {
        Class clsM37983b = JvmClassMapping.m37983b(KTypesJvm.m1378b(type));
        if (clsM37983b.isArray()) {
            Object objNewInstance = Array.newInstance(clsM37983b.getComponentType(), 0);
            Intrinsics3.m34266f(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new KotlinReflectionInternalError("Cannot instantiate the default empty array of type " + clsM37983b.getSimpleName() + ", because it is not an array type");
    }
}
