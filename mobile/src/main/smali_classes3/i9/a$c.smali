.class public final enum Li9/a$c;
.super Ljava/lang/Enum;
.source "Connection.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li9/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Li9/a$c;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Li9/a$c;

.field public static final enum DELETE:Li9/a$c;

.field public static final enum GET:Li9/a$c;

.field public static final enum HEAD:Li9/a$c;

.field public static final enum OPTIONS:Li9/a$c;

.field public static final enum PATCH:Li9/a$c;

.field public static final enum POST:Li9/a$c;

.field public static final enum PUT:Li9/a$c;

.field public static final enum TRACE:Li9/a$c;


# instance fields
.field private final hasBody:Z


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .line 1
    new-instance v0, Li9/a$c;

    .line 2
    .line 3
    const-string v1, "GET"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Li9/a$c;-><init>(Ljava/lang/String;IZ)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Li9/a$c;->GET:Li9/a$c;

    .line 10
    .line 11
    new-instance v1, Li9/a$c;

    .line 12
    .line 13
    const-string v3, "POST"

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    invoke-direct {v1, v3, v4, v4}, Li9/a$c;-><init>(Ljava/lang/String;IZ)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Li9/a$c;->POST:Li9/a$c;

    .line 20
    .line 21
    new-instance v3, Li9/a$c;

    .line 22
    .line 23
    const-string v5, "PUT"

    .line 24
    .line 25
    const/4 v6, 0x2

    .line 26
    invoke-direct {v3, v5, v6, v4}, Li9/a$c;-><init>(Ljava/lang/String;IZ)V

    .line 27
    .line 28
    .line 29
    sput-object v3, Li9/a$c;->PUT:Li9/a$c;

    .line 30
    .line 31
    new-instance v5, Li9/a$c;

    .line 32
    .line 33
    const-string v6, "DELETE"

    .line 34
    .line 35
    const/4 v7, 0x3

    .line 36
    invoke-direct {v5, v6, v7, v2}, Li9/a$c;-><init>(Ljava/lang/String;IZ)V

    .line 37
    .line 38
    .line 39
    sput-object v5, Li9/a$c;->DELETE:Li9/a$c;

    .line 40
    .line 41
    new-instance v6, Li9/a$c;

    .line 42
    .line 43
    const-string v7, "PATCH"

    .line 44
    .line 45
    const/4 v8, 0x4

    .line 46
    invoke-direct {v6, v7, v8, v4}, Li9/a$c;-><init>(Ljava/lang/String;IZ)V

    .line 47
    .line 48
    .line 49
    sput-object v6, Li9/a$c;->PATCH:Li9/a$c;

    .line 50
    .line 51
    new-instance v7, Li9/a$c;

    .line 52
    .line 53
    const-string v4, "HEAD"

    .line 54
    .line 55
    const/4 v8, 0x5

    .line 56
    invoke-direct {v7, v4, v8, v2}, Li9/a$c;-><init>(Ljava/lang/String;IZ)V

    .line 57
    .line 58
    .line 59
    sput-object v7, Li9/a$c;->HEAD:Li9/a$c;

    .line 60
    .line 61
    new-instance v8, Li9/a$c;

    .line 62
    .line 63
    const-string v4, "OPTIONS"

    .line 64
    .line 65
    const/4 v9, 0x6

    .line 66
    invoke-direct {v8, v4, v9, v2}, Li9/a$c;-><init>(Ljava/lang/String;IZ)V

    .line 67
    .line 68
    .line 69
    sput-object v8, Li9/a$c;->OPTIONS:Li9/a$c;

    .line 70
    .line 71
    new-instance v9, Li9/a$c;

    .line 72
    .line 73
    const-string v4, "TRACE"

    .line 74
    .line 75
    const/4 v10, 0x7

    .line 76
    invoke-direct {v9, v4, v10, v2}, Li9/a$c;-><init>(Ljava/lang/String;IZ)V

    .line 77
    .line 78
    .line 79
    sput-object v9, Li9/a$c;->TRACE:Li9/a$c;

    .line 80
    .line 81
    move-object v2, v3

    .line 82
    move-object v3, v5

    .line 83
    move-object v4, v6

    .line 84
    move-object v5, v7

    .line 85
    move-object v6, v8

    .line 86
    move-object v7, v9

    .line 87
    filled-new-array/range {v0 .. v7}, [Li9/a$c;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    sput-object v0, Li9/a$c;->$VALUES:[Li9/a$c;

    .line 92
    .line 93
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, Li9/a$c;->hasBody:Z

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Li9/a$c;
    .locals 1

    .line 1
    const-class v0, Li9/a$c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Li9/a$c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Li9/a$c;
    .locals 1

    .line 1
    sget-object v0, Li9/a$c;->$VALUES:[Li9/a$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Li9/a$c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Li9/a$c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final hasBody()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Li9/a$c;->hasBody:Z

    .line 2
    .line 3
    return v0
.end method
