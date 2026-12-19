package com.icq.wd.service;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FileInjector.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FileInjector$doInjectFromLocal$5", f = "FileInjector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class FileInjector$doInjectFromLocal$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Ref.BooleanRef $copyOk;
    final /* synthetic */ String $fileName;
    final /* synthetic */ File $sourceFile;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileInjector$doInjectFromLocal$5(Context context, String str, File file, Ref.BooleanRef booleanRef, Continuation<? super FileInjector$doInjectFromLocal$5> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$fileName = str;
        this.$sourceFile = file;
        this.$copyOk = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileInjector$doInjectFromLocal$5(this.$context, this.$fileName, this.$sourceFile, this.$copyOk, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FileInjector$doInjectFromLocal$5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String findSafDocumentId;
        String mimeTypeForName;
        String lastPathSegment;
        Cursor cursor;
        String str;
        long j;
        String string;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Uri safUri = AuthMode.INSTANCE.getSafUri(this.$context);
        if (safUri != null) {
            try {
                ContentResolver contentResolver = this.$context.getContentResolver();
                FileInjector fileInjector = FileInjector.INSTANCE;
                Intrinsics.checkNotNull(contentResolver);
                String str2 = this.$fileName;
                Intrinsics.checkNotNull(str2);
                findSafDocumentId = fileInjector.findSafDocumentId(contentResolver, safUri, str2);
                if (findSafDocumentId != null) {
                    try {
                        DocumentsContract.deleteDocument(contentResolver, DocumentsContract.buildDocumentUriUsingTree(safUri, findSafDocumentId));
                        Logger.INSTANCE.i("SAF已删除旧文件(重置属主): " + this.$fileName);
                    } catch (Exception e) {
                        Logger.INSTANCE.w("SAF删除旧文件失败(将尝试新建): " + e.getMessage());
                    }
                }
                FileInjector fileInjector2 = FileInjector.INSTANCE;
                String str3 = this.$fileName;
                Intrinsics.checkNotNull(str3);
                mimeTypeForName = fileInjector2.mimeTypeForName(str3);
                Uri createDocument = DocumentsContract.createDocument(contentResolver, safUri, mimeTypeForName, this.$fileName);
                if (createDocument == null || (lastPathSegment = createDocument.getLastPathSegment()) == null) {
                    throw new IOException("createDocument 返回 null（旧文件也未删掉？）");
                }
                Uri buildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(safUri, lastPathSegment);
                try {
                    Cursor query = contentResolver.query(buildDocumentUriUsingTree, new String[]{"_display_name"}, null, null, null);
                    if (query != null) {
                        cursor = query;
                        String str4 = this.$fileName;
                        try {
                            Cursor cursor2 = cursor;
                            if (cursor2.moveToFirst() && (string = cursor2.getString(0)) != null && !Intrinsics.areEqual(string, str4)) {
                                throw new IOException("文件名被系统改为: " + string + "（旧文件删除失败）");
                            }
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(cursor, null);
                        } finally {
                        }
                    }
                } catch (IOException e2) {
                    throw e2;
                } catch (Exception unused) {
                }
                OutputStream openOutputStream = contentResolver.openOutputStream(buildDocumentUriUsingTree, "wt");
                if (openOutputStream == null) {
                    throw new IOException("openOutputStream 返回 null");
                }
                cursor = openOutputStream;
                try {
                    OutputStream outputStream = cursor;
                    cursor = new FileInputStream(this.$sourceFile);
                    try {
                        ByteStreamsKt.copyTo$default(cursor, outputStream, 0, 2, null);
                        CloseableKt.closeFinally(cursor, null);
                        CloseableKt.closeFinally(cursor, null);
                        long length = this.$sourceFile.length();
                        long j2 = -1;
                        try {
                            str = findSafDocumentId;
                            j = length;
                            try {
                                Cursor query2 = contentResolver.query(buildDocumentUriUsingTree, new String[]{"_size"}, null, null, null);
                                if (query2 != null) {
                                    cursor = query2;
                                    try {
                                        Cursor cursor3 = cursor;
                                        if (cursor3.moveToFirst() && !cursor3.isNull(0)) {
                                            j2 = cursor3.getLong(0);
                                        }
                                        Unit unit2 = Unit.INSTANCE;
                                        CloseableKt.closeFinally(cursor, null);
                                    } finally {
                                    }
                                }
                            } catch (Exception unused2) {
                            }
                        } catch (Exception unused3) {
                            str = findSafDocumentId;
                            j = length;
                        }
                        long j3 = j2;
                        if (0 <= j3 && j3 < j) {
                            throw new IOException("SAF写入被截断: " + j3 + "/" + j);
                        }
                        Logger.INSTANCE.i("SAF复制成功: " + this.$fileName + " (docId=" + lastPathSegment + ", overwrite=" + (str != null) + ", size=" + j + ")");
                        this.$copyOk.element = true;
                    } finally {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } catch (Exception e3) {
                Logger.INSTANCE.e("SAF复制失败: " + this.$fileName + " - " + e3.getMessage());
            }
        }
        return Unit.INSTANCE;
    }
}
