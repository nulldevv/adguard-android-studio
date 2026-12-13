.class public final Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;
.super Lcom/squareup/wire/m;
.source "DeleteCustomFilterListsResponse.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000c\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\'\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0017\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001a\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J-\u0010\u0018\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001f\u00a8\u0006!"
    }
    d2 = {
        "Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;",
        "Lcom/squareup/wire/m;",
        "",
        "",
        "count",
        "Lcom/adguard/flm/protobuf/AGOuterError;",
        "error",
        "Lh8/e;",
        "unknownFields",
        "<init>",
        "(JLcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)V",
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
        "(JLcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;",
        "J",
        "getCount",
        "()J",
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
            "Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse$Companion;

.field private static final serialVersionUID:J


# instance fields
.field private final count:J
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#INT64"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0x0
        tag = 0x1
    .end annotation
.end field

.field private final error:Lcom/adguard/flm/protobuf/AGOuterError;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER"
        schemaIndex = 0x1
        tag = 0x2
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->Companion:Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse$Companion;

    .line 8
    .line 9
    sget-object v0, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;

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
    new-instance v3, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse$Companion$ADAPTER$1;

    .line 20
    .line 21
    invoke-direct {v3, v0, v1, v2}, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse$Companion$ADAPTER$1;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 22
    .line 23
    .line 24
    sput-object v3, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->ADAPTER:Lcom/squareup/wire/q;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>()V
    .locals 7

    .line 1
    const/4 v5, 0x7

    const/4 v6, 0x0

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;-><init>(JLcom/adguard/flm/protobuf/AGOuterError;Lh8/e;ILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(JLcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)V
    .locals 1

    const-string/jumbo v0, "unknownFields"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->ADAPTER:Lcom/squareup/wire/q;

    invoke-direct {p0, v0, p4}, Lcom/squareup/wire/m;-><init>(Lcom/squareup/wire/q;Lh8/e;)V

    .line 5
    iput-wide p1, p0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->count:J

    .line 6
    iput-object p3, p0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->error:Lcom/adguard/flm/protobuf/AGOuterError;

    return-void
.end method

.method public synthetic constructor <init>(JLcom/adguard/flm/protobuf/AGOuterError;Lh8/e;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    const-wide/16 p1, 0x0

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_2

    .line 2
    sget-object p4, Lh8/e;->l:Lh8/e;

    .line 3
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;-><init>(JLcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;JLcom/adguard/flm/protobuf/AGOuterError;Lh8/e;ILjava/lang/Object;)Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    iget-wide p1, p0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->count:J

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 8
    .line 9
    if-eqz p6, :cond_1

    .line 10
    .line 11
    iget-object p3, p0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->error:Lcom/adguard/flm/protobuf/AGOuterError;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p5, p5, 0x4

    .line 14
    .line 15
    if-eqz p5, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    .line 18
    .line 19
    .line 20
    move-result-object p4

    .line 21
    :cond_2
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->copy(JLcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method


# virtual methods
.method public final copy(JLcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;
    .locals 1

    .line 1
    const-string/jumbo v0, "unknownFields"

    .line 2
    .line 3
    .line 4
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;

    .line 8
    .line 9
    invoke-direct {v0, p1, p2, p3, p4}, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;-><init>(JLcom/adguard/flm/protobuf/AGOuterError;Lh8/e;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;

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
    check-cast p1, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;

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
    iget-wide v3, p0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->count:J

    .line 29
    .line 30
    iget-wide v5, p1, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->count:J

    .line 31
    .line 32
    cmp-long v1, v3, v5

    .line 33
    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    return v2

    .line 37
    :cond_3
    iget-object v1, p0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->error:Lcom/adguard/flm/protobuf/AGOuterError;

    .line 38
    .line 39
    iget-object p1, p1, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->error:Lcom/adguard/flm/protobuf/AGOuterError;

    .line 40
    .line 41
    invoke-static {v1, p1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-nez p1, :cond_4

    .line 46
    .line 47
    return v2

    .line 48
    :cond_4
    return v0
.end method

.method public final getCount()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->count:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getError()Lcom/adguard/flm/protobuf/AGOuterError;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->error:Lcom/adguard/flm/protobuf/AGOuterError;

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
    if-nez v0, :cond_1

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
    iget-wide v1, p0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->count:J

    .line 16
    .line 17
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    add-int/2addr v0, v1

    .line 22
    mul-int/lit8 v0, v0, 0x25

    .line 23
    .line 24
    iget-object v1, p0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->error:Lcom/adguard/flm/protobuf/AGOuterError;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/adguard/flm/protobuf/AGOuterError;->hashCode()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v1, 0x0

    .line 34
    :goto_0
    add-int/2addr v0, v1

    .line 35
    iput v0, p0, Lcom/squareup/wire/m;->hashCode:I

    .line 36
    .line 37
    :cond_1
    return v0
.end method

.method public bridge synthetic newBuilder()Lcom/squareup/wire/m$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->newBuilder()Ljava/lang/Void;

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
    iget-wide v1, p0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->count:J

    .line 7
    .line 8
    new-instance v3, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v4, "count="

    .line 14
    .line 15
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsResponse;->error:Lcom/adguard/flm/protobuf/AGOuterError;

    .line 29
    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    new-instance v2, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    const-string v3, "error="

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    :cond_0
    const/16 v7, 0x38

    .line 53
    .line 54
    const/4 v8, 0x0

    .line 55
    const-string v1, ", "

    .line 56
    .line 57
    const-string v2, "DeleteCustomFilterListsResponse{"

    .line 58
    .line 59
    const-string/jumbo v3, "}"

    .line 60
    .line 61
    .line 62
    const/4 v4, 0x0

    .line 63
    const/4 v5, 0x0

    .line 64
    const/4 v6, 0x0

    .line 65
    invoke-static/range {v0 .. v8}, Ln6/q;->v0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    return-object v0
.end method
