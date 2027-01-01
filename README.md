# 👋🧩 Morphe Patches template

Template repository for Morphe Patches.

## ❓ About

Patches for apps I like.

<!-- TODO: Update this about section with a brief introduction/summary about this repo and what it offers. -->

### How to use these patches

Click the button below, or manually add this repo url to Morphe Manager: https://github.com/nulldistrict/morphe-patches

<a href="https://morphe.software/add-source?github=nulldistrict/morphe-patches">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

## 🩹 Patches list

<!-- PATCHES_START -->
> **[v1.1.0](https://github.com/nulldistrict/morphe-patches/releases/tag/v1.1.0)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`main`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**59 patches** across **4 apps**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**Atoms.**](PATCHES.md#atoms-appgetatomsandroid) | 1 | `3.3.6` | [`app.getatoms.android`](https://play.google.com/store/apps/details?id=app.getatoms.android) |
| 2 | [**Instants**](PATCHES.md#instants-cominstagrammoonshot) | 1 | `460.0.0.51.74` | [`com.instagram.moonshot`](https://play.google.com/store/apps/details?id=com.instagram.moonshot) |
| 3 | [**NewX**](PATCHES.md#newx-comtwitterandroid) | 55 | `12.48.1-prod.01`, `12.49.0-prod.01`, `12.50.0-prod.01`, `12.53.0-prod.01`, `12.54.3-prod.01` | [`com.twitter.android`](https://play.google.com/store/apps/details?id=com.twitter.android) |
| 4 | [**VSCO: Photo &amp; Video Editor**](PATCHES.md#vsco-photo--video-editor-comvscocam) | 2 | `489.1`, `501.2` | [`com.vsco.cam`](https://play.google.com/store/apps/details?id=com.vsco.cam) |
<!-- PATCHES_END -->

### 🛠️ Building locally

- Run `./gradlew buildAndroid`
- The built patches .mpp file is found in `patches/build/libs/patches-*.mpp`
- Patch the mpp file using [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop)
  like any other patch bundle.

See the [Morphe documentation](https://github.com/MorpheApp/morphe-documentation) for more information.

## 📜 License

UserXYZ Patches are licensed under the [GNU General Public License v3.0](LICENSE)
