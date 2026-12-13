.class public final Lf2/L$e;
.super Ljava/lang/Object;
.source "TabFragment.kt"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf2/L;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf2/L$e$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0008\u0008\u0086\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J1\u0010\u000b\u001a\u00020\n2\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ1\u0010\u000e\u001a\u00020\n2\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000cJ\u0019\u0010\u0010\u001a\u00020\n2\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Lf2/L$e;",
        "Landroid/text/TextWatcher;",
        "<init>",
        "(Lf2/L;)V",
        "",
        "s",
        "",
        "start",
        "count",
        "after",
        "Le7/E;",
        "beforeTextChanged",
        "(Ljava/lang/CharSequence;III)V",
        "before",
        "onTextChanged",
        "Landroid/text/Editable;",
        "afterTextChanged",
        "(Landroid/text/Editable;)V",
        "",
        "e",
        "Ljava/lang/String;",
        "getCurrentText",
        "()Ljava/lang/String;",
        "a",
        "(Ljava/lang/String;)V",
        "currentText",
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
.field public e:Ljava/lang/String;

.field public final synthetic i:Lf2/L;


# direct methods
.method public constructor <init>(Lf2/L;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf2/L$e;->i:Lf2/L;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/L$e;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p1, v0

    .line 10
    :goto_0
    iget-object v1, p0, Lf2/L$e;->i:Lf2/L;

    .line 11
    .line 12
    invoke-static {v1}, Lf2/L;->o0(Lf2/L;)Landroid/widget/TextView;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    iget-object v2, p0, Lf2/L$e;->i:Lf2/L;

    .line 19
    .line 20
    invoke-static {v2, v1, p1}, Lf2/L;->F0(Lf2/L;Landroid/widget/TextView;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object v1, p0, Lf2/L$e;->i:Lf2/L;

    .line 24
    .line 25
    invoke-virtual {v1}, Lf2/l;->F()Lcom/adguard/android/ui/view/ConstructIEII;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    invoke-virtual {v2}, Lcom/adguard/android/ui/view/ConstructIEII;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    move-object v2, v0

    .line 37
    :goto_1
    invoke-static {v1, v2}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->i(Landroidx/fragment/app/Fragment;Landroid/view/View;)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Lf2/L$e;->i:Lf2/L;

    .line 41
    .line 42
    invoke-static {v1}, Lf2/L;->u0(Lf2/L;)LJ5/a;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    invoke-virtual {v1}, LJ5/a;->b()Lu3/c;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Lf2/L$g;

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    move-object v1, v0

    .line 56
    :goto_2
    if-nez v1, :cond_4

    .line 57
    .line 58
    const/4 v1, -0x1

    .line 59
    goto :goto_3

    .line 60
    :cond_4
    sget-object v2, Lf2/L$e$a;->a:[I

    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    aget v1, v2, v1

    .line 67
    .line 68
    :goto_3
    const/4 v2, 0x1

    .line 69
    if-eq v1, v2, :cond_5

    .line 70
    .line 71
    const/4 v2, 0x2

    .line 72
    if-eq v1, v2, :cond_5

    .line 73
    .line 74
    goto :goto_4

    .line 75
    :cond_5
    iget-object v1, p0, Lf2/L$e;->i:Lf2/L;

    .line 76
    .line 77
    invoke-virtual {v1}, Lf2/l;->F()Lcom/adguard/android/ui/view/ConstructIEII;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    if-eqz v1, :cond_6

    .line 82
    .line 83
    iget-object v2, p0, Lf2/L$e;->i:Lf2/L;

    .line 84
    .line 85
    invoke-virtual {v2, v1}, Lf2/l;->L(Lcom/adguard/android/ui/view/ConstructIEII;)V

    .line 86
    .line 87
    .line 88
    :cond_6
    :goto_4
    iget-object v1, p0, Lf2/L$e;->e:Ljava/lang/String;

    .line 89
    .line 90
    if-eqz v1, :cond_7

    .line 91
    .line 92
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-nez v1, :cond_8

    .line 97
    .line 98
    :cond_7
    if-eqz p1, :cond_9

    .line 99
    .line 100
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-nez v1, :cond_8

    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_8
    iput-object p1, p0, Lf2/L$e;->e:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v0, p0, Lf2/L$e;->i:Lf2/L;

    .line 110
    .line 111
    invoke-virtual {v0, p1}, Lf2/L;->x1(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_9
    :goto_5
    iput-object v0, p0, Lf2/L$e;->e:Ljava/lang/String;

    .line 116
    .line 117
    iget-object p1, p0, Lf2/L$e;->i:Lf2/L;

    .line 118
    .line 119
    invoke-virtual {p1}, Lf2/l;->I()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iget-object v0, p0, Lf2/L$e;->i:Lf2/L;

    .line 124
    .line 125
    invoke-virtual {v0}, Lf2/L;->b1()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {p1, v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->S(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    :goto_6
    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    return-void
.end method
