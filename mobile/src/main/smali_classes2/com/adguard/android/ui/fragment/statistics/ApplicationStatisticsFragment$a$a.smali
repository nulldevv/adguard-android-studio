.class public final Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;
.super Lkotlin/jvm/internal/r;
.source "ApplicationStatisticsFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;Ljava/lang/String;ILV2/e$a;)V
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;",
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "<anonymous parameter 1>",
        "Le7/E;",
        "b",
        "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:LV2/e$a;

.field public final synthetic l:I


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;Ljava/lang/String;LV2/e$a;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->k:LV2/e$a;

    .line 8
    .line 9
    iput p5, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->l:I

    .line 10
    .line 11
    const/4 p1, 0x3

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->c(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;ILandroid/view/View;)V
    .locals 3

    .line 1
    const-string p2, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p2, Le/f;->l4:I

    .line 7
    .line 8
    filled-new-array {p2}, [I

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    sget v0, Le/f;->m4:I

    .line 13
    .line 14
    new-instance v1, Landroid/os/Bundle;

    .line 15
    .line 16
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v2, "uid"

    .line 20
    .line 21
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 22
    .line 23
    .line 24
    sget-object p1, Le7/E;->a:Le7/E;

    .line 25
    .line 26
    invoke-static {p0, p2, v0, v1}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;->J(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;[IILandroid/os/Bundle;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;LN4/P$b;)V
    .locals 4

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
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;->C(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)Lx5/n;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->i:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p1, p3}, Lx5/n;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, LE5/b;

    .line 29
    .line 30
    const/4 p3, 0x0

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1}, LE5/b;->a()Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move-object p1, p3

    .line 39
    :goto_0
    const/4 v0, 0x0

    .line 40
    const/4 v1, 0x2

    .line 41
    invoke-static {p2, p1, v0, v1, p3}, Lp5/l$a;->b(Lp5/l;Landroid/graphics/drawable/Drawable;ZILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->j:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;->setMiddleTitle(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    sget p1, Le/e;->j0:I

    .line 50
    .line 51
    invoke-static {p2, p1, v0, v1, p3}, Lp5/d$a;->a(Lp5/d;IZILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 55
    .line 56
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->k:LV2/e$a;

    .line 57
    .line 58
    invoke-virtual {v2}, LV2/e$a;->e()Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->k:LV2/e$a;

    .line 63
    .line 64
    invoke-virtual {v3}, LV2/e$a;->a()Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    invoke-static {p1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;->x(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;ZZ)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    invoke-static {p2, p1, v0, v1, p3}, Lp5/g$a;->a(Lp5/g;IZILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 76
    .line 77
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->k:LV2/e$a;

    .line 78
    .line 79
    invoke-virtual {v2}, LV2/e$a;->e()Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->k:LV2/e$a;

    .line 84
    .line 85
    invoke-virtual {v3}, LV2/e$a;->d()Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    invoke-static {p1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;->z(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;ZZ)I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    invoke-static {p2, p1, v0, v1, p3}, Lp5/k$a;->a(Lp5/k;IZILjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 97
    .line 98
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->k:LV2/e$a;

    .line 99
    .line 100
    invoke-virtual {v2}, LV2/e$a;->e()Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    invoke-static {p1, v2}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;->B(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Z)I

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    invoke-static {p2, p1, v0, v1, p3}, Lp5/n$a;->a(Lp5/n;IZILjava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 112
    .line 113
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->k:LV2/e$a;

    .line 114
    .line 115
    invoke-virtual {v2}, LV2/e$a;->e()Z

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->k:LV2/e$a;

    .line 120
    .line 121
    invoke-virtual {v3}, LV2/e$a;->f()Z

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    invoke-static {p1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;->A(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;ZZ)I

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    invoke-static {p2, p1, v0, v1, p3}, Lp5/h$a;->a(Lp5/h;IZILjava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 133
    .line 134
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->k:LV2/e$a;

    .line 135
    .line 136
    invoke-static {p1, v2}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;->y(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;LV2/e$a;)I

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    invoke-static {p2, p1, v0, v1, p3}, Lp5/f$a;->a(Lp5/f;IZILjava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 144
    .line 145
    iget p3, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->l:I

    .line 146
    .line 147
    new-instance v0, Ll2/p;

    .line 148
    .line 149
    invoke-direct {v0, p1, p3}, Ll2/p;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;I)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 153
    .line 154
    .line 155
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;->b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
