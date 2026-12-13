.class public final Lo2/d$a;
.super Lkotlin/jvm/internal/r;
.source "AutomationSettingActions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/d;->c(Lo2/z0;Lm/b;Ljava/lang/String;Landroid/view/View;)V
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
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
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
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:Lo2/z0;

.field public final synthetic j:Landroid/app/Activity;

.field public final synthetic k:Lm/b;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lo2/z0;Landroid/app/Activity;Lm/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/d$a;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/d$a;->i:Lo2/z0;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/d$a;->j:Landroid/app/Activity;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/d$a;->k:Lm/b;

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
.method public final a(LC4/b;)V
    .locals 5

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/jvm/internal/G;

    .line 7
    .line 8
    invoke-direct {v0}, Lkotlin/jvm/internal/G;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sget v2, Le/l;->sj:I

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Li5/d;->h(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    sget-object v2, Lo2/d$a$a;->e:Lo2/d$a$a;

    .line 25
    .line 26
    invoke-virtual {v1, v2}, LC4/f;->j(Lkotlin/jvm/functions/Function1;)V

    .line 27
    .line 28
    .line 29
    sget v1, Le/g;->L:I

    .line 30
    .line 31
    new-instance v2, Lo2/d$a$b;

    .line 32
    .line 33
    iget-object v3, p0, Lo2/d$a;->e:Ljava/lang/String;

    .line 34
    .line 35
    invoke-direct {v2, v0, v3}, Lo2/d$a$b;-><init>(Lkotlin/jvm/internal/G;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v1, v2}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 39
    .line 40
    .line 41
    new-instance v1, Lo2/d$a$c;

    .line 42
    .line 43
    iget-object v2, p0, Lo2/d$a;->i:Lo2/z0;

    .line 44
    .line 45
    iget-object v3, p0, Lo2/d$a;->j:Landroid/app/Activity;

    .line 46
    .line 47
    iget-object v4, p0, Lo2/d$a;->k:Lm/b;

    .line 48
    .line 49
    invoke-direct {v1, v0, v2, v3, v4}, Lo2/d$a$c;-><init>(Lkotlin/jvm/internal/G;Lo2/z0;Landroid/app/Activity;Lm/b;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v1}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo2/d$a;->a(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
