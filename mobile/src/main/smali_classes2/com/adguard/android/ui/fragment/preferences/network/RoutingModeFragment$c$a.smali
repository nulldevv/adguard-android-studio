.class public final Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a;
.super Lkotlin/jvm/internal/r;
.source "RoutingModeFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;LS2/h$c;ZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/o<",
        "LN4/e0$a;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;",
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "assistant",
        "Le7/E;",
        "a",
        "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LS2/h$c;

.field public final synthetic i:Z

.field public final synthetic j:Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(LS2/h$c;ZLcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a;->e:LS2/h$c;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a;->j:Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a;->k:Z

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
.method public final a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V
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
    const-string p1, "assistant"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a;->e:LS2/h$c;

    .line 17
    .line 18
    invoke-virtual {p1}, LS2/h$c;->b()Lcom/adguard/android/storage/RoutingMode;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    sget-object p3, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a$b;->a:[I

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    aget p1, p3, p1

    .line 29
    .line 30
    const/4 p3, 0x1

    .line 31
    const/4 v0, 0x0

    .line 32
    if-eq p1, p3, :cond_4

    .line 33
    .line 34
    const/4 p3, 0x2

    .line 35
    if-eq p1, p3, :cond_2

    .line 36
    .line 37
    const/4 p3, 0x3

    .line 38
    if-eq p1, p3, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    sget p1, Le/l;->Iy:I

    .line 42
    .line 43
    sget p3, Le/l;->Ly:I

    .line 44
    .line 45
    invoke-virtual {p2, p1, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->t(II)V

    .line 46
    .line 47
    .line 48
    iget-boolean p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a;->k:Z

    .line 49
    .line 50
    if-nez p1, :cond_1

    .line 51
    .line 52
    iget-boolean p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a;->i:Z

    .line 53
    .line 54
    if-nez p1, :cond_1

    .line 55
    .line 56
    sget p1, Le/l;->Jy:I

    .line 57
    .line 58
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->setMiddleNote(I)V

    .line 59
    .line 60
    .line 61
    sget p1, Le/b;->E:I

    .line 62
    .line 63
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->setMiddleNoteColorByAttr(I)V

    .line 64
    .line 65
    .line 66
    sget p1, Le/l;->Iy:I

    .line 67
    .line 68
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->setCompoundButtonTalkback(I)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    sget p1, Le/l;->Ky:I

    .line 73
    .line 74
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->setMiddleNote(I)V

    .line 75
    .line 76
    .line 77
    sget p1, Le/b;->E:I

    .line 78
    .line 79
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->setMiddleNoteColorByAttr(I)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    sget p1, Le/l;->Dy:I

    .line 84
    .line 85
    sget p3, Le/l;->Fy:I

    .line 86
    .line 87
    invoke-virtual {p2, p1, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->t(II)V

    .line 88
    .line 89
    .line 90
    iget-boolean p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a;->i:Z

    .line 91
    .line 92
    if-nez p1, :cond_3

    .line 93
    .line 94
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a;->j:Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;

    .line 95
    .line 96
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    if-eqz p1, :cond_3

    .line 101
    .line 102
    sget p3, Le/l;->Ey:I

    .line 103
    .line 104
    invoke-virtual {p1, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    :cond_3
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->setMiddleNote(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    sget p1, Le/b;->E:I

    .line 112
    .line 113
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->setMiddleNoteColorByAttr(I)V

    .line 114
    .line 115
    .line 116
    sget p1, Le/l;->Dy:I

    .line 117
    .line 118
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->setCompoundButtonTalkback(I)V

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_4
    sget p1, Le/l;->Gy:I

    .line 123
    .line 124
    sget p3, Le/l;->Hy:I

    .line 125
    .line 126
    invoke-virtual {p2, p1, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->t(II)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->setMiddleNote(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    sget p1, Le/l;->Gy:I

    .line 133
    .line 134
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->setCompoundButtonTalkback(I)V

    .line 135
    .line 136
    .line 137
    :goto_0
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a;->e:LS2/h$c;

    .line 138
    .line 139
    invoke-virtual {p1}, LS2/h$c;->a()Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->setEnabled(Z)V

    .line 144
    .line 145
    .line 146
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a;->e:LS2/h$c;

    .line 147
    .line 148
    invoke-virtual {p1}, LS2/h$c;->c()Z

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    new-instance p3, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a$a;

    .line 153
    .line 154
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a;->j:Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;

    .line 155
    .line 156
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a;->e:LS2/h$c;

    .line 157
    .line 158
    invoke-direct {p3, v0, v1}, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;LS2/h$c;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p2, p1, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;->v(ZLkotlin/jvm/functions/Function1;)V

    .line 162
    .line 163
    .line 164
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c$a;->a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
