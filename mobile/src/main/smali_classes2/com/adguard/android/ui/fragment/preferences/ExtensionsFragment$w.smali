.class public final Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;
.super Lkotlin/jvm/internal/r;
.source "ExtensionsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->u0(Ljava/lang/String;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$e;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/h;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/h;",
        "Le7/E;",
        "c",
        "(LC4/h;)V"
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

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

.field public final synthetic j:Landroidx/fragment/app/FragmentActivity;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroidx/fragment/app/FragmentActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;->i:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;->j:Landroidx/fragment/app/FragmentActivity;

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

.method public static synthetic a(Ly4/p;Lg5/b$a;Ly4/o;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;->e(Ly4/p;Lg5/b$a;Ly4/o;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lkotlin/jvm/internal/G;IILandroid/content/Intent;Landroid/content/Context;Ly4/p;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;->d(Lkotlin/jvm/internal/G;IILandroid/content/Intent;Landroid/content/Context;Ly4/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final d(Lkotlin/jvm/internal/G;IILandroid/content/Intent;Landroid/content/Context;Ly4/p;)V
    .locals 1

    .line 1
    const-string v0, "$textSetter"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "<anonymous parameter 3>"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p4, "<anonymous parameter 4>"

    .line 12
    .line 13
    invoke-static {p5, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 p4, -0x1

    .line 17
    if-ne p2, p4, :cond_1

    .line 18
    .line 19
    if-eqz p3, :cond_0

    .line 20
    .line 21
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p2, 0x0

    .line 27
    :goto_0
    if-eqz p2, :cond_1

    .line 28
    .line 29
    const/16 p2, 0x1a

    .line 30
    .line 31
    if-ne p1, p2, :cond_1

    .line 32
    .line 33
    iget-object p0, p0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, Lkotlin/jvm/functions/Function1;

    .line 36
    .line 37
    if-eqz p0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method public static final e(Ly4/p;Lg5/b$a;Ly4/o;)V
    .locals 1

    .line 1
    const-string v0, "dialog"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "<anonymous parameter 1>"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "requestResult"

    .line 12
    .line 13
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$e;->a:[I

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    aget p1, p1, p2

    .line 23
    .line 24
    const/4 p2, 0x1

    .line 25
    if-eq p1, p2, :cond_1

    .line 26
    .line 27
    const/4 p2, 0x2

    .line 28
    if-eq p1, p2, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    sget p1, Le/l;->gi:I

    .line 32
    .line 33
    sget p2, Le/l;->W:I

    .line 34
    .line 35
    sget v0, Le/l;->S5:I

    .line 36
    .line 37
    invoke-static {p0, p1, p2, v0}, Lg/f;->a(Ly4/d;III)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/16 p1, 0x1a

    .line 42
    .line 43
    invoke-interface {p0, p1}, Ly4/p;->h(I)V

    .line 44
    .line 45
    .line 46
    :goto_0
    return-void
.end method


# virtual methods
.method public final c(LC4/h;)V
    .locals 11

    .line 1
    const-string v0, "$this$sceneDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;->e:Ljava/lang/String;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-static {v0}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p1}, LC4/h;->e()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1}, LC4/h;->e()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    invoke-virtual {p1}, LC4/h;->e()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {p1}, LC4/h;->e()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    :goto_1
    invoke-virtual {p1}, LC4/h;->e()I

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    invoke-virtual {p1}, LC4/h;->e()I

    .line 39
    .line 40
    .line 41
    move-result v9

    .line 42
    new-instance v10, Lkotlin/jvm/internal/G;

    .line 43
    .line 44
    invoke-direct {v10}, Lkotlin/jvm/internal/G;-><init>()V

    .line 45
    .line 46
    .line 47
    new-instance v4, Lkotlin/jvm/internal/G;

    .line 48
    .line 49
    invoke-direct {v4}, Lkotlin/jvm/internal/G;-><init>()V

    .line 50
    .line 51
    .line 52
    new-instance v2, LW1/C0;

    .line 53
    .line 54
    invoke-direct {v2, v4}, LW1/C0;-><init>(Lkotlin/jvm/internal/G;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, v2}, LC4/h;->f(Ly4/d$a;)V

    .line 58
    .line 59
    .line 60
    new-instance v2, LW1/D0;

    .line 61
    .line 62
    invoke-direct {v2}, LW1/D0;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v2}, LC4/h;->h(Ly4/d$e;)V

    .line 66
    .line 67
    .line 68
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$a;

    .line 69
    .line 70
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;->i:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 71
    .line 72
    invoke-direct {v2, v3, v0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;I)V

    .line 73
    .line 74
    .line 75
    const-string v3, "Choose a method to import an extension"

    .line 76
    .line 77
    invoke-virtual {p1, v1, v3, v2}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 78
    .line 79
    .line 80
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b;

    .line 81
    .line 82
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;->i:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 83
    .line 84
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;->e:Ljava/lang/String;

    .line 85
    .line 86
    move-object v2, v1

    .line 87
    move-object v6, v10

    .line 88
    move v7, v8

    .line 89
    invoke-direct/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b;-><init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/internal/G;I)V

    .line 90
    .line 91
    .line 92
    const-string v2, "Import an extension"

    .line 93
    .line 94
    invoke-virtual {p1, v0, v2, v1}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 95
    .line 96
    .line 97
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$c;

    .line 98
    .line 99
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;->i:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 100
    .line 101
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;->j:Landroidx/fragment/app/FragmentActivity;

    .line 102
    .line 103
    invoke-direct {v0, v10, v1, v2, v9}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$c;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroidx/fragment/app/FragmentActivity;I)V

    .line 104
    .line 105
    .line 106
    const-string v1, "New extension"

    .line 107
    .line 108
    invoke-virtual {p1, v8, v1, v0}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 109
    .line 110
    .line 111
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$d;

    .line 112
    .line 113
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;->i:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 114
    .line 115
    invoke-direct {v0, v10, v1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$d;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)V

    .line 116
    .line 117
    .line 118
    const-string v1, "Duplicate an extension"

    .line 119
    .line 120
    invoke-virtual {p1, v9, v1, v0}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;->c(LC4/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
