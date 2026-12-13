.class public final Lq1/f$i;
.super Lkotlin/jvm/internal/r;
.source "DatabaseAdapterInitDecorator.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq1/f;->f0(Ljava/lang/String;Ljava/util/List;Lm3/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z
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
.field public final synthetic e:Lq1/f;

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
.method public constructor <init>(Lq1/f;Ljava/lang/String;Ljava/util/List;Lm3/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq1/f;",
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
    iput-object p1, p0, Lq1/f$i;->e:Lq1/f;

    .line 2
    .line 3
    iput-object p2, p0, Lq1/f$i;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lq1/f$i;->j:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, Lq1/f$i;->k:Lm3/a;

    .line 8
    .line 9
    iput-boolean p5, p0, Lq1/f$i;->l:Z

    .line 10
    .line 11
    iput-object p6, p0, Lq1/f$i;->m:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;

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

    .line 1
    iget-object v0, p0, Lq1/f$i;->e:Lq1/f;

    invoke-static {v0}, Lq1/f;->N(Lq1/f;)Lk3/a;

    move-result-object v1

    iget-object v2, p0, Lq1/f$i;->i:Ljava/lang/String;

    iget-object v3, p0, Lq1/f$i;->j:Ljava/util/List;

    iget-object v4, p0, Lq1/f$i;->k:Lm3/a;

    iget-boolean v5, p0, Lq1/f$i;->l:Z

    iget-object v6, p0, Lq1/f$i;->m:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;

    invoke-interface/range {v1 .. v6}, Lk3/a;->f0(Ljava/lang/String;Ljava/util/List;Lm3/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lq1/f$i;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
