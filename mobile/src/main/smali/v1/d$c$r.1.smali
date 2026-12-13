.class public final Lv1/d$c$r;
.super Lkotlin/jvm/internal/r;
.source "BaseRespawnConfigurator.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv1/d$c;->a(Lv3/e;Lv3/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lf3/d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lf3/d;",
        "a",
        "()Lf3/d;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lv3/e;

.field public final synthetic i:Lv3/g;


# direct methods
.method public constructor <init>(Lv3/e;Lv3/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv1/d$c$r;->e:Lv3/e;

    .line 2
    .line 3
    iput-object p2, p0, Lv1/d$c$r;->i:Lv3/g;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()Lf3/d;
    .locals 10

    .line 1
    iget-object v0, p0, Lv1/d$c$r;->e:Lv3/e;

    .line 2
    .line 3
    const-class v1, LD1/h;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, LD1/h;

    .line 15
    .line 16
    iget-object v1, p0, Lv1/d$c$r;->e:Lv3/e;

    .line 17
    .line 18
    const-class v3, Lf3/f;

    .line 19
    .line 20
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v1, v3, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    move-object v4, v1

    .line 29
    check-cast v4, Lf3/f;

    .line 30
    .line 31
    new-instance v1, LE/b;

    .line 32
    .line 33
    iget-object v3, p0, Lv1/d$c$r;->e:Lv3/e;

    .line 34
    .line 35
    const-class v5, Ln4/h;

    .line 36
    .line 37
    invoke-static {v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {v3, v5, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Ln4/h;

    .line 46
    .line 47
    new-instance v3, LE/c;

    .line 48
    .line 49
    iget-object v5, p0, Lv1/d$c$r;->i:Lv3/g;

    .line 50
    .line 51
    invoke-virtual {v5}, Lv3/g;->a()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-direct {v3, v5, v4}, LE/c;-><init>(Landroid/content/Context;Lf3/f;)V

    .line 56
    .line 57
    .line 58
    invoke-direct {v1, v2, v3}, LE/b;-><init>(Ln4/h;LE/a;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, LE/b;->a()V

    .line 62
    .line 63
    .line 64
    new-instance v1, Lf3/e;

    .line 65
    .line 66
    invoke-interface {v0}, LD1/h;->H()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-interface {v0}, LD1/h;->x()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    invoke-interface {v0}, LD1/h;->z()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    invoke-interface {v0}, LD1/h;->d0()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v9

    .line 90
    const-string v0, "getLanguage(...)"

    .line 91
    .line 92
    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    move-object v3, v1

    .line 96
    invoke-direct/range {v3 .. v9}, Lf3/e;-><init>(Lf3/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    sget-object v0, Lf3/d;->j:Lf3/d$a;

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Lf3/d$a;->a(Lf3/e;)Lf3/d;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv1/d$c$r;->a()Lf3/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
