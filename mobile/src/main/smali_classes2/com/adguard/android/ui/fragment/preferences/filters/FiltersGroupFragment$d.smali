.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$d;
.super LN4/S;
.source "FiltersGroupFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$d;",
        "LN4/S;",
        "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;",
        "LI2/z$a;",
        "configuration",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;LI2/z$a;)V",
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
.field public final synthetic g:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;LI2/z$a;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/z$a;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$d;->g:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 7
    .line 8
    sget v2, Le/g;->w3:I

    .line 9
    .line 10
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$d$a;

    .line 11
    .line 12
    invoke-direct {v3, p2, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$d$a;-><init>(LI2/z$a;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v5, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$d$b;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$d$b;

    .line 16
    .line 17
    sget-object v6, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$d$c;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$d$c;

    .line 18
    .line 19
    const/16 v8, 0x24

    .line 20
    .line 21
    const/4 v9, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v7, 0x0

    .line 24
    move-object v1, p0

    .line 25
    invoke-direct/range {v1 .. v9}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
