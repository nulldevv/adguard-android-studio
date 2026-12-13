package p106L6;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p062G7.DeserializedClassDescriptor;
import p062G7.DeserializedContainerSource2;
import p062G7.DeserializedMemberDescriptor4;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibilities;
import p160R6.PackageFragmentDescriptor;
import p160R6.PropertyDescriptor2;
import p214X6.reflectClassUtil;
import p242a7.JvmAbi;
import p347j7.JvmPackagePartSource;
import p367l7.C6529c;
import p367l7.C6540n;
import p387n7.NameResolver;
import p387n7.ProtoBufUtil;
import p387n7.TypeTable;
import p397o7.JvmProtoBuf;
import p407p7.JvmMemberSignature;
import p407p7.JvmProtoBufUtil;
import p417q7.NameUtils;
import p437s7.GeneratedMessageLite2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L6.i, reason: use source file name */
/* JADX INFO: compiled from: RuntimeTypeMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0005\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, m19802d2 = {"LL6/i;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "b", "c", DateTokenConverter.CONVERTER_KEY, "LL6/i$a;", "LL6/i$b;", "LL6/i$c;", "LL6/i$d;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class RuntimeTypeMapper4 {

    /* JADX INFO: renamed from: L6.i$a */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"LL6/i$a;", "LL6/i;", "Ljava/lang/reflect/Field;", "field", "<init>", "(Ljava/lang/reflect/Field;)V", "", "a", "()Ljava/lang/String;", "Ljava/lang/reflect/Field;", "b", "()Ljava/lang/reflect/Field;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends RuntimeTypeMapper4 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Field field;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Field field) {
            super(null);
            Intrinsics.m19859f(field, "field");
            this.field = field;
        }

        @Override // p106L6.RuntimeTypeMapper4
        /* JADX INFO: renamed from: a */
        public String getString() {
            StringBuilder sb = new StringBuilder();
            String name = this.field.getName();
            Intrinsics.m19858e(name, "getName(...)");
            sb.append(JvmAbi.m8713b(name));
            sb.append("()");
            Class<?> type = this.field.getType();
            Intrinsics.m19858e(type, "getType(...)");
            sb.append(reflectClassUtil.m7720b(type));
            return sb.toString();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Field getField() {
            return this.field;
        }
    }

    /* JADX INFO: renamed from: L6.i$b */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, m19802d2 = {"LL6/i$b;", "LL6/i;", "Ljava/lang/reflect/Method;", "getterMethod", "setterMethod", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "", "a", "()Ljava/lang/String;", "Ljava/lang/reflect/Method;", "b", "()Ljava/lang/reflect/Method;", "c", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends RuntimeTypeMapper4 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Method getterMethod;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Method setterMethod;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Method getterMethod, Method method) {
            super(null);
            Intrinsics.m19859f(getterMethod, "getterMethod");
            this.getterMethod = getterMethod;
            this.setterMethod = method;
        }

        @Override // p106L6.RuntimeTypeMapper4
        /* JADX INFO: renamed from: a */
        public String getString() {
            return RuntimeTypeMapper2.m3760b(this.getterMethod);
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

    /* JADX INFO: renamed from: L6.i$c */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, m19802d2 = {"LL6/i$c;", "LL6/i;", "LR6/V;", "descriptor", "Ll7/n;", "proto", "Lo7/a$d;", "signature", "Ln7/c;", "nameResolver", "Ln7/g;", "typeTable", "<init>", "(Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;Lorg/jetbrains/kotlin/metadata/jvm/JvmProtoBuf$JvmPropertySignature;Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;)V", "", "a", "()Ljava/lang/String;", "c", "LR6/V;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", "b", "Ll7/n;", "getProto", "()Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;", "Lo7/a$d;", "getSignature", "()Lorg/jetbrains/kotlin/metadata/jvm/JvmProtoBuf$JvmPropertySignature;", DateTokenConverter.CONVERTER_KEY, "Ln7/c;", "getNameResolver", "()Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;", "e", "Ln7/g;", "getTypeTable", "()Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;", "f", "Ljava/lang/String;", TypedValues.Custom.S_STRING, "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c extends RuntimeTypeMapper4 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final PropertyDescriptor2 descriptor;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final C6540n proto;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final JvmProtoBuf.d signature;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final NameResolver nameResolver;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final TypeTable typeTable;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final String string;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PropertyDescriptor2 descriptor, C6540n proto, JvmProtoBuf.d signature, NameResolver nameResolver, TypeTable typeTable) {
            String str;
            super(null);
            Intrinsics.m19859f(descriptor, "descriptor");
            Intrinsics.m19859f(proto, "proto");
            Intrinsics.m19859f(signature, "signature");
            Intrinsics.m19859f(nameResolver, "nameResolver");
            Intrinsics.m19859f(typeTable, "typeTable");
            this.descriptor = descriptor;
            this.proto = proto;
            this.signature = signature;
            this.nameResolver = nameResolver;
            this.typeTable = typeTable;
            if (signature.m22801G()) {
                str = nameResolver.getString(signature.m22796B().m22770x()) + nameResolver.getString(signature.m22796B().m22769w());
            } else {
                JvmMemberSignature.a aVarM23221d = JvmProtoBufUtil.m23221d(JvmProtoBufUtil.f19526a, proto, nameResolver, typeTable, false, 8, null);
                if (aVarM23221d == null) {
                    throw new KotlinReflectionInternalError("No field signature for property: " + descriptor);
                }
                String strM23210d = aVarM23221d.m23210d();
                str = JvmAbi.m8713b(strM23210d) + m3825c() + "()" + aVarM23221d.m23211e();
            }
            this.string = str;
        }

        @Override // p106L6.RuntimeTypeMapper4
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getString() {
            return this.string;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final PropertyDescriptor2 getDescriptor() {
            return this.descriptor;
        }

        /* JADX INFO: renamed from: c */
        public final String m3825c() {
            String string;
            DeclarationDescriptor declarationDescriptorMo1806b = this.descriptor.mo1806b();
            Intrinsics.m19858e(declarationDescriptorMo1806b, "getContainingDeclaration(...)");
            if (Intrinsics.m19854a(this.descriptor.getVisibility(), DescriptorVisibilities.f5125d) && (declarationDescriptorMo1806b instanceof DeserializedClassDescriptor)) {
                C6529c c6529cM1802X0 = ((DeserializedClassDescriptor) declarationDescriptorMo1806b).m1802X0();
                GeneratedMessageLite2.f<C6529c, Integer> classModuleName = JvmProtoBuf.f19182i;
                Intrinsics.m19858e(classModuleName, "classModuleName");
                Integer num = (Integer) ProtoBufUtil.m22386a(c6529cM1802X0, classModuleName);
                if (num == null || (string = this.nameResolver.getString(num.intValue())) == null) {
                    string = "main";
                }
                return CoreConstants.DOLLAR + NameUtils.m23602b(string);
            }
            if (!Intrinsics.m19854a(this.descriptor.getVisibility(), DescriptorVisibilities.f5122a) || !(declarationDescriptorMo1806b instanceof PackageFragmentDescriptor)) {
                return "";
            }
            PropertyDescriptor2 propertyDescriptor2 = this.descriptor;
            Intrinsics.m19857d(propertyDescriptor2, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.descriptors.DeserializedPropertyDescriptor");
            DeserializedContainerSource2 deserializedContainerSource2Mo1772Z = ((DeserializedMemberDescriptor4) propertyDescriptor2).mo1772Z();
            if (!(deserializedContainerSource2Mo1772Z instanceof JvmPackagePartSource)) {
                return "";
            }
            JvmPackagePartSource jvmPackagePartSource = (JvmPackagePartSource) deserializedContainerSource2Mo1772Z;
            if (jvmPackagePartSource.m18978f() == null) {
                return "";
            }
            return CoreConstants.DOLLAR + jvmPackagePartSource.m18980h().m23597e();
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final NameResolver getNameResolver() {
            return this.nameResolver;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final C6540n getProto() {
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

    /* JADX INFO: renamed from: L6.i$d */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, m19802d2 = {"LL6/i$d;", "LL6/i;", "LL6/h$e;", "getterSignature", "setterSignature", "<init>", "(LL6/h$e;LL6/h$e;)V", "", "a", "()Ljava/lang/String;", "LL6/h$e;", "b", "()LL6/h$e;", "c", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d extends RuntimeTypeMapper4 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final RuntimeTypeMapper3.e getterSignature;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final RuntimeTypeMapper3.e setterSignature;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(RuntimeTypeMapper3.e getterSignature, RuntimeTypeMapper3.e eVar) {
            super(null);
            Intrinsics.m19859f(getterSignature, "getterSignature");
            this.getterSignature = getterSignature;
            this.setterSignature = eVar;
        }

        @Override // p106L6.RuntimeTypeMapper4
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
