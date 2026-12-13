.class public final Lo2/O$t$d$a;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingActions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/O$t$d;->a(LD4/g;)V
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
        "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\u0008\u0000\u0010\u0000*\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "T",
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
    iput-object p1, p0, Lo2/O$t$d$a;->e:LC5/c;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/O$t$d$a;->i:Lo2/O$b;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/O$t$d$a;->j:Lt7/a;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/O$t$d$a;->k:Landroid/app/Activity;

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

.method public static synthetic a(LC5/c;Lo2/O$b;Lt7/a;Landroid/app/Activity;Ly4/b;LD4/j;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lo2/O$t$d$a;->c(LC5/c;Lo2/O$b;Lt7/a;Landroid/app/Activity;Ly4/b;LD4/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(LC5/c;Lo2/O$b;Lt7/a;Landroid/app/Activity;Ly4/b;LD4/j;)V
    .locals 8

    .line 1
    const-string v0, "$inputHolder"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$spec"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$activity"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "dialog"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "<anonymous parameter 1>"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, LC5/c;->a()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p5

    .line 30
    check-cast p5, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 31
    .line 32
    if-eqz p5, :cond_1

    .line 33
    .line 34
    invoke-virtual {p5}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p5

    .line 38
    if-nez p5, :cond_0

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_0
    :goto_0
    move-object v1, p5

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    :goto_1
    const-string p5, ""

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :goto_2
    sget-object v0, Lo2/O;->a:Lo2/O;

    .line 47
    .line 48
    invoke-virtual {p1}, Lo2/O$b;->e()Lkotlin/jvm/functions/Function1;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {p1}, Lo2/O$b;->g()Lkotlin/jvm/functions/Function1;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    move-object v4, p0

    .line 57
    move-object v5, p4

    .line 58
    move-object v6, p2

    .line 59
    move-object v7, p3

    .line 60
    invoke-static/range {v0 .. v7}, Lo2/O;->c(Lo2/O;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/c;Ly4/b;Lt7/a;Landroid/content/Context;)V

    .line 61
    .line 62
    .line 63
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
    sget v1, Le/l;->Wm:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lo2/O$t$d$a;->e:LC5/c;

    .line 16
    .line 17
    iget-object v1, p0, Lo2/O$t$d$a;->i:Lo2/O$b;

    .line 18
    .line 19
    iget-object v2, p0, Lo2/O$t$d$a;->j:Lt7/a;

    .line 20
    .line 21
    iget-object v3, p0, Lo2/O$t$d$a;->k:Landroid/app/Activity;

    .line 22
    .line 23
    new-instance v4, Lo2/Q;

    .line 24
    .line 25
    invoke-direct {v4, v0, v1, v2, v3}, Lo2/Q;-><init>(LC5/c;Lo2/O$b;Lt7/a;Landroid/app/Activity;)V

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
    invoke-virtual {p0, p1}, Lo2/O$t$d$a;->b(LD4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
