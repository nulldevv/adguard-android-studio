.class public final LC/b;
.super Ljava/lang/Object;
.source "ExtensionDownloader.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC/b$a;,
        LC/b$b;,
        LC/b$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0018\u0000 \u001d2\u00020\u0001:\u0003\u0014\u000e\u0012B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\r\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0016R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "LC/b;",
        "",
        "Landroid/content/Context;",
        "context",
        "",
        "url",
        "fallbackDomain",
        "Lq4/a;",
        "fsAdapter",
        "LQ3/a;",
        "httpClient",
        "<init>",
        "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lq4/a;LQ3/a;)V",
        "LC/b$c;",
        "b",
        "()LC/b$c;",
        "LQ3/l;",
        "response",
        "c",
        "(LQ3/l;)LC/b$c;",
        "a",
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "getUrl",
        "()Ljava/lang/String;",
        "d",
        "Lq4/a;",
        "e",
        "LQ3/a;",
        "f",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final f:LC/b$a;

.field public static final g:LC3/n;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Lq4/a;

.field public final e:LQ3/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LC/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LC/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LC/b;->f:LC/b$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, LC/b;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LC/b;->g:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lq4/a;LQ3/a;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "url"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "fsAdapter"

    .line 13
    .line 14
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "httpClient"

    .line 18
    .line 19
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, LC/b;->a:Landroid/content/Context;

    .line 26
    .line 27
    iput-object p2, p0, LC/b;->b:Ljava/lang/String;

    .line 28
    .line 29
    iput-object p3, p0, LC/b;->c:Ljava/lang/String;

    .line 30
    .line 31
    iput-object p4, p0, LC/b;->d:Lq4/a;

    .line 32
    .line 33
    iput-object p5, p0, LC/b;->e:LQ3/a;

    .line 34
    .line 35
    return-void
.end method

