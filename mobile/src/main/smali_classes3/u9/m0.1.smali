.class public final Lu9/m0;
.super Ljava/lang/Object;
.source "Opcode.java"


# static fields
.field public static a:Lu9/Y;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lu9/Y;

    .line 2
    .line 3
    const-string v1, "DNS Opcode"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-direct {v0, v1, v2}, Lu9/Y;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lu9/m0;->a:Lu9/Y;

    .line 10
    .line 11
    const/16 v1, 0xf

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lu9/Y;->g(I)V

    .line 14
    .line 15
    .line 16
    sget-object v0, Lu9/m0;->a:Lu9/Y;

    .line 17
    .line 18
    const-string v1, "RESERVED"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lu9/Y;->i(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v0, Lu9/m0;->a:Lu9/Y;

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-virtual {v0, v1}, Lu9/Y;->h(Z)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Lu9/m0;->a:Lu9/Y;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const-string v4, "QUERY"

    .line 33
    .line 34
    invoke-virtual {v0, v3, v4}, Lu9/Y;->a(ILjava/lang/String;)V

    .line 35
    .line 36
    .line 37
    sget-object v0, Lu9/m0;->a:Lu9/Y;

    .line 38
    .line 39
    const-string v3, "IQUERY"

    .line 40
    .line 41
    invoke-virtual {v0, v1, v3}, Lu9/Y;->a(ILjava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sget-object v0, Lu9/m0;->a:Lu9/Y;

    .line 45
    .line 46
    const-string v1, "STATUS"

    .line 47
    .line 48
    invoke-virtual {v0, v2, v1}, Lu9/Y;->a(ILjava/lang/String;)V

    .line 49
    .line 50
    .line 51
    sget-object v0, Lu9/m0;->a:Lu9/Y;

    .line 52
    .line 53
    const/4 v1, 0x4

    .line 54
    const-string v2, "NOTIFY"

    .line 55
    .line 56
    invoke-virtual {v0, v1, v2}, Lu9/Y;->a(ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sget-object v0, Lu9/m0;->a:Lu9/Y;

    .line 60
    .line 61
    const/4 v1, 0x5

    .line 62
    const-string v2, "UPDATE"

    .line 63
    .line 64
    invoke-virtual {v0, v1, v2}, Lu9/Y;->a(ILjava/lang/String;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public static a(I)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lu9/m0;->a:Lu9/Y;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lu9/Y;->e(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
