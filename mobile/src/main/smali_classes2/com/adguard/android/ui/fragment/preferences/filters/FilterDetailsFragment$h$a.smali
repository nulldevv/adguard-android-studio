.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h$a;
.super Lkotlin/jvm/internal/r;
.source "FilterDetailsFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;IZLX4/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/o<",
        "LN4/e0$a;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;",
        "LN4/P$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0008\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n\u00a2\u0006\u0004\u0008\u0008\u0010\t"
    }
    d2 = {
        "LN4/e0$a;",
        "LN4/e0;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "<anonymous parameter 1>",
        "Le7/E;",
        "a",
        "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LX4/a;

.field public final synthetic i:Z

.field public final synthetic j:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

.field public final synthetic k:I


# direct methods
.method public constructor <init>(LX4/a;ZLcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h$a;->e:LX4/a;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h$a;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h$a;->j:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 6
    .line 7
    iput p4, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h$a;->k:I

    .line 8
    .line 9
    const/4 p1, 0x3

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V
    .locals 2

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "view"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "<anonymous parameter 1>"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget p1, Le/e;->q2:I

    .line 17
    .line 18
    const/4 p3, 0x2

    .line 19
    const/4 v0, 0x0

    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-static {p2, p1, v1, p3, v0}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h$a;->e:LX4/a;

    .line 25
    .line 26
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setStartIconTintByColorStrategy(LX4/a;)V

    .line 27
    .line 28
    .line 29
    sget p1, Le/l;->X6:I

    .line 30
    .line 31
    sget p3, Le/l;->W6:I

    .line 32
    .line 33
    invoke-virtual {p2, p1, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->v(II)V

    .line 34
    .line 35
    .line 36
    iget-boolean p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h$a;->i:Z

    .line 37
    .line 38
    new-instance p3, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h$a$a;

    .line 39
    .line 40
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h$a;->j:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 41
    .line 42
    iget v1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h$a;->k:I

    .line 43
    .line 44
    invoke-direct {p3, v0, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h$a$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, p1, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h$a;->e:LX4/a;

    .line 51
    .line 52
    invoke-static {p2, p1}, LX4/b;->h(Lp5/m;LX4/a;)V

    .line 53
    .line 54
    .line 55
    sget p1, Le/l;->X6:I

    .line 56
    .line 57
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setSwitchTalkback(I)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h$a;->a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
