.class public final Lg2/b$g$d;
.super Lkotlin/jvm/internal/r;
.source "RelatedToPrivateBrowserDialogsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg2/b$g;->b(LC4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LD4/g;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LD4/g;",
        "Le7/E;",
        "a",
        "(LD4/g;)V"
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
            "Lv2/p$g;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Lkotlin/jvm/internal/D;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/D;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lv2/p$g;",
            "Le7/E;",
            ">;",
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;",
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;",
            "Lkotlin/jvm/internal/D;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lg2/b$g$d;->e:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iput-object p2, p0, Lg2/b$g$d;->i:Lkotlin/jvm/internal/G;

    .line 4
    .line 5
    iput-object p3, p0, Lg2/b$g$d;->j:Lkotlin/jvm/internal/G;

    .line 6
    .line 7
    iput-object p4, p0, Lg2/b$g$d;->k:Lkotlin/jvm/internal/D;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LD4/g;)V
    .locals 5

    .line 1
    const-string v0, "$this$buttons"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lg2/b$g$d$a;

    .line 7
    .line 8
    iget-object v1, p0, Lg2/b$g$d;->e:Lkotlin/jvm/functions/Function1;

    .line 9
    .line 10
    iget-object v2, p0, Lg2/b$g$d;->i:Lkotlin/jvm/internal/G;

    .line 11
    .line 12
    iget-object v3, p0, Lg2/b$g$d;->j:Lkotlin/jvm/internal/G;

    .line 13
    .line 14
    iget-object v4, p0, Lg2/b$g$d;->k:Lkotlin/jvm/internal/D;

    .line 15
    .line 16
    invoke-direct {v0, v1, v2, v3, v4}, Lg2/b$g$d$a;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/D;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, LD4/g;->q(Lkotlin/jvm/functions/Function1;)Z

    .line 20
    .line 21
    .line 22
    sget-object v0, Lg2/b$g$d$b;->e:Lg2/b$g$d$b;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, LD4/g;->o(Lkotlin/jvm/functions/Function1;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lg2/b$g$d;->a(LD4/g;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
