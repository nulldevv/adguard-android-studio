package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import java.lang.reflect.Member;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1, reason: use source file name */
/* JADX INFO: compiled from: KotlinAnnotationIntrospector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34207bv = {1, 0, 3}, m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "", "it", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;", "invoke", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 4, 0})
public final class KotlinAnnotationIntrospector2 extends Lambda implements Function1<AnnotatedMember, Boolean> {

    /* JADX INFO: renamed from: $m */
    final /* synthetic */ AnnotatedMember f25949$m;
    final /* synthetic */ KotlinAnnotationIntrospector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinAnnotationIntrospector2(KotlinAnnotationIntrospector kotlinAnnotationIntrospector, AnnotatedMember annotatedMember) {
        super(1);
        this.this$0 = kotlinAnnotationIntrospector;
        this.f25949$m = annotatedMember;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a A[Catch: UnsupportedOperationException -> 0x007e, TryCatch #0 {UnsupportedOperationException -> 0x007e, blocks: (B:3:0x0006, B:6:0x0010, B:8:0x001f, B:9:0x0022, B:11:0x002a, B:13:0x0039, B:14:0x003c, B:16:0x0056, B:18:0x005c, B:19:0x0065, B:21:0x0069, B:22:0x0072, B:24:0x0076), top: B:28:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x0039 A[Catch: UnsupportedOperationException -> 0x007e, TryCatch #0 {UnsupportedOperationException -> 0x007e, blocks: (B:3:0x0006, B:6:0x0010, B:8:0x001f, B:9:0x0022, B:11:0x002a, B:13:0x0039, B:14:0x003c, B:16:0x0056, B:18:0x005c, B:19:0x0065, B:21:0x0069, B:22:0x0072, B:24:0x0076), top: B:28:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x003c A[Catch: UnsupportedOperationException -> 0x007e, TryCatch #0 {UnsupportedOperationException -> 0x007e, blocks: (B:3:0x0006, B:6:0x0010, B:8:0x001f, B:9:0x0022, B:11:0x002a, B:13:0x0039, B:14:0x003c, B:16:0x0056, B:18:0x005c, B:19:0x0065, B:21:0x0069, B:22:0x0072, B:24:0x0076), top: B:28:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0056 A[Catch: UnsupportedOperationException -> 0x007e, TryCatch #0 {UnsupportedOperationException -> 0x007e, blocks: (B:3:0x0006, B:6:0x0010, B:8:0x001f, B:9:0x0022, B:11:0x002a, B:13:0x0039, B:14:0x003c, B:16:0x0056, B:18:0x005c, B:19:0x0065, B:21:0x0069, B:22:0x0072, B:24:0x0076), top: B:28:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x005c A[Catch: UnsupportedOperationException -> 0x007e, TryCatch #0 {UnsupportedOperationException -> 0x007e, blocks: (B:3:0x0006, B:6:0x0010, B:8:0x001f, B:9:0x0022, B:11:0x002a, B:13:0x0039, B:14:0x003c, B:16:0x0056, B:18:0x005c, B:19:0x0065, B:21:0x0069, B:22:0x0072, B:24:0x0076), top: B:28:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0065 A[Catch: UnsupportedOperationException -> 0x007e, TryCatch #0 {UnsupportedOperationException -> 0x007e, blocks: (B:3:0x0006, B:6:0x0010, B:8:0x001f, B:9:0x0022, B:11:0x002a, B:13:0x0039, B:14:0x003c, B:16:0x0056, B:18:0x005c, B:19:0x0065, B:21:0x0069, B:22:0x0072, B:24:0x0076), top: B:28:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0069 A[Catch: UnsupportedOperationException -> 0x007e, TryCatch #0 {UnsupportedOperationException -> 0x007e, blocks: (B:3:0x0006, B:6:0x0010, B:8:0x001f, B:9:0x0022, B:11:0x002a, B:13:0x0039, B:14:0x003c, B:16:0x0056, B:18:0x005c, B:19:0x0065, B:21:0x0069, B:22:0x0072, B:24:0x0076), top: B:28:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0072 A[Catch: UnsupportedOperationException -> 0x007e, TryCatch #0 {UnsupportedOperationException -> 0x007e, blocks: (B:3:0x0006, B:6:0x0010, B:8:0x001f, B:9:0x0022, B:11:0x002a, B:13:0x0039, B:14:0x003c, B:16:0x0056, B:18:0x005c, B:19:0x0065, B:21:0x0069, B:22:0x0072, B:24:0x0076), top: B:28:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0076 A[Catch: UnsupportedOperationException -> 0x007e, TRY_LEAVE, TryCatch #0 {UnsupportedOperationException -> 0x007e, blocks: (B:3:0x0006, B:6:0x0010, B:8:0x001f, B:9:0x0022, B:11:0x002a, B:13:0x0039, B:14:0x003c, B:16:0x0056, B:18:0x005c, B:19:0x0065, B:21:0x0069, B:22:0x0072, B:24:0x0076), top: B:28:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0022 A[Catch: UnsupportedOperationException -> 0x007e, TryCatch #0 {UnsupportedOperationException -> 0x007e, blocks: (B:3:0x0006, B:6:0x0010, B:8:0x001f, B:9:0x0022, B:11:0x002a, B:13:0x0039, B:14:0x003c, B:16:0x0056, B:18:0x005c, B:19:0x0065, B:21:0x0069, B:22:0x0072, B:24:0x0076), top: B:28:0x0006 }] */
    @Override // p568kotlin.jvm.functions.Function1
    public final Boolean invoke(AnnotatedMember it) {
        Class<?> declaringClass;
        AnnotatedMember annotatedMember;
        JavaType type;
        Intrinsics3.m34267g(it, "it");
        Boolean boolHasRequiredMarker = null;
        try {
            if (this.this$0.nullToEmptyCollection) {
                JavaType type2 = this.f25949$m.getType();
                Intrinsics3.m34266f(type2, "m.type");
                if (type2.isCollectionLikeType()) {
                    boolHasRequiredMarker = Boolean.FALSE;
                } else if (this.this$0.nullToEmptyMap) {
                    type = this.f25949$m.getType();
                    Intrinsics3.m34266f(type, "m.type");
                    if (type.isMapLikeType()) {
                        boolHasRequiredMarker = Boolean.FALSE;
                    } else {
                        Member member = this.f25949$m.getMember();
                        Intrinsics3.m34266f(member, "m.member");
                        declaringClass = member.getDeclaringClass();
                        Intrinsics3.m34266f(declaringClass, "m.member.declaringClass");
                        if (KotlinModule2.isKotlinClass(declaringClass)) {
                            annotatedMember = this.f25949$m;
                            if (annotatedMember instanceof AnnotatedField) {
                                boolHasRequiredMarker = this.this$0.hasRequiredMarker((AnnotatedField) annotatedMember);
                            } else if (annotatedMember instanceof AnnotatedMethod) {
                                boolHasRequiredMarker = this.this$0.hasRequiredMarker((AnnotatedMethod) annotatedMember);
                            } else if (annotatedMember instanceof AnnotatedParameter) {
                                boolHasRequiredMarker = this.this$0.hasRequiredMarker((AnnotatedParameter) annotatedMember);
                            }
                        }
                    }
                } else {
                    Member member2 = this.f25949$m.getMember();
                    Intrinsics3.m34266f(member2, "m.member");
                    declaringClass = member2.getDeclaringClass();
                    Intrinsics3.m34266f(declaringClass, "m.member.declaringClass");
                    if (KotlinModule2.isKotlinClass(declaringClass)) {
                        annotatedMember = this.f25949$m;
                        if (annotatedMember instanceof AnnotatedField) {
                            boolHasRequiredMarker = this.this$0.hasRequiredMarker((AnnotatedField) annotatedMember);
                        } else if (annotatedMember instanceof AnnotatedMethod) {
                            boolHasRequiredMarker = this.this$0.hasRequiredMarker((AnnotatedMethod) annotatedMember);
                        } else if (annotatedMember instanceof AnnotatedParameter) {
                            boolHasRequiredMarker = this.this$0.hasRequiredMarker((AnnotatedParameter) annotatedMember);
                        }
                    }
                }
            } else if (this.this$0.nullToEmptyMap) {
                type = this.f25949$m.getType();
                Intrinsics3.m34266f(type, "m.type");
                if (type.isMapLikeType()) {
                    boolHasRequiredMarker = Boolean.FALSE;
                } else {
                    Member member3 = this.f25949$m.getMember();
                    Intrinsics3.m34266f(member3, "m.member");
                    declaringClass = member3.getDeclaringClass();
                    Intrinsics3.m34266f(declaringClass, "m.member.declaringClass");
                    if (KotlinModule2.isKotlinClass(declaringClass)) {
                        annotatedMember = this.f25949$m;
                        if (annotatedMember instanceof AnnotatedField) {
                            boolHasRequiredMarker = this.this$0.hasRequiredMarker((AnnotatedField) annotatedMember);
                        } else if (annotatedMember instanceof AnnotatedMethod) {
                            boolHasRequiredMarker = this.this$0.hasRequiredMarker((AnnotatedMethod) annotatedMember);
                        } else if (annotatedMember instanceof AnnotatedParameter) {
                            boolHasRequiredMarker = this.this$0.hasRequiredMarker((AnnotatedParameter) annotatedMember);
                        }
                    }
                }
            } else {
                Member member4 = this.f25949$m.getMember();
                Intrinsics3.m34266f(member4, "m.member");
                declaringClass = member4.getDeclaringClass();
                Intrinsics3.m34266f(declaringClass, "m.member.declaringClass");
                if (KotlinModule2.isKotlinClass(declaringClass)) {
                    annotatedMember = this.f25949$m;
                    if (annotatedMember instanceof AnnotatedField) {
                        boolHasRequiredMarker = this.this$0.hasRequiredMarker((AnnotatedField) annotatedMember);
                    } else if (annotatedMember instanceof AnnotatedMethod) {
                        boolHasRequiredMarker = this.this$0.hasRequiredMarker((AnnotatedMethod) annotatedMember);
                    } else if (annotatedMember instanceof AnnotatedParameter) {
                        boolHasRequiredMarker = this.this$0.hasRequiredMarker((AnnotatedParameter) annotatedMember);
                    }
                }
            }
        } catch (UnsupportedOperationException unused) {
        }
        return boolHasRequiredMarker;
    }
}
