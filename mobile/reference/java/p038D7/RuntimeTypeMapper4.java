package p038D7;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibilities;
import p098J7.PackageFragmentDescriptor;
import p098J7.PropertyDescriptor2;
import p158P7.reflectClassUtil;
import p188S7.JvmAbi;
import p284b8.JvmPackagePartSource;
import p313d8.C7959c;
import p313d8.C7970n;
import p335f8.NameResolver;
import p335f8.ProtoBufUtil;
import p335f8.TypeTable;
import p346g8.JvmProtoBuf;
import p357h8.JvmMemberSignature;
import p357h8.JvmProtoBufUtil;
import p368i8.NameUtils;
import p390k8.GeneratedMessageLite2;
import p543y8.DeserializedClassDescriptor;
import p543y8.DeserializedContainerSource2;
import p543y8.DeserializedMemberDescriptor4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D7.i, reason: use source file name */
/* JADX INFO: compiled from: RuntimeTypeMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0005\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, m34209d2 = {"LD7/i;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "b", "c", DateTokenConverter.CONVERTER_KEY, "LD7/i$a;", "LD7/i$b;", "LD7/i$c;", "LD7/i$d;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class RuntimeTypeMapper4 {

    /* JADX INFO: renamed from: D7.i$a */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"LD7/i$a;", "LD7/i;", "Ljava/lang/reflect/Field;", "field", "<init>", "(Ljava/lang/reflect/Field;)V", "", "a", "()Ljava/lang/String;", "Ljava/lang/reflect/Field;", "b", "()Ljava/lang/reflect/Field;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends RuntimeTypeMapper4 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Field field;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Field field) {
            super(null);
            Intrinsics3.m34267g(field, "field");
            this.field = field;
        }

        @Override // p038D7.RuntimeTypeMapper4
        /* JADX INFO: renamed from: a */
        public String getString() {
            StringBuilder sb = new StringBuilder();
            String name = this.field.getName();
            Intrinsics3.m34266f(name, "getName(...)");
            sb.append(JvmAbi.m10842b(name));
            sb.append("()");
            Class<?> type = this.field.getType();
            Intrinsics3.m34266f(type, "getType(...)");
            sb.append(reflectClassUtil.m9731b(type));
            return sb.toString();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Field getField() {
            return this.field;
        }
    }

    /* JADX INFO: renamed from: D7.i$b */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, m34209d2 = {"LD7/i$b;", "LD7/i;", "Ljava/lang/reflect/Method;", "getterMethod", "setterMethod", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "", "a", "()Ljava/lang/String;", "Ljava/lang/reflect/Method;", "b", "()Ljava/lang/reflect/Method;", "c", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends RuntimeTypeMapper4 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Method getterMethod;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Method setterMethod;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Method getterMethod, Method method) {
            super(null);
            Intrinsics3.m34267g(getterMethod, "getterMethod");
            this.getterMethod = getterMethod;
            this.setterMethod = method;
        }

        @Override // p038D7.RuntimeTypeMapper4
        /* JADX INFO: renamed from: a */
        public String getString() {
            return RuntimeTypeMapper2.m1916b(this.getterMethod);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Method getGetterMethod() {
            return this.getterMethod;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Method getSetterMethod() {
            return this.setterMethod;
        }
    }

    /* JADX INFO: renamed from: D7.i$c */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, m34209d2 = {"LD7/i$c;", "LD7/i;", "LJ7/V;", "descriptor", "Ld8/n;", "proto", "Lg8/a$d;", "signature", "Lf8/c;", "nameResolver", "Lf8/g;", "typeTable", "<init>", "(Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;Lorg/jetbrains/kotlin/metadata/jvm/JvmProtoBuf$JvmPropertySignature;Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;)V", "", "a", "()Ljava/lang/String;", "c", "LJ7/V;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", "b", "Ld8/n;", "getProto", "()Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;", "Lg8/a$d;", "getSignature", "()Lorg/jetbrains/kotlin/metadata/jvm/JvmProtoBuf$JvmPropertySignature;", DateTokenConverter.CONVERTER_KEY, "Lf8/c;", "getNameResolver", "()Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;", "e", "Lf8/g;", "getTypeTable", "()Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;", "f", "Ljava/lang/String;", TypedValues.Custom.S_STRING, "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends RuntimeTypeMapper4 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final PropertyDescriptor2 descriptor;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final C7970n proto;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final JvmProtoBuf.d signature;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final NameResolver nameResolver;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final TypeTable typeTable;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final String string;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PropertyDescriptor2 descriptor, C7970n proto, JvmProtoBuf.d signature, NameResolver nameResolver, TypeTable typeTable) {
            String str;
            super(null);
            Intrinsics3.m34267g(descriptor, "descriptor");
            Intrinsics3.m34267g(proto, "proto");
            Intrinsics3.m34267g(signature, "signature");
            Intrinsics3.m34267g(nameResolver, "nameResolver");
            Intrinsics3.m34267g(typeTable, "typeTable");
            this.descriptor = descriptor;
            this.proto = proto;
            this.signature = signature;
            this.nameResolver = nameResolver;
            this.typeTable = typeTable;
            if (signature.m29257G()) {
                str = nameResolver.getString(signature.m29252B().m29226x()) + nameResolver.getString(signature.m29252B().m29225w());
            } else {
                JvmMemberSignature.a aVarM29621d = JvmProtoBufUtil.m29621d(JvmProtoBufUtil.f32855a, proto, nameResolver, typeTable, false, 8, null);
                if (aVarM29621d == null) {
                    throw new KotlinReflectionInternalError("No field signature for property: " + descriptor);
                }
                String strM29610d = aVarM29621d.m29610d();
                str = JvmAbi.m10842b(strM29610d) + m1981c() + "()" + aVarM29621d.m29611e();
            }
            this.string = str;
        }

        @Override // p038D7.RuntimeTypeMapper4
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getString() {
            return this.string;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final PropertyDescriptor2 getDescriptor() {
            return this.descriptor;
        }

        /* JADX INFO: renamed from: c */
        public final String m1981c() {
            String string;
            DeclarationDescriptor declarationDescriptorMo1427b = this.descriptor.mo1427b();
            Intrinsics3.m34266f(declarationDescriptorMo1427b, "getContainingDeclaration(...)");
            if (Intrinsics3.m34262b(this.descriptor.getVisibility(), DescriptorVisibilities.f5888d) && (declarationDescriptorMo1427b instanceof DeserializedClassDescriptor)) {
                C7959c c7959cM40474X0 = ((DeserializedClassDescriptor) declarationDescriptorMo1427b).m40474X0();
                GeneratedMessageLite2.f<C7959c, Integer> classModuleName = JvmProtoBuf.f32440i;
                Intrinsics3.m34266f(classModuleName, "classModuleName");
                Integer num = (Integer) ProtoBufUtil.m28685a(c7959cM40474X0, classModuleName);
                if (num == null || (string = this.nameResolver.getString(num.intValue())) == null) {
                    string = "main";
                }
                return CoreConstants.DOLLAR + NameUtils.m29905b(string);
            }
            if (!Intrinsics3.m34262b(this.descriptor.getVisibility(), DescriptorVisibilities.f5885a) || !(declarationDescriptorMo1427b instanceof PackageFragmentDescriptor)) {
                return "";
            }
            PropertyDescriptor2 propertyDescriptor2 = this.descriptor;
            Intrinsics3.m34265e(propertyDescriptor2, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.descriptors.DeserializedPropertyDescriptor");
            DeserializedContainerSource2 deserializedContainerSource2Mo40454X = ((DeserializedMemberDescriptor4) propertyDescriptor2).mo40454X();
            if (!(deserializedContainerSource2Mo40454X instanceof JvmPackagePartSource)) {
                return "";
            }
            JvmPackagePartSource jvmPackagePartSource = (JvmPackagePartSource) deserializedContainerSource2Mo40454X;
            if (jvmPackagePartSource.m15821f() == null) {
                return "";
            }
            return CoreConstants.DOLLAR + jvmPackagePartSource.m15823h().m29900d();
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final NameResolver getNameResolver() {
            return this.nameResolver;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final C7970n getProto() {
            return this.proto;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final JvmProtoBuf.d getSignature() {
            return this.signature;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final TypeTable getTypeTable() {
            return this.typeTable;
        }
    }

    /* JADX INFO: renamed from: D7.i$d */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, m34209d2 = {"LD7/i$d;", "LD7/i;", "LD7/h$e;", "getterSignature", "setterSignature", "<init>", "(LD7/h$e;LD7/h$e;)V", "", "a", "()Ljava/lang/String;", "LD7/h$e;", "b", "()LD7/h$e;", "c", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d extends RuntimeTypeMapper4 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final RuntimeTypeMapper3.e getterSignature;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final RuntimeTypeMapper3.e setterSignature;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(RuntimeTypeMapper3.e getterSignature, RuntimeTypeMapper3.e eVar) {
            super(null);
            Intrinsics3.m34267g(getterSignature, "getterSignature");
            this.getterSignature = getterSignature;
            this.setterSignature = eVar;
        }

        @Override // p038D7.RuntimeTypeMapper4
        /* JADX INFO: renamed from: a */
        public String getString() {
            return this.getterSignature.get_signature();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final RuntimeTypeMapper3.e getGetterSignature() {
            return this.getterSignature;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final RuntimeTypeMapper3.e getSetterSignature() {
            return this.setterSignature;
        }
    }

    public RuntimeTypeMapper4() {
    }

    /* JADX INFO: renamed from: a */
    public abstract String getString();

    public /* synthetic */ RuntimeTypeMapper4(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
