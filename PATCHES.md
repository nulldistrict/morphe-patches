# Patches

> Generated from `patches-list.json` — **v1.0.0** (`main`) · **59 patches** across **4 apps** · back to [README](README.md)

---

## Atoms. (app.getatoms.android)

**Supported versions:** `3.3.6`

| Patch | Details |
|---|---|
| **Unlock pro** | Unlocks pro subscription features. |

---

## Instants (com.instagram.moonshot)

**Supported versions:** `460.0.0.51.74`

| Patch | Details |
|---|---|
| **Bypass region lock** | Skips the eligibility check that blocks access after login. |

---

## NewX (com.twitter.android)

**Supported versions:** `12.48.1-prod.01` `12.49.0-prod.01` `12.50.0-prod.01` `12.53.0-prod.01` `12.54.3-prod.01`

| Patch | Details |
|---|---|
| **NewX: Browse tweet object** | Adds a debug option to browse the tweet object in NewX post menus. |
| **NewX: Client-side bookmark folders** | Organize posts into local bookmark folders by long-pressing the bookmark icon, without X Premium. |
| **NewX: Clone** | Changes the package name and the app name. This allows you to install the patched X alongside the original X or other patched X.<br><sub>Options: Package name, App name</sub> |
| **NewX: Crash logs** | Saves crash logs and shows a notification with share and copy actions. |
| **NewX: Custom font** | Customise font style |
| **NewX: Custom sharing domain** | Allows for using domains like fxtwitter when sharing tweets/posts. |
| **NewX: Customize drawer items** | Lets you hide selected items from the NewX navigation drawer, and optionally add Messages and Grok shortcuts. |
| **NewX: Customize inline actions** | Lets you hide selected actions from NewX post action bars. |
| **NewX: Customize media menu items** | Lets you hide selected items from the NewX photo and video long-press menu. |
| **NewX: Customize navigation bar** | Reorder, hide, and replace NewX bottom navigation bar items. |
| **NewX: Customize post menu items** | Lets you hide selected items from the NewX post menu. |
| **NewX: Customize profile tabs** | Reorder and hide the tabs shown on profile screens. |
| **NewX: Customize timeline tabs** | Lets you hide the For You or Following tab from the NewX home timeline. |
| **NewX: Disable automatic timeline refresh** | Prevents automatic timeline jumps on startup and foregrounding. |
| **NewX: Disable blur effects** | Disables Haze blur in NewX Compose UI while preserving configured fallback tint and scrim effects. |
| **NewX: Disable video player scrolling** | Disables vertical swipes in the NewX video player while keeping playback controls and other gestures available. |
| **NewX: Enable quality-of-life feature flags** | Enables profile Photos and Videos tabs and sharing post screenshots. |
| **NewX: Feature switch overrides** | Adds searchable, typed NewX feature switch overrides. |
| **NewX: Filter For You by topic** | Restricts the NewX For You timeline to selected topics. |
| **NewX: Filter posts by keyword** | Filters NewX posts using user-defined words and phrases. |
| **NewX: Gallery profile Photos tab** | Replaces the profile Photos timeline with a three-column media gallery. Unsupported on X 12.54.3: the native photo-viewer dispatcher it rebuilds was restructured (the post action dispatcher shape the resolver keys on no longer exists). Disabled by default until the resolver is updated for the new structure. |
| **NewX: Hide AI-generated posts** | Hides selected AI-generated posts from NewX timelines. |
| **NewX: Hide Discover more** | Removes the Discover more module from post-detail timelines. |
| **NewX: Hide Spaces bar** | Hides the Spaces bar above NewX timelines. |
| **NewX: Hide Videos for you** | Removes the Videos for you carousel from NewX timelines. |
| **NewX: Hide compose button** | Hides the floating compose button on NewX timelines. |
| **NewX: Hide new posts pill** | Hides the new posts pill in NewX timelines. |
| **NewX: Hide post author actions** | Hides the Follow and Message buttons for post authors on post details. |
| **NewX: Hide post dividers** | Removes post and reply dividers shown in NewX timelines. |
| **NewX: Hide post reply bar** | Hides the persistent post-detail reply bar while keeping the compose button available. |
| **NewX: Hide posts by verified account type** | Hides posts and replies authored by selected timeline-reported verification types. |
| **NewX: Hide premium upsell** | Hides the premium upsell chip from the NewX home top bar. |
| **NewX: Hide profile Grok button** | Hides the Grok button from NewX profile headers. |
| **NewX: Hide timeline tabs bar** | Removes the For You and Following tabs bar from NewX home timelines, with an option to hide the add-tab (+) button. |
| **NewX: Hide who to follow** | Hides recommended-user sections ("Who to follow") from NewX timelines and profile pages. |
| **NewX: Inline download button** | Adds a Download button below NewX posts and saves media to a folder you choose, with a customizable filename template. |
| **NewX: Native text selection menu** | Restores Android's native floating text selection menu with Share and standard PROCESS_TEXT actions. |
| **NewX: Open canonical URLs** | Opens the expanded (canonical) URL directly when clicking links instead of the shortened t.co link. |
| **NewX: Permanent share links** | Uses stable account and post IDs in shared links when enabled. |
| **NewX: Redirect downloads to chosen folder** | Saves media downloaded with NewX's own download buttons, including the gallery viewer's Save button, into the folders chosen for the download feature, using the configured filename template. |
| **NewX: Remove ads** | Filters promoted posts and modules from NewX timelines. |
| **NewX: Remove share tracking parameters** | Adds a Links setting to remove the a= and s= attribution parameters from shared X URLs. |
| **NewX: Restore Twitter branding** | Bring back old Twitter icons and name |
| **NewX: Restore pinned home tab** | Reopens the pinned list, topic or community tab you last viewed when the app starts. |
| **NewX: Restore timeline position** | Persists supported timeline positions, then restores them after the app process restarts. |
| **NewX: Server error logging** | Captures parsed NewX server errors in memory and exports them on demand. |
| **NewX: Set default media tab** | Lets you choose the default sub-tab (Photos or Videos) for the NewX profile media tab. |
| **NewX: Set default profile post sorting** | Lets you choose whether profile posts open sorted by the most recent or popular posts. |
| **NewX: Set default reply sorting** | Lets you choose the default reply sorting order for NewX post detail. |
| **NewX: Show poll results** | Adds an option to show NewX poll results without voting. |
| **NewX: Show sensitive media** | Shows sensitive and age-restricted media without confirmation in NewX. |
| **NewX: Theme** | Chooses between the original NewX colors and the Material You, high-contrast, and Dim themes. |
| **NewX: Translator** | Adds a Translate post-menu option and optional inline translation with free or custom translators (Google, FxTwitter, OpenAI-compatible, DeepL, LibreTranslate). |
| **NewX: Unlock color customization** | Unlocks the built-in app color selector for non-Premium users. |
| **NewX: Unlock downloads** | Unlocks media downloads and offline video saving in NewX. |

---

## VSCO: Photo & Video Editor (com.vsco.cam)

**Supported versions:** `489.1` `501.2`

| Patch | Details |
|---|---|
| **Download posts** | Adds configurable original-quality downloads, profile tools, feed cleanup, media controls, and privacy options. |
| **Unlock pro** | Unlocks pro subscription features. |

---
