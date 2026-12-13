.class public final Lo2/O$t$d;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingActions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/O$t;->a(LC4/b;)V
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
        "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\u0008\u0000\u0010\u0000*\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "T",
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
.field public final synthetic e:LC5/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/c<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lo2/O$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo2/O$b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic j:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Landroid/app/Activity;


# direct methods
.method public constructor <init>(LC5/c;Lo2/O$b;Lt7/a;Landroid/app/Activity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/c<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;",
            "Lo2/O$b<",
            "TT;>;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Landroid/app/Activity;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo2/O$t$d;->e:LC5/c;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/O$t$d;->i:Lo2/O$b;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/O$t$d;->j:Lt7/a;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/O$t$d;->k:Landroid/app/Activity;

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
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p1, v0}, LD4/g;->u(Z)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lo2/O$t$d$a;

    .line 11
    .line 12
    iget-object v1, p0, Lo2/O$t$d;->e:LC5/c;

    .line 13
    .line 14
    iget-object v2, p0, Lo2/O$t$d;->i:Lo2/O$b;

    .line 15
    .line 16
    iget-object v3, p0, Lo2/O$t$d;->j:Lt7/a;

    .line 17
    .line 18
    iget-object v4, p0, Lo2/O$t$d;->k:Landroid/app/Activity;

    .line 19
    .line 20
    invoke-direct {v0, v1, v2, v3, v4}, Lo2/O$t$d$a;-><init>(LC5/c;Lo2/O$b;Lt7/a;Landroid/app/Activity;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, LD4/g;->q(Lkotlin/jvm/functions/Function1;)Z

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo2/O$t$d;->a(LD4/g;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
