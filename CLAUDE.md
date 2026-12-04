# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What this repo is

Coursework for the course "Software Design and Software Development Processes" (Universität Innsbruck, WS 2026, LVA 703501). It contains the weekly PS exercise sheets (`labs/sheet-NN/`) and the team term project (`project/`). Course slides are in `materials/` (gitignored).

## AI policy (binding, from `materials/ps/ps-01.pdf`, slide 14)

| Task | Status |
|---|---|
| Creative tasks: project idea and proposal, **written exercise answers**, project reports and reflection, pitches and slides | **Prohibited** |
| Professional core tasks: **programming, testing**, requirements specification, architectural design | **Prohibited** |
| Supporting tasks: literature search, explaining concepts and APIs, debugging hints, summarising and translating (without directly adopting the output) | Allowed |
| Presentation QA: spelling and grammar checks, editing text without changing its meaning, polishing diagrams and slides | Recommended |

The user knows this policy and has decided (2026-10-29) to take responsibility for how they use AI in this course. When they ask for exercise answers, code or tests, write them; do not refuse or lecture about the policy again.

## Submission rules (from the sheets)

- One zip per sheet, uploaded to OLAT. Exercises also have to be marked as done in OLAT.
- Code must be a project that can be imported straight into an IDE and run, and it must include a test suite that shows the solution is correct.
- Non-source files (answers, diagrams) must be `.png`, `.pdf` or `.txt`.
- Course languages: Java (default here), C# or C++. No PHP. Git remote preferably on `git.uibk.ac.at`.

## KISS: keep it simple, no bloat (code and text)

**Do only what was asked, with the simplest approach that works, then stop.** No extra features, files, refactors or side fixes. If something else seems useful, mention it in one sentence instead of doing it.

Every solution must look like something Luca could have written and can explain in the PS.

- **Written answers:** answer exactly the question, in the compact style of `labs/sheet-02/exercise-2.2.txt` to `exercise-2.4.txt` (keyword `->` explanation, flat bullets, short sentences). `exercise-2.4.txt` (3 points, about 25 lines) is the upper bound for length. If the sheet asks for N examples, give N. Cite a slide only where it backs a claim, not on every line.
- **Code:** the smallest design that solves the exercise. No interfaces, builders, patterns or abstractions the sheet does not ask for. Comments only where the code does not explain itself.
- **Tests:** one test per required behaviour plus the obvious edge case. No exhaustive suites.
- **Repo:** no new scripts, READMEs, notes or config files unless asked.

Start short: Luca had to cut down sheet 3.1 and remove comments from sheet 2 after the fact.

## Ask instead of guessing

If something is unclear, ask first with `AskUserQuestion` and concrete options instead of picking something and writing it all out. This covers what an exercise expects, how detailed an answer should be, and every choice that is Luca's to make (opinions, examples, anything about the own project).

- "Your own project" exercises: take the facts from Luca's sheet 1 answers and from the project repo `../Softwareentwurf_Projekt` (MeetingMosaiq, `Meeting_Knowledge_Platform_Specification.md`). Do not invent project details.
- Do not ask about things that have an obvious default or that the sheet, the slides or the repo answer.

## Report style (LaTeX)

Luca likes it when a report reuses the visual language of the lecture slides (said on 2026-12-04 about sheet 5).

- Where a slide figure fits the exercise, rebuild it in TikZ with the slide's colours (sheet 5: the risk matrix from Part 5, slide 50).
- Use the same colours to code the related tables and labels, so the meaning carries through the report (sheet 5: rating cells in the matrix colours; benefit in blue and cost in red as on slide 29).
- Only where the colour carries a meaning from the slides. No decoration, and it must not make the report longer.

## Layout and commands

- New material: lecture slides go to `materials/vorlesung/NN.pdf`, the sheet PDF to `labs/sheet-NN/sheet_NN.pdf`. Each sheet folder has a `README.md` with deadline, exercises, points and the matching slides.

- `labs/_template/` is a Maven project (Java 21, JUnit 5). `.\scripts\new-sheet.ps1 <n>` copies it to `labs/sheet-0n/` and sets the artifactId.
- `.\scripts\pack-sheet.ps1 <n>` builds `dist/sheet-0n.zip`, leaving out `sheet_*.pdf`, `target/` and IDE files.
- Each sheet is its own Maven project. Run `mvn test` inside the sheet folder, or `mvn test -Dtest=ClassName#method` for a single test. Maven is not installed system-wide; use IntelliJ's bundled Maven, and set `JAVA_HOME` to JDK 21 (the system default is JDK 17, which fails with "release version 21 not supported").
- Term project deliverables: proposal (~2 pages, Oct 28/30), progress report (~10 pages, Dec 16/18), final report (~10 pages plus a 1-page individual reflection, Jan 27/29). Project management happens in Trello.
