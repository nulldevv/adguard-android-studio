.class public final Lcom/adguard/android/ui/activity/MainActivity;
.super LZ4/d;
.source "MainActivity.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/activity/MainActivity$a;,
        Lcom/adguard/android/ui/activity/MainActivity$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000b\n\u0002\u0010\u0015\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0018\u0000 ;2\u00020\u0001:\u0002<=B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0019\u0010\u000b\u001a\u00020\u00062\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u000cJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u000cJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u000cJ\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u000cJ\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u000cJ\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u000cJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u000cJ!\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ!\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J!\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008&\u0010\u0003J\u000f\u0010\'\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008(\u0010\u0003J\u000f\u0010)\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008)\u0010\u0003J+\u0010-\u001a\u00020\u00062\u0006\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020#2\n\u0008\u0002\u0010,\u001a\u0004\u0018\u00010\u0004H\u0002\u00a2\u0006\u0004\u0008-\u0010.J3\u00101\u001a\u00020\u00062\u000c\u0008\u0001\u00100\u001a\u00020/\"\u00020#2\u0008\u0008\u0001\u0010+\u001a\u00020#2\n\u0008\u0002\u0010,\u001a\u0004\u0018\u00010\u0004H\u0002\u00a2\u0006\u0004\u00081\u00102J%\u00103\u001a\u00020\u00062\u0008\u0008\u0001\u0010+\u001a\u00020#2\n\u0008\u0002\u0010,\u001a\u0004\u0018\u00010\u0004H\u0002\u00a2\u0006\u0004\u00083\u00104J\u000f\u00105\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u00085\u0010\u0003J\u000f\u00106\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u00086\u0010\u0003J\u001f\u00109\u001a\u0002082\u0006\u00107\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u00089\u0010:\u00a8\u0006>"
    }
    d2 = {
        "Lcom/adguard/android/ui/activity/MainActivity;",
        "LZ4/d;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Le7/E;",
        "r",
        "(Landroid/os/Bundle;)V",
        "Landroid/content/Intent;",
        "intent",
        "s",
        "(Landroid/content/Intent;)V",
        "v",
        "t",
        "j0",
        "s0",
        "F0",
        "q0",
        "r0",
        "o0",
        "v0",
        "C0",
        "u0",
        "p0",
        "n0",
        "E0",
        "x0",
        "",
        "key",
        "i0",
        "(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;",
        "Ljava/io/Serializable;",
        "h0",
        "(Landroid/content/Intent;Ljava/lang/String;)Ljava/io/Serializable;",
        "",
        "g0",
        "(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Integer;",
        "t0",
        "m0",
        "D0",
        "w0",
        "parentId",
        "id",
        "bundle",
        "A0",
        "(IILandroid/os/Bundle;)V",
        "",
        "intermediateWaypoints",
        "l0",
        "([IILandroid/os/Bundle;)V",
        "y0",
        "(ILandroid/os/Bundle;)V",
        "z0",
        "G0",
        "extra",
        "",
        "k0",
        "(Ljava/lang/String;Landroid/content/Intent;)Z",
        "I",
        "a",
        "b",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final I:Lcom/adguard/android/ui/activity/MainActivity$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/activity/MainActivity$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/MainActivity$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/activity/MainActivity;->I:Lcom/adguard/android/ui/activity/MainActivity$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 10

    .line 1
    sget v1, Le/i;->d:I

    .line 2
    .line 3
    sget v2, Le/f;->P6:I

    .line 4
    .line 5
    sget v3, Le/g;->e:I

    .line 6
    .line 7
    sget v4, Le/f;->Q6:I

    .line 8
    .line 9
    sget v5, Le/f;->x1:I

    .line 10
    .line 11
    sget v0, Le/f;->w1:I

    .line 12
    .line 13
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v6

    .line 17
    sget v7, Le/h;->n:I

    .line 18
    .line 19
    sget v0, Le/f;->s5:I

    .line 20
    .line 21
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 26
    .line 27
    .line 28
    move-result-object v8

    .line 29
    sget v0, Le/f;->s5:I

    .line 30
    .line 31
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 36
    .line 37
    .line 38
    move-result-object v9

    .line 39
    move-object v0, p0

    .line 40
    invoke-direct/range {v0 .. v9}, LZ4/d;-><init>(IIIIILjava/lang/Integer;ILjava/util/Set;Ljava/util/Set;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public static synthetic B0(Lcom/adguard/android/ui/activity/MainActivity;IILandroid/os/Bundle;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/activity/MainActivity;->A0(IILandroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final A0(IILandroid/os/Bundle;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroidx/navigation/NavController;->navigate(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    new-instance v0, Landroidx/navigation/NavOptions$Builder;

    .line 17
    .line 18
    invoke-direct {v0}, Landroidx/navigation/NavOptions$Builder;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v4, 0x4

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v2, 0x1

    .line 24
    const/4 v3, 0x0

    .line 25
    move v1, p2

    .line 26
    invoke-static/range {v0 .. v5}, Landroidx/navigation/NavOptions$Builder;->setPopUpTo$default(Landroidx/navigation/NavOptions$Builder;IZZILjava/lang/Object;)Landroidx/navigation/NavOptions$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Landroidx/navigation/NavOptions$Builder;->build()Landroidx/navigation/NavOptions;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1, p2, p3, v0}, Landroidx/navigation/NavController;->navigate(ILandroid/os/Bundle;Landroidx/navigation/NavOptions;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public final C0()V
    .locals 5

    .line 1
    sget v0, Le/f;->j5:I

    .line 2
    .line 3
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Landroidx/navigation/NavController;->getCurrentDestination()Landroidx/navigation/NavDestination;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Landroidx/navigation/NavDestination;->getId()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-ne v1, v0, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    sget v1, Le/f;->k5:I

    .line 23
    .line 24
    new-instance v2, Landroid/os/Bundle;

    .line 25
    .line 26
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v3, "navigate to private browser settings"

    .line 30
    .line 31
    const/4 v4, 0x1

    .line 32
    invoke-virtual {v2, v3, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 33
    .line 34
    .line 35
    sget-object v3, Le7/E;->a:Le7/E;

    .line 36
    .line 37
    invoke-virtual {p0, v1, v0, v2}, Lcom/adguard/android/ui/activity/MainActivity;->A0(IILandroid/os/Bundle;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final D0()V
    .locals 9

    .line 1
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 2
    .line 3
    const/16 v7, 0x3c

    .line 4
    .line 5
    const/4 v8, 0x0

    .line 6
    const-class v2, Lcom/adguard/android/ui/activity/PromoActivity;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    move-object v1, p0

    .line 13
    invoke-static/range {v0 .. v8}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final E0(Landroid/content/Intent;)V
    .locals 4

    .line 1
    const-string v0, "search query"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/adguard/android/ui/activity/MainActivity;->i0(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const-string v2, "navigate strategy"

    .line 11
    .line 12
    invoke-virtual {p0, p1, v2}, Lcom/adguard/android/ui/activity/MainActivity;->h0(Landroid/content/Intent;Ljava/lang/String;)Ljava/io/Serializable;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    sget-object p1, Lcom/adguard/android/ui/activity/MainActivity$b;->Nested:Lcom/adguard/android/ui/activity/MainActivity$b;

    .line 19
    .line 20
    :cond_1
    sget v2, Le/f;->r5:I

    .line 21
    .line 22
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-eqz v3, :cond_2

    .line 27
    .line 28
    invoke-virtual {v3}, Landroidx/navigation/NavController;->getCurrentDestination()Landroidx/navigation/NavDestination;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    if-eqz v3, :cond_2

    .line 33
    .line 34
    invoke-virtual {v3}, Landroidx/navigation/NavDestination;->getId()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-ne v3, v2, :cond_2

    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    new-instance v3, Landroid/os/Bundle;

    .line 42
    .line 43
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    sget-object v0, Lcom/adguard/android/ui/activity/MainActivity$b;->Nested:Lcom/adguard/android/ui/activity/MainActivity$b;

    .line 50
    .line 51
    if-ne p1, v0, :cond_3

    .line 52
    .line 53
    sget p1, Le/f;->q5:I

    .line 54
    .line 55
    invoke-virtual {p0, p1, v2, v3}, Lcom/adguard/android/ui/activity/MainActivity;->A0(IILandroid/os/Bundle;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    sget-object v0, Lcom/adguard/android/ui/activity/MainActivity$b;->Direct:Lcom/adguard/android/ui/activity/MainActivity$b;

    .line 60
    .line 61
    if-ne p1, v0, :cond_4

    .line 62
    .line 63
    invoke-virtual {p0, v2, v3}, Lcom/adguard/android/ui/activity/MainActivity;->y0(ILandroid/os/Bundle;)V

    .line 64
    .line 65
    .line 66
    :cond_4
    :goto_0
    return-void
.end method

.method public final F0()V
    .locals 3

    .line 1
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 2
    .line 3
    const-class v1, Li/d;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, v2}, Lv3/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Li/d;

    .line 15
    .line 16
    invoke-virtual {v0}, Li/d;->Ab()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getCurrentDestination()Landroidx/navigation/NavDestination;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Landroidx/navigation/NavDestination;->getId()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    sget v1, Le/f;->A5:I

    .line 36
    .line 37
    if-ne v0, v1, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    sget v0, Le/f;->Q4:I

    .line 41
    .line 42
    sget v1, Le/f;->A5:I

    .line 43
    .line 44
    sget-object v2, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 45
    .line 46
    invoke-virtual {p0, v0, v1, v2}, Lcom/adguard/android/ui/activity/MainActivity;->A0(IILandroid/os/Bundle;)V

    .line 47
    .line 48
    .line 49
    :goto_0
    return-void
.end method

.method public final G0()V
    .locals 7

    .line 1
    sget-object v4, Lcom/adguard/android/ui/activity/MainActivity$c;->e:Lcom/adguard/android/ui/activity/MainActivity$c;

    .line 2
    .line 3
    const/4 v5, 0x4

    .line 4
    const/4 v6, 0x0

    .line 5
    const-string v1, "Youtube player disabled"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    move-object v0, p0

    .line 10
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final g0(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Integer;
    .locals 4

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p1, p2, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/4 v3, 0x0

    .line 15
    if-eq v2, v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v1, v3

    .line 19
    :goto_0
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    move-object v3, v1

    .line 25
    :cond_1
    return-object v3
.end method

.method public final h0(Landroid/content/Intent;Ljava/lang/String;)Ljava/io/Serializable;
    .locals 1

    .line 1
    invoke-virtual {p1, p2}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return-object v0
.end method

.method public final i0(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p1, p2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return-object v0
.end method

.method public final j0(Landroid/content/Intent;)V
    .locals 1

    .line 1
    const-string v0, "navigate to dns servers"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/MainActivity;->s0()V

    .line 10
    .line 11
    .line 12
    goto/16 :goto_0

    .line 13
    .line 14
    :cond_0
    const-string v0, "navigate to updates fragment"

    .line 15
    .line 16
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/MainActivity;->F0()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_0

    .line 26
    .line 27
    :cond_1
    const-string v0, "navigate to custom filter group"

    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/MainActivity;->t0()V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_0

    .line 39
    .line 40
    :cond_2
    const-string v0, "navigate to apps management"

    .line 41
    .line 42
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/MainActivity;->q0()V

    .line 49
    .line 50
    .line 51
    goto/16 :goto_0

    .line 52
    .line 53
    :cond_3
    const-string v0, "navigate to apps operating through proxy"

    .line 54
    .line 55
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_4

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/MainActivity;->r0()V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_0

    .line 65
    .line 66
    :cond_4
    const-string v0, "navigate to apply settings fragment"

    .line 67
    .line 68
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_5

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/MainActivity;->o0()V

    .line 75
    .line 76
    .line 77
    goto/16 :goto_0

    .line 78
    .line 79
    :cond_5
    const-string v0, "navigate to recent activity with search query"

    .line 80
    .line 81
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_6

    .line 86
    .line 87
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->E0(Landroid/content/Intent;)V

    .line 88
    .line 89
    .line 90
    goto/16 :goto_0

    .line 91
    .line 92
    :cond_6
    const-string v0, "navigate to firewall quick actions"

    .line 93
    .line 94
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_7

    .line 99
    .line 100
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->x0(Landroid/content/Intent;)V

    .line 101
    .line 102
    .line 103
    goto/16 :goto_0

    .line 104
    .line 105
    :cond_7
    const-string v0, "navigate to statistics for app"

    .line 106
    .line 107
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_8

    .line 112
    .line 113
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->n0(Landroid/content/Intent;)V

    .line 114
    .line 115
    .line 116
    goto/16 :goto_0

    .line 117
    .line 118
    :cond_8
    const-string v0, "navigate to apps management for app"

    .line 119
    .line 120
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_9

    .line 125
    .line 126
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->p0(Landroid/content/Intent;)V

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_9
    const-string v0, "navigate to custom firewall rules for app"

    .line 131
    .line 132
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_a

    .line 137
    .line 138
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->u0(Landroid/content/Intent;)V

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_a
    const-string v0, "navigate to statistics for domain"

    .line 143
    .line 144
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-eqz v0, :cond_b

    .line 149
    .line 150
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->v0(Landroid/content/Intent;)V

    .line 151
    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_b
    const-string v0, "navigate to private browser settings"

    .line 155
    .line 156
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-eqz v0, :cond_c

    .line 161
    .line 162
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/MainActivity;->C0()V

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_c
    const-string v0, "navigate to about license"

    .line 167
    .line 168
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-eqz v0, :cond_d

    .line 173
    .line 174
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/MainActivity;->m0()V

    .line 175
    .line 176
    .line 177
    goto :goto_0

    .line 178
    :cond_d
    const-string v0, "navigate to promo activity"

    .line 179
    .line 180
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    if-eqz v0, :cond_e

    .line 185
    .line 186
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/MainActivity;->D0()V

    .line 187
    .line 188
    .line 189
    goto :goto_0

    .line 190
    :cond_e
    const-string v0, "navigate to extensions"

    .line 191
    .line 192
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-eqz v0, :cond_f

    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/MainActivity;->w0()V

    .line 199
    .line 200
    .line 201
    goto :goto_0

    .line 202
    :cond_f
    const-string v0, "navigate to import settings by link"

    .line 203
    .line 204
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    if-eqz v0, :cond_10

    .line 209
    .line 210
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/MainActivity;->z0()V

    .line 211
    .line 212
    .line 213
    goto :goto_0

    .line 214
    :cond_10
    const-string v0, "open disabled youtube player dialog"

    .line 215
    .line 216
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->k0(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 217
    .line 218
    .line 219
    move-result p1

    .line 220
    if-eqz p1, :cond_11

    .line 221
    .line 222
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/MainActivity;->G0()V

    .line 223
    .line 224
    .line 225
    :cond_11
    :goto_0
    return-void
.end method

.method public final k0(Ljava/lang/String;Landroid/content/Intent;)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p2, p1, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    invoke-virtual {p2, p1}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return v0
.end method

.method public final l0([IILandroid/os/Bundle;)V
    .locals 6
    .param p1    # [I
        .annotation build Landroidx/annotation/IdRes;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/IdRes;
        .end annotation
    .end param

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_1

    .line 4
    .line 5
    aget v2, p1, v1

    .line 6
    .line 7
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    invoke-virtual {v3, v2}, Landroidx/navigation/NavController;->navigate(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    new-instance v0, Landroidx/navigation/NavOptions$Builder;

    .line 26
    .line 27
    invoke-direct {v0}, Landroidx/navigation/NavOptions$Builder;-><init>()V

    .line 28
    .line 29
    .line 30
    const/4 v4, 0x4

    .line 31
    const/4 v5, 0x0

    .line 32
    const/4 v2, 0x1

    .line 33
    const/4 v3, 0x0

    .line 34
    move v1, p2

    .line 35
    invoke-static/range {v0 .. v5}, Landroidx/navigation/NavOptions$Builder;->setPopUpTo$default(Landroidx/navigation/NavOptions$Builder;IZZILjava/lang/Object;)Landroidx/navigation/NavOptions$Builder;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Landroidx/navigation/NavOptions$Builder;->build()Landroidx/navigation/NavOptions;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p1, p2, p3, v0}, Landroidx/navigation/NavController;->navigate(ILandroid/os/Bundle;Landroidx/navigation/NavOptions;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    return-void
.end method

.method public final m0()V
    .locals 8

    .line 1
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getCurrentDestination()Landroidx/navigation/NavDestination;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/navigation/NavDestination;->getId()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sget v1, Le/f;->X4:I

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget v3, Le/f;->f5:I

    .line 23
    .line 24
    sget v4, Le/f;->X4:I

    .line 25
    .line 26
    const/4 v6, 0x4

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    move-object v2, p0

    .line 30
    invoke-static/range {v2 .. v7}, Lcom/adguard/android/ui/activity/MainActivity;->B0(Lcom/adguard/android/ui/activity/MainActivity;IILandroid/os/Bundle;ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public final n0(Landroid/content/Intent;)V
    .locals 4

    .line 1
    const-string v0, "package name"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/adguard/android/ui/activity/MainActivity;->i0(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const-string v1, "navigate strategy"

    .line 11
    .line 12
    invoke-virtual {p0, p1, v1}, Lcom/adguard/android/ui/activity/MainActivity;->h0(Landroid/content/Intent;Ljava/lang/String;)Ljava/io/Serializable;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    sget-object p1, Lcom/adguard/android/ui/activity/MainActivity$b;->Nested:Lcom/adguard/android/ui/activity/MainActivity$b;

    .line 19
    .line 20
    :cond_1
    sget v1, Le/f;->j4:I

    .line 21
    .line 22
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_2

    .line 27
    .line 28
    invoke-virtual {v2}, Landroidx/navigation/NavController;->getCurrentDestination()Landroidx/navigation/NavDestination;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    invoke-virtual {v2}, Landroidx/navigation/NavDestination;->getId()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-ne v2, v1, :cond_2

    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    new-instance v2, Landroid/os/Bundle;

    .line 42
    .line 43
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v3, "package_name"

    .line 47
    .line 48
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    sget-object v0, Lcom/adguard/android/ui/activity/MainActivity$b;->Nested:Lcom/adguard/android/ui/activity/MainActivity$b;

    .line 52
    .line 53
    if-ne p1, v0, :cond_3

    .line 54
    .line 55
    sget p1, Le/f;->q5:I

    .line 56
    .line 57
    invoke-virtual {p0, p1, v1, v2}, Lcom/adguard/android/ui/activity/MainActivity;->A0(IILandroid/os/Bundle;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    sget-object v0, Lcom/adguard/android/ui/activity/MainActivity$b;->Direct:Lcom/adguard/android/ui/activity/MainActivity$b;

    .line 62
    .line 63
    if-ne p1, v0, :cond_4

    .line 64
    .line 65
    invoke-virtual {p0, v1, v2}, Lcom/adguard/android/ui/activity/MainActivity;->y0(ILandroid/os/Bundle;)V

    .line 66
    .line 67
    .line 68
    :cond_4
    :goto_0
    return-void
.end method

.method public final o0()V
    .locals 6

    .line 1
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getCurrentDestination()Landroidx/navigation/NavDestination;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/navigation/NavDestination;->getId()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sget v1, Le/f;->k4:I

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    sget v1, Le/f;->k4:I

    .line 29
    .line 30
    new-instance v2, Landroid/os/Bundle;

    .line 31
    .line 32
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 33
    .line 34
    .line 35
    sget-object v3, Lv3/d;->a:Lv3/d;

    .line 36
    .line 37
    const-class v4, La1/a;

    .line 38
    .line 39
    invoke-static {v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    const/4 v5, 0x0

    .line 44
    invoke-virtual {v3, v4, v5}, Lv3/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, La1/a;

    .line 49
    .line 50
    invoke-interface {v3}, La1/a;->r7()Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    xor-int/lit8 v3, v3, 0x1

    .line 55
    .line 56
    const-string v4, "navigate to onboarding"

    .line 57
    .line 58
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 59
    .line 60
    .line 61
    sget-object v3, Le7/E;->a:Le7/E;

    .line 62
    .line 63
    invoke-virtual {v0, v1, v2}, Landroidx/navigation/NavController;->navigate(ILandroid/os/Bundle;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    :goto_0
    return-void
.end method

.method public final p0(Landroid/content/Intent;)V
    .locals 4

    .line 1
    const-string v0, "uid"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/adguard/android/ui/activity/MainActivity;->g0(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_3

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const-string v2, "navigate strategy"

    .line 14
    .line 15
    invoke-virtual {p0, p1, v2}, Lcom/adguard/android/ui/activity/MainActivity;->h0(Landroid/content/Intent;Ljava/lang/String;)Ljava/io/Serializable;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    sget-object p1, Lcom/adguard/android/ui/activity/MainActivity$b;->Nested:Lcom/adguard/android/ui/activity/MainActivity$b;

    .line 22
    .line 23
    :cond_0
    sget v2, Le/f;->m4:I

    .line 24
    .line 25
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    invoke-virtual {v3}, Landroidx/navigation/NavController;->getCurrentDestination()Landroidx/navigation/NavDestination;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    invoke-virtual {v3}, Landroidx/navigation/NavDestination;->getId()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-ne v3, v2, :cond_1

    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    new-instance v3, Landroid/os/Bundle;

    .line 45
    .line 46
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 50
    .line 51
    .line 52
    sget-object v0, Lcom/adguard/android/ui/activity/MainActivity$b;->Nested:Lcom/adguard/android/ui/activity/MainActivity$b;

    .line 53
    .line 54
    if-ne p1, v0, :cond_2

    .line 55
    .line 56
    sget p1, Le/f;->l4:I

    .line 57
    .line 58
    invoke-virtual {p0, p1, v2, v3}, Lcom/adguard/android/ui/activity/MainActivity;->A0(IILandroid/os/Bundle;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    sget-object v0, Lcom/adguard/android/ui/activity/MainActivity$b;->Direct:Lcom/adguard/android/ui/activity/MainActivity$b;

    .line 63
    .line 64
    if-ne p1, v0, :cond_3

    .line 65
    .line 66
    invoke-virtual {p0, v2, v3}, Lcom/adguard/android/ui/activity/MainActivity;->y0(ILandroid/os/Bundle;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    :goto_0
    return-void
.end method

.method public final q0()V
    .locals 8

    .line 1
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getCurrentDestination()Landroidx/navigation/NavDestination;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/navigation/NavDestination;->getId()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sget v1, Le/f;->l4:I

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget v3, Le/f;->f5:I

    .line 23
    .line 24
    sget v4, Le/f;->l4:I

    .line 25
    .line 26
    const/4 v6, 0x4

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    move-object v2, p0

    .line 30
    invoke-static/range {v2 .. v7}, Lcom/adguard/android/ui/activity/MainActivity;->B0(Lcom/adguard/android/ui/activity/MainActivity;IILandroid/os/Bundle;ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public r(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, LZ4/d;->r(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LZ4/d;->Y()Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Lcom/google/android/material/navigation/NavigationBarView;->setItemIconTintList(Landroid/content/res/ColorStateList;)V

    .line 10
    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->j0(Landroid/content/Intent;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final r0()V
    .locals 8

    .line 1
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getCurrentDestination()Landroidx/navigation/NavDestination;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/navigation/NavDestination;->getId()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sget v1, Le/f;->n4:I

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget v3, Le/f;->f5:I

    .line 23
    .line 24
    sget v4, Le/f;->n4:I

    .line 25
    .line 26
    const/4 v6, 0x4

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    move-object v2, p0

    .line 30
    invoke-static/range {v2 .. v7}, Lcom/adguard/android/ui/activity/MainActivity;->B0(Lcom/adguard/android/ui/activity/MainActivity;IILandroid/os/Bundle;ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public s(Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, LZ4/l;->s(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/MainActivity;->j0(Landroid/content/Intent;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final s0()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getCurrentDestination()Landroidx/navigation/NavDestination;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/navigation/NavDestination;->getId()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sget v1, Le/f;->w4:I

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget v0, Le/f;->k5:I

    .line 23
    .line 24
    sget v1, Le/f;->w4:I

    .line 25
    .line 26
    sget-object v2, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 27
    .line 28
    invoke-virtual {p0, v0, v1, v2}, Lcom/adguard/android/ui/activity/MainActivity;->A0(IILandroid/os/Bundle;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void
.end method

.method public t()V
    .locals 0

    .line 1
    invoke-super {p0}, LT4/d;->t()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final t0()V
    .locals 5

    .line 1
    sget v0, Le/f;->f5:I

    .line 2
    .line 3
    sget v1, Le/f;->J4:I

    .line 4
    .line 5
    new-instance v2, Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v3, Lcom/adguard/android/model/filter/FilterGroup;->Custom:Lcom/adguard/android/model/filter/FilterGroup;

    .line 11
    .line 12
    invoke-virtual {v3}, Lcom/adguard/android/model/filter/FilterGroup;->getCode()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const-string v4, "filter_group"

    .line 17
    .line 18
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 19
    .line 20
    .line 21
    sget-object v3, Le7/E;->a:Le7/E;

    .line 22
    .line 23
    invoke-virtual {p0, v0, v1, v2}, Lcom/adguard/android/ui/activity/MainActivity;->A0(IILandroid/os/Bundle;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final u0(Landroid/content/Intent;)V
    .locals 4

    .line 1
    const-string v0, "uid"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/adguard/android/ui/activity/MainActivity;->g0(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const-string v1, "navigate strategy"

    .line 14
    .line 15
    invoke-virtual {p0, p1, v1}, Lcom/adguard/android/ui/activity/MainActivity;->h0(Landroid/content/Intent;Ljava/lang/String;)Ljava/io/Serializable;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    sget-object p1, Lcom/adguard/android/ui/activity/MainActivity$b;->Nested:Lcom/adguard/android/ui/activity/MainActivity$b;

    .line 22
    .line 23
    :cond_0
    sget v1, Le/f;->O4:I

    .line 24
    .line 25
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {v2}, Landroidx/navigation/NavController;->getCurrentDestination()Landroidx/navigation/NavDestination;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {v2}, Landroidx/navigation/NavDestination;->getId()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-ne v2, v1, :cond_1

    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    new-instance v2, Landroid/os/Bundle;

    .line 45
    .line 46
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v3, "app_uid_key"

    .line 50
    .line 51
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 52
    .line 53
    .line 54
    sget-object v0, Lcom/adguard/android/ui/activity/MainActivity$b;->Nested:Lcom/adguard/android/ui/activity/MainActivity$b;

    .line 55
    .line 56
    if-ne p1, v0, :cond_2

    .line 57
    .line 58
    sget p1, Le/f;->k5:I

    .line 59
    .line 60
    sget v0, Le/f;->L4:I

    .line 61
    .line 62
    sget v3, Le/f;->M4:I

    .line 63
    .line 64
    filled-new-array {p1, v0, v3}, [I

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p0, p1, v1, v2}, Lcom/adguard/android/ui/activity/MainActivity;->l0([IILandroid/os/Bundle;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    sget-object v0, Lcom/adguard/android/ui/activity/MainActivity$b;->Direct:Lcom/adguard/android/ui/activity/MainActivity$b;

    .line 73
    .line 74
    if-ne p1, v0, :cond_3

    .line 75
    .line 76
    invoke-virtual {p0, v1, v2}, Lcom/adguard/android/ui/activity/MainActivity;->y0(ILandroid/os/Bundle;)V

    .line 77
    .line 78
    .line 79
    :cond_3
    :goto_0
    return-void
.end method

.method public v()V
    .locals 0

    .line 1
    invoke-super {p0}, LZ4/d;->v()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final v0(Landroid/content/Intent;)V
    .locals 6

    .line 1
    const-string v0, "domain"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/adguard/android/ui/activity/MainActivity;->i0(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const-string v2, "company name"

    .line 11
    .line 12
    invoke-virtual {p0, p1, v2}, Lcom/adguard/android/ui/activity/MainActivity;->i0(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-nez v3, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    const-string v4, "navigate strategy"

    .line 20
    .line 21
    invoke-virtual {p0, p1, v4}, Lcom/adguard/android/ui/activity/MainActivity;->h0(Landroid/content/Intent;Ljava/lang/String;)Ljava/io/Serializable;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_2

    .line 26
    .line 27
    sget-object p1, Lcom/adguard/android/ui/activity/MainActivity$b;->Nested:Lcom/adguard/android/ui/activity/MainActivity$b;

    .line 28
    .line 29
    :cond_2
    sget v4, Le/f;->x4:I

    .line 30
    .line 31
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    if-eqz v5, :cond_3

    .line 36
    .line 37
    invoke-virtual {v5}, Landroidx/navigation/NavController;->getCurrentDestination()Landroidx/navigation/NavDestination;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    if-eqz v5, :cond_3

    .line 42
    .line 43
    invoke-virtual {v5}, Landroidx/navigation/NavDestination;->getId()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    if-ne v5, v4, :cond_3

    .line 48
    .line 49
    return-void

    .line 50
    :cond_3
    new-instance v5, Landroid/os/Bundle;

    .line 51
    .line 52
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v5, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v5, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sget-object v0, Lcom/adguard/android/ui/activity/MainActivity$b;->Nested:Lcom/adguard/android/ui/activity/MainActivity$b;

    .line 62
    .line 63
    if-ne p1, v0, :cond_4

    .line 64
    .line 65
    sget p1, Le/f;->q5:I

    .line 66
    .line 67
    invoke-virtual {p0, p1, v4, v5}, Lcom/adguard/android/ui/activity/MainActivity;->A0(IILandroid/os/Bundle;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_4
    sget-object v0, Lcom/adguard/android/ui/activity/MainActivity$b;->Direct:Lcom/adguard/android/ui/activity/MainActivity$b;

    .line 72
    .line 73
    if-ne p1, v0, :cond_5

    .line 74
    .line 75
    invoke-virtual {p0, v4, v5}, Lcom/adguard/android/ui/activity/MainActivity;->y0(ILandroid/os/Bundle;)V

    .line 76
    .line 77
    .line 78
    :cond_5
    :goto_0
    return-void
.end method

.method public final w0()V
    .locals 8

    .line 1
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getCurrentDestination()Landroidx/navigation/NavDestination;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/navigation/NavDestination;->getId()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sget v1, Le/f;->F4:I

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget v3, Le/f;->f5:I

    .line 23
    .line 24
    sget v4, Le/f;->F4:I

    .line 25
    .line 26
    const/4 v6, 0x4

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    move-object v2, p0

    .line 30
    invoke-static/range {v2 .. v7}, Lcom/adguard/android/ui/activity/MainActivity;->B0(Lcom/adguard/android/ui/activity/MainActivity;IILandroid/os/Bundle;ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public final x0(Landroid/content/Intent;)V
    .locals 2

    .line 1
    const-string v0, "firewall quick actions search query"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/adguard/android/ui/activity/MainActivity;->i0(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Landroid/os/Bundle;

    .line 11
    .line 12
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v1, "search query"

    .line 16
    .line 17
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget p1, Le/f;->k5:I

    .line 21
    .line 22
    sget v1, Le/f;->L4:I

    .line 23
    .line 24
    filled-new-array {p1, v1}, [I

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    sget v1, Le/f;->N4:I

    .line 29
    .line 30
    invoke-virtual {p0, p1, v1, v0}, Lcom/adguard/android/ui/activity/MainActivity;->l0([IILandroid/os/Bundle;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final y0(ILandroid/os/Bundle;)V
    .locals 7
    .param p1    # I
        .annotation build Landroidx/annotation/IdRes;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, Landroidx/navigation/NavOptions$Builder;

    .line 8
    .line 9
    invoke-direct {v1}, Landroidx/navigation/NavOptions$Builder;-><init>()V

    .line 10
    .line 11
    .line 12
    const/4 v5, 0x4

    .line 13
    const/4 v6, 0x0

    .line 14
    const/4 v3, 0x1

    .line 15
    const/4 v4, 0x0

    .line 16
    move v2, p1

    .line 17
    invoke-static/range {v1 .. v6}, Landroidx/navigation/NavOptions$Builder;->setPopUpTo$default(Landroidx/navigation/NavOptions$Builder;IZZILjava/lang/Object;)Landroidx/navigation/NavOptions$Builder;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Landroidx/navigation/NavOptions$Builder;->build()Landroidx/navigation/NavOptions;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, p1, p2, v1}, Landroidx/navigation/NavController;->navigate(ILandroid/os/Bundle;Landroidx/navigation/NavOptions;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final z0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getCurrentDestination()Landroidx/navigation/NavDestination;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/navigation/NavDestination;->getId()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sget v1, Le/f;->W4:I

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    sget v1, Le/f;->W4:I

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroidx/navigation/NavController;->navigate(I)V

    .line 31
    .line 32
    .line 33
    :cond_1
    :goto_0
    return-void
.end method