.method public static final synthetic a(LC/b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LC/b;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final b()LC/b$c;
    .locals 6

    .line 1
    sget-object v0, LC/b;->g:LC3/n;

    .line 2
    .line 3
    iget-object v1, p0, LC/b;->b:Ljava/lang/String;

    .line 4
    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v3, "Download extension from "

    .line 11
    .line 12
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sget-object v1, Lx5/y;->a:Lx5/y;

    .line 26
    .line 27
    iget-object v2, p0, LC/b;->b:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Lx5/y;->h(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/4 v2, 0x0

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    :try_start_0
    iget-object v1, p0, LC/b;->b:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget-object v3, p0, LC/b;->d:Lq4/a;

    .line 43
    .line 44
    invoke-interface {v3, v1}, Ll4/c;->c(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 45
    .line 46
    .line 47
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    :try_start_1
    sget-object v3, LN8/d;->b:Ljava/nio/charset/Charset;

    .line 51
    .line 52
    new-instance v4, Ljava/io/InputStreamReader;

    .line 53
    .line 54
    invoke-direct {v4, v1, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    .line 56
    .line 57
    :try_start_2
    invoke-static {v4}, Lq7/o;->f(Ljava/io/Reader;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 61
    :try_start_3
    invoke-static {v4, v2}, Lq7/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 62
    .line 63
    .line 64
    :try_start_4
    invoke-static {v1, v2}, Lq7/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_4
    .catch Ljava/lang/SecurityException; {:try_start_4 .. :try_end_4} :catch_0

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :catch_0
    move-exception v0

    .line 69
    goto :goto_3

    .line 70
    :catchall_0
    move-exception v0

    .line 71
    goto :goto_0

    .line 72
    :catchall_1
    move-exception v0

    .line 73
    :try_start_5
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 74
    :catchall_2
    move-exception v3

    .line 75
    :try_start_6
    invoke-static {v4, v0}, Lq7/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    throw v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 79
    :goto_0
    :try_start_7
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 80
    :catchall_3
    move-exception v3

    .line 81
    :try_start_8
    invoke-static {v1, v0}, Lq7/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    throw v3

    .line 85
    :cond_0
    move-object v3, v2

    .line 86
    :goto_1
    if-nez v3, :cond_1

    .line 87
    .line 88
    iget-object v1, p0, LC/b;->b:Ljava/lang/String;

    .line 89
    .line 90
    new-instance v3, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 93
    .line 94
    .line 95
    const-string v4, "File with extension not found by uri "

    .line 96
    .line 97
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-interface {v0, v1}, LC3/n;->warn(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    new-instance v0, LC/b$c;

    .line 111
    .line 112
    sget-object v1, LC/b$b;->LocalFileNotFound:LC/b$b;

    .line 113
    .line 114
    iget-object v3, p0, LC/b;->b:Ljava/lang/String;

    .line 115
    .line 116
    invoke-direct {v0, v2, v1, v3}, LC/b$c;-><init>(Ljava/lang/String;LC/b$b;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_1
    new-instance v0, LC/b$c;

    .line 121
    .line 122
    sget-object v1, LC/b$b;->AllOkay:LC/b$b;

    .line 123
    .line 124
    iget-object v4, p0, LC/b;->b:Ljava/lang/String;

    .line 125
    .line 126
    invoke-direct {v0, v3, v1, v4}, LC/b$c;-><init>(Ljava/lang/String;LC/b$b;Ljava/lang/String;)V
    :try_end_8
    .catch Ljava/lang/SecurityException; {:try_start_8 .. :try_end_8} :catch_0

    .line 127
    .line 128
    .line 129
    :goto_2
    return-object v0

    .line 130
    :goto_3
    sget-object v1, LC/b;->g:LC3/n;

    .line 131
    .line 132
    iget-object v3, p0, LC/b;->b:Ljava/lang/String;

    .line 133
    .line 134
    new-instance v4, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 137
    .line 138
    .line 139
    const-string v5, "The error occurred while opening input stream by url "

    .line 140
    .line 141
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    invoke-interface {v1, v3, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 152
    .line 153
    .line 154
    new-instance v0, LC/b$c;

    .line 155
    .line 156
    sget-object v1, LC/b$b;->LocalFileNotAllowedToOpen:LC/b$b;

    .line 157
    .line 158
    iget-object v3, p0, LC/b;->b:Ljava/lang/String;

    .line 159
    .line 160
    invoke-direct {v0, v2, v1, v3}, LC/b$c;-><init>(Ljava/lang/String;LC/b$b;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    return-object v0

    .line 164
    :cond_2
    iget-object v1, p0, LC/b;->e:LQ3/a;

    .line 165
    .line 166
    iget-object v3, p0, LC/b;->b:Ljava/lang/String;

    .line 167
    .line 168
    new-instance v4, LC/b$d;

    .line 169
    .line 170
    invoke-direct {v4, p0}, LC/b$d;-><init>(LC/b;)V

    .line 171
    .line 172
    .line 173
    invoke-interface {v1, v3, v4}, LQ3/a;->d(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LQ3/l;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {v1}, LQ3/l;->b()Ljava/lang/Exception;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    new-instance v4, LC/b$e;

    .line 182
    .line 183
    invoke-direct {v4, v1}, LC/b$e;-><init>(LQ3/l;)V

    .line 184
    .line 185
    .line 186
    invoke-interface {v0, v3, v4}, LC3/n;->g(Ljava/lang/Throwable;Lt7/a;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1}, LQ3/l;->b()Ljava/lang/Exception;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    instance-of v3, v0, LQ3/r;

    .line 194
    .line 195
    if-eqz v3, :cond_3

    .line 196
    .line 197
    new-instance v0, LC/b$c;

    .line 198
    .line 199
    sget-object v1, LC/b$b;->DownloadedFileTooLarge:LC/b$b;

    .line 200
    .line 201
    iget-object v3, p0, LC/b;->b:Ljava/lang/String;

    .line 202
    .line 203
    invoke-direct {v0, v2, v1, v3}, LC/b$c;-><init>(Ljava/lang/String;LC/b$b;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    goto :goto_4

    .line 207
    :cond_3
    if-nez v0, :cond_4

    .line 208
    .line 209
    invoke-virtual {p0, v1}, LC/b;->c(LQ3/l;)LC/b$c;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    goto :goto_4

    .line 214
    :cond_4
    new-instance v0, LC/b$c;

    .line 215
    .line 216
    sget-object v1, LC/b$b;->FileNotDownloaded:LC/b$b;

    .line 217
    .line 218
    iget-object v3, p0, LC/b;->b:Ljava/lang/String;

    .line 219
    .line 220
    invoke-direct {v0, v2, v1, v3}, LC/b$c;-><init>(Ljava/lang/String;LC/b$b;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    :goto_4
    return-object v0
.end method

.method public final c(LQ3/l;)LC/b$c;
    .locals 4

    .line 1
    invoke-virtual {p1}, LQ3/l;->a()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    sget-object v0, LC/b;->g:LC3/n;

    .line 8
    .line 9
    iget-object v1, p0, LC/b;->b:Ljava/lang/String;

    .line 10
    .line 11
    new-instance v2, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v3, "Extension has not been downloaded by URL "

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sget-object v0, LC/b$b;->FileNotDownloaded:LC/b$b;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget-object v0, LC/b$b;->AllOkay:LC/b$b;

    .line 35
    .line 36
    :goto_0
    new-instance v1, LC/b$c;

    .line 37
    .line 38
    iget-object v2, p0, LC/b;->b:Ljava/lang/String;

    .line 39
    .line 40
    invoke-direct {v1, p1, v0, v2}, LC/b$c;-><init>(Ljava/lang/String;LC/b$b;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-object v1
.end method
