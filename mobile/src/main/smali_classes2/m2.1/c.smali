.class public final Lm2/c;
.super Ljava/lang/Object;
.source "RequestsStatsSummaryExtensions.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\r\n\u0002\u0008\u0003\u001a1\u0010\u0008\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Landroid/content/Context;",
        "LF5/f;",
        "localization",
        "",
        "blockedAds",
        "blockedTrackers",
        "totalRequests",
        "",
        "a",
        "(Landroid/content/Context;LF5/f;JJJ)Ljava/lang/CharSequence;",
        "base_mobileRelease"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final a(Landroid/content/Context;LF5/f;JJJ)Ljava/lang/CharSequence;
    .locals 11

    .line 1
    move-object v0, p0

    .line 2
    move-object v1, p1

    .line 3
    const-string v2, "<this>"

    .line 4
    .line 5
    invoke-static {p0, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v2, "localization"

    .line 9
    .line 10
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object v2, LZ2/a;->a:LZ2/a;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x2

    .line 17
    invoke-static {v2, p1, v3, v4, v3}, LZ2/a;->b(LZ2/a;LF5/f;LZ2/a$a;ILjava/lang/Object;)Ly5/b;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const/4 v9, 0x2

    .line 22
    const/4 v10, 0x0

    .line 23
    const/4 v8, 0x0

    .line 24
    move-object v5, v1

    .line 25
    move-wide v6, p2

    .line 26
    invoke-static/range {v5 .. v10}, Ly5/b;->b(Ly5/b;JIILjava/lang/Object;)Lx5/w;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-static {v2, p0}, Lg/q;->b(Lx5/w;Landroid/content/Context;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    move-wide v6, p4

    .line 35
    invoke-static/range {v5 .. v10}, Ly5/b;->b(Ly5/b;JIILjava/lang/Object;)Lx5/w;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-static {v3, p0}, Lg/q;->b(Lx5/w;Landroid/content/Context;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    move-wide/from16 v6, p6

    .line 44
    .line 45
    invoke-static/range {v5 .. v10}, Ly5/b;->b(Ly5/b;JIILjava/lang/Object;)Lx5/w;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {v1, p0}, Lg/q;->b(Lx5/w;Landroid/content/Context;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const-string v4, " / "

    .line 54
    .line 55
    sget v5, Le/b;->C:I

    .line 56
    .line 57
    invoke-static {v4, p0, v5}, Lg/o;->c(Ljava/lang/String;Landroid/content/Context;I)Landroid/text/SpannableString;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    new-instance v5, Landroid/text/SpannableStringBuilder;

    .line 62
    .line 63
    invoke-direct {v5}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    sget v6, Le/b;->H:I

    .line 67
    .line 68
    invoke-static {v2, p0, v6}, Lg/o;->c(Ljava/lang/String;Landroid/content/Context;I)Landroid/text/SpannableString;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v5, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {v2, v4}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    sget v5, Le/b;->F:I

    .line 81
    .line 82
    invoke-static {v3, p0, v5}, Lg/o;->c(Ljava/lang/String;Landroid/content/Context;I)Landroid/text/SpannableString;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {v2, v4}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    sget v3, Le/b;->J:I

    .line 95
    .line 96
    invoke-static {v1, p0, v3}, Lg/o;->c(Ljava/lang/String;Landroid/content/Context;I)Landroid/text/SpannableString;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    const-string v1, "append(...)"

    .line 105
    .line 106
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    return-object v0
.end method
