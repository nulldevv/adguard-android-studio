.class public final LQ1/p$b$a;
.super Lkotlin/jvm/internal/r;
.source "AssistantWebsiteTabFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ1/p$b;-><init>(LQ1/p;LI2/m$c;)V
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "<anonymous parameter 1>",
        "Le7/E;",
        "b",
        "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LI2/m$c;

.field public final synthetic i:LQ1/p;


# direct methods
.method public constructor <init>(LI2/m$c;LQ1/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ1/p$b$a;->e:LI2/m$c;

    .line 2
    .line 3
    iput-object p2, p0, LQ1/p$b$a;->i:LQ1/p;

    .line 4
    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic a(LQ1/p;LI2/m$c;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LQ1/p$b$a;->c(LQ1/p;LI2/m$c;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(LQ1/p;LI2/m$c;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string p2, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "$website"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, LQ1/p;->y(LQ1/p;)LI2/m;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p2, p1}, LI2/m;->H(LI2/m$c;)V

    .line 16
    .line 17
    .line 18
    sget p1, Le/f;->C:I

    .line 19
    .line 20
    new-instance p2, Landroid/os/Bundle;

    .line 21
    .line 22
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "navigate strategy"

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    :goto_0
    invoke-virtual {p2, v1, v0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 40
    .line 41
    .line 42
    sget-object v0, Le7/E;->a:Le7/E;

    .line 43
    .line 44
    invoke-static {p0, p1, p2}, LQ1/p;->z(LQ1/p;ILandroid/os/Bundle;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public final b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V
    .locals 6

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
    iget-object p1, p0, LQ1/p$b$a;->e:LI2/m$c;

    .line 17
    .line 18
    invoke-virtual {p1}, LI2/m$c;->c()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, LQ1/p$b$a;->i:LQ1/p;

    .line 26
    .line 27
    iget-object p1, p0, LQ1/p$b$a;->e:LI2/m$c;

    .line 28
    .line 29
    invoke-virtual {p1}, LI2/m$c;->a()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    sget p1, Le/l;->l3:I

    .line 36
    .line 37
    :goto_0
    move v1, p1

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    sget p1, Le/l;->e3:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :goto_1
    iget-object p1, p0, LQ1/p$b$a;->i:LQ1/p;

    .line 43
    .line 44
    iget-object p3, p0, LQ1/p$b$a;->e:LI2/m$c;

    .line 45
    .line 46
    invoke-virtual {p3}, LI2/m$c;->e()J

    .line 47
    .line 48
    .line 49
    move-result-wide v2

    .line 50
    invoke-virtual {p1, v2, v3}, LQ1/i;->x(J)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    const/4 v4, 0x4

    .line 59
    const/4 v5, 0x0

    .line 60
    const/4 v3, 0x0

    .line 61
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, LQ1/p$b$a;->e:LI2/m$c;

    .line 69
    .line 70
    invoke-virtual {p1}, LI2/m$c;->a()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_1

    .line 75
    .line 76
    sget p1, Le/b;->G:I

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_1
    sget p1, Le/b;->t:I

    .line 80
    .line 81
    :goto_2
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummaryColorByAttr(I)V

    .line 82
    .line 83
    .line 84
    sget p1, Le/e;->j0:I

    .line 85
    .line 86
    const/4 p3, 0x2

    .line 87
    const/4 v0, 0x0

    .line 88
    const/4 v1, 0x0

    .line 89
    invoke-static {p2, p1, v1, p3, v0}, Lp5/d$a;->a(Lp5/d;IZILjava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iget-object p1, p0, LQ1/p$b$a;->i:LQ1/p;

    .line 93
    .line 94
    invoke-static {p1}, LQ1/p;->y(LQ1/p;)LI2/m;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iget-object p3, p0, LQ1/p$b$a;->e:LI2/m$c;

    .line 99
    .line 100
    invoke-virtual {p3}, LI2/m$c;->d()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p3

    .line 104
    iget-object v0, p0, LQ1/p$b$a;->e:LI2/m$c;

    .line 105
    .line 106
    invoke-virtual {v0}, LI2/m$c;->b()Lt1/c;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    new-instance v1, LQ1/p$b$a$a;

    .line 111
    .line 112
    invoke-direct {v1, p2}, LQ1/p$b$a$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1, p3, v0, v1}, LI2/m;->E(Ljava/lang/String;Lt1/c;Lkotlin/jvm/functions/Function1;)V

    .line 116
    .line 117
    .line 118
    iget-object p1, p0, LQ1/p$b$a;->i:LQ1/p;

    .line 119
    .line 120
    iget-object p3, p0, LQ1/p$b$a;->e:LI2/m$c;

    .line 121
    .line 122
    new-instance v0, LQ1/q;

    .line 123
    .line 124
    invoke-direct {v0, p1, p3}, LQ1/q;-><init>(LQ1/p;LI2/m$c;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 128
    .line 129
    .line 130
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, LQ1/p$b$a;->b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
