/*
 * Slyx compatibility implementation.
 * Stores and restores basic text/message metadata. Media serialization is
 * intentionally omitted until its format can be implemented and tested.
 */
package com.radolyn.ayugram.proprietary;

import com.radolyn.ayugram.database.entities.AyuMessageBase;
import com.radolyn.ayugram.database.entities.EditedMessage;
import com.radolyn.ayugram.messages.AyuSavePreferences;
import org.telegram.tgnet.TLRPC;

public final class AyuMessageUtils {
    private AyuMessageUtils() {}

    public static void map(AyuSavePreferences prefs, AyuMessageBase target) {
        if (prefs == null || target == null || prefs.getMessage() == null) {
            return;
        }
        TLRPC.Message message = prefs.getMessage();
        target.userId = prefs.getUserId();
        target.dialogId = prefs.getDialogId();
        target.topicId = prefs.getTopicId();
        target.messageId = prefs.getMessageId();
        target.entityCreateDate = prefs.getRequestCatchTime();
        target.date = message.date;
        target.editDate = message.edit_date;
        target.flags = message.flags;
        target.views = message.views;
        target.groupedId = message.grouped_id;
        target.text = message.message;
    }

    public static void map(AyuMessageBase source, TLRPC.Message target, int account) {
        if (source == null || target == null) {
            return;
        }
        target.id = source.messageId;
        target.dialog_id = source.dialogId;
        target.date = source.date;
        target.edit_date = source.editDate;
        target.flags = source.flags;
        target.views = source.views;
        target.grouped_id = source.groupedId;
        target.message = source.text == null ? "" : source.text;
    }

    public static void mapMedia(AyuSavePreferences prefs, AyuMessageBase target, boolean copyMedia) {
        // Media payloads require the original proprietary serializer.
    }

    public static void mapMedia(AyuMessageBase source, TLRPC.Message target) {
        // Media payloads require the original proprietary serializer.
    }
}
