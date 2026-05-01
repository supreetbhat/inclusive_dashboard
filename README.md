# 📱 Inclusive Mobile Dashboard

> A sandbox repository for testing and demonstrating Android Accessibility APIs with a focus on TalkBack optimization.

---

## 🧭 Overview

**Inclusive Mobile Dashboard** is a proof-of-concept Android project that exposes the stark gap between default visual rendering and an optimized Accessibility Tree. Most Android UIs are built for sighted users — this project challenges that assumption by showing exactly where visual layouts fail users who rely on screen readers, and how a handful of semantic APIs can fix it.

Whether you're an Android developer just learning about accessibility or a seasoned engineer looking for concrete implementation patterns, this sandbox gives you side-by-side comparisons of inaccessible vs. accessible implementations with real, runnable code.

---

## 🎯 Project Goals

- Illustrate common accessibility pitfalls in Android UI development
- Provide working, copy-paste-ready solutions using standard Android APIs
- Serve as a reference for TalkBack testing and screen reader optimization
- Promote inclusive design as a first-class engineering concern

---

## 🔬 Core Comparisons Demonstrated

### 1. 🏷️ Missing vs. Descriptive Labels

**The Problem:** Icon buttons and image views rendered without labels are announced by TalkBack as *"unlabelled"* or by their resource ID — completely useless to a visually impaired user.

**The Fix:** `android:contentDescription`

```xml
<!-- ❌ Inaccessible -->
<ImageButton
    android:src="@drawable/ic_settings" />

<!-- ✅ Accessible -->
<ImageButton
    android:src="@drawable/ic_settings"
    android:contentDescription="@string/settings_button_label" />
```

> **Impact:** TalkBack now announces *"Settings, button"* instead of silence or a raw resource name.

---

### 2. 🧩 Fragmented vs. Grouped Focus

**The Problem:** When a user profile card contains separate `TextView` elements for name, role, and status, TalkBack focuses each one individually — forcing users to swipe multiple times to consume what is conceptually a single piece of information.

**The Fix:** Wrap related views in a focusable `ViewGroup`

```xml
<!-- ❌ Fragmented: 3 focus stops for one logical unit -->
<TextView android:text="Jane Doe" />
<TextView android:text="Senior Engineer" />
<TextView android:text="🟢 Online" />

<!-- ✅ Grouped: 1 focus stop, reads as a coherent block -->
<LinearLayout
    android:focusable="true"
    android:importantForAccessibility="yes"
    android:contentDescription="Jane Doe, Senior Engineer, Online">
    <TextView android:text="Jane Doe" />
    <TextView android:text="Senior Engineer" />
    <TextView android:text="🟢 Online" />
</LinearLayout>
```

> **Impact:** Reduces screen reader fatigue by eliminating redundant swipe gestures. Users hear the full context in a single audio block.

---

### 3. 🔀 Logical Traversal Order

**The Problem:** TalkBack defaults to a top-to-bottom, left-to-right DOM traversal. In complex dashboard layouts — with floating action buttons, sidebars, or card grids — this default order often produces a disjointed and confusing navigation experience.

**The Fix:** `android:accessibilityTraversalAfter` / `android:accessibilityTraversalBefore`

```xml
<!-- Define a logical reading order regardless of visual position -->
<TextView
    android:id="@+id/card_title"
    android:text="Monthly Report" />

<TextView
    android:id="@+id/card_summary"
    android:text="Revenue up 12% this quarter"
    android:accessibilityTraversalAfter="@id/card_title" />

<Button
    android:id="@+id/card_action"
    android:text="View Details"
    android:accessibilityTraversalAfter="@id/card_summary" />
```

> **Impact:** Users navigate content in a semantically meaningful sequence — heading → summary → action — rather than following an arbitrary visual layout.

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| UI Framework | Android Views (XML layouts) |
| Accessibility API | Android Accessibility Framework |
| Screen Reader | TalkBack (Google) |
| Min SDK | API 21 (Android 5.0+) |
| Target SDK | API 34 (Android 14) |

---

## 🚀 Getting Started

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 34
- A physical device or emulator with **TalkBack enabled** (recommended: physical device for authentic testing)

### Installation

```bash
# Clone the repository
git clone https://github.com/your-org/inclusive-mobile-dashboard.git

# Open in Android Studio
cd inclusive-mobile-dashboard
# File > Open > select the project folder
```

### Enabling TalkBack for Testing

1. Go to **Settings → Accessibility → TalkBack**
2. Toggle TalkBack **ON**
3. Use swipe gestures to navigate: swipe right/left to move between focus targets, double-tap to activate

> 💡 **Tip:** Use an Android emulator with the Accessibility Scanner app for quick audits without navigating via TalkBack manually.

---

## 📁 Project Structure

```
app/
├── src/main/
│   ├── java/.../
│   │   ├── ui/
│   │   │   ├── inaccessible/      # Before: default, unannotated layouts
│   │   │   └── accessible/        # After: semantically enriched layouts
│   │   └── MainActivity.kt
│   └── res/
│       ├── layout/
│       │   ├── activity_dashboard_bad.xml
│       │   └── activity_dashboard_good.xml
│       └── values/
│           └── strings.xml        # All content descriptions live here
```

---

## 📚 Key APIs Reference

| API | Purpose |
|---|---|
| `android:contentDescription` | Provides a spoken label for any `View` |
| `android:importantForAccessibility` | Controls whether a view is exposed to the Accessibility Tree |
| `android:focusable` | Makes a `ViewGroup` a single focus target |
| `android:accessibilityTraversalAfter` | Sets the previous view in the TalkBack traversal order |
| `android:accessibilityTraversalBefore` | Sets the next view in the TalkBack traversal order |
| `ViewCompat.setAccessibilityDelegate()` | Programmatically customizes accessibility node info |

---

## 🧪 Testing Checklist

Use this checklist when evaluating any screen in the app:

- [ ] Every interactive element has a meaningful `contentDescription`
- [ ] Decorative images are marked with `importantForAccessibility="no"`
- [ ] Related information is grouped under a single focusable container
- [ ] TalkBack traversal order matches the logical reading flow
- [ ] No element is announced as "unlabelled"
- [ ] Action buttons describe their outcome, not just their appearance (e.g., *"Submit order"* not *"Button"*)
- [ ] Dynamic content changes trigger appropriate accessibility events

---

## 🤝 Contributing

Contributions are welcome! If you've found a new accessibility anti-pattern or have a better implementation of any of the comparisons above, please open an issue or submit a pull request.

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/add-live-region-demo`
3. Commit your changes: `git commit -m "Add LiveRegion comparison for dynamic content"`
4. Push and open a Pull Request

---

## 📖 Further Reading

- [Android Accessibility Developer Guide](https://developer.android.com/guide/topics/ui/accessibility)
- [Make Apps More Accessible – Android Docs](https://developer.android.com/guide/topics/ui/accessibility/apps)
- [Accessibility Scanner App](https://play.google.com/store/apps/details?id=com.google.android.apps.accessibility.auditor)
- [WCAG 2.1 Guidelines](https://www.w3.org/TR/WCAG21/)

---

## 📄 License

This project is licensed under the MIT License. See [LICENSE](LICENSE) for details.

---

<p align="center">
  Built with ❤️ for the 1 billion+ people worldwide living with a disability.
  <br/>
  <em>Accessibility is not a feature. It's a foundation.</em>
</p>
