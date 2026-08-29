package androidx.emoji2.text;

import androidx.emoji2.text.MetadataRepo;
import androidx.emoji2.text.flatbuffer.MetadataItem;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class EmojiProcessor$ProcessorSm {
    public int mCurrentDepth;
    public MetadataRepo.Node mCurrentNode;
    public MetadataRepo.Node mFlushNode;
    public int mLastCodepoint;
    public final MetadataRepo.Node mRootNode;
    public int mState = 1;

    public EmojiProcessor$ProcessorSm(MetadataRepo.Node node) {
        this.mRootNode = node;
        this.mCurrentNode = node;
    }

    public final void reset() {
        this.mState = 1;
        this.mCurrentNode = this.mRootNode;
        this.mCurrentDepth = 0;
    }

    public final boolean shouldUseEmojiPresentationStyleForSingleCodepoint() {
        MetadataItem metadataItem = this.mCurrentNode.mData.getMetadataItem();
        int i__offset = metadataItem.__offset(6);
        return !(i__offset == 0 || metadataItem.bb.get(i__offset + metadataItem.bb_pos) == 0) || this.mLastCodepoint == 65039;
    }
}
