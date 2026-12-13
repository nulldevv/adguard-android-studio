.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;
.super LN4/v;
.source "FilterDetailsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/v<",
        "Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;",
        "LN4/v;",
        "Lp1/c;",
        "tag",
        "Lq1/a;",
        "localization",
        "LX4/a;",
        "colorStrategy",
        "<init>",
        "(Lp1/c;Lq1/a;LX4/a;)V",
        "g",
        "Lp1/c;",
        "h",
        "Lq1/a;",
        "i",
        "LX4/a;",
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
.field public final g:Lp1/c;

.field public final h:Lq1/a;

.field public final i:LX4/a;


# direct methods
.method public constructor <init>(Lp1/c;Lq1/a;LX4/a;)V
    .locals 9

    .line 1
    const-string v0, "tag"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "localization"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "colorStrategy"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g$a;

    .line 17
    .line 18
    invoke-direct {v2, p2, p1, p3}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g$a;-><init>(Lq1/a;Lp1/c;LX4/a;)V

    .line 19
    .line 20
    .line 21
    sget-object v4, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g$b;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g$b;

    .line 22
    .line 23
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g$c;

    .line 24
    .line 25
    invoke-direct {v5, p1, p2, p3}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g$c;-><init>(Lp1/c;Lq1/a;LX4/a;)V

    .line 26
    .line 27
    .line 28
    const/16 v7, 0x12

    .line 29
    .line 30
    const/4 v8, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v6, 0x0

    .line 33
    move-object v1, p0

    .line 34
    invoke-direct/range {v1 .. v8}, LN4/v;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;->g:Lp1/c;

    .line 38
    .line 39
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;->h:Lq1/a;

    .line 40
    .line 41
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;->i:LX4/a;

    .line 42
    .line 43
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;)LX4/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;->i:LX4/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic j(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;)Lq1/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;->h:Lq1/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic k(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;)Lp1/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;->g:Lp1/c;

    .line 2
    .line 3
    return-object p0
.end method
