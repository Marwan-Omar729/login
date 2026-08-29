package kotlin.jvm.internal;

import androidx.activity.OnBackPressedDispatcher;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class PackageReference implements ClassBasedDeclarationContainer {
    public final boolean equals(Object obj) {
        return (obj instanceof PackageReference) && OnBackPressedDispatcher.class.equals(OnBackPressedDispatcher.class);
    }

    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    public final Class getJClass() {
        return OnBackPressedDispatcher.class;
    }

    public final int hashCode() {
        return OnBackPressedDispatcher.class.hashCode();
    }

    public final String toString() {
        return OnBackPressedDispatcher.class + " (Kotlin reflection is not available)";
    }
}
