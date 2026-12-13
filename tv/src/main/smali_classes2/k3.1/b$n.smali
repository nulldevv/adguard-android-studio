.class public final Lk3/b$n;
.super Lkotlin/jvm/internal/r;
.source "DatabaseAdapterImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk3/b;->f0(Ljava/lang/String;Ljava/util/List;Lm3/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "<anonymous>",
        "",
        "invoke",
        "()Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final synthetic e:Lk3/b;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lm3/a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Lm3/a;

.field public final synthetic l:Z

.field public final synthetic m:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;


# direct methods
.method public constructor <init>(Lk3/b;Ljava/lang/String;Ljava/util/List;Lm3/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk3/b;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "+",
            "Lm3/a;",
            ">;",
            "Lm3/a;",
            "Z",
            "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lk3/b$n;->e:Lk3/b;

    .line 2
    .line 3
    iput-object p2, p0, Lk3/b$n;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lk3/b$n;->j:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, Lk3/b$n;->k:Lm3/a;

    .line 8
    .line 9
    iput-boolean p5, p0, Lk3/b$n;->l:Z

    .line 10
    .line 11
    iput-object p6, p0, Lk3/b$n;->m:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Boolean;
    .locals 7

    .line 2
    iget-object v0, p0, Lk3/b$n;->e:Lk3/b;

    invoke-static {v0}, Lk3/b;->o(Lk3/b;)Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;

    move-result-object v1

    if-nez v1, :cond_0

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    .line 3
    :cond_0
    iget-object v2, p0, Lk3/b$n;->i:Ljava/lang/String;

    iget-object v3, p0, Lk3/b$n;->j:Ljava/util/List;

    iget-object v4, p0, Lk3/b$n;->k:Lm3/a;

    iget-boolean v5, p0, Lk3/b$n;->l:Z

    iget-object v6, p0, Lk3/b$n;->m:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;

    invoke-virtual/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->h(Ljava/lang/String;Ljava/util/List;Lm3/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 4
    invoke-static {}, Lk3/b;->B()LF2/n;

    move-result-object v1

    new-instance v2, Lk3/b$n$a;

    iget-object v3, p0, Lk3/b$n;->i:Ljava/lang/String;

    invoke-direct {v2, v3}, Lk3/b$n$a;-><init>(Ljava/lang/String;)V

    invoke-interface {v1, v2}, LF2/n;->b(LB6/a;)V

    .line 5
    :cond_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lk3/b$n;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
