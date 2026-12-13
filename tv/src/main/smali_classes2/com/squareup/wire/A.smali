.class public interface abstract annotation Lcom/squareup/wire/A;
.super Ljava/lang/Object;
.source "WireField.kt"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lcom/squareup/wire/A;
        declaredName = ""
        jsonName = ""
        keyAdapter = ""
        label = .enum Lcom/squareup/wire/A$a;->OPTIONAL:Lcom/squareup/wire/A$a;
        oneofName = ""
        redacted = false
        schemaIndex = -0x1
    .end subannotation
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/squareup/wire/A$a;
    }
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->FIELD:Ljava/lang/annotation/ElementType;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\r\u0008\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\r\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0011\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u0006\u001a\u0004\u0008\u0003\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u0006\u001a\u0004\u0008\u0005\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u00048\u0006\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010\u0012R\u0011\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\u0013R\u0011\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u00048\u0006\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\u0012R\u0011\u0010\u000c\u001a\u00020\u00048\u0006\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\u0012R\u0011\u0010\r\u001a\u00020\u00048\u0006\u00a2\u0006\u0006\u001a\u0004\u0008\r\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u00028\u0006\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u0011\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/squareup/wire/A;",
        "",
        "",
        "tag",
        "",
        "keyAdapter",
        "adapter",
        "Lcom/squareup/wire/A$a;",
        "label",
        "",
        "redacted",
        "declaredName",
        "jsonName",
        "oneofName",
        "schemaIndex",
        "<init>",
        "(ILjava/lang/String;Ljava/lang/String;Lcom/squareup/wire/A$a;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V",
        "()I",
        "()Ljava/lang/String;",
        "()Lcom/squareup/wire/A$a;",
        "()Z",
        "a",
        "wire-runtime"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract adapter()Ljava/lang/String;
.end method

.method public abstract declaredName()Ljava/lang/String;
.end method

.method public abstract jsonName()Ljava/lang/String;
.end method

.method public abstract keyAdapter()Ljava/lang/String;
.end method

.method public abstract label()Lcom/squareup/wire/A$a;
.end method

.method public abstract oneofName()Ljava/lang/String;
.end method

.method public abstract redacted()Z
.end method

.method public abstract schemaIndex()I
.end method

.method public abstract tag()I
.end method
