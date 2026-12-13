.class public final Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;
.super Lkotlin/jvm/internal/r;
.source "CollapsingViewOrchestrator.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/util/Map;Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Ljava/lang/Double;",
        "Ljava/lang/Integer;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "",
        "percentage",
        "",
        "<anonymous parameter 1>",
        "Le7/E;",
        "a",
        "(DI)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(DI)V
    .locals 4

    .line 1
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    .line 2
    .line 3
    cmpg-double p3, v0, p1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    const/4 v1, 0x0

    .line 7
    if-gtz p3, :cond_8

    .line 8
    .line 9
    const-wide v2, 0x3fefae147ae147aeL    # 0.99

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    cmpg-double p3, p1, v2

    .line 15
    .line 16
    if-gtz p3, :cond_8

    .line 17
    .line 18
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getText()Landroid/text/Editable;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object p1, v1

    .line 28
    :goto_0
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 29
    .line 30
    if-eqz p2, :cond_1

    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getText()Landroid/text/Editable;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move-object p2, v1

    .line 38
    :goto_1
    iget-object p3, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 39
    .line 40
    if-eqz p3, :cond_2

    .line 41
    .line 42
    invoke-virtual {p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    if-eqz p3, :cond_2

    .line 47
    .line 48
    invoke-virtual {p3}, Landroid/view/View;->hasFocus()Z

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    if-ne p3, v0, :cond_2

    .line 53
    .line 54
    iget-object p3, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 55
    .line 56
    if-eqz p3, :cond_2

    .line 57
    .line 58
    invoke-virtual {p3}, Landroid/view/View;->requestFocus()Z

    .line 59
    .line 60
    .line 61
    :cond_2
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p3

    .line 65
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    invoke-static {p3, p2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    if-nez p2, :cond_5

    .line 74
    .line 75
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 76
    .line 77
    if-eqz p2, :cond_3

    .line 78
    .line 79
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p3

    .line 83
    invoke-virtual {p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 84
    .line 85
    .line 86
    :cond_3
    sget-object p2, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;

    .line 87
    .line 88
    iget-object p3, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 89
    .line 90
    if-eqz p3, :cond_4

    .line 91
    .line 92
    invoke-virtual {p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getText()Landroid/text/Editable;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    :cond_4
    invoke-virtual {p2, v1, p1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->b(Landroid/text/Editable;Landroid/text/Editable;)V

    .line 97
    .line 98
    .line 99
    :cond_5
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 100
    .line 101
    if-eqz p1, :cond_6

    .line 102
    .line 103
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-nez p1, :cond_6

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_6
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 111
    .line 112
    if-nez p1, :cond_7

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_7
    const/4 p2, 0x0

    .line 116
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 117
    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_8
    const-wide/16 v2, 0x0

    .line 121
    .line 122
    cmpg-double p3, v2, p1

    .line 123
    .line 124
    if-gtz p3, :cond_e

    .line 125
    .line 126
    const-wide v2, 0x3fdf5c28f5c28f5cL    # 0.49

    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    cmpg-double p1, p1, v2

    .line 132
    .line 133
    if-gtz p1, :cond_e

    .line 134
    .line 135
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 136
    .line 137
    const/16 p2, 0x8

    .line 138
    .line 139
    if-eqz p1, :cond_9

    .line 140
    .line 141
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    if-ne p1, p2, :cond_9

    .line 146
    .line 147
    goto :goto_3

    .line 148
    :cond_9
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;

    .line 149
    .line 150
    iget-object p3, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 151
    .line 152
    if-eqz p3, :cond_a

    .line 153
    .line 154
    invoke-virtual {p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getText()Landroid/text/Editable;

    .line 155
    .line 156
    .line 157
    move-result-object p3

    .line 158
    goto :goto_2

    .line 159
    :cond_a
    move-object p3, v1

    .line 160
    :goto_2
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 161
    .line 162
    if-eqz v2, :cond_b

    .line 163
    .line 164
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getText()Landroid/text/Editable;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    :cond_b
    invoke-virtual {p1, p3, v1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->b(Landroid/text/Editable;Landroid/text/Editable;)V

    .line 169
    .line 170
    .line 171
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 172
    .line 173
    if-eqz p1, :cond_c

    .line 174
    .line 175
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    if-eqz p1, :cond_c

    .line 180
    .line 181
    invoke-virtual {p1}, Landroid/view/View;->hasFocus()Z

    .line 182
    .line 183
    .line 184
    move-result p1

    .line 185
    if-ne p1, v0, :cond_c

    .line 186
    .line 187
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 188
    .line 189
    if-eqz p1, :cond_c

    .line 190
    .line 191
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 192
    .line 193
    .line 194
    :cond_c
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 195
    .line 196
    if-nez p1, :cond_d

    .line 197
    .line 198
    goto :goto_3

    .line 199
    :cond_d
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 200
    .line 201
    .line 202
    :cond_e
    :goto_3
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    check-cast p2, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {p0, v0, v1, p1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;->a(DI)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Le7/E;->a:Le7/E;

    .line 17
    .line 18
    return-object p1
.end method
