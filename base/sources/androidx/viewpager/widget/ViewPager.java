package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.Choreographer;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.EditText;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.SupportActionModeWrapper;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuWrapperICS;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.appcompat.widget.Toolbar;
import androidx.collection.SimpleArrayMap;
import androidx.collection.internal.Lock;
import androidx.core.graphics.Insets;
import androidx.core.provider.CallbackWrapper$1;
import androidx.core.provider.CallbackWrapper$2;
import androidx.core.provider.FontRequestWorker;
import androidx.core.provider.RequestExecutor$HandlerExecutor;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.dynamicanimation.animation.AnimationHandler;
import androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback;
import androidx.emoji2.text.MetadataRepo;
import androidx.emoji2.text.TypefaceEmojiRasterizer;
import androidx.emoji2.text.TypefaceEmojiSpan;
import androidx.emoji2.text.UnprecomputeTextOnModificationSpannable;
import androidx.emoji2.viewsintegration.EmojiEditableFactory;
import androidx.emoji2.viewsintegration.EmojiTextWatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.tracing.Trace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.termux.app.TermuxActivity;
import com.termux.app.TermuxService;
import com.termux.app.extrakeys.ExtraKeysView;
import com.termux.app.extrakeys.TerminalToolbarViewPager$OnPageChangeListener;
import com.termux.app.extrakeys.TerminalToolbarViewPager$PageAdapter;
import com.termux.terminal.TerminalSession;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    public static final AnonymousClass1 COMPARATOR;
    public static final int[] LAYOUT_ATTRS = {R.attr.layout_gravity};
    public static final AnonymousClass2 sInterpolator;
    public int mActivePointerId;
    public PagerAdapter mAdapter;
    public int mBottomPageBounds;
    public boolean mCalledSuper;
    public int mCloseEnough;
    public int mCurItem;
    public int mDecorChildCount;
    public int mDefaultGutterSize;
    public boolean mDragInGutterEnabled;
    public final Toolbar.AnonymousClass2 mEndScrollRunnable;
    public int mExpectedAdapterCount;
    public boolean mFirstLayout;
    public float mFirstOffset;
    public int mFlingDistance;
    public int mGutterSize;
    public boolean mInLayout;
    public float mInitialMotionX;
    public float mInitialMotionY;
    public boolean mIsBeingDragged;
    public boolean mIsScrollStarted;
    public boolean mIsUnableToDrag;
    public final ArrayList mItems;
    public float mLastMotionX;
    public float mLastMotionY;
    public float mLastOffset;
    public EdgeEffect mLeftEdge;
    public Drawable mMarginDrawable;
    public int mMaximumVelocity;
    public int mMinimumVelocity;
    public PagerObserver mObserver;
    public int mOffscreenPageLimit;
    public OnPageChangeListener mOnPageChangeListener;
    public ArrayList mOnPageChangeListeners;
    public int mPageMargin;
    public boolean mPopulatePending;
    public int mRestoredCurItem;
    public EdgeEffect mRightEdge;
    public int mScrollState;
    public Scroller mScroller;
    public boolean mScrollingCacheEnabled;
    public final ItemInfo mTempItem;
    public final Rect mTempRect;
    public int mTopPageBounds;
    public int mTouchSlop;
    public VelocityTracker mVelocityTracker;

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass1 implements Comparator {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case 0:
                    return ((ItemInfo) obj).position - ((ItemInfo) obj2).position;
                default:
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    float z = ((View) obj).getZ();
                    float z2 = ((View) obj2).getZ();
                    if (z > z2) {
                        return -1;
                    }
                    return z < z2 ? 1 : 0;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass2 implements Interpolator {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            switch (this.$r8$classId) {
            }
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    @Retention(RetentionPolicy.RUNTIME)
    public @interface DecorView {
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class ItemInfo {
        public View object;
        public float offset;
        public int position;
        public boolean scrolling;
        public float widthFactor;
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class LayoutParams extends ViewGroup.LayoutParams {
        public int gravity;
        public boolean isDecor;
        public boolean needsMeasure;
        public float widthFactor;
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public interface OnPageChangeListener {
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class PagerObserver extends DataSetObserver {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        public /* synthetic */ PagerObserver(int i, Object obj) {
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            int i = this.$r8$classId;
            Object obj = this.this$0;
            switch (i) {
                case 0:
                    ((ViewPager) obj).dataSetChanged();
                    break;
                default:
                    ListPopupWindow listPopupWindow = (ListPopupWindow) obj;
                    if (listPopupWindow.mPopup.isShowing()) {
                        listPopupWindow.show();
                    }
                    break;
            }
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            int i = this.$r8$classId;
            Object obj = this.this$0;
            switch (i) {
                case 0:
                    ((ViewPager) obj).dataSetChanged();
                    break;
                default:
                    ((ListPopupWindow) obj).dismiss();
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new AbsSavedState.AnonymousClass2(4);
        public Parcelable adapterState;
        public int position;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? SavedState.class.getClassLoader() : classLoader;
            this.position = parcel.readInt();
            this.adapterState = parcel.readParcelable(classLoader);
        }

        public final String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.position + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.position);
            parcel.writeParcelable(this.adapterState, i);
        }
    }

    static {
        int i = 0;
        COMPARATOR = new AnonymousClass1(i);
        sInterpolator = new AnonymousClass2(i);
    }

    public ViewPager(Context context) {
        super(context);
        this.mItems = new ArrayList();
        this.mTempItem = new ItemInfo();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mDragInGutterEnabled = true;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        this.mEndScrollRunnable = new Toolbar.AnonymousClass2(8, this);
        this.mScrollState = 0;
        initViewPager(context);
    }

    public static boolean canScroll(int i, int i2, int i3, View view, boolean z) {
        int i4;
        if (!(view instanceof ViewGroup)) {
            return z ? false : false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int scrollX = view.getScrollX();
        int scrollY = view.getScrollY();
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            int i5 = i2 + scrollX;
            if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && canScroll(i, i5 - childAt.getLeft(), i4 - childAt.getTop(), childAt, true)) {
                break;
            }
        }
        if (z || !view.canScrollHorizontally(-i)) {
        }
        return true;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.mScrollingCacheEnabled != z) {
            this.mScrollingCacheEnabled = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        ItemInfo itemInfoInfoForChild;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (itemInfoInfoForChild = infoForChild(childAt)) != null && itemInfoInfoForChild.position == this.mCurItem) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    public final ItemInfo addNewItem(int i, int i2) {
        View viewInflate;
        ItemInfo itemInfo = new ItemInfo();
        itemInfo.position = i;
        final TerminalToolbarViewPager$PageAdapter terminalToolbarViewPager$PageAdapter = (TerminalToolbarViewPager$PageAdapter) this.mAdapter;
        TermuxActivity termuxActivity = terminalToolbarViewPager$PageAdapter.mActivity;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(termuxActivity);
        if (i == 0) {
            viewInflate = layoutInflaterFrom.inflate(com.termux.R.layout.view_terminal_toolbar_extra_keys, (ViewGroup) this, false);
            ExtraKeysView extraKeysView = (ExtraKeysView) viewInflate;
            extraKeysView.mExtraKeysViewClient = termuxActivity.mTermuxTerminalExtraKeys;
            extraKeysView.setButtonTextAllCaps(false);
            termuxActivity.mExtraKeysView = extraKeysView;
            extraKeysView.reload(termuxActivity.mTermuxTerminalExtraKeys.mExtraKeysInfo);
        } else {
            viewInflate = layoutInflaterFrom.inflate(com.termux.R.layout.view_terminal_toolbar_text_input, (ViewGroup) this, false);
            final EditText editText = (EditText) viewInflate.findViewById(com.termux.R.id.terminal_toolbar_text_input);
            String str = terminalToolbarViewPager$PageAdapter.mSavedTextInput;
            if (str != null) {
                editText.setText(str);
                terminalToolbarViewPager$PageAdapter.mSavedTextInput = null;
            }
            editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.termux.app.extrakeys.TerminalToolbarViewPager$PageAdapter$$ExternalSyntheticLambda0
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                    TermuxActivity termuxActivity2 = terminalToolbarViewPager$PageAdapter.mActivity;
                    TerminalSession currentSession = termuxActivity2.getCurrentSession();
                    if (currentSession == null) {
                        return true;
                    }
                    boolean zIsRunning = currentSession.isRunning();
                    EditText editText2 = editText;
                    if (zIsRunning) {
                        String string = editText2.getText().toString();
                        if (string.isEmpty()) {
                            string = "\r";
                        }
                        currentSession.write(string);
                    } else {
                        termuxActivity2.mTermuxTerminalSessionActivityClient.removeFinishedSession(currentSession);
                    }
                    editText2.setText("");
                    return true;
                }
            });
        }
        addView(viewInflate);
        itemInfo.object = viewInflate;
        this.mAdapter.getClass();
        itemInfo.widthFactor = 1.0f;
        ArrayList arrayList = this.mItems;
        if (i2 < 0 || i2 >= arrayList.size()) {
            arrayList.add(itemInfo);
            return itemInfo;
        }
        arrayList.add(i2, itemInfo);
        return itemInfo;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList arrayList) {
        ItemInfo itemInfoInfoForChild;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (itemInfoInfoForChild = infoForChild(childAt)) != null && itemInfoInfoForChild.position == this.mCurItem) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateDefaultLayoutParams();
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        boolean z = layoutParams2.isDecor | (view.getClass().getAnnotation(DecorView.class) != null);
        layoutParams2.isDecor = z;
        if (!this.mInLayout) {
            super.addView(view, i, layoutParams);
        } else if (z) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m$1("Cannot add pager decor view during layout");
        } else {
            layoutParams2.needsMeasure = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean arrowScroll(int r8) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.arrowScroll(int):boolean");
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.mAdapter == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.mFirstOffset)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.mLastOffset));
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    public final void completeScroll(boolean z) {
        boolean z2 = this.mScrollState == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.mScroller.getCurrX();
                int currY = this.mScroller.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        pageScrolled(currX);
                    }
                }
            }
        }
        this.mPopulatePending = false;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.mItems;
            if (i >= arrayList.size()) {
                break;
            }
            ItemInfo itemInfo = (ItemInfo) arrayList.get(i);
            if (itemInfo.scrolling) {
                itemInfo.scrolling = false;
                z2 = true;
            }
            i++;
        }
        if (z2) {
            Toolbar.AnonymousClass2 anonymousClass2 = this.mEndScrollRunnable;
            if (!z) {
                anonymousClass2.run();
            } else {
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                postOnAnimation(anonymousClass2);
            }
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.mIsScrollStarted = true;
        if (this.mScroller.isFinished() || !this.mScroller.computeScrollOffset()) {
            completeScroll(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.mScroller.getCurrX();
        int currY = this.mScroller.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!pageScrolled(currX)) {
                this.mScroller.abortAnimation();
                scrollTo(0, currY);
            }
        }
        postInvalidateOnAnimation();
    }

    public final void dataSetChanged() {
        this.mAdapter.getClass();
        this.mExpectedAdapterCount = 2;
        ArrayList arrayList = this.mItems;
        boolean z = arrayList.size() < (this.mOffscreenPageLimit * 2) + 1 && arrayList.size() < 2;
        int i = this.mCurItem;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ItemInfo itemInfo = (ItemInfo) arrayList.get(i2);
            PagerAdapter pagerAdapter = this.mAdapter;
            View view = itemInfo.object;
            pagerAdapter.getClass();
        }
        Collections.sort(arrayList, COMPARATOR);
        if (z) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i3).getLayoutParams();
                if (!layoutParams.isDecor) {
                    layoutParams.widthFactor = 0.0f;
                }
            }
            setCurrentItemInternal(i, 0, false, true);
            requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0065 A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r6) {
        /*
            r5 = this;
            boolean r0 = super.dispatchKeyEvent(r6)
            r1 = 1
            if (r0 != 0) goto L66
            int r0 = r6.getAction()
            r2 = 0
            if (r0 != 0) goto L61
            int r0 = r6.getKeyCode()
            r3 = 21
            r4 = 2
            if (r0 == r3) goto L48
            r3 = 22
            if (r0 == r3) goto L36
            r3 = 61
            if (r0 == r3) goto L20
            goto L61
        L20:
            boolean r0 = r6.hasNoModifiers()
            if (r0 == 0) goto L2b
            boolean r5 = r5.arrowScroll(r4)
            goto L62
        L2b:
            boolean r6 = r6.hasModifiers(r1)
            if (r6 == 0) goto L61
            boolean r5 = r5.arrowScroll(r1)
            goto L62
        L36:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L41
            boolean r5 = r5.pageRight()
            goto L62
        L41:
            r6 = 66
            boolean r5 = r5.arrowScroll(r6)
            goto L62
        L48:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L5a
            int r6 = r5.mCurItem
            if (r6 <= 0) goto L61
            int r6 = r6 - r1
            r5.mPopulatePending = r2
            r5.setCurrentItemInternal(r6, r2, r1, r2)
            r5 = r1
            goto L62
        L5a:
            r6 = 17
            boolean r5 = r5.arrowScroll(r6)
            goto L62
        L61:
            r5 = r2
        L62:
            if (r5 == 0) goto L65
            goto L66
        L65:
            return r2
        L66:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public final void dispatchOnPageSelected(int i) {
        OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
        if (onPageChangeListener != null) {
            TerminalToolbarViewPager$OnPageChangeListener terminalToolbarViewPager$OnPageChangeListener = (TerminalToolbarViewPager$OnPageChangeListener) onPageChangeListener;
            if (i == 0) {
                terminalToolbarViewPager$OnPageChangeListener.mActivity.mTerminalView.requestFocus();
            } else {
                EditText editText = (EditText) terminalToolbarViewPager$OnPageChangeListener.mTerminalToolbarViewPager.findViewById(com.termux.R.id.terminal_toolbar_text_input);
                if (editText != null) {
                    editText.requestFocus();
                }
            }
        }
        ArrayList arrayList = this.mOnPageChangeListeners;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                OnPageChangeListener onPageChangeListener2 = (OnPageChangeListener) this.mOnPageChangeListeners.get(i2);
                if (onPageChangeListener2 != null) {
                    TerminalToolbarViewPager$OnPageChangeListener terminalToolbarViewPager$OnPageChangeListener2 = (TerminalToolbarViewPager$OnPageChangeListener) onPageChangeListener2;
                    if (i == 0) {
                        terminalToolbarViewPager$OnPageChangeListener2.mActivity.mTerminalView.requestFocus();
                    } else {
                        EditText editText2 = (EditText) terminalToolbarViewPager$OnPageChangeListener2.mTerminalToolbarViewPager.findViewById(com.termux.R.id.terminal_toolbar_text_input);
                        if (editText2 != null) {
                            editText2.requestFocus();
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ItemInfo itemInfoInfoForChild;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (itemInfoInfoForChild = infoForChild(childAt)) != null && itemInfoInfoForChild.position == this.mCurItem && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r8) {
        /*
            r7 = this;
            super.draw(r8)
            int r0 = r7.getOverScrollMode()
            r1 = 0
            if (r0 == 0) goto L21
            r2 = 1
            if (r0 != r2) goto L15
            androidx.viewpager.widget.PagerAdapter r0 = r7.mAdapter
            if (r0 == 0) goto L15
            r0.getClass()
            goto L21
        L15:
            android.widget.EdgeEffect r8 = r7.mLeftEdge
            r8.finish()
            android.widget.EdgeEffect r8 = r7.mRightEdge
            r8.finish()
            goto La3
        L21:
            android.widget.EdgeEffect r0 = r7.mLeftEdge
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L60
            int r0 = r8.save()
            int r1 = r7.getHeight()
            int r2 = r7.getPaddingTop()
            int r1 = r1 - r2
            int r2 = r7.getPaddingBottom()
            int r1 = r1 - r2
            int r2 = r7.getWidth()
            r3 = 1132920832(0x43870000, float:270.0)
            r8.rotate(r3)
            int r3 = -r1
            int r4 = r7.getPaddingTop()
            int r4 = r4 + r3
            float r3 = (float) r4
            float r4 = r7.mFirstOffset
            float r5 = (float) r2
            float r4 = r4 * r5
            r8.translate(r3, r4)
            android.widget.EdgeEffect r3 = r7.mLeftEdge
            r3.setSize(r1, r2)
            android.widget.EdgeEffect r1 = r7.mLeftEdge
            boolean r1 = r1.draw(r8)
            r8.restoreToCount(r0)
        L60:
            android.widget.EdgeEffect r0 = r7.mRightEdge
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto La3
            int r0 = r8.save()
            int r2 = r7.getWidth()
            int r3 = r7.getHeight()
            int r4 = r7.getPaddingTop()
            int r3 = r3 - r4
            int r4 = r7.getPaddingBottom()
            int r3 = r3 - r4
            r4 = 1119092736(0x42b40000, float:90.0)
            r8.rotate(r4)
            int r4 = r7.getPaddingTop()
            int r4 = -r4
            float r4 = (float) r4
            float r5 = r7.mLastOffset
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 + r6
            float r5 = -r5
            float r6 = (float) r2
            float r5 = r5 * r6
            r8.translate(r4, r5)
            android.widget.EdgeEffect r4 = r7.mRightEdge
            r4.setSize(r3, r2)
            android.widget.EdgeEffect r2 = r7.mRightEdge
            boolean r2 = r2.draw(r8)
            r1 = r1 | r2
            r8.restoreToCount(r0)
        La3:
            if (r1 == 0) goto La8
            r7.postInvalidateOnAnimation()
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.draw(android.graphics.Canvas):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.mMarginDrawable;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams(-1, -1);
        layoutParams.widthFactor = 0.0f;
        return layoutParams;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        LayoutParams layoutParams = new LayoutParams(context, attributeSet);
        layoutParams.widthFactor = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, LAYOUT_ATTRS);
        layoutParams.gravity = typedArrayObtainStyledAttributes.getInteger(0, 48);
        typedArrayObtainStyledAttributes.recycle();
        return layoutParams;
    }

    public PagerAdapter getAdapter() {
        return this.mAdapter;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        throw null;
    }

    public final Rect getChildRectInPagerCoordinates(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    public int getCurrentItem() {
        return this.mCurItem;
    }

    public int getOffscreenPageLimit() {
        return this.mOffscreenPageLimit;
    }

    public int getPageMargin() {
        return this.mPageMargin;
    }

    public final ItemInfo infoForChild(View view) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.mItems;
            if (i >= arrayList.size()) {
                return null;
            }
            ItemInfo itemInfo = (ItemInfo) arrayList.get(i);
            PagerAdapter pagerAdapter = this.mAdapter;
            View view2 = itemInfo.object;
            ((TerminalToolbarViewPager$PageAdapter) pagerAdapter).getClass();
            if (view == view2) {
                return itemInfo;
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        return r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.viewpager.widget.ViewPager.ItemInfo infoForCurrentScrollPosition() {
        /*
            r13 = this;
            int r0 = r13.getClientWidth()
            r1 = 0
            if (r0 <= 0) goto Lf
            int r2 = r13.getScrollX()
            float r2 = (float) r2
            float r3 = (float) r0
            float r2 = r2 / r3
            goto L10
        Lf:
            r2 = r1
        L10:
            if (r0 <= 0) goto L18
            int r3 = r13.mPageMargin
            float r3 = (float) r3
            float r0 = (float) r0
            float r3 = r3 / r0
            goto L19
        L18:
            r3 = r1
        L19:
            r0 = 0
            r4 = -1
            r5 = 1
            r6 = 0
            r8 = r0
            r9 = r5
            r7 = r6
            r6 = r4
            r4 = r1
        L22:
            java.util.ArrayList r10 = r13.mItems
            int r11 = r10.size()
            if (r8 >= r11) goto L72
            java.lang.Object r11 = r10.get(r8)
            androidx.viewpager.widget.ViewPager$ItemInfo r11 = (androidx.viewpager.widget.ViewPager.ItemInfo) r11
            if (r9 != 0) goto L4c
            int r12 = r11.position
            int r6 = r6 + r5
            if (r12 == r6) goto L4c
            float r1 = r1 + r4
            float r1 = r1 + r3
            androidx.viewpager.widget.ViewPager$ItemInfo r4 = r13.mTempItem
            r4.offset = r1
            r4.position = r6
            androidx.viewpager.widget.PagerAdapter r1 = r13.mAdapter
            r1.getClass()
            r1 = 1065353216(0x3f800000, float:1.0)
            r4.widthFactor = r1
            int r8 = r8 + (-1)
            r6 = r4
            goto L4d
        L4c:
            r6 = r11
        L4d:
            float r1 = r6.offset
            float r4 = r6.widthFactor
            float r4 = r4 + r1
            float r4 = r4 + r3
            if (r9 != 0) goto L59
            int r9 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r9 < 0) goto L72
        L59:
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 < 0) goto L71
            int r4 = r10.size()
            int r4 = r4 - r5
            if (r8 != r4) goto L65
            goto L71
        L65:
            int r4 = r6.position
            float r7 = r6.widthFactor
            int r8 = r8 + 1
            r9 = r6
            r6 = r4
            r4 = r7
            r7 = r9
            r9 = r0
            goto L22
        L71:
            return r6
        L72:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.infoForCurrentScrollPosition():androidx.viewpager.widget.ViewPager$ItemInfo");
    }

    public final ItemInfo infoForPosition(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.mItems;
            if (i2 >= arrayList.size()) {
                return null;
            }
            ItemInfo itemInfo = (ItemInfo) arrayList.get(i2);
            if (itemInfo.position == i) {
                return itemInfo;
            }
            i2++;
        }
    }

    public final void initViewPager(Context context) {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        this.mScroller = new Scroller(context, sInterpolator);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.mMinimumVelocity = (int) (400.0f * f);
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mLeftEdge = new EdgeEffect(context);
        this.mRightEdge = new EdgeEffect(context);
        this.mFlingDistance = (int) (25.0f * f);
        this.mCloseEnough = (int) (2.0f * f);
        this.mDefaultGutterSize = (int) (f * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new MyAccessibilityDelegate(this, 0));
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(this, new AnonymousClass4(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.mEndScrollRunnable);
        Scroller scroller = this.mScroller;
        if (scroller != null && !scroller.isFinished()) {
            this.mScroller.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        ArrayList arrayList;
        int i2;
        super.onDraw(canvas);
        if (this.mPageMargin <= 0 || this.mMarginDrawable == null) {
            return;
        }
        ArrayList arrayList2 = this.mItems;
        if (arrayList2.size() <= 0 || this.mAdapter == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f2 = this.mPageMargin / width;
        int i3 = 0;
        ItemInfo itemInfo = (ItemInfo) arrayList2.get(0);
        float f3 = itemInfo.offset;
        int size = arrayList2.size();
        int i4 = itemInfo.position;
        int i5 = ((ItemInfo) arrayList2.get(size - 1)).position;
        while (i4 < i5) {
            while (true) {
                i = itemInfo.position;
                if (i4 <= i || i3 >= size) {
                    break;
                }
                i3++;
                itemInfo = (ItemInfo) arrayList2.get(i3);
            }
            if (i4 == i) {
                float f4 = itemInfo.offset;
                float f5 = itemInfo.widthFactor;
                f = (f4 + f5) * width;
                f3 = f4 + f5 + f2;
            } else {
                this.mAdapter.getClass();
                f = (f3 + 1.0f) * width;
                f3 = 1.0f + f2 + f3;
            }
            if (this.mPageMargin + f > scrollX) {
                arrayList = arrayList2;
                i2 = scrollX;
                this.mMarginDrawable.setBounds(Math.round(f), this.mTopPageBounds, Math.round(this.mPageMargin + f), this.mBottomPageBounds);
                this.mMarginDrawable.draw(canvas);
            } else {
                arrayList = arrayList2;
                i2 = scrollX;
            }
            if (f > i2 + r3) {
                return;
            }
            i4++;
            arrayList2 = arrayList;
            scrollX = i2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            resetTouch();
            return false;
        }
        if (action != 0) {
            if (this.mIsBeingDragged) {
                return true;
            }
            if (this.mIsUnableToDrag) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.mInitialMotionX = x;
            this.mLastMotionX = x;
            float y = motionEvent.getY();
            this.mInitialMotionY = y;
            this.mLastMotionY = y;
            this.mActivePointerId = motionEvent.getPointerId(0);
            this.mIsUnableToDrag = false;
            this.mIsScrollStarted = true;
            this.mScroller.computeScrollOffset();
            if (this.mScrollState == 2 && Math.abs(this.mScroller.getFinalX() - this.mScroller.getCurrX()) > this.mCloseEnough) {
                this.mScroller.abortAnimation();
                this.mPopulatePending = false;
                populate();
                this.mIsBeingDragged = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                setScrollState(1);
            } else if (Trace.getDistance(this.mLeftEdge) == 0.0f && Trace.getDistance(this.mRightEdge) == 0.0f) {
                completeScroll(false);
                this.mIsBeingDragged = false;
            } else {
                this.mIsBeingDragged = true;
                setScrollState(1);
                if (Trace.getDistance(this.mLeftEdge) != 0.0f) {
                    Trace.onPullDistance(this.mLeftEdge, 0.0f, 1.0f - (this.mLastMotionY / getHeight()));
                }
                if (Trace.getDistance(this.mRightEdge) != 0.0f) {
                    Trace.onPullDistance(this.mRightEdge, 0.0f, this.mLastMotionY / getHeight());
                }
            }
        } else if (action == 2) {
            int i = this.mActivePointerId;
            if (i != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f = x2 - this.mLastMotionX;
                float fAbs = Math.abs(f);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.mInitialMotionY);
                if (f != 0.0f) {
                    float f2 = this.mLastMotionX;
                    if ((this.mDragInGutterEnabled || ((f2 >= this.mGutterSize || f <= 0.0f) && (f2 <= getWidth() - this.mGutterSize || f >= 0.0f))) && canScroll((int) f, (int) x2, (int) y2, this, false)) {
                        this.mLastMotionX = x2;
                        this.mLastMotionY = y2;
                        this.mIsUnableToDrag = true;
                        return false;
                    }
                }
                float f3 = this.mTouchSlop;
                if (fAbs > f3 && fAbs * 0.5f > fAbs2) {
                    this.mIsBeingDragged = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                    float f4 = this.mInitialMotionX;
                    int i2 = this.mTouchSlop;
                    this.mLastMotionX = f > 0.0f ? f4 + i2 : f4 - i2;
                    this.mLastMotionY = y2;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > f3) {
                    this.mIsUnableToDrag = true;
                }
                if (this.mIsBeingDragged && performDrag(x2, y2)) {
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            onSecondaryPointerUp(motionEvent);
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        return this.mIsBeingDragged;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i3;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.mGutterSize = Math.min(measuredWidth / 10, this.mDefaultGutterSize);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) != null && layoutParams2.isDecor) {
                int i6 = layoutParams2.gravity;
                int i7 = i6 & 7;
                int i8 = i6 & 112;
                boolean z2 = i8 == 48 || i8 == 80;
                if (i7 != 3 && i7 != 5) {
                    z = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z2) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) layoutParams2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) layoutParams2).height;
                if (i11 == -2) {
                    i11 = measuredHeight;
                    i5 = i3;
                } else if (i11 == -1) {
                    i11 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.mInLayout = true;
        populate();
        this.mInLayout = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.isDecor)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * layoutParams.widthFactor), 1073741824), iMakeMeasureSpec);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageScrolled() {
        /*
            r12 = this;
            int r0 = r12.mDecorChildCount
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L6c
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = r1
        L1b:
            if (r7 >= r6) goto L6c
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            androidx.viewpager.widget.ViewPager$LayoutParams r9 = (androidx.viewpager.widget.ViewPager.LayoutParams) r9
            boolean r10 = r9.isDecor
            if (r10 != 0) goto L2c
            goto L69
        L2c:
            int r9 = r9.gravity
            r9 = r9 & 7
            if (r9 == r2) goto L50
            r10 = 3
            if (r9 == r10) goto L4a
            r10 = 5
            if (r9 == r10) goto L3a
            r9 = r3
            goto L5d
        L3a:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
        L46:
            r11 = r9
            r9 = r3
            r3 = r11
            goto L5d
        L4a:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L5d
        L50:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
            goto L46
        L5d:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L68
            r8.offsetLeftAndRight(r3)
        L68:
            r3 = r9
        L69:
            int r7 = r7 + 1
            goto L1b
        L6c:
            java.util.ArrayList r0 = r12.mOnPageChangeListeners
            if (r0 == 0) goto L81
            int r0 = r0.size()
        L74:
            if (r1 >= r0) goto L81
            java.util.ArrayList r3 = r12.mOnPageChangeListeners
            java.lang.Object r3 = r3.get(r1)
            androidx.viewpager.widget.ViewPager$OnPageChangeListener r3 = (androidx.viewpager.widget.ViewPager.OnPageChangeListener) r3
            int r1 = r1 + 1
            goto L74
        L81:
            r12.mCalledSuper = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onPageScrolled():void");
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        ItemInfo itemInfoInfoForChild;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (itemInfoInfoForChild = infoForChild(childAt)) != null && itemInfoInfoForChild.position == this.mCurItem && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.mSuperState);
        PagerAdapter pagerAdapter = this.mAdapter;
        int i = savedState.position;
        if (pagerAdapter != null) {
            setCurrentItemInternal(i, 0, false, true);
        } else {
            this.mRestoredCurItem = i;
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.position = this.mCurItem;
        PagerAdapter pagerAdapter = this.mAdapter;
        if (pagerAdapter != null) {
            pagerAdapter.getClass();
            savedState.adapterState = null;
        }
        return savedState;
    }

    public final void onSecondaryPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mActivePointerId) {
            int i = actionIndex == 0 ? 1 : 0;
            this.mLastMotionX = motionEvent.getX(i);
            this.mActivePointerId = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.mPageMargin;
            recomputeScrollPosition(i, i3, i5, i5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00d4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean pageRight() {
        int i;
        if (this.mAdapter == null || (i = this.mCurItem) >= 1) {
            return false;
        }
        this.mPopulatePending = false;
        setCurrentItemInternal(i + 1, 0, true, false);
        return true;
    }

    public final boolean pageScrolled(int i) {
        if (this.mItems.size() == 0) {
            if (!this.mFirstLayout) {
                this.mCalledSuper = false;
                onPageScrolled();
                if (!this.mCalledSuper) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m$1("onPageScrolled did not call superclass implementation");
                    return false;
                }
            }
            return false;
        }
        ItemInfo itemInfoInfoForCurrentScrollPosition = infoForCurrentScrollPosition();
        getClientWidth();
        int i2 = itemInfoInfoForCurrentScrollPosition.position;
        this.mCalledSuper = false;
        onPageScrolled();
        if (this.mCalledSuper) {
            return true;
        }
        DifferentialMotionFlingController$$ExternalSyntheticLambda0.m$1("onPageScrolled did not call superclass implementation");
        return false;
    }

    public final boolean performDrag(float f, float f2) {
        boolean z;
        float f3 = this.mLastMotionX - f;
        this.mLastMotionX = f;
        float height = f2 / getHeight();
        float width = f3 / getWidth();
        float fOnPullDistance = (Trace.getDistance(this.mLeftEdge) != 0.0f ? -Trace.onPullDistance(this.mLeftEdge, -width, 1.0f - height) : Trace.getDistance(this.mRightEdge) != 0.0f ? Trace.onPullDistance(this.mRightEdge, width, height) : 0.0f) * getWidth();
        float f4 = f3 - fOnPullDistance;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = fOnPullDistance != 0.0f;
        if (Math.abs(f4) < 1.0E-4f) {
            return z4;
        }
        float scrollX = getScrollX() + f4;
        float clientWidth = getClientWidth();
        float f5 = this.mFirstOffset * clientWidth;
        float f6 = this.mLastOffset * clientWidth;
        ArrayList arrayList = this.mItems;
        ItemInfo itemInfo = (ItemInfo) arrayList.get(0);
        ItemInfo itemInfo2 = (ItemInfo) arrayList.get(arrayList.size() - 1);
        if (itemInfo.position != 0) {
            f5 = itemInfo.offset * clientWidth;
            z = false;
        } else {
            z = true;
        }
        int i = itemInfo2.position;
        this.mAdapter.getClass();
        if (i != 1) {
            f6 = itemInfo2.offset * clientWidth;
        } else {
            z3 = true;
        }
        if (scrollX < f5) {
            if (z) {
                Trace.onPullDistance(this.mLeftEdge, (f5 - scrollX) / clientWidth, 1.0f - (f2 / getHeight()));
            } else {
                z2 = z4;
            }
            z4 = z2;
            scrollX = f5;
        } else if (scrollX > f6) {
            if (z3) {
                Trace.onPullDistance(this.mRightEdge, (scrollX - f6) / clientWidth, f2 / getHeight());
            } else {
                z2 = z4;
            }
            z4 = z2;
            scrollX = f6;
        }
        int i2 = (int) scrollX;
        this.mLastMotionX = (scrollX - i2) + this.mLastMotionX;
        scrollTo(i2, getScrollY());
        pageScrolled(i2);
        return z4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
    
        r10 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c6 A[PHI: r7 r11 r14
      0x00c6: PHI (r7v15 int) = (r7v14 int), (r7v3 int), (r7v17 int) binds: [B:59:0x00e9, B:56:0x00d5, B:48:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r11v36 int) = (r11v1 int), (r11v35 int), (r11v38 int) binds: [B:59:0x00e9, B:56:0x00d5, B:48:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r14v14 float) = (r14v12 float), (r14v13 float), (r14v3 float) binds: [B:59:0x00e9, B:56:0x00d5, B:48:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014b A[PHI: r3 r13
      0x014b: PHI (r3v21 float) = (r3v19 float), (r3v20 float), (r3v18 float) binds: [B:93:0x0172, B:90:0x015c, B:83:0x0142] A[DONT_GENERATE, DONT_INLINE]
      0x014b: PHI (r13v23 int) = (r13v21 int), (r13v22 int), (r13v20 int) binds: [B:93:0x0172, B:90:0x015c, B:83:0x0142] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void populate(int r19) {
        /*
            Method dump skipped, instruction units count: 865
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.populate(int):void");
    }

    public final void recomputeScrollPosition(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.mItems.isEmpty()) {
            if (!this.mScroller.isFinished()) {
                this.mScroller.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
                return;
            }
        }
        ItemInfo itemInfoInfoForPosition = infoForPosition(this.mCurItem);
        int iMin = (int) ((itemInfoInfoForPosition != null ? Math.min(itemInfoInfoForPosition.offset, this.mLastOffset) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            completeScroll(false);
            scrollTo(iMin, getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.mInLayout) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public final boolean resetTouch() {
        this.mActivePointerId = -1;
        this.mIsBeingDragged = false;
        this.mIsUnableToDrag = false;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
        this.mLeftEdge.onRelease();
        this.mRightEdge.onRelease();
        return (this.mLeftEdge.isFinished() && this.mRightEdge.isFinished()) ? false : true;
    }

    public final void scrollToItem(int i, int i2, boolean z, boolean z2) {
        int scrollX;
        int iAbs;
        ItemInfo itemInfoInfoForPosition = infoForPosition(i);
        int iMax = itemInfoInfoForPosition != null ? (int) (Math.max(this.mFirstOffset, Math.min(itemInfoInfoForPosition.offset, this.mLastOffset)) * getClientWidth()) : 0;
        if (!z) {
            if (z2) {
                dispatchOnPageSelected(i);
            }
            completeScroll(false);
            scrollTo(iMax, 0);
            pageScrolled(iMax);
            return;
        }
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
        } else {
            Scroller scroller = this.mScroller;
            if (scroller == null || scroller.isFinished()) {
                scrollX = getScrollX();
            } else {
                boolean z3 = this.mIsScrollStarted;
                Scroller scroller2 = this.mScroller;
                scrollX = z3 ? scroller2.getCurrX() : scroller2.getStartX();
                this.mScroller.abortAnimation();
                setScrollingCacheEnabled(false);
            }
            int i3 = scrollX;
            int scrollY = getScrollY();
            int i4 = iMax - i3;
            int i5 = 0 - scrollY;
            if (i4 == 0 && i5 == 0) {
                completeScroll(false);
                populate();
                setScrollState(0);
            } else {
                setScrollingCacheEnabled(true);
                setScrollState(2);
                int clientWidth = getClientWidth();
                int i6 = clientWidth / 2;
                float f = clientWidth;
                float f2 = i6;
                float fSin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i4) * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2) + f2;
                int iAbs2 = Math.abs(i2);
                if (iAbs2 > 0) {
                    iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
                } else {
                    this.mAdapter.getClass();
                    iAbs = (int) (((Math.abs(i4) / ((f * 1.0f) + this.mPageMargin)) + 1.0f) * 100.0f);
                }
                int iMin = Math.min(iAbs, 600);
                this.mIsScrollStarted = false;
                this.mScroller.startScroll(i3, scrollY, i4, i5, iMin);
                postInvalidateOnAnimation();
            }
        }
        if (z2) {
            dispatchOnPageSelected(i);
        }
    }

    public void setAdapter(PagerAdapter pagerAdapter) {
        ArrayList arrayList = this.mItems;
        PagerAdapter pagerAdapter2 = this.mAdapter;
        int i = 0;
        if (pagerAdapter2 != null) {
            synchronized (pagerAdapter2) {
            }
            this.mAdapter.getClass();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ItemInfo itemInfo = (ItemInfo) arrayList.get(i2);
                PagerAdapter pagerAdapter3 = this.mAdapter;
                int i3 = itemInfo.position;
                View view = itemInfo.object;
                ((TerminalToolbarViewPager$PageAdapter) pagerAdapter3).getClass();
                removeView(view);
            }
            this.mAdapter.getClass();
            arrayList.clear();
            int i4 = 0;
            while (i4 < getChildCount()) {
                if (!((LayoutParams) getChildAt(i4).getLayoutParams()).isDecor) {
                    removeViewAt(i4);
                    i4--;
                }
                i4++;
            }
            this.mCurItem = 0;
            scrollTo(0, 0);
        }
        this.mAdapter = pagerAdapter;
        this.mExpectedAdapterCount = 0;
        if (pagerAdapter != null) {
            if (this.mObserver == null) {
                this.mObserver = new PagerObserver(i, this);
            }
            synchronized (this.mAdapter) {
            }
            this.mPopulatePending = false;
            boolean z = this.mFirstLayout;
            this.mFirstLayout = true;
            this.mAdapter.getClass();
            this.mExpectedAdapterCount = 2;
            if (this.mRestoredCurItem >= 0) {
                this.mAdapter.getClass();
                setCurrentItemInternal(this.mRestoredCurItem, 0, false, true);
                this.mRestoredCurItem = -1;
            } else if (z) {
                requestLayout();
            } else {
                populate();
            }
        }
    }

    public void setCurrentItem(int i) {
        this.mPopulatePending = false;
        setCurrentItemInternal(i, 0, !this.mFirstLayout, false);
    }

    public final void setCurrentItemInternal(int i, int i2, boolean z, boolean z2) {
        if (this.mAdapter == null) {
            setScrollingCacheEnabled(false);
            return;
        }
        ArrayList arrayList = this.mItems;
        if (!z2 && this.mCurItem == i && arrayList.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i < 0) {
            i = 0;
        } else {
            this.mAdapter.getClass();
            if (i >= 2) {
                this.mAdapter.getClass();
                i = 1;
            }
        }
        int i3 = this.mOffscreenPageLimit;
        int i4 = this.mCurItem;
        if (i > i4 + i3 || i < i4 - i3) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                ((ItemInfo) arrayList.get(i5)).scrolling = true;
            }
        }
        boolean z3 = this.mCurItem != i;
        if (!this.mFirstLayout) {
            populate(i);
            scrollToItem(i, i2, z, z3);
        } else {
            this.mCurItem = i;
            if (z3) {
                dispatchOnPageSelected(i);
            }
            requestLayout();
        }
    }

    public void setDragInGutterEnabled(boolean z) {
        this.mDragInGutterEnabled = z;
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.mOffscreenPageLimit) {
            this.mOffscreenPageLimit = i;
            populate();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        this.mOnPageChangeListener = onPageChangeListener;
    }

    public void setPageMargin(int i) {
        int i2 = this.mPageMargin;
        this.mPageMargin = i;
        int width = getWidth();
        recomputeScrollPosition(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.mMarginDrawable = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i) {
        if (this.mScrollState == i) {
            return;
        }
        this.mScrollState = i;
        ArrayList arrayList = this.mOnPageChangeListeners;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mMarginDrawable;
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class MyAccessibilityDelegate extends AccessibilityDelegateCompat {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ KeyEvent.Callback this$0;

        public MyAccessibilityDelegate(DrawerLayout drawerLayout) {
            this.$r8$classId = 1;
            this.this$0 = drawerLayout;
            new Rect();
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            switch (this.$r8$classId) {
                case 1:
                    DrawerLayout drawerLayout = (DrawerLayout) this.this$0;
                    if (accessibilityEvent.getEventType() != 32) {
                        return this.mOriginalDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
                    }
                    accessibilityEvent.getText();
                    View viewFindVisibleDrawer = drawerLayout.findVisibleDrawer();
                    if (viewFindVisibleDrawer != null) {
                        int drawerViewAbsoluteGravity = drawerLayout.getDrawerViewAbsoluteGravity(viewFindVisibleDrawer);
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        Gravity.getAbsoluteGravity(drawerViewAbsoluteGravity, drawerLayout.getLayoutDirection());
                    }
                    return true;
                default:
                    return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            switch (this.$r8$classId) {
                case 0:
                    ViewPager viewPager = (ViewPager) this.this$0;
                    super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                    accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
                    accessibilityEvent.setScrollable(viewPager.mAdapter != null);
                    if (accessibilityEvent.getEventType() == 4096 && viewPager.mAdapter != null) {
                        accessibilityEvent.setItemCount(2);
                        accessibilityEvent.setFromIndex(viewPager.mCurItem);
                        accessibilityEvent.setToIndex(viewPager.mCurItem);
                        break;
                    }
                    break;
                case 1:
                    super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                    accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
                    break;
                default:
                    super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                    break;
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            int i = this.$r8$classId;
            KeyEvent.Callback callback = this.this$0;
            View.AccessibilityDelegate accessibilityDelegate = this.mOriginalDelegate;
            switch (i) {
                case 0:
                    AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.mInfo;
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    accessibilityNodeInfo.setClassName("androidx.viewpager.widget.ViewPager");
                    ViewPager viewPager = (ViewPager) callback;
                    accessibilityNodeInfo.setScrollable(viewPager.mAdapter != null);
                    if (viewPager.canScrollHorizontally(1)) {
                        accessibilityNodeInfo.addAction(4096);
                    }
                    if (viewPager.canScrollHorizontally(-1)) {
                        accessibilityNodeInfo.addAction(8192);
                    }
                    break;
                case 1:
                    int[] iArr = DrawerLayout.THEME_ATTRS;
                    AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfoCompat.mInfo;
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                    accessibilityNodeInfo2.setClassName("androidx.drawerlayout.widget.DrawerLayout");
                    accessibilityNodeInfo2.setFocusable(false);
                    accessibilityNodeInfo2.setFocused(false);
                    accessibilityNodeInfo2.removeAction((AccessibilityNodeInfo.AccessibilityAction) AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_FOCUS.mAction);
                    accessibilityNodeInfo2.removeAction((AccessibilityNodeInfo.AccessibilityAction) AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLEAR_FOCUS.mAction);
                    break;
                default:
                    AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfoCompat.mInfo;
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                    if (!((BottomSheetDialog) callback).cancelable) {
                        accessibilityNodeInfo3.setDismissable(false);
                    } else {
                        accessibilityNodeInfo3.addAction(1048576);
                        accessibilityNodeInfo3.setDismissable(true);
                    }
                    break;
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            switch (this.$r8$classId) {
                case 1:
                    int[] iArr = DrawerLayout.THEME_ATTRS;
                    return this.mOriginalDelegate.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
                default:
                    return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            int i2 = this.$r8$classId;
            KeyEvent.Callback callback = this.this$0;
            switch (i2) {
                case 0:
                    ViewPager viewPager = (ViewPager) callback;
                    if (!super.performAccessibilityAction(view, i, bundle)) {
                        if (i == 4096) {
                            if (viewPager.canScrollHorizontally(1)) {
                                viewPager.setCurrentItem(viewPager.mCurItem + 1);
                            }
                        } else if (i == 8192 && viewPager.canScrollHorizontally(-1)) {
                            viewPager.setCurrentItem(viewPager.mCurItem - 1);
                        }
                        break;
                    }
                    break;
                case 2:
                    if (i == 1048576) {
                        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) callback;
                        if (bottomSheetDialog.cancelable) {
                            bottomSheetDialog.cancel();
                        }
                    }
                    break;
            }
            return super.performAccessibilityAction(view, i, bundle);
        }

        public /* synthetic */ MyAccessibilityDelegate(KeyEvent.Callback callback, int i) {
            this.$r8$classId = i;
            this.this$0 = callback;
        }
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getDrawable(i));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mItems = new ArrayList();
        this.mTempItem = new ItemInfo();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mDragInGutterEnabled = true;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        this.mEndScrollRunnable = new Toolbar.AnonymousClass2(8, this);
        this.mScrollState = 0;
        initViewPager(context);
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public class AnonymousClass4 implements EmojiProcessor$EmojiProcessCallback, OnApplyWindowInsetsListener {
        public final /* synthetic */ int $r8$classId;
        public Object mTempRect;
        public final Object this$0;

        public AnonymousClass4(EditText editText) {
            this.$r8$classId = 10;
            this.mTempRect = editText;
            EmojiTextWatcher emojiTextWatcher = new EmojiTextWatcher(editText);
            this.this$0 = emojiTextWatcher;
            editText.addTextChangedListener(emojiTextWatcher);
            if (EmojiEditableFactory.sInstance == null) {
                synchronized (EmojiEditableFactory.INSTANCE_LOCK) {
                    try {
                        if (EmojiEditableFactory.sInstance == null) {
                            EmojiEditableFactory emojiEditableFactory = new EmojiEditableFactory();
                            try {
                                EmojiEditableFactory.sWatcherClass = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, EmojiEditableFactory.class.getClassLoader());
                            } catch (Throwable unused) {
                            }
                            EmojiEditableFactory.sInstance = emojiEditableFactory;
                        }
                    } finally {
                    }
                }
            }
            editText.setEditableFactory(EmojiEditableFactory.sInstance);
        }

        public void dispatchOnFragmentActivityCreated(boolean z) {
            Fragment fragment = ((FragmentManagerImpl) this.this$0).mParent;
            if (fragment != null) {
                fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentActivityCreated(true);
            }
            Iterator it = ((CopyOnWriteArrayList) this.mTempRect).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                } else {
                    if (!z) {
                        throw null;
                    }
                    throw null;
                }
            }
        }

        public void dispatchOnFragmentAttached(boolean z) {
            FragmentManagerImpl fragmentManagerImpl = (FragmentManagerImpl) this.this$0;
            fragmentManagerImpl.mHost.getClass();
            Fragment fragment = fragmentManagerImpl.mParent;
            if (fragment != null) {
                fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentAttached(true);
            }
            Iterator it = ((CopyOnWriteArrayList) this.mTempRect).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                } else {
                    if (!z) {
                        throw null;
                    }
                    throw null;
                }
            }
        }

        public void dispatchOnFragmentCreated(boolean z) {
            Fragment fragment = ((FragmentManagerImpl) this.this$0).mParent;
            if (fragment != null) {
                fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentCreated(true);
            }
            Iterator it = ((CopyOnWriteArrayList) this.mTempRect).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                } else {
                    if (!z) {
                        throw null;
                    }
                    throw null;
                }
            }
        }

        public void dispatchOnFragmentDestroyed(boolean z) {
            Fragment fragment = ((FragmentManagerImpl) this.this$0).mParent;
            if (fragment != null) {
                fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentDestroyed(true);
            }
            Iterator it = ((CopyOnWriteArrayList) this.mTempRect).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                } else {
                    if (!z) {
                        throw null;
                    }
                    throw null;
                }
            }
        }

        public void dispatchOnFragmentDetached(boolean z) {
            Fragment fragment = ((FragmentManagerImpl) this.this$0).mParent;
            if (fragment != null) {
                fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentDetached(true);
            }
            Iterator it = ((CopyOnWriteArrayList) this.mTempRect).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                } else {
                    if (!z) {
                        throw null;
                    }
                    throw null;
                }
            }
        }

        public void dispatchOnFragmentPaused(boolean z) {
            Fragment fragment = ((FragmentManagerImpl) this.this$0).mParent;
            if (fragment != null) {
                fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentPaused(true);
            }
            Iterator it = ((CopyOnWriteArrayList) this.mTempRect).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                } else {
                    if (!z) {
                        throw null;
                    }
                    throw null;
                }
            }
        }

        public void dispatchOnFragmentPreAttached(boolean z) {
            FragmentManagerImpl fragmentManagerImpl = (FragmentManagerImpl) this.this$0;
            fragmentManagerImpl.mHost.getClass();
            Fragment fragment = fragmentManagerImpl.mParent;
            if (fragment != null) {
                fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentPreAttached(true);
            }
            Iterator it = ((CopyOnWriteArrayList) this.mTempRect).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                } else {
                    if (!z) {
                        throw null;
                    }
                    throw null;
                }
            }
        }

        public void dispatchOnFragmentPreCreated(boolean z) {
            Fragment fragment = ((FragmentManagerImpl) this.this$0).mParent;
            if (fragment != null) {
                fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentPreCreated(true);
            }
            Iterator it = ((CopyOnWriteArrayList) this.mTempRect).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                } else {
                    if (!z) {
                        throw null;
                    }
                    throw null;
                }
            }
        }

        public void dispatchOnFragmentResumed(boolean z) {
            Fragment fragment = ((FragmentManagerImpl) this.this$0).mParent;
            if (fragment != null) {
                fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentResumed(true);
            }
            Iterator it = ((CopyOnWriteArrayList) this.mTempRect).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                } else {
                    if (!z) {
                        throw null;
                    }
                    throw null;
                }
            }
        }

        public void dispatchOnFragmentSaveInstanceState(boolean z) {
            Fragment fragment = ((FragmentManagerImpl) this.this$0).mParent;
            if (fragment != null) {
                fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentSaveInstanceState(true);
            }
            Iterator it = ((CopyOnWriteArrayList) this.mTempRect).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                } else {
                    if (!z) {
                        throw null;
                    }
                    throw null;
                }
            }
        }

        public void dispatchOnFragmentStarted(boolean z) {
            Fragment fragment = ((FragmentManagerImpl) this.this$0).mParent;
            if (fragment != null) {
                fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentStarted(true);
            }
            Iterator it = ((CopyOnWriteArrayList) this.mTempRect).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                } else {
                    if (!z) {
                        throw null;
                    }
                    throw null;
                }
            }
        }

        public void dispatchOnFragmentStopped(boolean z) {
            Fragment fragment = ((FragmentManagerImpl) this.this$0).mParent;
            if (fragment != null) {
                fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentStopped(true);
            }
            Iterator it = ((CopyOnWriteArrayList) this.mTempRect).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                } else {
                    if (!z) {
                        throw null;
                    }
                    throw null;
                }
            }
        }

        public void dispatchOnFragmentViewDestroyed(boolean z) {
            Fragment fragment = ((FragmentManagerImpl) this.this$0).mParent;
            if (fragment != null) {
                fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentViewDestroyed(true);
            }
            Iterator it = ((CopyOnWriteArrayList) this.mTempRect).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                } else {
                    if (!z) {
                        throw null;
                    }
                    throw null;
                }
            }
        }

        @Override // androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback
        public Object getResult() {
            return (UnprecomputeTextOnModificationSpannable) this.mTempRect;
        }

        @Override // androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback
        public boolean handleEmoji(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            if ((typefaceEmojiRasterizer.mCache & 4) > 0) {
                return true;
            }
            if (((UnprecomputeTextOnModificationSpannable) this.mTempRect) == null) {
                this.mTempRect = new UnprecomputeTextOnModificationSpannable(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            ((Lock) this.this$0).getClass();
            ((UnprecomputeTextOnModificationSpannable) this.mTempRect).setSpan(new TypefaceEmojiSpan(typefaceEmojiRasterizer), i, i2, 33);
            return true;
        }

        public boolean isAppearanceLightStatusBars() {
            WindowInsetsController windowInsetsController = (WindowInsetsController) this.mTempRect;
            Window window = (Window) this.this$0;
            if (window == null) {
                windowInsetsController.setSystemBarsAppearance(0, 0);
                if ((windowInsetsController.getSystemBarsAppearance() & 8) != 0) {
                    return true;
                }
            } else if ((window.getDecorView().getSystemUiVisibility() & 8192) != 0) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
        @Override // androidx.core.view.OnApplyWindowInsetsListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View r19, androidx.core.view.WindowInsetsCompat r20) {
            /*
                Method dump skipped, instruction units count: 366
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.AnonymousClass4.onApplyWindowInsets(android.view.View, androidx.core.view.WindowInsetsCompat):androidx.core.view.WindowInsetsCompat");
        }

        public void onDestroyActionMode(ActionMode actionMode) {
            MetadataRepo metadataRepo = (MetadataRepo) this.mTempRect;
            ((ActionMode.Callback) metadataRepo.mMetadataList).onDestroyActionMode(metadataRepo.getActionModeWrapper(actionMode));
            AppCompatDelegateImpl appCompatDelegateImpl = (AppCompatDelegateImpl) this.this$0;
            if (appCompatDelegateImpl.mActionModePopup != null) {
                appCompatDelegateImpl.mWindow.getDecorView().removeCallbacks(appCompatDelegateImpl.mShowActionModePopup);
            }
            if (appCompatDelegateImpl.mActionModeView != null) {
                ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = appCompatDelegateImpl.mFadeAnim;
                if (viewPropertyAnimatorCompat != null) {
                    viewPropertyAnimatorCompat.cancel();
                }
                ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate = ViewCompat.animate(appCompatDelegateImpl.mActionModeView);
                viewPropertyAnimatorCompatAnimate.alpha(0.0f);
                appCompatDelegateImpl.mFadeAnim = viewPropertyAnimatorCompatAnimate;
                viewPropertyAnimatorCompatAnimate.setListener(new AppCompatDelegateImpl.AnonymousClass7(2, this));
            }
            appCompatDelegateImpl.mActionMode = null;
            ViewGroup viewGroup = appCompatDelegateImpl.mSubDecor;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            viewGroup.requestApplyInsets();
            appCompatDelegateImpl.updateBackInvokedCallbackState();
        }

        public boolean onPrepareActionMode(androidx.appcompat.view.ActionMode actionMode, Menu menu) {
            ViewGroup viewGroup = ((AppCompatDelegateImpl) this.this$0).mSubDecor;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            viewGroup.requestApplyInsets();
            MetadataRepo metadataRepo = (MetadataRepo) this.mTempRect;
            ActionMode.Callback callback = (ActionMode.Callback) metadataRepo.mMetadataList;
            SupportActionModeWrapper actionModeWrapper = metadataRepo.getActionModeWrapper(actionMode);
            SimpleArrayMap simpleArrayMap = (SimpleArrayMap) metadataRepo.mTypeface;
            Menu menuWrapperICS = (Menu) simpleArrayMap.get(menu);
            if (menuWrapperICS == null) {
                menuWrapperICS = new MenuWrapperICS((Context) metadataRepo.mEmojiCharArray, (MenuBuilder) menu);
                simpleArrayMap.put(menu, menuWrapperICS);
            }
            return callback.onPrepareActionMode(actionModeWrapper, menuWrapperICS);
        }

        public void onTypefaceResult(FontRequestWorker.TypefaceResult typefaceResult) {
            RequestExecutor$HandlerExecutor requestExecutor$HandlerExecutor = (RequestExecutor$HandlerExecutor) this.this$0;
            TermuxService.AnonymousClass1 anonymousClass1 = (TermuxService.AnonymousClass1) this.mTempRect;
            int i = typefaceResult.mResult;
            if (i != 0) {
                requestExecutor$HandlerExecutor.execute(new CallbackWrapper$2(anonymousClass1, i));
            } else {
                requestExecutor$HandlerExecutor.execute(new CallbackWrapper$1(anonymousClass1, 0, typefaceResult.mTypeface));
            }
        }

        public void setAppearanceLightStatusBars(boolean z) {
            Window window = (Window) this.this$0;
            if (window != null) {
                if (!z) {
                    unsetSystemUiFlag(8192);
                    return;
                } else {
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                    return;
                }
            }
            WindowInsetsController windowInsetsController = (WindowInsetsController) this.mTempRect;
            if (z) {
                windowInsetsController.setSystemBarsAppearance(8, 8);
            } else {
                windowInsetsController.setSystemBarsAppearance(0, 8);
            }
        }

        public void setSystemBarsBehavior() {
            Window window = (Window) this.this$0;
            if (window == null) {
                ((WindowInsetsController) this.mTempRect).setSystemBarsBehavior(2);
                return;
            }
            window.getDecorView().setTag(356039078, 2);
            unsetSystemUiFlag(2048);
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 4096);
        }

        public String toString() {
            switch (this.$r8$classId) {
                case 5:
                    return "Bounds{lower=" + ((Insets) this.mTempRect) + " upper=" + ((Insets) this.this$0) + "}";
                default:
                    return super.toString();
            }
        }

        public void unregister() {
            Integer num;
            ComponentActivity.AnonymousClass1 anonymousClass1 = (ComponentActivity.AnonymousClass1) this.this$0;
            String str = (String) this.mTempRect;
            Bundle bundle = anonymousClass1.mPendingResults;
            HashMap map = anonymousClass1.mParsedPendingResults;
            if (!anonymousClass1.mLaunchedKeys.contains(str) && (num = (Integer) anonymousClass1.mKeyToRc.remove(str)) != null) {
                anonymousClass1.mRcToKey.remove(num);
            }
            anonymousClass1.mKeyToCallback.remove(str);
            if (map.containsKey(str)) {
                Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + map.get(str));
                map.remove(str);
            }
            if (bundle.containsKey(str)) {
                Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + bundle.getParcelable(str));
                bundle.remove(str);
            }
            if (anonymousClass1.mKeyToLifecycleContainers.get(str) == null) {
                return;
            }
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
        }

        public void unsetSystemUiFlag(int i) {
            View decorView = ((Window) this.this$0).getDecorView();
            decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
        }

        public /* synthetic */ AnonymousClass4(Object obj, Object obj2, int i, boolean z) {
            this.$r8$classId = i;
            this.mTempRect = obj;
            this.this$0 = obj2;
        }

        public AnonymousClass4(FragmentManagerImpl fragmentManagerImpl) {
            this.$r8$classId = 11;
            this.mTempRect = new CopyOnWriteArrayList();
            this.this$0 = fragmentManagerImpl;
        }

        public AnonymousClass4(ArrayList arrayList, ArrayList arrayList2) {
            this.$r8$classId = 3;
            int size = arrayList.size();
            this.mTempRect = new int[size];
            this.this$0 = new float[size];
            for (int i = 0; i < size; i++) {
                ((int[]) this.mTempRect)[i] = ((Integer) arrayList.get(i)).intValue();
                ((float[]) this.this$0)[i] = ((Float) arrayList2.get(i)).floatValue();
            }
        }

        public AnonymousClass4(WindowInsetsAnimation.Bounds bounds) {
            this.$r8$classId = 5;
            this.mTempRect = Insets.toCompatInsets(bounds.getLowerBound());
            this.this$0 = Insets.toCompatInsets(bounds.getUpperBound());
        }

        public AnonymousClass4(int i, int i2) {
            this.$r8$classId = 3;
            this.mTempRect = new int[]{i, i2};
            this.this$0 = new float[]{0.0f, 1.0f};
        }

        public AnonymousClass4() {
            this.$r8$classId = 8;
            this.mTempRect = Choreographer.getInstance();
            this.this$0 = Looper.myLooper();
        }

        public AnonymousClass4(int i, int i2, int i3) {
            this.$r8$classId = 3;
            this.mTempRect = new int[]{i, i2, i3};
            this.this$0 = new float[]{0.0f, 0.5f, 1.0f};
        }

        public /* synthetic */ AnonymousClass4(Object obj, int i, Object obj2) {
            this.$r8$classId = i;
            this.this$0 = obj;
            this.mTempRect = obj2;
        }

        public AnonymousClass4(AnimationHandler animationHandler) {
            this.$r8$classId = 7;
            this.this$0 = animationHandler;
        }

        public AnonymousClass4(ViewPager viewPager) {
            this.$r8$classId = 0;
            this.this$0 = viewPager;
            this.mTempRect = new Rect();
        }

        public AnonymousClass4(Window window, Lock lock) {
            this.$r8$classId = 6;
            this.mTempRect = window.getInsetsController();
            this.this$0 = window;
        }
    }

    public final void populate() {
        populate(this.mCurItem);
    }
}
