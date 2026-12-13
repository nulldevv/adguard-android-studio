.class public final Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$h;
.super Lkotlin/jvm/internal/r;
.source "AboutLicenseFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->y0(Lw2/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LN0/c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LN0/c;",
        "a",
        "()LN0/c;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

.field public final synthetic i:Lw2/a;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lw2/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$h;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$h;->i:Lw2/a;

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
.method public final a()LN0/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$h;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->N(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)LI2/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$h;->i:Lw2/a;

    .line 8
    .line 9
    invoke-virtual {v1}, Lw2/a;->a()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, LI2/b;->j(Ljava/lang/String;)LN0/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    instance-of v1, v0, LN0/f$a;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    instance-of v1, v0, LN0/f$b;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    instance-of v1, v0, LN0/f$c;

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    instance-of v1, v0, LN0/f$d;

    .line 33
    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_3
    instance-of v1, v0, LN0/f$f;

    .line 38
    .line 39
    if-eqz v1, :cond_4

    .line 40
    .line 41
    :goto_0
    sget-object v0, LN0/c$a;->a:LN0/c$a;

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_4
    instance-of v0, v0, LN0/f$e;

    .line 45
    .line 46
    if-eqz v0, :cond_5

    .line 47
    .line 48
    new-instance v0, LN0/c$b;

    .line 49
    .line 50
    sget-object v1, Lw2/b;->License:Lw2/b;

    .line 51
    .line 52
    invoke-direct {v0, v1}, LN0/c$b;-><init>(Lw2/b;)V

    .line 53
    .line 54
    .line 55
    :goto_1
    return-object v0

    .line 56
    :cond_5
    new-instance v0, Le7/l;

    .line 57
    .line 58
    invoke-direct {v0}, Le7/l;-><init>()V

    .line 59
    .line 60
    .line 61
    throw v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$h;->a()LN0/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
