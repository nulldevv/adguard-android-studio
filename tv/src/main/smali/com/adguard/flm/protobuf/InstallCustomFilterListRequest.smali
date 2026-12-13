.class public final Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;
.super Lcom/squareup/wire/m;
.source "InstallCustomFilterListRequest.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u000e\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B=\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\u0002H\u0017\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00052\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017JC\u0010\u0018\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00032\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u001c\u001a\u0004\u0008\u0006\u0010\u001dR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u001a\u001a\u0004\u0008\u001e\u0010\u0017R\u001c\u0010\u0008\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\u001a\u001a\u0004\u0008\u001f\u0010\u0017\u00a8\u0006!"
    }
    d2 = {
        "Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;",
        "Lcom/squareup/wire/m;",
        "",
        "",
        "download_url",
        "",
        "is_trusted",
        "title",
        "description",
        "Lh8/e;",
        "unknownFields",
        "<init>",
        "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lh8/e;)V",
        "newBuilder",
        "()Ljava/lang/Void;",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "toString",
        "()Ljava/lang/String;",
        "copy",
        "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lh8/e;)Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;",
        "Ljava/lang/String;",
        "getDownload_url",
        "Z",
        "()Z",
        "getTitle",
        "getDescription",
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
            "Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest$Companion;

.field private static final serialVersionUID:J


# instance fields
.field private final description:Ljava/lang/String;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#STRING"
        schemaIndex = 0x3
        tag = 0x4
    .end annotation
.end field

.field private final download_url:Ljava/lang/String;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#STRING"
        jsonName = "downloadUrl"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0x0
        tag = 0x1
    .end annotation
.end field

.field private final is_trusted:Z
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#BOOL"
        jsonName = "isTrusted"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0x1
        tag = 0x2
    .end annotation
.end field

.field private final title:Ljava/lang/String;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#STRING"
        schemaIndex = 0x2
        tag = 0x3
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->Companion:Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest$Companion;

    .line 8
    .line 9
    sget-object v0, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;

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
    new-instance v3, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest$Companion$ADAPTER$1;

    .line 20
    .line 21
    invoke-direct {v3, v0, v1, v2}, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest$Companion$ADAPTER$1;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 22
    .line 23
    .line 24
    sput-object v3, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->ADAPTER:Lcom/squareup/wire/q;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>()V
    .locals 8

    .line 1
    const/16 v6, 0x1f

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;-><init>(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lh8/e;ILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lh8/e;)V
    .locals 1

    const-string v0, "download_url"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "unknownFields"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    sget-object v0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->ADAPTER:Lcom/squareup/wire/q;

    invoke-direct {p0, v0, p5}, Lcom/squareup/wire/m;-><init>(Lcom/squareup/wire/q;Lh8/e;)V

    .line 6
    iput-object p1, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->download_url:Ljava/lang/String;

    .line 7
    iput-boolean p2, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->is_trusted:Z

    .line 8
    iput-object p3, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->title:Ljava/lang/String;

    .line 9
    iput-object p4, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->description:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lh8/e;ILkotlin/jvm/internal/h;)V
    .locals 3

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    .line 2
    const-string p1, ""

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    const/4 p2, 0x0

    :cond_1
    move p7, p2

    and-int/lit8 p2, p6, 0x4

    const/4 v0, 0x0

    if-eqz p2, :cond_2

    move-object v1, v0

    goto :goto_0

    :cond_2
    move-object v1, p3

    :goto_0
    and-int/lit8 p2, p6, 0x8

    if-eqz p2, :cond_3

    goto :goto_1

    :cond_3
    move-object v0, p4

    :goto_1
    and-int/lit8 p2, p6, 0x10

    if-eqz p2, :cond_4

    .line 3
    sget-object p5, Lh8/e;->l:Lh8/e;

    :cond_4
    move-object v2, p5

    move-object p2, p0

    move-object p3, p1

    move p4, p7

    move-object p5, v1

    move-object p6, v0

    move-object p7, v2

    .line 4
    invoke-direct/range {p2 .. p7}, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;-><init>(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lh8/e;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lh8/e;ILjava/lang/Object;)Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;
    .locals 3

    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->download_url:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x2

    .line 8
    .line 9
    if-eqz p7, :cond_1

    .line 10
    .line 11
    iget-boolean p2, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->is_trusted:Z

    .line 12
    .line 13
    :cond_1
    move p7, p2

    .line 14
    and-int/lit8 p2, p6, 0x4

    .line 15
    .line 16
    if-eqz p2, :cond_2

    .line 17
    .line 18
    iget-object p3, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->title:Ljava/lang/String;

    .line 19
    .line 20
    :cond_2
    move-object v0, p3

    .line 21
    and-int/lit8 p2, p6, 0x8

    .line 22
    .line 23
    if-eqz p2, :cond_3

    .line 24
    .line 25
    iget-object p4, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->description:Ljava/lang/String;

    .line 26
    .line 27
    :cond_3
    move-object v1, p4

    .line 28
    and-int/lit8 p2, p6, 0x10

    .line 29
    .line 30
    if-eqz p2, :cond_4

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    .line 33
    .line 34
    .line 35
    move-result-object p5

    .line 36
    :cond_4
    move-object v2, p5

    .line 37
    move-object p2, p0

    .line 38
    move-object p3, p1

    .line 39
    move p4, p7

    .line 40
    move-object p5, v0

    .line 41
    move-object p6, v1

    .line 42
    move-object p7, v2

    .line 43
    invoke-virtual/range {p2 .. p7}, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->copy(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lh8/e;)Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method


