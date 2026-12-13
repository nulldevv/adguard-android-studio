.class public final Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$b;
.super Lkotlin/jvm/internal/r;
.source "TvDialogLicenseKeyFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;->A()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LH0/d;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LH0/d;",
        "it",
        "Lm6/E;",
        "a",
        "(LH0/d;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(LH0/d;)V
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;->v(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)LF4/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    sget-object v1, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;->Ready:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, LF4/a;->a(Lx2/c;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;->t(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;->m()V

    .line 28
    .line 29
    .line 30
    :cond_1
    instance-of v0, p1, LH0/d$e;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;->s(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    instance-of v0, p1, LH0/d$c;

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;

    .line 45
    .line 46
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;->u(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_7

    .line 51
    .line 52
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;

    .line 53
    .line 54
    sget v1, Le/j;->e4:I

    .line 55
    .line 56
    invoke-static {v0, p1, v1}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;I)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    instance-of v0, p1, LH0/d$a;

    .line 61
    .line 62
    if-eqz v0, :cond_4

    .line 63
    .line 64
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;->u(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-eqz p1, :cond_7

    .line 71
    .line 72
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;

    .line 73
    .line 74
    sget v1, Le/j;->c4:I

    .line 75
    .line 76
    invoke-static {v0, p1, v1}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;I)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_4
    instance-of v0, p1, LH0/d$b;

    .line 81
    .line 82
    if-eqz v0, :cond_5

    .line 83
    .line 84
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;

    .line 85
    .line 86
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;->u(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-eqz p1, :cond_7

    .line 91
    .line 92
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;

    .line 93
    .line 94
    sget v1, Le/j;->d4:I

    .line 95
    .line 96
    invoke-static {v0, p1, v1}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;I)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_5
    instance-of v0, p1, LH0/d$d;

    .line 101
    .line 102
    if-eqz v0, :cond_6

    .line 103
    .line 104
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;

    .line 105
    .line 106
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;->u(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    if-eqz p1, :cond_7

    .line 111
    .line 112
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;

    .line 113
    .line 114
    sget v1, Le/j;->f4:I

    .line 115
    .line 116
    invoke-static {v0, p1, v1}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;I)V

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_6
    instance-of p1, p1, LH0/d$f;

    .line 121
    .line 122
    if-eqz p1, :cond_7

    .line 123
    .line 124
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;

    .line 125
    .line 126
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;->u(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    if-eqz p1, :cond_7

    .line 131
    .line 132
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;

    .line 133
    .line 134
    sget v1, Le/j;->g4:I

    .line 135
    .line 136
    invoke-static {v0, p1, v1}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;I)V

    .line 137
    .line 138
    .line 139
    :cond_7
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LH0/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$b;->a(LH0/d;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
