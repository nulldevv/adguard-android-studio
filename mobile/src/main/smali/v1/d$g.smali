.class public final Lv1/d$g;
.super Lkotlin/jvm/internal/r;
.source "BaseRespawnConfigurator.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv1/d;->J(Landroid/content/Context;LD1/a;Lx5/c;LC3/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LU3/a;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LU3/a;",
        "Le7/E;",
        "a",
        "(LU3/a;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LD1/a;

.field public final synthetic i:Lv1/d;

.field public final synthetic j:Landroid/content/Context;

.field public final synthetic k:Lx5/c;


# direct methods
.method public constructor <init>(LD1/a;Lv1/d;Landroid/content/Context;Lx5/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv1/d$g;->e:LD1/a;

    .line 2
    .line 3
    iput-object p2, p0, Lv1/d$g;->i:Lv1/d;

    .line 4
    .line 5
    iput-object p3, p0, Lv1/d$g;->j:Landroid/content/Context;

    .line 6
    .line 7
    iput-object p4, p0, Lv1/d$g;->k:Lx5/c;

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
.method public final a(LU3/a;)V
    .locals 2

    .line 1
    const-string v0, "$this$listPrinter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "App information"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LU3/d;->h(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lv1/d$g$a;

    .line 12
    .line 13
    iget-object v1, p0, Lv1/d$g;->e:LD1/a;

    .line 14
    .line 15
    invoke-direct {v0, v1}, Lv1/d$g$a;-><init>(LD1/a;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, LU3/a;->i(Lt7/a;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Lv1/d$g$b;

    .line 22
    .line 23
    iget-object v1, p0, Lv1/d$g;->i:Lv1/d;

    .line 24
    .line 25
    invoke-direct {v0, v1}, Lv1/d$g$b;-><init>(Lv1/d;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v0}, LU3/a;->i(Lt7/a;)V

    .line 29
    .line 30
    .line 31
    sget-object v0, Lv1/d$g$c;->e:Lv1/d$g$c;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, LU3/a;->i(Lt7/a;)V

    .line 34
    .line 35
    .line 36
    sget-object v0, Lv1/d$g$d;->e:Lv1/d$g$d;

    .line 37
    .line 38
    invoke-virtual {p1, v0}, LU3/a;->i(Lt7/a;)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Lv1/d$g$e;

    .line 42
    .line 43
    iget-object v1, p0, Lv1/d$g;->j:Landroid/content/Context;

    .line 44
    .line 45
    invoke-direct {v0, v1}, Lv1/d$g$e;-><init>(Landroid/content/Context;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0}, LU3/a;->i(Lt7/a;)V

    .line 49
    .line 50
    .line 51
    new-instance v0, Lv1/d$g$f;

    .line 52
    .line 53
    iget-object v1, p0, Lv1/d$g;->k:Lx5/c;

    .line 54
    .line 55
    invoke-direct {v0, v1}, Lv1/d$g$f;-><init>(Lx5/c;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v0}, LU3/a;->i(Lt7/a;)V

    .line 59
    .line 60
    .line 61
    sget-object v0, Lv1/d$g$g;->e:Lv1/d$g$g;

    .line 62
    .line 63
    invoke-virtual {p1, v0}, LU3/a;->i(Lt7/a;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LU3/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lv1/d$g;->a(LU3/a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
