.class public final Lo2/D$a;
.super Lkotlin/jvm/internal/r;
.source "GenericRows.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/D;-><init>(Lo2/y0;Lo2/z0;Lo2/t0$b;Lo2/s0;LC5/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/o<",
        "LN4/e0$a;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;",
        "LN4/P$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0008\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n\u00a2\u0006\u0004\u0008\u0008\u0010\t"
    }
    d2 = {
        "LN4/e0$a;",
        "LN4/e0;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "<anonymous parameter 1>",
        "Le7/E;",
        "b",
        "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lo2/z0;

.field public final synthetic i:Lo2/y0;

.field public final synthetic j:Lo2/s0;

.field public final synthetic k:Lo2/t0$b;

.field public final synthetic l:LC5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lo2/z0;Lo2/y0;Lo2/s0;Lo2/t0$b;LC5/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo2/z0;",
            "Lo2/y0;",
            "Lo2/s0;",
            "Lo2/t0$b;",
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo2/D$a;->e:Lo2/z0;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/D$a;->i:Lo2/y0;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/D$a;->j:Lo2/s0;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/D$a;->k:Lo2/t0$b;

    .line 8
    .line 9
    iput-object p5, p0, Lo2/D$a;->l:LC5/a;

    .line 10
    .line 11
    const/4 p1, 0x3

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic a(Lo2/t0$b;Lo2/z0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lo2/D$a;->c(Lo2/t0$b;Lo2/z0;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lo2/t0$b;Lo2/z0;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string v0, "$behavior"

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
    invoke-virtual {p0}, Lo2/t0$b;->a()Lo2/t0$c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lo2/t0$c;->a()Lkotlin/jvm/functions/Function2;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V
    .locals 7

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "view"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "<anonymous parameter 1>"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lo2/D$a;->e:Lo2/z0;

    .line 17
    .line 18
    iget-object p3, p0, Lo2/D$a;->i:Lo2/y0;

    .line 19
    .line 20
    iget-object v0, p0, Lo2/D$a;->j:Lo2/s0;

    .line 21
    .line 22
    invoke-static {p2, p1, p3, v0}, Lo2/I;->a(Landroid/view/View;Lo2/z0;Lo2/y0;Lo2/s0;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, Lo2/D$a;->e:Lo2/z0;

    .line 26
    .line 27
    iget-object p1, p0, Lo2/D$a;->i:Lo2/y0;

    .line 28
    .line 29
    invoke-virtual {p1}, Lo2/y0;->e()Lo2/A0;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iget-object p1, p0, Lo2/D$a;->k:Lo2/t0$b;

    .line 34
    .line 35
    invoke-virtual {p1}, Lo2/t0$b;->b()Lo2/t0$f;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    iget-object v5, p0, Lo2/D$a;->j:Lo2/s0;

    .line 40
    .line 41
    iget-object v6, p0, Lo2/D$a;->l:LC5/a;

    .line 42
    .line 43
    move-object v1, p2

    .line 44
    invoke-static/range {v1 .. v6}, Lo2/I;->c(Landroid/view/View;Lo2/z0;Lo2/A0;Lo2/t0$f;Lo2/s0;LC5/a;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lo2/D$a;->i:Lo2/y0;

    .line 48
    .line 49
    invoke-virtual {p1}, Lo2/y0;->j()Lo2/F0;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {p2, p1}, Lo2/I;->d(Landroid/view/View;Lo2/F0;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lo2/D$a;->k:Lo2/t0$b;

    .line 57
    .line 58
    iget-object p3, p0, Lo2/D$a;->e:Lo2/z0;

    .line 59
    .line 60
    new-instance v0, Lo2/C;

    .line 61
    .line 62
    invoke-direct {v0, p1, p3}, Lo2/C;-><init>(Lo2/t0$b;Lo2/z0;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lo2/D$a;->b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
