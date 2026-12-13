.class public Lm9/f;
.super Ljava/lang/Object;
.source "NodeTraversor.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Lm9/e;Ll9/m;)Lm9/e$a;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    move-object v1, p1

    .line 3
    move v2, v0

    .line 4
    :goto_0
    if-eqz v1, :cond_a

    .line 5
    .line 6
    invoke-interface {p0, v1, v2}, Lm9/e;->b(Ll9/m;I)Lm9/e$a;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    sget-object v4, Lm9/e$a;->STOP:Lm9/e$a;

    .line 11
    .line 12
    if-ne v3, v4, :cond_0

    .line 13
    .line 14
    return-object v3

    .line 15
    :cond_0
    sget-object v4, Lm9/e$a;->CONTINUE:Lm9/e$a;

    .line 16
    .line 17
    if-ne v3, v4, :cond_1

    .line 18
    .line 19
    invoke-virtual {v1}, Ll9/m;->i()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-lez v4, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ll9/m;->h(I)Ll9/m;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    :goto_1
    invoke-virtual {v1}, Ll9/m;->t()Ll9/m;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    if-nez v4, :cond_5

    .line 37
    .line 38
    if-lez v2, :cond_5

    .line 39
    .line 40
    sget-object v4, Lm9/e$a;->CONTINUE:Lm9/e$a;

    .line 41
    .line 42
    if-eq v3, v4, :cond_2

    .line 43
    .line 44
    sget-object v5, Lm9/e$a;->SKIP_CHILDREN:Lm9/e$a;

    .line 45
    .line 46
    if-ne v3, v5, :cond_3

    .line 47
    .line 48
    :cond_2
    invoke-interface {p0, v1, v2}, Lm9/e;->a(Ll9/m;I)Lm9/e$a;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    sget-object v5, Lm9/e$a;->STOP:Lm9/e$a;

    .line 53
    .line 54
    if-ne v3, v5, :cond_3

    .line 55
    .line 56
    return-object v3

    .line 57
    :cond_3
    invoke-virtual {v1}, Ll9/m;->C()Ll9/m;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    add-int/lit8 v2, v2, -0x1

    .line 62
    .line 63
    sget-object v6, Lm9/e$a;->REMOVE:Lm9/e$a;

    .line 64
    .line 65
    if-ne v3, v6, :cond_4

    .line 66
    .line 67
    invoke-virtual {v1}, Ll9/m;->F()V

    .line 68
    .line 69
    .line 70
    :cond_4
    move-object v3, v4

    .line 71
    move-object v1, v5

    .line 72
    goto :goto_1

    .line 73
    :cond_5
    sget-object v4, Lm9/e$a;->CONTINUE:Lm9/e$a;

    .line 74
    .line 75
    if-eq v3, v4, :cond_6

    .line 76
    .line 77
    sget-object v4, Lm9/e$a;->SKIP_CHILDREN:Lm9/e$a;

    .line 78
    .line 79
    if-ne v3, v4, :cond_7

    .line 80
    .line 81
    :cond_6
    invoke-interface {p0, v1, v2}, Lm9/e;->a(Ll9/m;I)Lm9/e$a;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    sget-object v4, Lm9/e$a;->STOP:Lm9/e$a;

    .line 86
    .line 87
    if-ne v3, v4, :cond_7

    .line 88
    .line 89
    return-object v3

    .line 90
    :cond_7
    if-ne v1, p1, :cond_8

    .line 91
    .line 92
    return-object v3

    .line 93
    :cond_8
    invoke-virtual {v1}, Ll9/m;->t()Ll9/m;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    sget-object v5, Lm9/e$a;->REMOVE:Lm9/e$a;

    .line 98
    .line 99
    if-ne v3, v5, :cond_9

    .line 100
    .line 101
    invoke-virtual {v1}, Ll9/m;->F()V

    .line 102
    .line 103
    .line 104
    :cond_9
    move-object v1, v4

    .line 105
    goto :goto_0

    .line 106
    :cond_a
    sget-object p0, Lm9/e$a;->CONTINUE:Lm9/e$a;

    .line 107
    .line 108
    return-object p0
.end method

.method public static b(Lm9/g;Ll9/m;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    move-object v1, p1

    .line 3
    move v2, v0

    .line 4
    :goto_0
    if-eqz v1, :cond_3

    .line 5
    .line 6
    invoke-interface {p0, v1, v2}, Lm9/g;->b(Ll9/m;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v1}, Ll9/m;->i()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-lez v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ll9/m;->h(I)Ll9/m;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    :goto_1
    invoke-virtual {v1}, Ll9/m;->t()Ll9/m;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-nez v3, :cond_1

    .line 27
    .line 28
    if-lez v2, :cond_1

    .line 29
    .line 30
    invoke-interface {p0, v1, v2}, Lm9/g;->a(Ll9/m;I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ll9/m;->C()Ll9/m;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    add-int/lit8 v2, v2, -0x1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-interface {p0, v1, v2}, Lm9/g;->a(Ll9/m;I)V

    .line 41
    .line 42
    .line 43
    if-ne v1, p1, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    invoke-virtual {v1}, Ll9/m;->t()Ll9/m;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    goto :goto_0

    .line 51
    :cond_3
    :goto_2
    return-void
.end method
