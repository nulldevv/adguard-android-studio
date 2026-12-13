.class public final Lo2/d$a$c$a;
.super Lkotlin/jvm/internal/r;
.source "AutomationSettingActions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/d$a$c;->a(LD4/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LD4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LD4/e;",
        "Le7/E;",
        "b",
        "(LD4/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lo2/z0;

.field public final synthetic j:Landroid/app/Activity;

.field public final synthetic k:Lm/b;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;Lo2/z0;Landroid/app/Activity;Lm/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;",
            "Lo2/z0;",
            "Landroid/app/Activity;",
            "Lm/b;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo2/d$a$c$a;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/d$a$c$a;->i:Lo2/z0;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/d$a$c$a;->j:Landroid/app/Activity;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/d$a$c$a;->k:Lm/b;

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

.method public static synthetic a(Lkotlin/jvm/internal/G;Lo2/z0;Landroid/app/Activity;Lm/b;Ly4/b;LD4/j;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lo2/d$a$c$a;->c(Lkotlin/jvm/internal/G;Lo2/z0;Landroid/app/Activity;Lm/b;Ly4/b;LD4/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lkotlin/jvm/internal/G;Lo2/z0;Landroid/app/Activity;Lm/b;Ly4/b;LD4/j;)V
    .locals 2

    .line 1
    const-string v0, "$input"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$host"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$activity"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "$automationManager"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "dialog"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "<anonymous parameter 1>"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p5, p0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p5, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 34
    .line 35
    if-eqz p5, :cond_2

    .line 36
    .line 37
    invoke-virtual {p5}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p5

    .line 41
    if-eqz p5, :cond_2

    .line 42
    .line 43
    invoke-static {p5}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    iget-object p5, p0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p5, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 52
    .line 53
    if-eqz p5, :cond_0

    .line 54
    .line 55
    sget v0, Le/l;->pj:I

    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    invoke-virtual {p5, v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 59
    .line 60
    .line 61
    :cond_0
    const/4 p5, 0x0

    .line 62
    :cond_1
    if-eqz p5, :cond_2

    .line 63
    .line 64
    sget-object v0, Lo2/d;->a:Lo2/d;

    .line 65
    .line 66
    new-instance v1, Lo2/d$a$c$a$b;

    .line 67
    .line 68
    invoke-direct {v1, p0, p2}, Lo2/d$a$c$a$b;-><init>(Lkotlin/jvm/internal/G;Landroid/app/Activity;)V

    .line 69
    .line 70
    .line 71
    const/4 p0, 0x4

    .line 72
    invoke-static {v0, p5, p0, v1}, Lo2/d;->a(Lo2/d;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-eqz p0, :cond_2

    .line 77
    .line 78
    new-instance p2, Lo2/d$a$c$a$a;

    .line 79
    .line 80
    invoke-direct {p2, p3, p0}, Lo2/d$a$c$a$a;-><init>(Lm/b;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-static {p2}, Lo2/c0;->d(Lt7/a;)Lo2/N0;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    new-instance p2, Lo2/A0$d;

    .line 88
    .line 89
    sget-object p3, Lo2/K0;->AutomationPinCode:Lo2/K0;

    .line 90
    .line 91
    invoke-direct {p2, p3}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 92
    .line 93
    .line 94
    invoke-static {p0, p2, p1}, Lo2/c0;->a(Lo2/N0;Lo2/A0;Lo2/z0;)V

    .line 95
    .line 96
    .line 97
    invoke-interface {p4}, Ly4/d;->dismiss()V

    .line 98
    .line 99
    .line 100
    :cond_2
    return-void
.end method


# virtual methods
.method public final b(LD4/e;)V
    .locals 5

    .line 1
    const-string v0, "$this$positive"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LD4/e;->d()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->oj:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lo2/d$a$c$a;->e:Lkotlin/jvm/internal/G;

    .line 16
    .line 17
    iget-object v1, p0, Lo2/d$a$c$a;->i:Lo2/z0;

    .line 18
    .line 19
    iget-object v2, p0, Lo2/d$a$c$a;->j:Landroid/app/Activity;

    .line 20
    .line 21
    iget-object v3, p0, Lo2/d$a$c$a;->k:Lm/b;

    .line 22
    .line 23
    new-instance v4, Lo2/f;

    .line 24
    .line 25
    invoke-direct {v4, v0, v1, v2, v3}, Lo2/f;-><init>(Lkotlin/jvm/internal/G;Lo2/z0;Landroid/app/Activity;Lm/b;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v4}, LD4/e;->e(Ly4/d$b;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo2/d$a$c$a;->b(LD4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
