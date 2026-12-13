.class public final Lw2/i$a$b$b$a;
.super Lkotlin/jvm/internal/r;
.source "RelatedToLicenseExtensions.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw2/i$a$b$b;->c(LE4/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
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
.field public final synthetic e:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/String;",
            "LN0/f;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lm3/N;

.field public final synthetic k:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;

.field public final synthetic m:Landroid/app/Activity;

.field public final synthetic n:Ly4/p;

.field public final synthetic o:Ljava/lang/String;

.field public final synthetic p:Lz/e;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lm3/N;Lkotlin/jvm/internal/G;Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;Landroid/app/Activity;Ly4/p;Ljava/lang/String;Lz/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "+",
            "LN0/f;",
            ">;",
            "Ljava/lang/String;",
            "Lm3/N;",
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;",
            "Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;",
            "Landroid/app/Activity;",
            "Ly4/p;",
            "Ljava/lang/String;",
            "Lz/e;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw2/i$a$b$b$a;->e:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iput-object p2, p0, Lw2/i$a$b$b$a;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lw2/i$a$b$b$a;->j:Lm3/N;

    .line 6
    .line 7
    iput-object p4, p0, Lw2/i$a$b$b$a;->k:Lkotlin/jvm/internal/G;

    .line 8
    .line 9
    iput-object p5, p0, Lw2/i$a$b$b$a;->l:Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;

    .line 10
    .line 11
    iput-object p6, p0, Lw2/i$a$b$b$a;->m:Landroid/app/Activity;

    .line 12
    .line 13
    iput-object p7, p0, Lw2/i$a$b$b$a;->n:Ly4/p;

    .line 14
    .line 15
    iput-object p8, p0, Lw2/i$a$b$b$a;->o:Ljava/lang/String;

    .line 16
    .line 17
    iput-object p9, p0, Lw2/i$a$b$b$a;->p:Lz/e;

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw2/i$a$b$b$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 10

    .line 2
    iget-object v0, p0, Lw2/i$a$b$b$a;->e:Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, Lw2/i$a$b$b$a;->i:Ljava/lang/String;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, LN0/f;

    .line 3
    iget-object v0, p0, Lw2/i$a$b$b$a;->j:Lm3/N;

    invoke-interface {v0}, Lm3/N;->a()Lm3/L;

    move-result-object v0

    new-instance v9, Lw2/i$a$b$b$a$a;

    iget-object v2, p0, Lw2/i$a$b$b$a;->k:Lkotlin/jvm/internal/G;

    iget-object v3, p0, Lw2/i$a$b$b$a;->l:Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;

    iget-object v5, p0, Lw2/i$a$b$b$a;->m:Landroid/app/Activity;

    iget-object v6, p0, Lw2/i$a$b$b$a;->n:Ly4/p;

    iget-object v7, p0, Lw2/i$a$b$b$a;->o:Ljava/lang/String;

    iget-object v8, p0, Lw2/i$a$b$b$a;->p:Lz/e;

    move-object v1, v9

    invoke-direct/range {v1 .. v8}, Lw2/i$a$b$b$a$a;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;LN0/f;Landroid/app/Activity;Ly4/p;Ljava/lang/String;Lz/e;)V

    invoke-static {v0, v9}, Lm3/M;->a(Lm3/L;Lt7/a;)V

    return-void
.end method
