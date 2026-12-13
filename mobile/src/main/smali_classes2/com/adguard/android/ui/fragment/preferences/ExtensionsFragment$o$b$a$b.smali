.class public final Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a$b;
.super Lkotlin/jvm/internal/r;
.source "ExtensionsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a;->a(LN4/d0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LN4/S<",
        "*>;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\u0008\u00030\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LN4/S;",
        "Le7/E;",
        "a",
        "(LN4/S;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LI2/w$b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

.field public final synthetic j:Lkotlin/jvm/internal/E;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lkotlin/jvm/internal/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/w$b;",
            ">;",
            "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;",
            "Lkotlin/jvm/internal/E;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a$b;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a$b;->i:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a$b;->j:Lkotlin/jvm/internal/E;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LN4/S;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN4/S<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "$this$action"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lo2/D0;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    check-cast p1, Lo2/D0;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object p1, v1

    .line 15
    :goto_0
    if-eqz p1, :cond_7

    .line 16
    .line 17
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a$b;->e:LC5/b;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a$b;->i:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 20
    .line 21
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a$b;->j:Lkotlin/jvm/internal/E;

    .line 22
    .line 23
    invoke-interface {p1}, Lo2/D0;->b()Lo2/y0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Lo2/y0;->e()Lo2/A0;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    instance-of v4, p1, Lo2/A0$a;

    .line 32
    .line 33
    if-eqz v4, :cond_1

    .line 34
    .line 35
    check-cast p1, Lo2/A0$a;

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move-object p1, v1

    .line 39
    :goto_1
    if-eqz p1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p1}, Lo2/A0$a;->a()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    move-object p1, v1

    .line 47
    :goto_2
    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, LI2/w$b;

    .line 52
    .line 53
    if-eqz v0, :cond_5

    .line 54
    .line 55
    invoke-virtual {v0}, LI2/w$b;->c()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_5

    .line 60
    .line 61
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_4

    .line 70
    .line 71
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    move-object v5, v4

    .line 76
    check-cast v5, LC/a;

    .line 77
    .line 78
    invoke-virtual {v5}, LC/a;->d()LC/c;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-virtual {v5}, LC/c;->j()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-static {v5, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-eqz v5, :cond_3

    .line 91
    .line 92
    move-object v1, v4

    .line 93
    :cond_4
    check-cast v1, LC/a;

    .line 94
    .line 95
    :cond_5
    if-eqz v1, :cond_7

    .line 96
    .line 97
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->J(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)Ljava/util/HashMap;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    if-nez p1, :cond_6

    .line 102
    .line 103
    const-string p1, ""

    .line 104
    .line 105
    :cond_6
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->M(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)LI2/w;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p1, v1}, LI2/w;->r(LC/a;)I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    iput p1, v3, Lkotlin/jvm/internal/E;->e:I

    .line 117
    .line 118
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->M(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)LI2/w;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p1}, LI2/p;->f()V

    .line 123
    .line 124
    .line 125
    :cond_7
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/S;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a$b;->a(LN4/S;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
