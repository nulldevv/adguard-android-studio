.class public final Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;
.super Lcom/squareup/wire/m;
.source "FetchFilterListMetadataWithBodyResponse.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000c\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B)\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0017\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001a\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J/\u0010\u0018\u001a\u00020\u00002\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001f\u00a8\u0006!"
    }
    d2 = {
        "Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;",
        "Lcom/squareup/wire/m;",
        "",
        "Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;",
        "metadata",
        "Lcom/adguard/flm/protobuf/AGOuterError;",
        "error",
        "Lh8/e;",
        "unknownFields",
        "<init>",
        "(Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)V",
        "newBuilder",
        "()Ljava/lang/Void;",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "",
        "toString",
        "()Ljava/lang/String;",
        "copy",
        "(Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;",
        "Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;",
        "getMetadata",
        "()Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;",
        "Lcom/adguard/flm/protobuf/AGOuterError;",
        "getError",
        "()Lcom/adguard/flm/protobuf/AGOuterError;",
        "Companion",
        "flm_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final ADAPTER:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse$Companion;

.field private static final serialVersionUID:J


# instance fields
.field private final error:Lcom/adguard/flm/protobuf/AGOuterError;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER"
        schemaIndex = 0x1
        tag = 0x2
    .end annotation
.end field

.field private final metadata:Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.adguard.flm.protobuf.FilterListMetadataWithBody#ADAPTER"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0x0
        tag = 0x1
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->Companion:Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse$Companion;

    .line 8
    .line 9
    sget-object v0, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Lcom/squareup/wire/y;->PROTO_3:Lcom/squareup/wire/y;

    .line 18
    .line 19
    new-instance v3, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse$Companion$ADAPTER$1;

    .line 20
    .line 21
    invoke-direct {v3, v0, v1, v2}, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse$Companion$ADAPTER$1;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 22
    .line 23
    .line 24
    sput-object v3, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->ADAPTER:Lcom/squareup/wire/q;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;-><init>(Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;ILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)V
    .locals 1

    const-string/jumbo v0, "unknownFields"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->ADAPTER:Lcom/squareup/wire/q;

    invoke-direct {p0, v0, p3}, Lcom/squareup/wire/m;-><init>(Lcom/squareup/wire/q;Lh8/e;)V

    .line 5
    iput-object p1, p0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->metadata:Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;

    .line 6
    iput-object p2, p0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->error:Lcom/adguard/flm/protobuf/AGOuterError;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;ILkotlin/jvm/internal/h;)V
    .locals 1

    and-int/lit8 p5, p4, 0x1

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    .line 2
    sget-object p3, Lh8/e;->l:Lh8/e;

    .line 3
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;-><init>(Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;ILjava/lang/Object;)Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->metadata:Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->error:Lcom/adguard/flm/protobuf/AGOuterError;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 14
    .line 15
    if-eqz p4, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->copy(Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method


# virtual methods
.method public final copy(Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;
    .locals 1

    .line 1
    const-string/jumbo v0, "unknownFields"

    .line 2
    .line 3
    .line 4
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;

    .line 8
    .line 9
    invoke-direct {v0, p1, p2, p3}, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;-><init>(Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;Lcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    invoke-virtual {p0}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast p1, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_2

    .line 26
    .line 27
    return v2

    .line 28
    :cond_2
    iget-object v1, p0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->metadata:Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;

    .line 29
    .line 30
    iget-object v3, p1, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->metadata:Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;

    .line 31
    .line 32
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_3

    .line 37
    .line 38
    return v2

    .line 39
    :cond_3
    iget-object v1, p0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->error:Lcom/adguard/flm/protobuf/AGOuterError;

    .line 40
    .line 41
    iget-object p1, p1, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->error:Lcom/adguard/flm/protobuf/AGOuterError;

    .line 42
    .line 43
    invoke-static {v1, p1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_4

    .line 48
    .line 49
    return v2

    .line 50
    :cond_4
    return v0
.end method

.method public final getError()Lcom/adguard/flm/protobuf/AGOuterError;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->error:Lcom/adguard/flm/protobuf/AGOuterError;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getMetadata()Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->metadata:Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/squareup/wire/m;->hashCode:I

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lh8/e;->hashCode()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    mul-int/lit8 v0, v0, 0x25

    .line 14
    .line 15
    iget-object v1, p0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->metadata:Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v1, v2

    .line 26
    :goto_0
    add-int/2addr v0, v1

    .line 27
    mul-int/lit8 v0, v0, 0x25

    .line 28
    .line 29
    iget-object v1, p0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->error:Lcom/adguard/flm/protobuf/AGOuterError;

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/adguard/flm/protobuf/AGOuterError;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    :cond_1
    add-int/2addr v0, v2

    .line 38
    iput v0, p0, Lcom/squareup/wire/m;->hashCode:I

    .line 39
    .line 40
    :cond_2
    return v0
.end method

.method public bridge synthetic newBuilder()Lcom/squareup/wire/m$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->newBuilder()Ljava/lang/Void;

    move-result-object v0

    check-cast v0, Lcom/squareup/wire/m$a;

    return-object v0
.end method

.method public synthetic newBuilder()Ljava/lang/Void;
    .locals 2

    .line 2
    new-instance v0, Ljava/lang/AssertionError;

    const-string v1, "Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin"

    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 9

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->metadata:Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v3, "metadata="

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v1, p0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->error:Lcom/adguard/flm/protobuf/AGOuterError;

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    new-instance v2, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v3, "error="

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    :cond_1
    const/16 v7, 0x38

    .line 55
    .line 56
    const/4 v8, 0x0

    .line 57
    const-string v1, ", "

    .line 58
    .line 59
    const-string v2, "FetchFilterListMetadataWithBodyResponse{"

    .line 60
    .line 61
    const-string/jumbo v3, "}"

    .line 62
    .line 63
    .line 64
    const/4 v4, 0x0

    .line 65
    const/4 v5, 0x0

    .line 66
    const/4 v6, 0x0

    .line 67
    invoke-static/range {v0 .. v8}, Ln6/q;->v0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    return-object v0
.end method
