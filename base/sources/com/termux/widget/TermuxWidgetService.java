package com.termux.widget;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import androidx.core.provider.FontProvider$$ExternalSyntheticLambda0;
import com.termux.R;
import com.termux.app.api.SAFAPI;
import java.util.ArrayList;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TermuxWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        return new ListRemoteViewsFactory(getApplicationContext(), intent.getIntExtra("appWidgetId", 0));
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class ListRemoteViewsFactory implements RemoteViewsService.RemoteViewsFactory {
        public final int mAppWidgetId;
        public final Context mContext;
        public final ArrayList shortcutFiles = new ArrayList();

        public ListRemoteViewsFactory(Context context, int i) {
            this.mContext = context;
            this.mAppWidgetId = i;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final int getCount() {
            return this.shortcutFiles.size();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final long getItemId(int i) {
            return i;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final RemoteViews getLoadingView() {
            return null;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final RemoteViews getViewAt(int i) {
            TermuxWidgetShortcutFile termuxWidgetShortcutFile = (TermuxWidgetShortcutFile) this.shortcutFiles.get(i);
            termuxWidgetShortcutFile.getClass();
            RemoteViews remoteViews = new RemoteViews(this.mContext.getPackageName(), R.layout.widget_item);
            remoteViews.setTextViewText(R.id.widget_item, termuxWidgetShortcutFile.mLabel);
            remoteViews.setOnClickFillInIntent(R.id.widget_item_layout, new Intent().putExtra("com.termux.widget.EXTRA_FILE_CLICKED", termuxWidgetShortcutFile.mPath));
            return remoteViews;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final boolean hasStableIds() {
            return true;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onDataSetChanged() {
            Log.v("termux", "termux-widget: onDataSetChanged, widget id: " + this.mAppWidgetId);
            ArrayList arrayList = this.shortcutFiles;
            arrayList.clear();
            SAFAPI.listPaths(new TermuxCreateShortcutActivity$$ExternalSyntheticLambda1(1, this));
            arrayList.sort(Comparator.comparingInt(new TermuxWidgetShortcutFile$$ExternalSyntheticLambda0()).thenComparing(new FontProvider$$ExternalSyntheticLambda0(1)));
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onDestroy() {
            this.shortcutFiles.clear();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onCreate() {
        }
    }
}
