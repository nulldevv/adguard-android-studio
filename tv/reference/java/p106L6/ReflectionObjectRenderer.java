package p106L6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.IOException;
import java.util.List;
import p079I6.KParameter;
import p080I7.KotlinType2;
import p160R6.CallableDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.ReceiverParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p386n6._Collections;
import p417q7.Name2;
import p447t7.DescriptorRenderer2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: L6.J, reason: use source file name */
/* JADX INFO: compiled from: ReflectionObjectRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001b\u001a\u00020\u001a*\u00060\u0016j\u0002`\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u001a*\u00060\u0016j\u0002`\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010$¨\u0006&"}, m19802d2 = {"LL6/J;", "", "<init>", "()V", "LR6/V;", "descriptor", "", "g", "(LR6/V;)Ljava/lang/String;", "LR6/y;", DateTokenConverter.CONVERTER_KEY, "(LR6/y;)Ljava/lang/String;", "invoke", "e", "LL6/u;", "parameter", "f", "(LL6/u;)Ljava/lang/String;", "LI7/G;", "type", "h", "(LI7/G;)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "LR6/Y;", "receiver", "Lm6/E;", "a", "(Ljava/lang/StringBuilder;LR6/Y;)V", "LR6/a;", "callable", "b", "(Ljava/lang/StringBuilder;LR6/a;)V", "c", "(LR6/a;)Ljava/lang/String;", "Lt7/c;", "Lt7/c;", "renderer", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ReflectionObjectRenderer {

    /* JADX INFO: renamed from: a */
    public static final ReflectionObjectRenderer f3069a = new ReflectionObjectRenderer();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final DescriptorRenderer2 renderer = DescriptorRenderer2.f20820g;

    /* JADX INFO: renamed from: L6.J$a */
    /* JADX INFO: compiled from: ReflectionObjectRenderer.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3071a;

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
            f3071a = iArr;
        }
    }

    /* JADX INFO: renamed from: L6.J$b */
    /* JADX INFO: compiled from: ReflectionObjectRenderer.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LR6/k0;", "kotlin.jvm.PlatformType", "it", "", "a", "(LR6/k0;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<ValueParameterDescriptor, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final b f3072e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(ValueParameterDescriptor valueParameterDescriptor) {
            ReflectionObjectRenderer reflectionObjectRenderer = ReflectionObjectRenderer.f3069a;
            KotlinType2 type = valueParameterDescriptor.getType();
            Intrinsics.m19858e(type, "getType(...)");
            return reflectionObjectRenderer.m3749h(type);
        }
    }

    /* JADX INFO: renamed from: L6.J$c */
    /* JADX INFO: compiled from: ReflectionObjectRenderer.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LR6/k0;", "kotlin.jvm.PlatformType", "it", "", "a", "(LR6/k0;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<ValueParameterDescriptor, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final c f3073e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(ValueParameterDescriptor valueParameterDescriptor) {
            ReflectionObjectRenderer reflectionObjectRenderer = ReflectionObjectRenderer.f3069a;
            KotlinType2 type = valueParameterDescriptor.getType();
            Intrinsics.m19858e(type, "getType(...)");
            return reflectionObjectRenderer.m3749h(type);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3742a(StringBuilder sb, ReceiverParameterDescriptor receiverParameterDescriptor) {
        if (receiverParameterDescriptor != null) {
            KotlinType2 type = receiverParameterDescriptor.getType();
            Intrinsics.m19858e(type, "getType(...)");
            sb.append(m3749h(type));
            sb.append(".");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3743b(StringBuilder sb, CallableDescriptor callableDescriptor) {
        ReceiverParameterDescriptor receiverParameterDescriptorM3773k = C7932N.m3773k(callableDescriptor);
        ReceiverParameterDescriptor receiverParameterDescriptorMo3436h0 = callableDescriptor.mo3436h0();
        m3742a(sb, receiverParameterDescriptorM3773k);
        boolean z9 = (receiverParameterDescriptorM3773k == null || receiverParameterDescriptorMo3436h0 == null) ? false : true;
        if (z9) {
            sb.append("(");
        }
        m3742a(sb, receiverParameterDescriptorMo3436h0);
        if (z9) {
            sb.append(")");
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m3744c(CallableDescriptor descriptor) {
        if (descriptor instanceof PropertyDescriptor2) {
            return m3748g((PropertyDescriptor2) descriptor);
        }
        if (descriptor instanceof FunctionDescriptor) {
            return m3745d((FunctionDescriptor) descriptor);
        }
        throw new IllegalStateException(("Illegal callable: " + descriptor).toString());
    }

    /* JADX INFO: renamed from: d */
    public final String m3745d(FunctionDescriptor descriptor) throws IOException {
        Intrinsics.m19859f(descriptor, "descriptor");
        StringBuilder sb = new StringBuilder();
        sb.append("fun ");
        ReflectionObjectRenderer reflectionObjectRenderer = f3069a;
        reflectionObjectRenderer.m3743b(sb, descriptor);
        DescriptorRenderer2 descriptorRenderer2 = renderer;
        Name2 name = descriptor.getName();
        Intrinsics.m19858e(name, "getName(...)");
        sb.append(descriptorRenderer2.mo24806v(name, true));
        List<ValueParameterDescriptor> listMo3437i = descriptor.mo3437i();
        Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
        _Collections.m21929s0(listMo3437i, sb, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : b.f3072e);
        sb.append(": ");
        KotlinType2 returnType = descriptor.getReturnType();
        Intrinsics.m19856c(returnType);
        sb.append(reflectionObjectRenderer.m3749h(returnType));
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: e */
    public final String m3746e(FunctionDescriptor invoke) throws IOException {
        Intrinsics.m19859f(invoke, "invoke");
        StringBuilder sb = new StringBuilder();
        ReflectionObjectRenderer reflectionObjectRenderer = f3069a;
        reflectionObjectRenderer.m3743b(sb, invoke);
        List<ValueParameterDescriptor> listMo3437i = invoke.mo3437i();
        Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
        _Collections.m21929s0(listMo3437i, sb, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : c.f3073e);
        sb.append(" -> ");
        KotlinType2 returnType = invoke.getReturnType();
        Intrinsics.m19856c(returnType);
        sb.append(reflectionObjectRenderer.m3749h(returnType));
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: f */
    public final String m3747f(KParameterImpl parameter) {
        Intrinsics.m19859f(parameter, "parameter");
        StringBuilder sb = new StringBuilder();
        int i9 = a.f3071a[parameter.getKind().ordinal()];
        if (i9 == 1) {
            sb.append("extension receiver parameter");
        } else if (i9 == 2) {
            sb.append("instance parameter");
        } else if (i9 == 3) {
            sb.append("parameter #" + parameter.getIndex() + ' ' + parameter.getName());
        }
        sb.append(" of ");
        sb.append(f3069a.m3744c(parameter.m3965t().mo3695J()));
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: g */
    public final String m3748g(PropertyDescriptor2 descriptor) {
        Intrinsics.m19859f(descriptor, "descriptor");
        StringBuilder sb = new StringBuilder();
        sb.append(descriptor.mo3435f0() ? "var " : "val ");
        ReflectionObjectRenderer reflectionObjectRenderer = f3069a;
        reflectionObjectRenderer.m3743b(sb, descriptor);
        DescriptorRenderer2 descriptorRenderer2 = renderer;
        Name2 name = descriptor.getName();
        Intrinsics.m19858e(name, "getName(...)");
        sb.append(descriptorRenderer2.mo24806v(name, true));
        sb.append(": ");
        KotlinType2 type = descriptor.getType();
        Intrinsics.m19858e(type, "getType(...)");
        sb.append(reflectionObjectRenderer.m3749h(type));
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: h */
    public final String m3749h(KotlinType2 type) {
        Intrinsics.m19859f(type, "type");
        return renderer.mo24807w(type);
    }
}
