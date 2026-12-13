.class public final Le1/a$b$a;
.super Lkotlin/jvm/internal/r;
.source "FiltersUpdater.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le1/a$b;->O0()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/n<",
        "+",
        "LP2/d;",
        "+",
        "Ljava/lang/Boolean;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lm6/n;",
        "LP2/d;",
        "",
        "invoke",
        "()Lm6/n;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Le1/a$b;

.field public final synthetic i:Le1/a;


# direct methods
.method public constructor <init>(Le1/a$b;Le1/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le1/a$b$a;->e:Le1/a$b;

    .line 2
    .line 3
    iput-object p2, p0, Le1/a$b$a;->i:Le1/a;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Le1/a$b$a;->invoke()Lm6/n;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Lm6/n;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm6/n<",
            "LP2/d;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Le1/a$b$a;->e:Le1/a$b;

    invoke-static {v0}, Le1/a$b;->W1(Le1/a$b;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-static {}, Le1/a;->f()LF2/n;

    move-result-object v0

    const-string v1, "DNS filters: pullMetadata via FLM"

    invoke-interface {v0, v1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Le1/a$b$a;->i:Le1/a;

    invoke-static {v0}, Le1/a;->e(Le1/a;)LC/f;

    move-result-object v0

    invoke-virtual {v0}, LC/f;->a()Lcom/adguard/flm/protobuf/PullMetadataResult;

    .line 5
    iget-object v0, p0, Le1/a$b$a;->i:Le1/a;

    invoke-static {v0}, Le1/a;->g(Le1/a;)Lk0/a;

    move-result-object v0

    invoke-interface {v0}, Lk0/a;->M1()V

    .line 6
    iget-object v0, p0, Le1/a$b$a;->i:Le1/a;

    invoke-static {v0}, Le1/a;->a(Le1/a;)V

    goto :goto_0

    .line 7
    :cond_0
    invoke-static {}, Le1/a;->f()LF2/n;

    move-result-object v0

    const-string v1, "DNS filtering disabled, skipping DNS filters update"

    invoke-interface {v0, v1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 8
    :goto_0
    new-instance v0, Le1/c;

    invoke-static {}, Ln6/L;->h()Ljava/util/Map;

    move-result-object v1

    invoke-direct {v0, v1}, Le1/c;-><init>(Ljava/util/Map;)V

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    move-result-object v0

    return-object v0
.end method
