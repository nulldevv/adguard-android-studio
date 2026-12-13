.class public final Lo2/O$t;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingActions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/O;->m(Lo2/z0;Lo2/O$b;IILo2/O$a;Ljava/lang/Object;Landroid/view/View;Lt7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/b;",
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
        "LC4/b;",
        "Le7/E;",
        "a",
        "(LC4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:I

.field public final synthetic i:I

.field public final synthetic j:Lo2/O$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo2/O$b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic k:Lo2/O$a;

.field public final synthetic l:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final synthetic m:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic n:Landroid/app/Activity;


# direct methods
.method public constructor <init>(IILo2/O$b;Lo2/O$a;Ljava/lang/Object;Lt7/a;Landroid/app/Activity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lo2/O$b<",
            "TT;>;",
            "Lo2/O$a;",
            "TT;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Landroid/app/Activity;",
            ")V"
        }
    .end annotation

    .line 1
    iput p1, p0, Lo2/O$t;->e:I

    .line 2
    .line 3
    iput p2, p0, Lo2/O$t;->i:I

    .line 4
    .line 5
    iput-object p3, p0, Lo2/O$t;->j:Lo2/O$b;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/O$t;->k:Lo2/O$a;

    .line 8
    .line 9
    iput-object p5, p0, Lo2/O$t;->l:Ljava/lang/Object;

    .line 10
    .line 11
    iput-object p6, p0, Lo2/O$t;->m:Lt7/a;

    .line 12
    .line 13
    iput-object p7, p0, Lo2/O$t;->n:Landroid/app/Activity;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a(LC4/b;)V
    .locals 11

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lo2/O$t$a;

    .line 11
    .line 12
    iget v2, p0, Lo2/O$t;->e:I

    .line 13
    .line 14
    invoke-direct {v1, v2}, Lo2/O$t$a;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Li5/d;->j(Lkotlin/jvm/functions/Function1;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Lo2/O$t$b;

    .line 25
    .line 26
    iget v2, p0, Lo2/O$t;->i:I

    .line 27
    .line 28
    iget-object v3, p0, Lo2/O$t;->j:Lo2/O$b;

    .line 29
    .line 30
    invoke-direct {v1, v2, v3}, Lo2/O$t$b;-><init>(ILo2/O$b;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, LC4/f;->j(Lkotlin/jvm/functions/Function1;)V

    .line 34
    .line 35
    .line 36
    new-instance v0, LC5/c;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    const/4 v2, 0x1

    .line 40
    invoke-direct {v0, v1, v2, v1}, LC5/c;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 41
    .line 42
    .line 43
    sget v1, Le/g;->P3:I

    .line 44
    .line 45
    new-instance v2, Lo2/O$t$c;

    .line 46
    .line 47
    iget-object v5, p0, Lo2/O$t;->k:Lo2/O$a;

    .line 48
    .line 49
    iget-object v7, p0, Lo2/O$t;->j:Lo2/O$b;

    .line 50
    .line 51
    iget-object v8, p0, Lo2/O$t;->l:Ljava/lang/Object;

    .line 52
    .line 53
    iget-object v9, p0, Lo2/O$t;->m:Lt7/a;

    .line 54
    .line 55
    iget-object v10, p0, Lo2/O$t;->n:Landroid/app/Activity;

    .line 56
    .line 57
    move-object v4, v2

    .line 58
    move-object v6, v0

    .line 59
    invoke-direct/range {v4 .. v10}, Lo2/O$t$c;-><init>(Lo2/O$a;LC5/c;Lo2/O$b;Ljava/lang/Object;Lt7/a;Landroid/app/Activity;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v1, v2}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 63
    .line 64
    .line 65
    new-instance v1, Lo2/O$t$d;

    .line 66
    .line 67
    iget-object v2, p0, Lo2/O$t;->j:Lo2/O$b;

    .line 68
    .line 69
    iget-object v3, p0, Lo2/O$t;->m:Lt7/a;

    .line 70
    .line 71
    iget-object v4, p0, Lo2/O$t;->n:Landroid/app/Activity;

    .line 72
    .line 73
    invoke-direct {v1, v0, v2, v3, v4}, Lo2/O$t$d;-><init>(LC5/c;Lo2/O$b;Lt7/a;Landroid/app/Activity;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v1}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo2/O$t;->a(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
