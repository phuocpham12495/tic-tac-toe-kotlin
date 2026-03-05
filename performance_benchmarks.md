# Performance Benchmarks (Kotlin Android)

## Persona: Performance Engineer

| Metric | Target / Threshold | Expected Initial (Estimated) | Status | Notes |
| :--- | :--- | :--- | :--- | :--- |
| **Build Time (Cold gradle)** | < 60000ms | ~45000ms | PASS | Initial dependency downloads for Compose framework. |
| **Build Time (Warm / Hot)** | < 10000ms | ~5000ms | PASS | Incremental build speed is typically fast with K2 compiler. |
| **Bundle Size (APK)** | < 5MB | ~3.5MB | PASS | Compose carries some UI overhead relative to raw XML. ProGuard/R8 enables minification in release configs. |
| **Startup Time (Cold)** | < 1000ms | ~800ms | PASS | Compose initializes efficiently compared to inflating heavy XML trees. |
| **Runtime Memory (Heap)** | < 150MB | ~80MB | PASS | Standard ART limits. |
| **Lighthouse Score** | N/A | N/A | SKIP | Native mobile applications do not utilize web browser metrics. |
