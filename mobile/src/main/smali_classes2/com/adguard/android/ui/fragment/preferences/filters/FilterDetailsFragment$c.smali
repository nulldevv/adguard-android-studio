.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c;
.super LN4/v;
.source "FilterDetailsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/v<",
        "Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c;",
        "LN4/v;",
        "",
        "date",
        "LX4/a;",
        "colorStrategy",
        "<init>",
        "(Ljava/lang/String;LX4/a;)V",
        "g",
        "Ljava/lang/String;",
        "h",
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
.field public final g:Ljava/lang/String;

.field public final h:LX4/a;


# direct methods
.method public constructor <init>(Ljava/lang/String;LX4/a;)V
    .locals 9

    .line 1
    const-string v0, "date"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "colorStrategy"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c$a;

    .line 12
    .line 13
    invoke-direct {v2, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c$a;-><init>(Ljava/lang/String;LX4/a;)V

    .line 14
    .line 15
    .line 16
    sget-object v4, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c$b;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c$b;

    .line 17
    .line 18
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c$c;

    .line 19
    .line 20
    invoke-direct {v5, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c$c;-><init>(Ljava/lang/String;LX4/a;)V

    .line 21
    .line 22
    .line 23
    const/16 v7, 0x12

    .line 24
    .line 25
    const/4 v8, 0x0

    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    move-object v1, p0

    .line 29
    invoke-direct/range {v1 .. v8}, LN4/v;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c;->g:Ljava/lang/String;

    .line 33
    .line 34
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c;->h:LX4/a;

    .line 35
    .line 36
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c;)LX4/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c;->h:LX4/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic j(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
