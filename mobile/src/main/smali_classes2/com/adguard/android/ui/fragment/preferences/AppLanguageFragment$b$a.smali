.class public final Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;
.super Lkotlin/jvm/internal/r;
.source "AppLanguageFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;-><init>(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;Ljava/lang/String;ILJ2/a$a;Z)V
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;",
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "<anonymous parameter 1>",
        "Le7/E;",
        "a",
        "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V"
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

.field public final synthetic i:LJ2/a$a;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;

.field public final synthetic k:I

.field public final synthetic l:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LJ2/a$a;Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;IZ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->i:LJ2/a$a;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->j:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;

    .line 6
    .line 7
    iput p4, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->k:I

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->l:Z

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


# virtual methods
.method public final a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V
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
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->e:Ljava/lang/String;

    .line 17
    .line 18
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->i:LJ2/a$a;

    .line 19
    .line 20
    invoke-virtual {p3}, LJ2/a$a;->a()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->j:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;->H(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)LJ2/a;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, LJ2/a;->n()Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->j:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    const/4 p1, 0x0

    .line 49
    new-array v2, p1, [Ljava/lang/Object;

    .line 50
    .line 51
    const/4 v4, 0x4

    .line 52
    const/4 v5, 0x0

    .line 53
    const/4 v3, 0x0

    .line 54
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-eqz p1, :cond_0

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->j:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;->F(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)LF5/f;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, LF5/f;->b()LF5/e;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, LF5/e;->b()LF5/c;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, LF5/c;->a()Ljava/util/Locale;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1, p1}, Ljava/util/Locale;->getDisplayLanguage(Ljava/util/Locale;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    const-string p3, "let(...)"

    .line 84
    .line 85
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-static {p1}, Lg/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    :goto_0
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->j:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;

    .line 93
    .line 94
    sget v6, Le/l;->nb:I

    .line 95
    .line 96
    sget v1, Le/l;->V1:I

    .line 97
    .line 98
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    const/4 v4, 0x4

    .line 103
    const/4 v5, 0x0

    .line 104
    const/4 v3, 0x0

    .line 105
    move-object v0, p3

    .line 106
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    move v1, v6

    .line 115
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->setMiddleTitle(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_1
    iget p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->k:I

    .line 124
    .line 125
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->setMiddleTitle(I)V

    .line 126
    .line 127
    .line 128
    :goto_1
    iget p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->k:I

    .line 129
    .line 130
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->setCompoundButtonTalkback(I)V

    .line 131
    .line 132
    .line 133
    iget-boolean p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->l:Z

    .line 134
    .line 135
    new-instance p3, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a$a;

    .line 136
    .line 137
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->e:Ljava/lang/String;

    .line 138
    .line 139
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->i:LJ2/a$a;

    .line 140
    .line 141
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->j:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;

    .line 142
    .line 143
    invoke-direct {p3, v0, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a$a;-><init>(Ljava/lang/String;LJ2/a$a;Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p2, p1, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->v(ZLkotlin/jvm/functions/Function1;)V

    .line 147
    .line 148
    .line 149
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
