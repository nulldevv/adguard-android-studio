.class public final Lb2/d;
.super Landroidx/lifecycle/ViewModel;
.source "TvAddUserRuleViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/d$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001:\u0001!B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J;\u0010\u001c\u001a\u00020\u000e2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00130\u001aH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R(\u0010*\u001a\u0004\u0018\u00010\u00112\u0008\u0010%\u001a\u0004\u0018\u00010\u00118\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008&\u0010\'\u001a\u0004\u0008(\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010,\u00a8\u0006."
    }
    d2 = {
        "Lb2/d;",
        "Landroidx/lifecycle/ViewModel;",
        "Lcom/adguard/android/management/filtering/a;",
        "filteringManager",
        "Lw/b;",
        "dnsFilteringManager",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Lcom/adguard/android/management/filtering/a;Lw/b;Lp2/M;)V",
        "",
        "rule",
        "Lc2/a;",
        "type",
        "Lb2/d$a;",
        "e",
        "(Ljava/lang/String;Lc2/a;)Lb2/d$a;",
        "Landroid/os/Bundle;",
        "bundle",
        "Lm6/E;",
        "i",
        "(Landroid/os/Bundle;)V",
        "f",
        "()V",
        "",
        "allRules",
        "Lkotlin/Function1;",
        "addRule",
        "d",
        "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lb2/d$a;",
        "",
        "h",
        "(Ljava/lang/String;)Z",
        "a",
        "Lcom/adguard/android/management/filtering/a;",
        "b",
        "Lw/b;",
        "<set-?>",
        "c",
        "Landroid/os/Bundle;",
        "g",
        "()Landroid/os/Bundle;",
        "savedInstanceState",
        "Lp2/K;",
        "Lp2/K;",
        "singleThread",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lcom/adguard/android/management/filtering/a;

.field public final b:Lw/b;

.field public c:Landroid/os/Bundle;

.field public final d:Lp2/K;


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/a;Lw/b;Lp2/M;)V
    .locals 1

    .line 1
    const-string v0, "filteringManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dnsFilteringManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string/jumbo v0, "threading"

    .line 12
    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lb2/d;->a:Lcom/adguard/android/management/filtering/a;

    .line 21
    .line 22
    iput-object p2, p0, Lb2/d;->b:Lw/b;

    .line 23
    .line 24
    const-string/jumbo p1, "tv-add-user-rule-view-model"

    .line 25
    .line 26
    .line 27
    invoke-interface {p3, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lb2/d;->d:Lp2/K;

    .line 32
    .line 33
    return-void
.end method

.method public static final synthetic a(Lb2/d;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lb2/d$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lb2/d;->d(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lb2/d$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Lb2/d;)Lw/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/d;->b:Lw/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Lb2/d;)Lcom/adguard/android/management/filtering/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/d;->a:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final d(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lb2/d$a;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Lm6/E;",
            ">;)",
            "Lb2/d$a;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    invoke-static {p1}, LV7/o;->y(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string/jumbo v1, "toLowerCase(...)"

    .line 17
    .line 18
    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance v2, Ljava/util/ArrayList;

    .line 23
    .line 24
    const/16 v3, 0xa

    .line 25
    .line 26
    invoke-static {p2, v3}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Ljava/lang/String;

    .line 48
    .line 49
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-static {v3, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-interface {v2, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    if-eqz p2, :cond_2

    .line 67
    .line 68
    invoke-virtual {p0, p1}, Lb2/d;->h(Ljava/lang/String;)Z

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    if-nez p2, :cond_2

    .line 73
    .line 74
    new-instance p1, Lb2/d$a$a;

    .line 75
    .line 76
    sget-object p2, Lb2/d$a$a$a;->Duplicate:Lb2/d$a$a$a;

    .line 77
    .line 78
    invoke-direct {p1, p2}, Lb2/d$a$a;-><init>(Lb2/d$a$a$a;)V

    .line 79
    .line 80
    .line 81
    return-object p1

    .line 82
    :cond_2
    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    sget-object p1, Lb2/d$a$b;->a:Lb2/d$a$b;

    .line 86
    .line 87
    return-object p1

    .line 88
    :cond_3
    :goto_1
    new-instance p1, Lb2/d$a$a;

    .line 89
    .line 90
    sget-object p2, Lb2/d$a$a$a;->Empty:Lb2/d$a$a$a;

    .line 91
    .line 92
    invoke-direct {p1, p2}, Lb2/d$a$a;-><init>(Lb2/d$a$a$a;)V

    .line 93
    .line 94
    .line 95
    return-object p1
.end method

.method public final e(Ljava/lang/String;Lc2/a;)Lb2/d$a;
    .locals 2

    .line 1
    const-string/jumbo v0, "type"

    .line 2
    .line 3
    .line 4
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lb2/d;->d:Lp2/K;

    .line 8
    .line 9
    new-instance v1, Lb2/d$b;

    .line 10
    .line 11
    invoke-direct {v1, p2, p0, p1}, Lb2/d$b;-><init>(Lc2/a;Lb2/d;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, Lp2/P;->a(Lp2/O;LB6/a;)Lp2/r;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lp2/r;->c()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lb2/d$a;

    .line 23
    .line 24
    return-object p1
.end method

.method public final f()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lb2/d;->c:Landroid/os/Bundle;

    .line 3
    .line 4
    return-void
.end method

.method public final g()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, Lb2/d;->c:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h(Ljava/lang/String;)Z
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const-string v2, "!"

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-static {p1, v2, v3, v0, v1}, LV7/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public final i(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/d;->c:Landroid/os/Bundle;

    .line 2
    .line 3
    return-void
.end method
