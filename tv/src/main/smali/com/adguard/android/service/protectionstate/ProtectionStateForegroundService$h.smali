.class public final Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;
.super Lkotlin/jvm/internal/r;
.source "ProtectionStateForegroundService.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->v(Lcom/adguard/android/service/protectionstate/c;La1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)Lkotlin/jvm/functions/Function2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "LJ3/a;",
        "Landroid/content/Context;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LJ3/a;",
        "Landroid/content/Context;",
        "context",
        "Lm6/E;",
        "a",
        "(LJ3/a;Landroid/content/Context;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

.field public final synthetic i:Lcom/adguard/android/service/protectionstate/c;

.field public final synthetic j:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;

.field public final synthetic k:La1/a$a;


# direct methods
.method public constructor <init>(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;La1/a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->e:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->i:Lcom/adguard/android/service/protectionstate/c;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->j:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->k:La1/a$a;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LJ3/a;Landroid/content/Context;)V
    .locals 9

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->e:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->i:Lcom/adguard/android/service/protectionstate/c;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->j:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;

    .line 16
    .line 17
    invoke-static {v0, p1, p2, v1, v2}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->j(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;LJ3/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V

    .line 18
    .line 19
    .line 20
    iget-object v3, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->e:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

    .line 21
    .line 22
    iget-object v6, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->i:Lcom/adguard/android/service/protectionstate/c;

    .line 23
    .line 24
    iget-object v7, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->j:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;

    .line 25
    .line 26
    iget-object v8, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->k:La1/a$a;

    .line 27
    .line 28
    move-object v4, p1

    .line 29
    move-object v5, p2

    .line 30
    invoke-static/range {v3 .. v8}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->f(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;LJ3/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;La1/a$a;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->e:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->i:Lcom/adguard/android/service/protectionstate/c;

    .line 36
    .line 37
    iget-object v2, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->j:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;

    .line 38
    .line 39
    invoke-static {v0, p1, p2, v1, v2}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->a(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;LJ3/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->e:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->i:Lcom/adguard/android/service/protectionstate/c;

    .line 45
    .line 46
    invoke-static {v0, p1, p2, v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->g(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;LJ3/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;)V

    .line 47
    .line 48
    .line 49
    iget-object p2, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->i:Lcom/adguard/android/service/protectionstate/c;

    .line 50
    .line 51
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$i;->e:Lcom/adguard/android/service/protectionstate/c$i;

    .line 52
    .line 53
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$c;->e:Lcom/adguard/android/service/protectionstate/c$c;

    .line 61
    .line 62
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_1

    .line 67
    .line 68
    :goto_0
    sget p2, Le/d;->c:I

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_1
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$h;->e:Lcom/adguard/android/service/protectionstate/c$h;

    .line 72
    .line 73
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_2

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$f;->e:Lcom/adguard/android/service/protectionstate/c$f;

    .line 81
    .line 82
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_3

    .line 87
    .line 88
    :goto_1
    sget p2, Le/d;->e:I

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_3
    instance-of v0, p2, Lcom/adguard/android/service/protectionstate/c$e;

    .line 92
    .line 93
    if-eqz v0, :cond_4

    .line 94
    .line 95
    sget p2, Le/d;->f:I

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_4
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$d;->e:Lcom/adguard/android/service/protectionstate/c$d;

    .line 99
    .line 100
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    if-eqz p2, :cond_5

    .line 105
    .line 106
    sget p2, Le/d;->g:I

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_5
    sget p2, Le/d;->b:I

    .line 110
    .line 111
    :goto_2
    invoke-virtual {p1, p2}, LJ3/a;->w(I)V

    .line 112
    .line 113
    .line 114
    iget-object p2, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->e:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

    .line 115
    .line 116
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->i:Lcom/adguard/android/service/protectionstate/c;

    .line 117
    .line 118
    invoke-virtual {p1}, LJ3/a;->h()Le4/a;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-static {p2, v0, v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->i(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;Lcom/adguard/android/service/protectionstate/c;Le4/a;)V

    .line 123
    .line 124
    .line 125
    sget-object p2, Ln2/a;->a:Ln2/a;

    .line 126
    .line 127
    invoke-virtual {p2}, Ln2/a;->i()Z

    .line 128
    .line 129
    .line 130
    move-result p2

    .line 131
    if-eqz p2, :cond_6

    .line 132
    .line 133
    const/4 p2, 0x1

    .line 134
    invoke-virtual {p1, p2}, LJ3/a;->v(Z)V

    .line 135
    .line 136
    .line 137
    :cond_6
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ3/a;

    .line 2
    .line 3
    check-cast p2, Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;->a(LJ3/a;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 9
    .line 10
    return-object p1
.end method