# virtual methods
.method public final copy(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lh8/e;)Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;
    .locals 7

    .line 1
    const-string v0, "download_url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "unknownFields"

    .line 7
    .line 8
    .line 9
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;

    .line 13
    .line 14
    move-object v1, v0

    .line 15
    move-object v2, p1

    .line 16
    move v3, p2

    .line 17
    move-object v4, p3

    .line 18
    move-object v5, p4

    .line 19
    move-object v6, p5

    .line 20
    invoke-direct/range {v1 .. v6}, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;-><init>(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lh8/e;)V

    .line 21
    .line 22
    .line 23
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
    instance-of v1, p1, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;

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
    check-cast p1, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;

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
    iget-object v1, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->download_url:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v3, p1, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->download_url:Ljava/lang/String;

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
    iget-boolean v1, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->is_trusted:Z

    .line 40
    .line 41
    iget-boolean v3, p1, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->is_trusted:Z

    .line 42
    .line 43
    if-eq v1, v3, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->title:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v3, p1, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->title:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    return v2

    .line 57
    :cond_5
    iget-object v1, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->description:Ljava/lang/String;

    .line 58
    .line 59
    iget-object p1, p1, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->description:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v1, p1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_6

    .line 66
    .line 67
    return v2

    .line 68
    :cond_6
    return v0
.end method

.method public final getDescription()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getDownload_url()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->download_url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->title:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->download_url:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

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
    iget-boolean v1, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->is_trusted:Z

    .line 25
    .line 26
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    add-int/2addr v0, v1

    .line 31
    mul-int/lit8 v0, v0, 0x25

    .line 32
    .line 33
    iget-object v1, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->title:Ljava/lang/String;

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move v1, v2

    .line 44
    :goto_0
    add-int/2addr v0, v1

    .line 45
    mul-int/lit8 v0, v0, 0x25

    .line 46
    .line 47
    iget-object v1, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->description:Ljava/lang/String;

    .line 48
    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    :cond_1
    add-int/2addr v0, v2

    .line 56
    iput v0, p0, Lcom/squareup/wire/m;->hashCode:I

    .line 57
    .line 58
    :cond_2
    return v0
.end method

.method public final is_trusted()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->is_trusted:Z

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic newBuilder()Lcom/squareup/wire/m$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->newBuilder()Ljava/lang/Void;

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
    iget-object v1, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->download_url:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v1}, LM5/d;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v3, "download_url="

    .line 18
    .line 19
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    iget-boolean v1, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->is_trusted:Z

    .line 33
    .line 34
    new-instance v2, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v3, "is_trusted="

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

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
    iget-object v1, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->title:Ljava/lang/String;

    .line 55
    .line 56
    if-eqz v1, :cond_0

    .line 57
    .line 58
    invoke-static {v1}, LM5/d;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    new-instance v2, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    const-string/jumbo v3, "title="

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    :cond_0
    iget-object v1, p0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;->description:Ljava/lang/String;

    .line 84
    .line 85
    if-eqz v1, :cond_1

    .line 86
    .line 87
    invoke-static {v1}, LM5/d;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    new-instance v2, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string v3, "description="

    .line 97
    .line 98
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    :cond_1
    const/16 v7, 0x38

    .line 112
    .line 113
    const/4 v8, 0x0

    .line 114
    const-string v1, ", "

    .line 115
    .line 116
    const-string v2, "InstallCustomFilterListRequest{"

    .line 117
    .line 118
    const-string/jumbo v3, "}"

    .line 119
    .line 120
    .line 121
    const/4 v4, 0x0

    .line 122
    const/4 v5, 0x0

    .line 123
    const/4 v6, 0x0

    .line 124
    invoke-static/range {v0 .. v8}, Ln6/q;->v0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    return-object v0
.end method
