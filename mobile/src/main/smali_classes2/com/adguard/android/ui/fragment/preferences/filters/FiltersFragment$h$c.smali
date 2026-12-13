.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c;
.super Lkotlin/jvm/internal/r;
.source "FiltersFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h;->a(LN4/J;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LN4/U;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LN4/U;",
        "Le7/E;",
        "a",
        "(LN4/U;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;

.field public final synthetic i:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LI2/A$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;LC5/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;",
            "LC5/b<",
            "LI2/A$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c;->i:LC5/b;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(LN4/U;)V
    .locals 3

    .line 1
    const-string v0, "$this$search"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c$a;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c;->i:LC5/b;

    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;LC5/b;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, LN4/U;->a(Lkotlin/jvm/functions/Function1;)V

    .line 16
    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c$b;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;

    .line 21
    .line 22
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c$b;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p1, v0}, Lr2/c;->a(LN4/U;Lkotlin/jvm/functions/Function2;)V

    .line 26
    .line 27
    .line 28
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c$c;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c$c;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, LN4/U;->i(Lkotlin/jvm/functions/Function1;)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$b;

    .line 34
    .line 35
    invoke-direct {v0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$b;-><init>()V

    .line 36
    .line 37
    .line 38
    sget-object v1, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c$d;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c$d;

    .line 39
    .line 40
    invoke-virtual {p1, v0, v1}, LN4/U;->h(LN4/S;Lkotlin/jvm/functions/Function1;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/U;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h$c;->a(LN4/U;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
