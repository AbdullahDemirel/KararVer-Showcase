<p align="right"><a href="README.md">Türkçe</a> · English</p>

![KararVer — Source-aware comparison](assets/banner.svg)

# KararVer

A decision-support web application that brings information from product links, PDFs and images into a single comparison table. Users compare 2–3 options in the same category using selected features and their own ratings.

![Java 21 · Spring Boot 3.5 · TypeScript · Next.js 16 · PostgreSQL · Docker](assets/stack.svg)

**[Use the app → kararver-chi.vercel.app](https://kararver-chi.vercel.app/)** · [Code samples](code-samples/README.md)

This showcase contains an overview, actual application screenshots and selected technical excerpts. The full source remains in a separate private repository. This repository is not a runnable distribution.

## Features

- Extracts specifications from supported product pages, reads PDF text and uses OCR for images. Manual entry is also available.
- Maps features to a category dictionary and normalizes units. Missing information remains distinct from a confirmed absence.
- Displays sources and extracted values, with user review for OCR output and conflicting information.
- Computes comparison results from the user's 1–10 ratings on selected rows. Results reflect personal preferences.
- Saves comparisons and supports read-only sharing links that can be revoked.

## Three application screens

These are actual application captures: the workspace is from the live frontend on 26 November 2026; scoring and results are from local verification sessions on 26–27 October 2026. Comparisons use the application's sample data, not real products or current prices. The UI captures were not generated or redrawn; theme versions differ.

### 1. Workspace

![Category selection and comparison starting point](assets/screenshots/01-workspace.jpg)

### 2. Feature review and scoring

![Side-by-side feature review and ratings](assets/screenshots/02-comparison.jpg)

### 3. Comparison result

![A comparison result calculated from the user's ratings](assets/screenshots/03-result.jpg)

## Architecture

```mermaid
flowchart LR
    UI[Next.js · React · TypeScript] --> Proxy[Server-side API proxy]
    Proxy --> API[Spring Boot REST API]
    API --> DB[(PostgreSQL · Flyway)]
    API --> Jobs[Database-backed job queue]
    Jobs --> HTML[HTML and JSON-LD extraction]
    Jobs --> Docs[PDFBox · Tesseract OCR subprocess]
    HTML --> Normalize[Category and value normalization]
    Docs --> Normalize
    Normalize --> Core[Comparison core]
    API --> Files[Private file storage]
```

- **Frontend:** Next.js, React and TypeScript for source input, review, comparison and results. The browser uses a same-origin API proxy.
- **Backend:** Java 21 / Spring Boot with request validation, JDBC persistence, versioned comparisons and extraction job states. OCR runs in a separate Java process with time and memory limits.
- **Data and access:** PostgreSQL with Flyway migrations for comparisons, sources, corrections and jobs. Edit/share keys are stored as hashes; files are served from private storage.
- **Deployment and tests:** Vercel frontend, Docker API on Render, and PostgreSQL/file storage on Supabase. GitHub Actions runs backend/API tests, frontend tests, production builds and Linux container/OCR checks.

## Selected excerpts

| Sample | Engineering focus |
| --- | --- |
| [Java data model](code-samples/Fact.java) | Value and status modeling with constructor validation |
| [TypeScript request handling](code-samples/resilient-fetch.ts) | Bounded retries for safe reads; no replay of writes with uncertain outcomes |
| [PostgreSQL job claim](code-samples/claim-job.sql) | Transaction-scoped work allocation with `FOR UPDATE SKIP LOCKED` |
| [JUnit behavior test](code-samples/MissingFactTest.java) | Keeping missing information distinct from confirmed absence |

The **62 lines** are shortened production excerpts and explicitly identified adaptations. Full application code, infrastructure settings and credentials are excluded.

## Demo limitations

Link extraction depends on each site's access policy and the helper reader's quota; support is not guaranteed for every store. OCR output can require review. Free hosting may delay the first request or make the service temporarily unavailable. Session keys are stored in the current browser, so clearing browser data can remove edit access.
