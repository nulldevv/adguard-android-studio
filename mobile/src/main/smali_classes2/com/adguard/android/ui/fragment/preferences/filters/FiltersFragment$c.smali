.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c;
.super LN4/S;
.source "FiltersFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0008\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0012\u0008\u0008\u0001\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c;",
        "LN4/S;",
        "",
        "textId",
        "<init>",
        "(I)V",
        "g",
        "I",
        "i",
        "()I",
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
.field public final g:I


# direct methods
.method public constructor <init>(I)V
    .locals 9
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 1
    sget v1, Le/g;->u3:I

    .line 2
    .line 3
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c$a;

    .line 4
    .line 5
    invoke-direct {v2, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c$a;-><init>(I)V

    .line 6
    .line 7
    .line 8
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c$b;

    .line 9
    .line 10
    invoke-direct {v4, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c$b;-><init>(I)V

    .line 11
    .line 12
    .line 13
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c$c;

    .line 14
    .line 15
    invoke-direct {v5, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c$c;-><init>(I)V

    .line 16
    .line 17
    .line 18
    const/16 v7, 0x24

    .line 19
    .line 20
    const/4 v8, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    const/4 v6, 0x0

    .line 23
    move-object v0, p0

    .line 24
    invoke-direct/range {v0 .. v8}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 25
    .line 26
    .line 27
    iput p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c;->g:I

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final i()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c;->g:I

    .line 2
    .line 3
    return v0
.end method
