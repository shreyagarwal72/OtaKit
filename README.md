# OtaKit-Spectra

Brand-new recreation of **OtaKit** built from scratch on **100% Spectra Material 3 Expressive (`ui/m3e/`)** UI with a streamlined **4-tab floating navigation architecture**:

- **Home** — Unified update status hero card, check/download CTA, quick bento grid (Watchlist, Downloads, History, ARB Checker), and latest update card.
- **Devices** — Searchable, filterable device catalog with swipe actions and a dedicated `DeviceDetailScreen` (replacing the old placeholder).
- **Tools** — Manual Query, Link Resolver, Partition Extractor, ARB Checker, and in-app JSON Inspector.
- **Settings** — Merged Settings + About + App Update banner, Appearance (Dynamic Color, AMOLED), Update checks, Downloads, Libraries, and `SpectraSignatureFooter`.

## What Was Removed
- Legacy `core/ui/components/`, `core/ui/theme/`, `OtaM3eNavBar`, and `HolographicSurface`.
- Separate `About` bottom tab (merged into Settings).
- Standalone `JsonOutputActivity` and `InAppBrowserActivity` (moved in-app / Chrome Custom Tabs).
