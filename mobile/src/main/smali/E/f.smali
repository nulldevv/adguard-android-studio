.class public final LE/f;
.super Ljava/lang/Object;
.source "FlmUpdateDelegate.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\t\u0010\u0008J;\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J-\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J;\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0016\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "LE/f;",
        "",
        "Lf3/d;",
        "adapters",
        "<init>",
        "(Lf3/d;)V",
        "Lcom/adguard/flm/protobuf/PullMetadataResult;",
        "b",
        "()Lcom/adguard/flm/protobuf/PullMetadataResult;",
        "a",
        "",
        "",
        "ids",
        "",
        "ignoreFiltersExpiration",
        "looseTimeout",
        "ignoreFiltersStatus",
        "Lcom/adguard/flm/protobuf/UpdateResult;",
        "g",
        "(Ljava/util/List;ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;",
        "c",
        "(ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;",
        "e",
        "Lf3/d;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lf3/d;


# direct methods
.method public constructor <init>(Lf3/d;)V
    .locals 1

    .line 1
    const-string v0, "adapters"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LE/f;->a:Lf3/d;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic d(LE/f;ZIZILjava/lang/Object;)Lcom/adguard/flm/protobuf/UpdateResult;
    .locals 1

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 5
    .line 6
    move p1, v0

    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    move p2, v0

    .line 12
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 13
    .line 14
    if-eqz p4, :cond_2

    .line 15
    .line 16
    move p3, v0

    .line 17
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, LE/f;->c(ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static synthetic f(LE/f;Ljava/util/List;ZIZILjava/lang/Object;)Lcom/adguard/flm/protobuf/UpdateResult;
    .locals 1

    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p6, :cond_0

    .line 5
    .line 6
    move p2, v0

    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x4

    .line 8
    .line 9
    if-eqz p6, :cond_1

    .line 10
    .line 11
    move p3, v0

    .line 12
    :cond_1
    and-int/lit8 p5, p5, 0x8

    .line 13
    .line 14
    if-eqz p5, :cond_2

    .line 15
    .line 16
    move p4, v0

    .line 17
    :cond_2
    invoke-virtual {p0, p1, p2, p3, p4}, LE/f;->e(Ljava/util/List;ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static synthetic h(LE/f;Ljava/util/List;ZIZILjava/lang/Object;)Lcom/adguard/flm/protobuf/UpdateResult;
    .locals 1

    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p6, :cond_0

    .line 5
    .line 6
    move p2, v0

    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x4

    .line 8
    .line 9
    if-eqz p6, :cond_1

    .line 10
    .line 11
    move p3, v0

    .line 12
    :cond_1
    and-int/lit8 p5, p5, 0x8

    .line 13
    .line 14
    if-eqz p5, :cond_2

    .line 15
    .line 16
    move p4, v0

    .line 17
    :cond_2
    invoke-virtual {p0, p1, p2, p3, p4}, LE/f;->g(Ljava/util/List;ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method


# virtual methods
.method public final a()Lcom/adguard/flm/protobuf/PullMetadataResult;
    .locals 1

    .line 1
    iget-object v0, p0, LE/f;->a:Lf3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lf3/d;->f()Lcom/adguard/flm/FlmAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/adguard/flm/FlmAdapter;->pullMetadata()Lcom/adguard/flm/protobuf/PullMetadataResult;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final b()Lcom/adguard/flm/protobuf/PullMetadataResult;
    .locals 1

    .line 1
    iget-object v0, p0, LE/f;->a:Lf3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lf3/d;->i()Lcom/adguard/flm/FlmAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/adguard/flm/FlmAdapter;->pullMetadata()Lcom/adguard/flm/protobuf/PullMetadataResult;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final c(ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;
    .locals 1

    .line 1
    iget-object v0, p0, LE/f;->a:Lf3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lf3/d;->f()Lcom/adguard/flm/FlmAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1, p2, p3}, Lcom/adguard/flm/FlmAdapter;->updateFilters(ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final e(Ljava/util/List;ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;ZIZ)",
            "Lcom/adguard/flm/protobuf/UpdateResult;"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/f;->a:Lf3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lf3/d;->f()Lcom/adguard/flm/FlmAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/adguard/flm/FlmAdapter;->updateFiltersByIds(Ljava/util/List;ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final g(Ljava/util/List;ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;ZIZ)",
            "Lcom/adguard/flm/protobuf/UpdateResult;"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/f;->a:Lf3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lf3/d;->i()Lcom/adguard/flm/FlmAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/adguard/flm/FlmAdapter;->updateFiltersByIds(Ljava/util/List;ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
