.class public final LU3/b;
.super Ljava/lang/Object;
.source "ViewColorStrategyExtensions.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU3/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a5\u0010\r\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0012\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\u00020\u0006*\u00020\u000f2\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "",
        "LU3/a;",
        "d",
        "(Z)LU3/a;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;",
        "colorStrategy",
        "Lm6/E;",
        "b",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;LU3/a;)V",
        "enabled",
        "mainSwitchEnabled",
        "Lkotlin/Function1;",
        "onCheckedChange",
        "c",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;ZZLkotlin/jvm/functions/Function1;)V",
        "Landroid/widget/ImageView;",
        "a",
        "(Landroid/widget/ImageView;LU3/a;)V",
        "common_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final a(Landroid/widget/ImageView;LU3/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LU3/a;->GrayedOut:LU3/a;

    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v0, "getContext(...)"

    .line 15
    .line 16
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sget v0, Ll2/b;->M:I

    .line 20
    .line 21
    invoke-static {p1, v0}, LB2/c;->a(Landroid/content/Context;I)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    :goto_0
    invoke-virtual {p0, p1}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public static final b(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;LU3/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "colorStrategy"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LU3/b$a;->a:[I

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    aget p1, v0, p1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-eq p1, v0, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    if-eq p1, v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget p1, Ll2/b;->e0:I

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;->setTrackTintListColorByAttribute(I)V

    .line 29
    .line 30
    .line 31
    sget p1, Ll2/b;->d0:I

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;->setThumbTintListColorByAttribute(I)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 p1, 0x0

    .line 38
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;->setTrackTintListColorByAttribute(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;->setThumbTintListColorByAttribute(I)V

    .line 42
    .line 43
    .line 44
    :goto_0
    return-void
.end method

.method public static final c(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;ZZLkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;",
            "ZZ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onCheckedChange"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p2}, LU3/b;->d(Z)LU3/a;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p0, p2}, LU3/b;->b(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;LU3/a;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;->k(ZLkotlin/jvm/functions/Function1;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static final d(Z)LU3/a;
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    sget-object p0, LU3/a;->Normal:LU3/a;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object p0, LU3/a;->GrayedOut:LU3/a;

    .line 7
    .line 8
    :goto_0
    return-object p0
.end method
