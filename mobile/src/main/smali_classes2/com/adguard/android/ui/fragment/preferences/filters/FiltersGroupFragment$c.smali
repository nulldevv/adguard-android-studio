.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;
.super LN4/q;
.source "FiltersGroupFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/q<",
        "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B/\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cB!\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011R\u001d\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0016\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;",
        "LN4/q;",
        "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;",
        "Lp1/d;",
        "filterWithMeta",
        "",
        "fullFunctionalityAvailable",
        "LC5/a;",
        "enabledHolder",
        "LX4/a;",
        "colorStrategy",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lp1/d;ZLC5/a;LX4/a;)V",
        "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lp1/d;ZLX4/a;)V",
        "g",
        "Lp1/d;",
        "k",
        "()Lp1/d;",
        "h",
        "LC5/a;",
        "j",
        "()LC5/a;",
        "i",
        "LX4/a;",
        "()LX4/a;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final g:Lp1/d;

.field public final h:LC5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final i:LX4/a;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lp1/d;ZLC5/a;LX4/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/d;",
            "Z",
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "LX4/a;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;->j:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 2
    new-instance v6, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c$a;

    move-object v0, v6

    move-object v1, p1

    move-object v2, p2

    move-object v3, p4

    move v4, p3

    move-object v5, p5

    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lp1/d;LC5/a;ZLX4/a;)V

    .line 3
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c$b;

    invoke-direct {v3, p2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c$b;-><init>(Lp1/d;)V

    .line 4
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c$c;

    invoke-direct {v4, p4, p5}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c$c;-><init>(LC5/a;LX4/a;)V

    const/16 p1, 0x12

    const/4 v7, 0x0

    const/4 v2, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, v6

    move v6, p1

    .line 5
    invoke-direct/range {v0 .. v7}, LN4/q;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 6
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;->g:Lp1/d;

    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;->h:LC5/a;

    .line 8
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;->i:LX4/a;

    return-void
.end method

.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lp1/d;ZLX4/a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/d;",
            "Z",
            "LX4/a;",
            ")V"
        }
    .end annotation

    const-string v0, "filterWithMeta"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "colorStrategy"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    new-instance v5, LC5/a;

    invoke-virtual {p2}, Lp1/d;->c()Lp1/b;

    move-result-object v0

    invoke-virtual {v0}, Lp1/b;->a()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-direct {v5, v0}, LC5/a;-><init>(Ljava/lang/Object;)V

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lp1/d;ZLC5/a;LX4/a;)V

    return-void
.end method


# virtual methods
.method public final i()LX4/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;->i:LX4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()LC5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;->h:LC5/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()Lp1/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;->g:Lp1/d;

    .line 2
    .line 3
    return-object v0
.end method
