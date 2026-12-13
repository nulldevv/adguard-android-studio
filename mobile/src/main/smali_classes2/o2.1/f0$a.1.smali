.class public final Lo2/f0$a;
.super Lkotlin/jvm/internal/r;
.source "ProxySettingActions.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/f0;->j(Lo2/z0;Landroid/view/View;)V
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
.field public final synthetic e:Lm3/P;

.field public final synthetic i:Landroid/app/Activity;

.field public final synthetic j:Lo2/z0;


# direct methods
.method public constructor <init>(Lm3/P;Landroid/app/Activity;Lo2/z0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/f0$a;->e:Lm3/P;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/f0$a;->i:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/f0$a;->j:Lo2/z0;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lo2/z0;LI0/b$b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lo2/f0$a;->b(Lo2/z0;LI0/b$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final b(Lo2/z0;LI0/b$b;)V
    .locals 1

    .line 1
    const-string v0, "$host"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lo2/z0;->a()Lp2/c;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, Lp2/c;->a()Lo2/b;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lo2/b;->c()V

    .line 19
    .line 20
    .line 21
    :cond_0
    if-nez p1, :cond_1

    .line 22
    .line 23
    sget-object p1, Lo2/f0;->a:Lo2/f0;

    .line 24
    .line 25
    sget v0, Le/l;->Xq:I

    .line 26
    .line 27
    invoke-static {p1, p0, v0}, Lo2/f0;->f(Lo2/f0;Lo2/z0;I)V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {p1}, LI0/b$b;->a()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    sget-object p1, Lo2/f0;->a:Lo2/f0;

    .line 38
    .line 39
    sget v0, Le/l;->Vq:I

    .line 40
    .line 41
    invoke-static {p1, p0, v0}, Lo2/f0;->f(Lo2/f0;Lo2/z0;I)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    invoke-virtual {p1}, LI0/b$b;->b()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    invoke-static {v0}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    invoke-virtual {p1}, LI0/b$b;->d()Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_4

    .line 63
    .line 64
    invoke-virtual {p1}, LI0/b$b;->d()Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-lez v0, :cond_4

    .line 73
    .line 74
    invoke-virtual {p1}, LI0/b$b;->c()Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    if-eqz v0, :cond_4

    .line 79
    .line 80
    sget-object v0, Lo2/f0;->a:Lo2/f0;

    .line 81
    .line 82
    invoke-static {v0, p0, p1}, Lo2/f0;->d(Lo2/f0;Lo2/z0;LI0/b$b;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_4
    :goto_0
    sget-object p1, Lo2/f0;->a:Lo2/f0;

    .line 87
    .line 88
    sget v0, Le/l;->Wq:I

    .line 89
    .line 90
    invoke-static {p1, p0, v0}, Lo2/f0;->f(Lo2/f0;Lo2/z0;I)V

    .line 91
    .line 92
    .line 93
    :goto_1
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/f0$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 13

    .line 2
    sget-object v0, Lo2/f0;->a:Lo2/f0;

    invoke-static {v0}, Lo2/f0;->a(Lo2/f0;)Lm3/e;

    move-result-object v1

    .line 3
    iget-object v2, p0, Lo2/f0$a;->e:Lm3/P;

    .line 4
    const-class v0, LI0/b$b;

    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    const/4 v3, 0x1

    new-array v5, v3, [Lkotlin/reflect/KClass;

    const/4 v3, 0x0

    aput-object v0, v5, v3

    .line 5
    sget-object v10, Lo2/f0$a$a;->e:Lo2/f0$a$a;

    const/16 v11, 0xf0

    const/4 v12, 0x0

    const-wide/16 v3, 0x1388

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v1 .. v12}, Lm3/h;->b(Lm3/e;Lm3/P;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lt7/a;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI0/b$b;

    .line 6
    iget-object v1, p0, Lo2/f0$a;->i:Landroid/app/Activity;

    iget-object v2, p0, Lo2/f0$a;->j:Lo2/z0;

    new-instance v3, Lo2/e0;

    invoke-direct {v3, v2, v0}, Lo2/e0;-><init>(Lo2/z0;LI0/b$b;)V

    invoke-virtual {v1, v3}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
