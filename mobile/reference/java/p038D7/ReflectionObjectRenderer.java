package p038D7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.IOException;
import java.util.List;
import p008A7.KParameter;
import p009A8.KotlinType2;
import p098J7.CallableDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.ReceiverParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p334f7._Collections;
import p368i8.Name2;
import p401l8.DescriptorRenderer2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: D7.J, reason: use source file name */
/* JADX INFO: compiled from: ReflectionObjectRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001b\u001a\u00020\u001a*\u00060\u0016j\u0002`\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u001a*\u00060\u0016j\u0002`\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010$¨\u0006&"}, m34209d2 = {"LD7/J;", "", "<init>", "()V", "LJ7/V;", "descriptor", "", "g", "(LJ7/V;)Ljava/lang/String;", "LJ7/y;", DateTokenConverter.CONVERTER_KEY, "(LJ7/y;)Ljava/lang/String;", "invoke", "e", "LD7/u;", "parameter", "f", "(LD7/u;)Ljava/lang/String;", "LA8/G;", "type", "h", "(LA8/G;)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "LJ7/Y;", "receiver", "Le7/E;", "a", "(Ljava/lang/StringBuilder;LJ7/Y;)V", "LJ7/a;", "callable", "b", "(Ljava/lang/StringBuilder;LJ7/a;)V", "c", "(LJ7/a;)Ljava/lang/String;", "Ll8/c;", "Ll8/c;", "renderer", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ReflectionObjectRenderer {

    /* JADX INFO: renamed from: a */
    public static final ReflectionObjectRenderer f1181a = new ReflectionObjectRenderer();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final DescriptorRenderer2 renderer = DescriptorRenderer2.f37026g;

    /* JADX INFO: renamed from: D7.J$a */
    /* JADX INFO: compiled from: ReflectionObjectRenderer.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1183a;

        static {
            int[] iArr = new int[KParameter.a.values().length];
            try {
                iArr[KParameter.a.EXTENSION_RECEIVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KParameter.a.INSTANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KParameter.a.VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f1183a = iArr;
        }
    }

    /* JADX INFO: renamed from: D7.J$b */
    /* JADX INFO: compiled from: ReflectionObjectRenderer.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ7/k0;", "kotlin.jvm.PlatformType", "it", "", "a", "(LJ7/k0;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<ValueParameterDescriptor, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final b f1184e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(ValueParameterDescriptor valueParameterDescriptor) {
            ReflectionObjectRenderer reflectionObjectRenderer = ReflectionObjectRenderer.f1181a;
            KotlinType2 type = valueParameterDescriptor.getType();
            Intrinsics3.m34266f(type, "getType(...)");
            return reflectionObjectRenderer.m1905h(type);
        }
    }

    /* JADX INFO: renamed from: D7.J$c */
    /* JADX INFO: compiled from: ReflectionObjectRenderer.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ7/k0;", "kotlin.jvm.PlatformType", "it", "", "a", "(LJ7/k0;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<ValueParameterDescriptor, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final c f1185e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(ValueParameterDescriptor valueParameterDescriptor) {
            ReflectionObjectRenderer reflectionObjectRenderer = ReflectionObjectRenderer.f1181a;
            KotlinType2 type = valueParameterDescriptor.getType();
            Intrinsics3.m34266f(type, "getType(...)");
            return reflectionObjectRenderer.m1905h(type);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1898a(StringBuilder sb, ReceiverParameterDescriptor receiverParameterDescriptor) {
        if (receiverParameterDescriptor != null) {
            KotlinType2 type = receiverParameterDescriptor.getType();
            Intrinsics3.m34266f(type, "getType(...)");
            sb.append(m1905h(type));
            sb.append(".");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1899b(StringBuilder sb, CallableDescriptor callableDescriptor) {
        ReceiverParameterDescriptor receiverParameterDescriptorM1929k = C11746N.m1929k(callableDescriptor);
        ReceiverParameterDescriptor receiverParameterDescriptorMo1442e0 = callableDescriptor.mo1442e0();
        m1898a(sb, receiverParameterDescriptorM1929k);
        boolean z9 = (receiverParameterDescriptorM1929k == null || receiverParameterDescriptorMo1442e0 == null) ? false : true;
        if (z9) {
            sb.append("(");
        }
        m1898a(sb, receiverParameterDescriptorMo1442e0);
        if (z9) {
            sb.append(")");
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m1900c(CallableDescriptor descriptor) {
        if (descriptor instanceof PropertyDescriptor2) {
            return m1904g((PropertyDescriptor2) descriptor);
        }
        if (descriptor instanceof FunctionDescriptor) {
            return m1901d((FunctionDescriptor) descriptor);
        }
        throw new IllegalStateException(("Illegal callable: " + descriptor).toString());
    }

    /* JADX INFO: renamed from: d */
    public final String m1901d(FunctionDescriptor descriptor) throws IOException {
        Intrinsics3.m34267g(descriptor, "descriptor");
        StringBuilder sb = new StringBuilder();
        sb.append("fun ");
        ReflectionObjectRenderer reflectionObjectRenderer = f1181a;
        reflectionObjectRenderer.m1899b(sb, descriptor);
        DescriptorRenderer2 descriptorRenderer2 = renderer;
        Name2 name = descriptor.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        sb.append(descriptorRenderer2.mo34407v(name, true));
        List<ValueParameterDescriptor> listMo1444i = descriptor.mo1444i();
        Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
        _Collections.m28220r0(listMo1444i, sb, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : b.f1184e);
        sb.append(": ");
        KotlinType2 returnType = descriptor.getReturnType();
        Intrinsics3.m34264d(returnType);
        sb.append(reflectionObjectRenderer.m1905h(returnType));
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: e */
    public final String m1902e(FunctionDescriptor invoke) throws IOException {
        Intrinsics3.m34267g(invoke, "invoke");
        StringBuilder sb = new StringBuilder();
        ReflectionObjectRenderer reflectionObjectRenderer = f1181a;
        reflectionObjectRenderer.m1899b(sb, invoke);
        List<ValueParameterDescriptor> listMo1444i = invoke.mo1444i();
        Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
        _Collections.m28220r0(listMo1444i, sb, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : c.f1185e);
        sb.append(" -> ");
        KotlinType2 returnType = invoke.getReturnType();
        Intrinsics3.m34264d(returnType);
        sb.append(reflectionObjectRenderer.m1905h(returnType));
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: f */
    public final String m1903f(KParameterImpl parameter) {
        Intrinsics3.m34267g(parameter, "parameter");
        StringBuilder sb = new StringBuilder();
        int i10 = a.f1183a[parameter.getKind().ordinal()];
        if (i10 == 1) {
            sb.append("extension receiver parameter");
        } else if (i10 == 2) {
            sb.append("instance parameter");
        } else if (i10 == 3) {
            sb.append("parameter #" + parameter.getIndex() + ' ' + parameter.getName());
        }
        sb.append(" of ");
        sb.append(f1181a.m1900c(parameter.m2122s().mo1851J()));
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: g */
    public final String m1904g(PropertyDescriptor2 descriptor) {
        Intrinsics3.m34267g(descriptor, "descriptor");
        StringBuilder sb = new StringBuilder();
        sb.append(descriptor.mo1440c0() ? "var " : "val ");
        ReflectionObjectRenderer reflectionObjectRenderer = f1181a;
        reflectionObjectRenderer.m1899b(sb, descriptor);
        DescriptorRenderer2 descriptorRenderer2 = renderer;
        Name2 name = descriptor.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        sb.append(descriptorRenderer2.mo34407v(name, true));
        sb.append(": ");
        KotlinType2 type = descriptor.getType();
        Intrinsics3.m34266f(type, "getType(...)");
        sb.append(reflectionObjectRenderer.m1905h(type));
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: h */
    public final String m1905h(KotlinType2 type) {
        Intrinsics3.m34267g(type, "type");
        return renderer.mo34408w(type);
    }
}
